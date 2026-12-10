# Walt Disney World — My Disney Experience (Android 8.26.1)

**Unofficial** specification of the `com.disney.wdw.android` APK. A DEX string proves that a path is embedded in the app; it proves neither its production base URL, nor its HTTP method, nor its anonymous accessibility.

> **Runtime-verified companion.** A dynamic reverse-engineering pass on APK **8.27.1** (live network capture + local Couchbase DB dump, `2026-12-10`) documents how the app actually works and how to call its services from the outside. See [`docs/`](docs/README.md): the three-plane architecture (identity, Couchbase **blip** replication, transactional REST), authentication, the **7662-document** catalog extracted from the public sync channel, the data model, and the reproducible method. Extracted data in [`data/`](data/README.md); toolkit in [`tools/re/`](tools/re/README.md). This static spec is inference-level; the `docs/` companion carries per-statement evidence levels (🟢 runtime / 🧩 extracted / 🔵 static / ⚪ unverified).

## Provenance

| Item | Finding |
| --- | --- |
| APK | `com.disney.wdw.android`, version `8.26.1` (`82610`), `minSdk 29`, `targetSdk 37` |
| Decompilation | **66,311 classes** and **6,257 resources**. |
| Paths | Extraction of ASCII strings from `classes*.dex` of the same APK. Names resembling class paths were discarded. |
| Configuration | `res/raw/default_config.json` selects `production`. `assets/environments.bin` was decrypted with the `en.a` implementation from `classes35.dex`; the production URLs are shown below. The full JSON, which also contains sensitive values, is not published. |
| Live calls | Initial probes `2026-11-28 04:16–04:19 UTC`, calendar at 04:29 UTC, further Tip Board attempts around 05:15 UTC, public verifier successful at 05:16 UTC; `curl`/`urllib`, maximum timeout 10–12 s per request, without credentials. |

## Hosts observed in the APK

| Host | Evidence and scope |
| --- | --- |
| `registerdisney.go.com/jgc/v8/client/`, `login.disney.com` | DEX strings; Disney OneID and web login. |
| `wallet.wdprapps.disney.com` | `res/raw/wallet_hybrid_config.json`: `/`, `/consentModal`; each entry declares `requiresSSO: true`. The anonymous GET of `/consentModal` returns an HTML shell, with no account content. |
| `cdn1.parksmedia.wdprapps.disney.com` | DEX media URL; one sample resource responded publicly. |
| `secure.parksandresorts.wdpromedia.com/media/maps/prod/` | DEX prefix for maps; no specific file tested. |
| `disney.api.edge.bamgrid.com`, `env2.nge.api.go.com` | DEX strings; no WDW path attributed or call tested. |
| `api.wdpro.disney.go.com` | `serviceBaseUrl` of the decrypted `production` environment. Some path combinations respond `503`; the exact destinations route responds `401` without credentials. Base configured in the APK, with no confirmed anonymous public contract. |

## Service-path inventory

These paths are present in the DEX strings. The family describes their apparent usage; method, base URL, parameters and response are not established by this extraction. The trailing slash is kept when it appears in the string. Version variants coexist and do not all guarantee active use.

| Family | Embedded paths |
| --- | --- |
| Destinations and parks | `/api/v1/destinations`, `/api/v2/destinations`, `/api/v3/destinations`, `/v1/parks`, `/v1/parks/`, `/v2/parks/` |
| Wait time and availability | `/v1/availability/experiences`, `/v2/availability/experiences`, `/v3/availability/experiences/`, `/v1/availability/parks/`, `/v2/availability/parks/` |
| Hours and activities | `/v1/businesshours`, `/v3/activities` |
| Dining | `/v2/finder/dining-availability/`, `/v1/dine-entitlements` |
| Search and itinerary | `/v1/discovery/query`, `/v1/discovery/search`, `/v1/entities/search`, `/v1/guest/itinerary`, `/v2/itinerary/{date}/home`, `/api/v1/itinerary-items` |
| Lightning Lane Multi Pass | `/v1/products/flex/offers/`, `/v2/products/flex/offers`, `/v2/products/flex/bookings`, `/v1/products/modifications/flex/offers`, `/v2/products/modifications/flex/bookings`, `/v3/passes/multipass/homeBanner` |
| Lightning Lane Single Pass | `/v1/products/individuals/offers/`, `/v2/products/individuals/offers`, `/v1/products/individuals/bookings`, `/v1/products/individuals/orders`, `/v1/products/modifications/individuals/bookings`, `/v1/products/modifications/individuals/offers`, `/api/v1/products/modifications/individuals/times` |
| Premier Pass | `/v1/passes/premier/availability/dates`, `/v1/passes/premier/homeBanner` |
| Account, hotel and stay | `/v1/reservations/`, `/v1/reservations/olci-details`, `/v1/room-details`, `/v1/folio-information`, `/v1/olci-guest-room/` |
| Payment | `/api/v1/purchase/orders/checkout/initialize`, `/api/v1/purchase/orders/checkout/fulfill` and `mod/gll`, `mod/ill`, `ultimate` variants; mutation paths not tested. |

## Decompiled or extracted details, not live-verified

The class declarations and fields below were re-verified in the DEX. The associations between Retrofit annotations, HTTP methods and parameter names reuse the project's earlier decompilation; they are not a network capture. The decrypted configuration confirms some production bases, but not the mapping of each extracted path to a base, nor the response bodies.

### Disney OneID

Source: `com.disney.id.android.network.IdentityProviderService` (`classes32.dex`). Its methods `authorize`, `getTokenWithAuthCode`, `refreshToken`, `exchangeToken`, `finishAuthorize`, `migrateToken` and `revokeToken` are declared in the DEX. The earlier decompilation notes:

| Flow | Method and data indicated by the decompilation |
| --- | --- |
| Authorization | `GET authorize`: `transactionId`, `conversationId`, `reportingBase64`, `clientId`, `responseType`, `redirectUri`, `scope`, `state`, `nonce`, `codeChallenge`, `codeChallengeMethod`, `authOptions`, `uiLocales`. |
| Code + PKCE | `POST token`: `clientId`, `codeVerifier`, `grantType`, `redirectUri`, `code`. |
| Renewal | `POST token`: `clientId`, `grantType`, `refresh_token`. |
| Exchange | `POST token`: `clientId`, `grantType`, `subjectToken`, `subjectTokenType`, `scope`. |
| Finish and migrate | `POST finish-authorize`: `interactionToken`, `ssoIdToken`, `consentedScopes`, `uiLocales`; `POST migrate-token`: `idToken`, `interactionToken`, `deviceGrant`. |
| Revocation | `POST revoke`: `clientId`, `token`, `tokenTypeHint`. |

Source: `com.disney.id.android.network.DSLService` (`classes32.dex`) with method `postFlow`. The earlier decompilation indicates `POST /flows/v1/{flow}` in JSON, with `authorization`/`securityChallenge`, `clientId` and `preferredLanguage`. None of these flows was executed.

### Profile, friends-and-family and QR

Source: `com.disney.wdpro.qr_core.display.rest.b` (`classes23.dex`), which declares two service methods `a` and `b`. The same DEX contains the three paths:

- `/profile-service/v4/guest/{clientId}/fnf/linkedGuest/{swid}/status` (the earlier decompilation notes `ageBand` and `primarySwid` as parameters);
- `/profile-service/v4/guest/{clientId}/vault/qrcode/{swid}`;
- `/profile-service/v4/guest/{clientId}/vault/qrcode/profile/{qrcode}`.

The DEX alone does not allow each path to be unambiguously assigned to the two methods of `b`. These resources are tied to a guest and were not called.

### Lightning Lane booking models

Source: `com.disney.wdpro.ma.orion.services.ea.models` (`classes12.dex`). The DEX fields of the `CreateGeniePlusBookingRequestBody` and `PlanningOrderFulfillmentRequest` classes are `orderId`, `paymentClientId`, `paymentSessionToken`. Those of `CreateIndividualBookingRequestBody` add `basketId`. They are all declared `String`. This describes the local models, without confirming their JSON serialization or a transaction route.

### Authentication and headers

`res/raw/hybrid_config_experiences_app.json` indicates `requiresSSO: true` for its web entry points and gives a renewal template `profile-service/v4/clients/.../guests/refresh-auth/...`. `res/raw/wallet_hybrid_config.json` also indicates `requiresSSO: true` for Wallet. The DEX strings alone do not allow conclusions on which availability paths are public, nor which headers (application key, token, version, locale) are mandatory. No token, SWID or account identifier is included here.

### Loading the encrypted configuration

The methods `com.disney.wdpro.android.mdx.application.di.cc.k` and `...di.f5.r` (`classes32.dex`) pass `environments.bin` to `en.f.decryptAssetFile`. The `en.a` implementation (`classes35.dex`) has `decryptAssetFile`, `decryptFile` and the internal methods `b`, `e`, `f`.

`en.a` uses `AES/GCM/NoPadding`, a 128-bit tag, a 16-byte key built from `Math.PI` characters and letters in `e()`, and a nonce equal to that key reversed in `b()`. The authenticated decryption of `assets/environments.bin` yields a JSON whose `production` branch contains, among others:

| Field | Extracted production value |
| --- | --- |
| `serviceBaseUrl` | `https://api.wdpro.disney.go.com` |
| `explorersServiceBaseUrl` | `https://api.wdpro.disney.go.com/explorer-service/public/destinations` |
| `remoteConfigurationUrl` | `lists-service/configurations/MODEL_MDX_MOBILE_SETTINGS/MDX_Mobile_Settings_V1` (relative path) |
| `dineBookingBaseUrl` | `https://bookingdine.wdprapps.disney.com` |
| `fastPassServiceUrl` | `https://disneyparks.api.go.com/fastpass/web/orchestration` |
| `orionTipBoardVasBaseUrl` | `https://disneyworld.disney.go.com/tipboard-vas` |
| `virtualQueueServiceUrl` | `https://vqguest-svc-wdw.wdprapps.disney.com/application/v1/` |
| `mobileOrderOrchestrationUrl` | `https://moo.wdprapps.disney.com/mobile-ordering-orchestration-service/api/` |
| `locationServicesBaseUrl` | `https://locationsvc-wdw.wdprapps.disney.com/location-service/api/v1/` |

The decryption confirms the embedded bases. It demonstrates neither the call method of each inventory path nor its accessibility without a session. The sensitive values of the JSON stay out of the repository.

### Tip Board: client mapping and routes

The targeted decompilation of `classes12.dex` links the base to the client: `OrionTipBoardEnvironmentKt.toMATipBoardServiceEnvironment()` forwards `getOrionVASTipBoardBaseUrl()` to `getMAServicesBaseUrl()`. The environment model (`classes32.dex`) reads this field from `orionTipBoardVasBaseUrl`; the production value is in the table above. The controllers `GetParksController`, `GetExperiencesController` and `GetDiningController` declare GETs, with the following relative paths:

| Controller | Path and parameters built in the APK |
| --- | --- |
| `GetParksController` | `api/v1/parks`; `userId`, `lastSelectedParkId`, `lastSelectedParkDateTime`, `date` are added if present. |
| `GetExperiencesController` | `api/v1/parks/{parkId}/experiences`; `userId`, `guestIds`, `eligibilityGuestIds`, `includeAssets`, `date`. `parkId` is URL-encoded. |
| `GetDiningController` | `api/v1/parks/{parkId}/dining`; `userId`, `guestIds`, `includeAssets`. |

A `GET /tipboard-vas/api/v1/parks` without `x-user-id` responded `400 application/json` with `Required header 'x-user-id' is not present.`; with `x-user-id: anonymous`, the response is `401` with no body. This probe provided neither wait time nor availability. The other Tip Board routes were not called.

## Official web calendar public API

This route comes from the **WDW website**, not the APK. The official page `https://disneyworld.disney.go.com/calendars/day/` loads `advanced-finder-spa/v8.10.0-5076`. Its embedded configuration gives `webApiUrl: /finder/api`, `webApiDefaultVersion: v1`, `siteId: wdw`. The JavaScript files `chunk-P277ZQTU.js` and `chunk-WM3I26XZ.js` build the path `explorer-service/calendar/{siteId}/{destinationId}/{date}/{viewType}/`; the destination table maps WDW to `80007798;entityType=destination`.

`GET https://disneyworld.disney.go.com/finder/api/v1/explorer-service/calendar/wdw/80007798;entityType=destination/2026-11-28/day/` responded `200 application/json` on **2026-11-28 04:29 UTC**, with no account. The body had the keys `labels`, `links`, `datePicker`, `icons`, `viewType`, `switchButton`, `showFilters`, `filters`, `locations`, `expandClosedFacilities`, `locales`. The `locations` were an array of eight locations, including the four theme parks. Each location has, among others, `id`, `title` and `schedules`; a schedule group has `group`, `name` and `schedules` indexed by date. The hours are localized strings such as `9:00 AM to 9:00 PM`, and some locations have an empty schedule array. This contract is represented in `openapi.yaml` and checked by `tools/verify_endpoints.py`.

The `five-day` view of the same path also responded `200 application/json` on 2026-11-28 UTC, with `viewType: five-day` and eight locations. The verifier accepts `--date YYYY-MM-DD` and checks for the presence of the four observed park identifiers.

The same bundle also builds `explorer-service/dining-availability-list`, but the anonymous call attempted for WDW on 2026-11-28 timed out after 12 s during the read; no schema or availability is claimed.

## Production checks

| Anonymous request | Observed result | Interpretation |
| --- | --- | --- |
| `GET https://api.wdpro.disney.go.com/v1/parks` | `503 text/html`, Akamai `Service Unavailable - DNS failure` | Host/route unusable from this environment; no JSON schema verified. |
| `GET https://api.wdpro.disney.go.com/v1/businesshours` | `503 text/html` | No hours verified. |
| `GET https://api.wdpro.disney.go.com/v1/availability/experiences` | `503 text/html` | No wait time verified. |
| `GET https://api.wdpro.disney.go.com/v2/finder/dining-availability/` | `503 text/html` | No restaurant availability verified. |
| `GET https://api.wdpro.disney.go.com/explorer-service/public/destinations` | `401 application/json`, without credentials | Exact URL from the decrypted configuration; anonymous access denied. |
| `GET https://api.wdpro.disney.go.com/lists-service/configurations/MODEL_MDX_MOBILE_SETTINGS/MDX_Mobile_Settings_V1` | `401 application/json`, without credentials | Relative path configured on `serviceBaseUrl`; anonymous access denied. |
| `GET https://disneyworld.disney.go.com/tipboard-vas/api/v1/parks` | `400 application/json` without `x-user-id`; `401` with the dummy value `anonymous` | Route and base confirmed by the code; protected data. |
| `GET https://wallet.wdprapps.disney.com/consentModal` | `200 text/html`, 1,846 bytes | Public HTML shell only; the configuration requires SSO. |
| `GET https://disneyworld.disney.go.com/finder/api/v1/explorer-service/calendar/wdw/80007798;entityType=destination/2026-11-28/day/` | `200 application/json`, eight locations | Park hours confirmed; website provenance, not APK. |
| `GET https://cdn1.parksmedia.wdprapps.disney.com/dam/wdpro-assets/avatars/avatar-mobile-square/RetAvatar_125x125_Anna.png?1623779601738` | `200 image/jpeg`, 5,888 bytes | Public static media. The `.png` extension does not match the effective MIME type. |

`requests/public.http` and `tools/verify_endpoints.py` reproduce the two confirmed public resources. `openapi.yaml` describes their observed contracts. The APK's own service paths stay in the inventory until the mapping to a base, the required headers and the contract are confirmed by a real response.
