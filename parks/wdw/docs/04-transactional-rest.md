# 04 — Transactional plane: WDPRO REST

This plane carries the **operations** and the **per-guest real-time state**: live wait
times (Tip Board), Lightning Lane, Virtual Queue, Mobile Order, dining booking,
profile / friends-and-family, purchases. It was **not** exercised by the capture
(navigation only, no transaction); the bases and paths come from the decrypted
configuration and from the DEX.

> Dominant evidence level: 🔵 **STATIC** (DEX / `environments.bin`) and
> ⚪ **UNVERIFIED** (action flows never called). The anonymous probes below are
> 🧩 historical production checks (see `../WDW_API_SPEC.md`).

## 1. Production bases (🧩 EXTRACTED — decrypted `assets/environments.bin`)

`environments.bin` (AES/GCM, implementation `en.a` in `classes35.dex`) selects
`production` and contains:

| Config field | Production base |
| --- | --- |
| `serviceBaseUrl` | `https://api.wdpro.disney.go.com` |
| `explorersServiceBaseUrl` | `https://api.wdpro.disney.go.com/explorer-service/public/destinations` |
| `remoteConfigurationUrl` | `lists-service/configurations/MODEL_MDX_MOBILE_SETTINGS/MDX_Mobile_Settings_V1` (relative) |
| `dineBookingBaseUrl` | `https://bookingdine.wdprapps.disney.com` |
| `fastPassServiceUrl` | `https://disneyparks.api.go.com/fastpass/web/orchestration` |
| `orionTipBoardVasBaseUrl` | `https://disneyworld.disney.go.com/tipboard-vas` |
| `virtualQueueServiceUrl` | `https://vqguest-svc-wdw.wdprapps.disney.com/application/v1/` |
| `mobileOrderOrchestrationUrl` | `https://moo.wdprapps.disney.com/mobile-ordering-orchestration-service/api/` |
| `locationServicesBaseUrl` | `https://locationsvc-wdw.wdprapps.disney.com/location-service/api/v1/` |

Sensitive JSON values (keys, secrets) are kept **out of the repository**.

## 2. Tip Board — live wait times (🔵 STATIC, base 🧩 confirmed)

Base: `orionTipBoardVasBaseUrl` → `https://disneyworld.disney.go.com/tipboard-vas`.
Wired in the code by `OrionTipBoardEnvironmentKt.toMATipBoardServiceEnvironment()`
→ `getMAServicesBaseUrl()`. Controllers (GET) and paths built in `classes12.dex`:

| Controller | Relative path | Built parameters |
| --- | --- | --- |
| `GetParksController` | `api/v1/parks` | `userId`, `lastSelectedParkId`, `lastSelectedParkDateTime`, `date` |
| `GetExperiencesController` | `api/v1/parks/{parkId}/experiences` | `userId`, `guestIds`, `eligibilityGuestIds`, `includeAssets`, `date` |
| `GetDiningController` | `api/v1/parks/{parkId}/dining` | `userId`, `guestIds`, `includeAssets` |

`parkId` is in `entityType` format (e.g. `80007838;entityType=theme-park`), URL-encoded.

**Authentication (🧩 probe):** `GET /tipboard-vas/api/v1/parks` with no header →
`400 { "message": "Required header 'x-user-id' is not present." }`. With
`x-user-id: anonymous` → `401`. ⇒ **`x-user-id` (the guest SWID) is mandatory**, plus a
session token (§ `02`).

## 3. Lightning Lane (🔵 STATIC / ⚪ UNVERIFIED)

### Multi Pass (ex-Genie+)
`/v1/products/flex/offers/`, `/v2/products/flex/offers`, `/v2/products/flex/bookings`,
`/v1/products/modifications/flex/offers`, `/v2/products/modifications/flex/bookings`,
`/v3/passes/multipass/homeBanner`.

### Single Pass (Individual LL)
`/v1/products/individuals/offers/`, `/v2/products/individuals/offers`,
`/v1/products/individuals/bookings`, `/v1/products/individuals/orders`,
`/v1/products/modifications/individuals/bookings`,
`/v1/products/modifications/individuals/offers`,
`/api/v1/products/modifications/individuals/times`.

### Premier Pass
`/v1/passes/premier/availability/dates`, `/v1/passes/premier/homeBanner`.

**Body models (🔵 `com.disney.wdpro.ma.orion.services.ea.models`):**
`CreateGeniePlusBookingRequestBody` / `PlanningOrderFulfillmentRequest` →
`{ orderId, paymentClientId, paymentSessionToken }`;
`CreateIndividualBookingRequestBody` → `{ orderId, paymentClientId, paymentSessionToken, basketId }`
(all `String`). JSON serialization and mutation routes **not confirmed live**.

## 4. Virtual Queue (🔵 STATIC)

Base: `https://vqguest-svc-wdw.wdprapps.disney.com/application/v1/`. The queue UI content
(copy, conflict screens, "boarding group") is **replicated in Couchbase**
(`wdw.virtual-queue_content-page`, § `03.5`); the operations (join a queue, admitted
groups) go through this authenticated REST service.

## 5. Mobile Order (🔵 STATIC)

Base: `https://moo.wdprapps.disney.com/mobile-ordering-orchestration-service/api/`.
The **restaurant galleries and metadata** (`wdw.food-and-beverage`) are in Couchbase
(§ `03.5`); the price/availability menus, the cart and the order go through this service.

## 6. Dining booking (🔵 STATIC)

Base: `https://bookingdine.wdprapps.disney.com`. Associated DEX paths:
`/v2/finder/dining-availability/`, `/v1/dine-entitlements`. The official Web bundle also
builds `explorer-service/dining-availability-list` (anonymous probe: timeout).

## 7. Profile, friends-and-family & QR (🔵 STATIC — `classes23.dex`)

`com.disney.wdpro.qr_core.display.rest.b` declares:
- `/profile-service/v4/guest/{clientId}/fnf/linkedGuest/{swid}/status` (params `ageBand`, `primarySwid`)
- `/profile-service/v4/guest/{clientId}/vault/qrcode/{swid}`
- `/profile-service/v4/guest/{clientId}/vault/qrcode/profile/{qrcode}`

Guest-linked resources; **not called**. Auth-refresh model:
`profile-service/v4/clients/.../guests/refresh-auth/...` (from
`res/raw/hybrid_config_experiences_app.json`, `requiresSSO: true`).

## 8. Payment / purchase (⚪ UNVERIFIED)

`/api/v1/purchase/orders/checkout/initialize`, `/api/v1/purchase/orders/checkout/fulfill`
and variants `mod/gll`, `mod/ill`, `ultimate`. Mutation paths **never executed**.

## 9. Authentication for this plane (summary)

To call these services externally (outside the public probes):
- `x-user-id: {SWID}` (the MyDisney profile SWID) — **mandatory** (verified on tipboard-vas);
- `Authorization: Bearer <OneID access token>` (§ `02`);
- app version / locale headers (`x-app-version`, `x-conversation-id`… depending on the
  service — not exhaustively enumerated);
- the New Relic headers are optional.

## 10. Anonymous production probes (🧩 historical)

| Anonymous request | Result | Reading |
| --- | --- | --- |
| `GET api.wdpro.disney.go.com/v1/parks` | `503` (Akamai DNS failure) | unusable from this env, no schema |
| `GET api.wdpro.disney.go.com/v1/businesshours` | `503` | — |
| `GET api.wdpro.disney.go.com/v1/availability/experiences` | `503` | — |
| `GET api.wdpro.disney.go.com/explorer-service/public/destinations` | `401` | exact URL from config; anonymous access refused |
| `GET …/lists-service/configurations/MODEL_MDX_MOBILE_SETTINGS/…` | `401` | refused without a session |
| `GET disneyworld.disney.go.com/tipboard-vas/api/v1/parks` | `400` / `401` | `x-user-id` required; data protected |

→ This plane is **authenticated end to end**. Only the public **website** routes
(calendar) are open — see `../WDW_API_SPEC.md` (calendar section) and `../openapi.yaml`.
