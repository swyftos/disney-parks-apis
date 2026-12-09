# Disneyland Resort California — API and evidence (`8.26.1`)

Unofficial documentation. A string in the APK proves that a path is embedded, but confirms neither its host, nor its HTTP method, nor its anonymous accessibility. The JSON calendar responses below are observations of the **Disneyland website**, whose bundle is a separate source.

## Provenance

| Source | Finding |
| --- | --- |
| Base APK | `com.disney.wdpro.dlr`, version `8.26.1` (`82610`), `minSdk 29`, `targetSdk 37`, 35 DEX. |
| Decompilation | 64,740 classes, 5,935 resources. |
| Method | `AvailabilityResourceImpl.getExperienceAvailability(GetExperienceAvailabilityPayload)` delegates to `GetExperienceAvailabilityController.execute(request)`; this method alone does not reveal the network contract. |
| Inventory | Strings decoded from the `string_ids` tables of the 35 DEX of the same APK; their presence does not prove that a flow is still active. |
| Configuration | `res/raw/default_config.json` selects `production`; `assets/environments.bin` was decrypted with the `en.a` algorithm isolated in the WDW DEX of the same platform. The DLR `production` branch provides the bases below. The full JSON also contains sensitive values and stays out of the repository. |
| Web calendar | The HTML response of `https://disneyland.disney.go.com/calendars/day/` exposes `webApiUrl: /finder/api`, `webApiDefaultVersion: v1`, `siteId: dlr` and the `advanced-finder-spa/v8.10.0-5076` bundle. The bundle builds `explorer-service/calendar/{siteId}/{destinationId}/{date}/{viewType}/`; its DLR constant is `80008297;entityType=destination`. This contract is the Web's, with no evidence of use by the APK. |

## APK: extracted hosts and paths

| Family | Relevant exact strings | Status |
| --- | --- | --- |
| Availability | `api/v1/availability/experiences`, `api/v2/availability/experiences`, `api/v3/availability/experiences/`, `api/v1/availability/parks/`, `api/v2/availability/parks/` (`classes6.dex`) | Extraction only; no wait-time schema verified. |
| Dining | `explorer-service/public/v2/finder/dining-availability/%s`, `mobile-service/public/dining-availability` (`classes26.dex`) | Extraction only; `%s` and parameters not established. |
| Lightning Lane | `api/v1/products/flex/offers/`, `api/v2/products/flex/bookings`, `api/v1/products/individuals/offers/`, `api/v1/passes/premier/availability/dates` (`classes11.dex`, `classes25.dex`) | Offers/bookings not called. |
| Authentication | `iamessage/v1/authorization/authenticated/accessToken`, `iamessage/v1/authorization/renewToken`; `registerdisney.go.com/jgc/v8/client/`, `login.disney.com` | Account required; no real token in this repository. |
| Virtual queues | `queue.disneyparks.disney.go.com` (`classes22.dex`) | Host only; no queue contract confirmed. |
| DLR ticket availability | `https://[environment]avail-calendar-dlr.wdprapps.disney.com/?locale=en-us&segments=tickets,resorts&defaultSegment=tickets` (`classes3.dex`, `classes30.dex`) | A direct call to the production domain returns 403 from this environment. |
| Configured general host | `api.wdpro.disney.go.com` (`classes26.dex`, and decrypted `serviceBaseUrl`) | Base confirmed in the embedded configuration; the availability attempt returns 503 and the exact destinations route returns 403 without credentials. |

### Decrypted production bases

The authenticated decryption of `assets/environments.bin` yields, among others, the following fields. `en.a` uses `AES/GCM/NoPadding`, a 128-bit tag, a key derived from letters and `Math.PI`, and its reverse as the nonce; see the [WDW](../wdw/WDW_API_SPEC.md) configuration section for the extraction method. These values establish the embedded bases, without proving that any path in the inventory above is anonymously accessible.

| Field | Extracted production value |
| --- | --- |
| `serviceBaseUrl` | `https://api.wdpro.disney.go.com` |
| `explorersBaseUrl` | `https://api.wdpro.disney.go.com/mobile-service/public/destinations` |
| `remoteConfigurationUrl` | `lists-service/configurations/MODEL_DLR_MOBILE_SETTINGS/DLR_Mobile_Settings_V1` (relative path) |
| `dineBookingBaseUrl` | `https://bookingdine.wdprapps.disney.com` |
| `fastPassServiceUrl` | `https://selection-svcs.fastpass.disneyland.disney.go.com/gxp-services/services` |
| `orionTipBoardVasBaseUrl` | `https://disneyland.disney.go.com/tipboard-vas` |
| `virtualQueueServiceUrl` | `https://vqguest-svc.wdprapps.disney.com/application/v1/` |
| `mobileOrderOrchestrationUrl` | `https://moo-dlr.wdprapps.disney.com/mobile-ordering-orchestration-service/api/` |
| `locationServicesBaseUrl` | `https://locationsvc-dlr.wdprapps.disney.com/location-service/api/v1/` |

### Tip Board: routes and access control

In `classes11.dex`, `OrionTipBoardEnvironmentKt.toMATipBoardServiceEnvironment()` passes `getOrionVASTipBoardBaseUrl()` to `getMAServicesBaseUrl()`. `GetParksController` declares a relative GET `api/v1/parks` with optional parameters `userId`, `lastSelectedParkId`, `lastSelectedParkDateTime`, `date`. `GetExperiencesController` declares a GET `api/v1/parks/{parkId}/experiences` with `userId`, `guestIds`, `eligibilityGuestIds`, `includeAssets`, `date`; `parkId` is encoded. The corresponding `production` base appears in the table above. The anonymous GET of `/tipboard-vas/api/v1/parks` responds `400 application/json` requesting `x-user-id`; the dummy value `anonymous` leads to `401` with no body. No wait time was obtained.

`res/raw/wallet_hybrid_config.json` declares `https://wallet.wdprapps.disney.com/` and `/consentModal` with `requiresSSO: true`. `res/raw/hybrid_config_experiences_app.json` also declares its web entry points with `requiresSSO: true`. The anonymous Wallet HTML shell is not an account response. `assets/ADBMobileConfig.json` contains an old link to `/calendars/day/`; it does not demonstrate that the mobile client calls the calendar JSON API.

## Observed public API: web calendar

`GET https://disneyland.disney.go.com/finder/api/v1/explorer-service/calendar/dlr/80008297;entityType=destination/{date}/{viewType}/`

- `{date}`: `YYYY-MM-DD`; the reproducible checks use the current UTC date. Choosing a past or too-distant date may change the response.
- `{viewType}`: `day` or `five-day`, values tied to the web app's routes.
- No token, cookie or account identifier was provided to the tests.
- The JSON contains `viewType` and `locations`. Each location has an `id`, a `title` and `schedules`; `schedules[].schedules` is indexed by date. The hours are **displayable strings** such as `8:00 AM to 12:00 AM`, with no explicit timezone in this field. The response also contains labels, filters and sometimes closures/events; these fields are subject to change.
- The observed identifiers of the two parks are `330339;entityType=theme-park` (Disneyland Park) and `336894;entityType=theme-park` (Disney California Adventure Park).

The web dining view builds `explorer-service/dining-availability-list/...`, but its call goes through `authenticationService.getSWID(false)`. This flow is not presented as an anonymous API. The bundle shows wait-time fields in search cards; it does not, on its own, provide a verified public wait-time endpoint.

## Production attempts

`GET` requests bounded to 10–12 seconds, with no account. The dates and schemas are point-in-time observations, not a guarantee of future availability.

| UTC | URL / resource | HTTP and observed content |
| --- | --- | --- |
| 2026-11-28 04:23:26 | `avail-calendar-dlr.wdprapps.disney.com/?locale=en-us&segments=tickets,resorts&defaultSegment=tickets` | `403 text/html`, `Access Denied` page. |
| 2026-11-28 04:23:27 | `disneyland.disney.go.com/calendars/day/` and `/calendars/park-hours/` | Each `200 text/html; charset=utf-8`, same 31,651-byte SPA shell, not a JSON hours schema. |
| 2026-11-28 04:23:28 | `wallet.wdprapps.disney.com/consentModal` | `200 text/html`, 1,846-byte shell; the configuration requires SSO at the Wallet entry. |
| 2026-11-28 04:23:28 | Avatar image `avatar_125x125_Aurora.png` from the CDN `cdn1.parksmedia.wdprapps.disney.com` | `200 image/jpeg`, 6,302 bytes; static resource, despite the `.png` extension. |
| 2026-11-28 04:23:29 | `api.wdpro.disney.go.com/api/v1/availability/experiences` | `503 text/html`, Akamai error `Service Unavailable - DNS failure`; no wait-time JSON. This host/path combination was an attempt, not an APK-confirmed link. |
| 2026-11-28 UTC | `api.wdpro.disney.go.com/mobile-service/public/destinations` | `403 text/html`, without credentials; exact URL of `explorersBaseUrl`, but anonymous access denied. |
| 2026-11-28 UTC | `api.wdpro.disney.go.com/lists-service/configurations/MODEL_DLR_MOBILE_SETTINGS/DLR_Mobile_Settings_V1` | `401 application/json`, without credentials; relative path configured on `serviceBaseUrl`. |
| 2026-11-28 UTC | `disneyland.disney.go.com/tipboard-vas/api/v1/parks` | `400 application/json` without `x-user-id`, then `401` with the dummy value `anonymous`; decompiled route, no public data obtained. |
| 2026-11-28 04:25:30 | DLR JSON calendar, date `2026-11-27`, `day` view | `200 application/json`, 38,475 bytes; keys `labels`, `links`, `datePicker`, `icons`, `viewType`, `switchButton`, `showFilters`, `filters`, `locations`, `expandClosedFacilities`, `locales`; four locations, including the two parks. |
| 2026-11-28 04:25:48 | Same calendar, `five-day` view | `200 application/json`, `viewType: five-day`, four locations. |
| 2026-11-28 04:26:51 | JSON calendar, current UTC date `2026-11-28`, `day` and `five-day` views | Each `200 application/json`, conforming `viewType`, four locations; both parks present. |

`requests/public.http` and `tools/verify_endpoints.py` replay only the two calendar JSON requests. `openapi.yaml` describes this observed contract; the unverified mobile paths stay in the inventory above.

Last public-verifier run: **2026-11-28 05:16 UTC**, `day` and `five-day` views as `200 application/json`, four locations each.
