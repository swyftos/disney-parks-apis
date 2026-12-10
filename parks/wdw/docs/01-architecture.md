# 01 — Overall architecture

## 1. The central finding

My Disney Experience **is not a classic REST app** where each screen calls a JSON
endpoint. It is a **sync'd, offline-first app**: the park catalog (attractions,
restaurants, shops, schedules, characters, menus, forecasted wait times…) lives in a
**local Couchbase Lite database** that the app **replicates continuously** from a
Couchbase **Sync Gateway** over a proprietary WebSocket (the **blip** protocol). Screens
read the local database; they do not issue a network request per view.

The Retrofit-style REST surface (`api.wdpro.disney.go.com` & co.) does exist, but it is
**reserved for transactional operations and per-guest real-time state**: Tip Board (live
wait times), Lightning Lane (offers / bookings), Virtual Queue, Mobile Order, purchases,
profile / friends-and-family. These flows require an authenticated session.

Practical consequence for an external caller:

- **To read the full park catalog** → speak **blip / Couchbase** (§ `03`), not REST.
- **To act (book, order, purchase, live wait times)** → speak authenticated **WDPRO REST** (§ `04`).
- **To authenticate** → **MyDisney / Disney OneID** (§ `02`).

## 2. The three planes

```
┌─────────────────────────────────────────────────────────────────────┐
│                     My Disney Experience (Android)                    │
│                                                                       │
│  ┌───────────────┐   ┌────────────────────┐   ┌───────────────────┐  │
│  │  PLANE 1       │   │  PLANE 2           │   │  PLANE 3          │  │
│  │  IDENTITY      │   │  DATA (sync)       │   │  TRANSACTIONAL    │  │
│  │                │   │                    │   │                   │  │
│  │ IdentitySDK    │   │ Couchbase Lite     │   │ Retrofit / okhttp │  │
│  │ (MyDisney)     │   │ 3.2.4  (local)     │   │ clients           │  │
│  │                │   │   ▲                │   │                   │  │
│  │ OAuth + GraphQL│   │   │ blip WebSocket │   │ x-user-id, bearer │  │
│  └───────┬────────┘   └───┼────────────────┘   └─────────┬─────────┘  │
└──────────┼────────────────┼──────────────────────────────┼───────────┘
           │                │                               │
           ▼                ▼                               ▼
   login.disney.com   realtime-sync-gw            api.wdpro.disney.go.com
   /api/graphql       .wdprapps.disney.com        disneyworld.disney.go.com/tipboard-vas
                      /park-platform-{pub,         vqguest-svc-wdw…, moo.wdprapps…,
                       semipriv,priv}/_blipsync    bookingdine.wdprapps…, disneyparks.api.go.com
```

### Plane 1 — Identity (🟢 RUNTIME)
`login.disney.com/api/graphql/` via **IdentitySDK 5.5.7**. GET `getSiteConfig` at startup
(compliance / consent settings), POST GraphQL for `registerIdentityDevice`, then
authentication. Device registration returns a **device grant**
(`grantType: urn:ietf:params:oauth:grant-type:jwt-bearer`, `assertion`) that bootstraps
the session. Details in § `02`.

### Plane 2 — Data / replication (🟢 RUNTIME + 🧩 EXTRACTED)
**Couchbase Lite 3.2.4** on the client, **Sync Gateway** on the server, **blip**
replication (`BLIP_3+CBMobile_3`) over a **native** WebSocket (outside the app's okhttp
stack). Three local databases / three channels:

| Local database (`*.cblite2`) | blip channel / endpoint | Auth | Observed |
| --- | --- | --- | --- |
| `finder.82705.en_us` | `/park-platform-pub/_blipsync` | none | 🟢 101, **7662 docs** extracted |
| `finder-semi-private.82705.en_us` | `/park-platform-semipriv/_blipsync` | required | 🟢 401 (missing entitlement), empty DB |
| `finder-private.82705.en_us` | `/park-platform-priv/_blipsync` | session | 🟢 101 after login; DB is **SQLCipher-encrypted** |
| `dashboard.82705` | (dashboard replication) | — | 🧩 20 docs |

The public `finder` DB holds the whole catalog; the `private` DB (guest data: tickets,
plans) is **encrypted** (key derived/stored in the Android Keystore). Details in § `03`,
schema in § `06`.

### Plane 3 — Transactional REST (🔵 STATIC / ⚪ UNVERIFIED)
**Retrofit/okhttp** clients targeting the production bases decrypted from `environments.bin`:
`api.wdpro.disney.go.com` (main service), `disneyworld.disney.go.com/tipboard-vas`
(Tip Board), `vqguest-svc-wdw.wdprapps.disney.com` (Virtual Queue),
`moo.wdprapps.disney.com` (Mobile Order), `bookingdine.wdprapps.disney.com`
(dining booking), `disneyparks.api.go.com/fastpass` (FastPass/LL).
These calls require `x-user-id` and a session token. **Not exercised** by the capture
(navigation only, no transaction). Details in § `04`.

## 3. Why the network capture "sees almost nothing"

On a **navigation** session (logged-out then logged-in), the `okhttp` capture only
surfaces the **infrastructure**:

| Host | Calls | Role |
| --- | --- | --- |
| `log.go.com/v5/log` | 478 | Analytics (New Relic / Disney Go), very chatty |
| `cdn1.parksmedia.wdprapps.disney.com` | 85 | Image CDN (resize service) |
| `realtime-sync-gw.wdprapps.disney.com` | 14 | blip WebSocket handshakes (101/401) |
| `clientstream.launchdarkly.com` | 12 | Feature flags (SSE) |
| `mobile.launchdarkly.com` | 7 | LaunchDarkly events |
| `maui-wdw.my.salesforce-scrt.com` | 6 | Salesforce in-app messaging |
| `login.disney.com` | 9 | MyDisney identity (GraphQL) |
| `mobile-data.onetrust.io` | 3 | OneTrust consent banner |
| `secure.cdn1.wdpromedia.com` | 3 | Image CDN (legacy) |

The park catalog **is not there**: it travels over the native blip WebSocket (invisible
to okhttp hooks) and is then read from the local database. This is what made the
**Couchbase DB dump** necessary to obtain the data (§ `03`, § `07`).

## 4. Cross-cutting instrumentation (🟢 RUNTIME)

Every HTTP request carries **New Relic Mobile** telemetry:

```
traceparent: 00-<trace-id>-<span-id>-01
tracestate:  486618@nr=0-2-786801-8860723-<span-id>----<epoch-ms>
newrelic:    <base64 of a JSON {v, d:{ty:"Mobile", ac:"786801", ap:"8860723", tr, id, ti, tk:"486618"}}>
```

- New Relic account `786801`, application `8860723`, trusted-account-key `486618`.
- These headers are **optional** when calling the services: they drive distributed
  tracing, not authorization. They can be omitted externally.

## 5. Observed client chain (versions)

| SDK | Version | Observed `User-Agent` |
| --- | --- | --- |
| Disney IdentitySDK | 5.5.7 | `IdentitySDK/5.5.7 (Build 2024; Android 13; samsung SM-G998B)` |
| Couchbase Lite (Java EE) | 3.2.4-2 | `CouchbaseLite/3.2.4-2 (Java; Android 13; SM-G998B) EE/release … Core/3.2.4` |
| LaunchDarkly Android | 5.11.1 | `AndroidClient/5.11.1` |
| OneTrust | 202510.2.0 | headers `OT-SDK-Version: 202510.2.0` |
| Salesforce In-App Messaging | 1.11.0 | query `ClientVersion=1.11.0&ClientName=Mobile_InAppSDK` |

## 6. Anti-tamper (RE context)

The app ships 4 protection layers (signature verification, DEX tamper detection,
init interleaved with the ASSA ABLOY MobileKeys SDK, an "eager" key consumer). They do
not affect external calls to the services, but they condition dynamic capture. A
reproducible bypass is described in § `07`.
