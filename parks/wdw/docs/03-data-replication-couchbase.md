# 03 — Data plane: Couchbase replication (blip)

This is **the core** of the app and the way into the full park catalog.

## 1. The model

| Side | Component | Evidence |
| --- | --- | --- |
| Client | **Couchbase Lite 3.2.4** (Java EE), 3 local `*.cblite2` databases | 🟢 WebSocket UA + 🧩 extracted files |
| Server | **Couchbase Sync Gateway** `realtime-sync-gw.wdprapps.disney.com` | 🟢 101/401 handshakes |
| Transport | **blip** (`BLIP_3+CBMobile_3`) over **WebSocket**, `permessage-deflate` | 🟢 upgrade headers |

The app opens one WebSocket per channel and pull-replicates the documents into the local
database. Screens **read the local database**; they do not re-issue a network request to
render the catalog. This is why an app-level `okhttp` hook **does not see** this data: the
blip WebSocket is native (LiteCore), outside the instrumented okhttp stack.

## 2. The three channels (🟢 RUNTIME)

```
wss://realtime-sync-gw.wdprapps.disney.com/park-platform-pub/_blipsync      → 101  (public,  anonymous)
wss://realtime-sync-gw.wdprapps.disney.com/park-platform-semipriv/_blipsync → 401  (entitlement required)
wss://realtime-sync-gw.wdprapps.disney.com/park-platform-priv/_blipsync     → 101  (guest session)
```

| Channel | Local database | Content | Auth |
| --- | --- | --- | --- |
| `pub` | `finder.82705.en_us.cblite2` | **Public catalog**: 7662 docs (facilities, calendar, characters, menus, statuses…) | none |
| `semipriv` | `finder-semi-private.82705.en_us.cblite2` | Semi-private content (entitlement) | **refused**: `{"error":"Unauthorized","reason":"Invalid login"}` |
| `priv` | `finder-private.82705.en_us.cblite2` | Guest data (tickets, plans) | session; DB is **SQLCipher-encrypted** |

The local `kv_info` confirms the remote:
`remotes = { "wss://realtime-sync-gw.wdprapps.disney.com/park-platform-pub/_blipsync": 1 }`.

## 3. The WebSocket handshake (🟢 RUNTIME)

```http
GET /park-platform-pub/_blipsync HTTP/1.1
Host: realtime-sync-gw.wdprapps.disney.com:443
Upgrade: websocket
Connection: Upgrade
Sec-WebSocket-Key: <base64 16B>
Sec-WebSocket-Version: 13
Sec-WebSocket-Protocol: BLIP_3+CBMobile_3,BLIP_3+CBMobile_2
Sec-WebSocket-Extensions: permessage-deflate
User-Agent: CouchbaseLite/3.2.4-2 (Java; Android 13; SM-G998B) EE/release, Commit/05573305a5@aab1eef12853 Core/3.2.4 (3)
# private channel: + OneID session Authorization/cookie
```

- `pub`: `101 Switching Protocols` with no authentication.
- `semipriv`: `401` until the entitlement is present.
- `priv`: `101` **after login** (bearing a OneID session). The resulting DB is encrypted
  (random file header ≠ `SQLite format 3`).

After the upgrade, the dialogue is **binary blip**: `subChanges` / `changes` / `rev` /
`proposeChanges` messages, revision bodies in compressed **Fleece**.

## 4. Calling this plane from the outside

### 4.1 Recommended path — a Couchbase Lite client (proven)

Any **Couchbase Lite 3.x** SDK (Java/Kotlin, Swift, .NET, C, Python via bindings) can
replicate the public channel into **your** local database and then query it in SQL++/N1QL
or through the documents API:

```kotlin
// Kotlin / Couchbase Lite 3.x — anonymous PULL replication of the public channel
val db = Database("finder")
val target = URLEndpoint(URI("wss://realtime-sync-gw.wdprapps.disney.com/park-platform-pub/_blipsync"))
val cfg = ReplicatorConfiguration(target).apply {
    type = ReplicatorType.PULL
    isContinuous = true          // continuous replication (blip stays open)
    // public channel: no authenticator
    // private channel: setAuthenticator(SessionAuthenticator(<OneID session>))
}
val repl = Replicator(cfg)
repl.start()
// once replicated:  SELECT * FROM _ WHERE type = 'facilities'
```

The client negotiates `BLIP_3+CBMobile_3` and `permessage-deflate` on its own, and
**decodes the Fleece for you**. This is the most reliable way to obtain *and keep updated*
the full catalog.

### 4.2 "Forensic" path — dump + decode (what was done here)

Without a CBL client, read the app's local database directly:
1. extract the `*.cblite2` folder (via Frida, § `07`);
2. open `db.sqlite3` (table `kv_default(key, body, …)`);
3. decode each `body` **Fleece** (in-house decoder `fleece.py`);
4. translate the integer **shared-keys** via `kv_info → SharedKeys` (§ `06.4`).

Tools provided: `fleece.py`, `cb_export.py`, `dump_cblite.js` (§ `07`).

### 4.3 Sync Gateway REST API (⚪ UNVERIFIED)
A Sync Gateway classically exposes a REST replication API
(`GET /{db}/_changes`, `POST /{db}/_bulk_get`, `GET /{db}/{docid}`). The app uses **only**
blip; whether that REST API is publicly exposed on
`realtime-sync-gw.wdprapps.disney.com` was not tested. Probe before relying on it.

## 5. What the public channel contains (🧩 EXTRACTED — 7662 docs)

| Type (`wdw.<type>…`) | Docs | Content |
| --- | ---: | --- |
| `facilities` | 6047 | Every entity: attractions, restaurants, shops, services, resorts, transportation, lands, parks… |
| `calendar` | 365 | Per-day schedules: `parkHours`, `mealPeriods`, `facilitySchedules`, `refurbishments`, `privateEvents`, `closed` |
| `facilitystatus` | 251 | Operational status: `status`, `waitMinutes` per party size, FastPass availability, single-rider |
| `hub` / `content` / `today` | 151 / 135 / 15 | Editorial content & home-screen modules |
| `characters` | 97 | Character meet-and-greets |
| `forecastedwaittimes` | 89 | **Forecasted** wait times (live is in REST, § `04`) |
| `food-and-beverage` | 72 | Galleries & Mobile Order content per restaurant |
| `mobile-magic-access` | 54 | MagicBand+ content |
| `virtual-queue_content-page` | 25 | Virtual-queue copy/screens |
| `photopass` / `merlin` / `exp` / … | rest | Misc modules |

Detailed schema and `entityType` taxonomy in § `06`.

> Many documents are **tombstones** (`softDeleted: true` — deleted revisions kept for
> sync) — the count of "live" docs per type is lower than the total.
