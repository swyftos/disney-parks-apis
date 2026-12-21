# 🚢 Disney Cruise Line Navigator — Complete API Specification (`v5.53.0`)

> **Package ID:** `com.disney.cruise.sept_goo`
> **Analyzed version:** `5.53.0` (`versionCode 143000`, `minSdkVersion 34` / Android 14, `targetSdkVersion 36`). The intervening `5.52.0` was an Android-14-only bump (no route/host change). Baseline export `5.51.0` kept in [`app/`](./app/).
> **Architecture:** **Multi-runtime** app — native Android (Kotlin + Retrofit2/OkHttp3) **+ Flutter** (`dcl_commons` module, template-driven UI) **+ Unity** (*Quest Engine* AR engine). Real-time chat = **Room + XMPP/Openfire** (the Couchbase Lite library is bundled but **inert** — see [`DCL_APP_INTERNALS.md`](./DCL_APP_INTERNALS.md) §1.4).
> **Artifact:** base APK extracted from the APKPure `.xapk` — `28,643` `.java` files (5.53.0) decompiled with `jadx 1.5.6`. Baseline 5.51.0: `28,660`.
>
> **New in 5.53.0** (static diff [`diffs/5.51.0_to_5.53.0.md`](./diffs/5.51.0_to_5.53.0.md)): **PhotoPass downloads** — new activity `disney.cruise.disneycruise.activities.photopass.PhotoPassDownloadsHostActivity` and host `photos.disneycruise.com`; new onboard **ship DPI** host `ship.dpi.dcl.wdpr.disney.com`; OneID login hosts (`login.disney.com`, `login-qa.disney.com`) now cited directly in code; OneTrust consent data bundled (`ot_*.json` assets). Retrofit surface near-identical (+`GET log`, −`POST token`).

---

## 0. Method, Scope & Confidence Level

> ⚠️ **Read before any use.** Unlike the Disneyland Paris spec (`parks/dlp/`), **no DCL endpoint was called in production**. This entire document is **statically inferred** from the decompiled artifact (Retrofit interfaces, constants, Flutter assets). The request/response bodies are **Java types/DTOs**, not real network captures.

**Legend — value provenance** (where the data was read in the artifact):

| Mark | Meaning |
| :---: | :--- |
| 🔩 | **Hard-coded in the decompiled code** (Java constant / `@GET`/`@POST`) — reliable. |
| 🧩 | Present only in a **Flutter asset / mock content** (`assets/flutter_assets/…`) — indicative. |
| ☁️ | **Delivered at runtime** via the Vendomatic config (`lists-service`) — **absent from the package**, prod value not recoverable statically. |

**Legend — verification status:** 🔍 inferred from decompilation, **never called live** (applies to **all** the endpoints below).

**Overall reliability:** the **Retrofit interface documentation is solid** (paths read verbatim, cited per file). The **domain mapping is partial by design**: the app resolves most service hosts at runtime from a Vendomatic JSON that is in neither the `.dex` nor the assets (see §2b). Recovering these hosts requires a live network capture (see §9).

---

## 1. Internal Architecture of the Mobile App

The DCL Navigator app is a native Android container orchestrating **four runtimes** and **two distinct HTTP stacks**.

```mermaid
graph TD
    subgraph UI [Presentation layers]
        Native[Native Kotlin + Jetpack<br/>com.go.disney.disneycruise]
        Flutter[Flutter / Dart<br/>flutter_assets · dcl_commons package<br/>template-driven UI + webview deeplinks]
        Unity[Unity AR<br/>Quest Engine · assets/bin/Data]
    end

    subgraph HTTP [Network stacks]
        R2[Retrofit2 + OkHttp3<br/>RetrofitHelper · NewRelic-instrumented]
        WDPR[com.disney.wdpro.httpclient<br/>AuthenticationManager · BEARER]
        OK2[OkHttp2 legacy<br/>MegalodonClient]
        XMPP[Smack XMPP / Openfire + Room<br/>real-time chat]
    end

    subgraph Cloud [Disney infrastructure]
        OneID[Disney OneID JGC v8<br/>registerdisney.go.com]
        Vendo[Vendomatic / LightBox<br/>authorization.go.com + lists-service]
        Guestdclm[Onboard gateway<br/>guestdclm.dcl.wdpr.disney.com<br/>Megalodon services dclm-*]
        OLCI[Online check-in<br/>onlinecheckin.disneycruise.disney.go.com]
        Hybrid[Hybrid WebViews<br/>api.dcl.disney.go.com · mxms.dcl.disney.go.com]
    end

    Native --> R2
    Native --> WDPR
    Native --> OK2
    Native --> XMPP
    Flutter --> Hybrid
    R2 --> Vendo
    R2 --> Guestdclm
    WDPR --> OneID
    Native --> OLCI
```

### 1.1 Actual package layout (corrects the previous spec)

| Package | Actual role |
| :--- | :--- |
| `com.go.disney.disneycruise` | **Main application code** (`athome`, `onboard`, `chat`, `vendomatic`, `network`, `di`, `dcl_vga`, `unity`… subtrees). `BuildConfig.LIBRARY_PACKAGE_NAME = "com.go.disney.disneycruise.athome"`. |
| `com.disney.cruise.disneycruise` | **Legacy** secondary module: `restclient/MegalodonClient`+`MegalodonService`, `utils/AtHomeUrlsProviderImpl`, `utils/TrustDefenderHelper` (ThreatMetrix). |
| `com.disney.cruise.sept_goo` | **`applicationId` only** — contains only `R.java` (resources). *This is not a code root.* |
| `com.disney.id.android` | Vendored **Disney OneID** SDK (guest identity). |
| `com.disney.wdpro.*` | Vendored **WDPR** libraries: `httpclient` (custom HTTP stack), `authentication.AuthenticationManager`, `commons`, `service`, `facility`, `hawkeye`, `friendsservices`, `analytics`. |
| `com.disney.messaging.mobile.android.lib` | Standalone **Disney Guest Messaging** SDK (inbox / profiles / lists / push). |

### 1.2 Notable native components

* **Couchbase Lite** — bundled library (341 classes) but **unused**: no instantiation of `Database` or `Replicator`. The `Authorization` header name comes from the `AbstractCBLWebSocket.HEADER_AUTH` constant, via JADX aliasing. Chat relies on **Room + Smack/XMPP (Openfire)**; see [`DCL_APP_INTERNALS.md`](./DCL_APP_INTERNALS.md) §1.4.
* **Unity** — *Quest Engine* AR engine (`com/go/disney/disneycruise/unity/api/onboard/questengine/…`, `assets/bin/Data/` blobs).
* **ThreatMetrix** — `TrustDefenderHelper`: `orgId = s5ai0yv2`, `fpServer = fp.disney.go.com` (anti-fraud fingerprinting).
* **NewRelic** — instruments all OkHttp requests (`OkHttp3Instrumentation.build`).
* **No GraphQL / bamgrid / edge** — the app is **100% REST**, unlike the streaming Disney apps.

---

## 2. Domains & Production Infrastructure

> 🔎 **Provenance first.** Each host below is tagged by *where* it was read. The previous spec attributed the whole table to `AtHomeUrlsProviderImpl.java` — **wrong**: that file contains only **4** constants (§2a).

### 2a. Hosts hard-coded in the code (🔩)

| Role | Host / Base URL | Source file |
| :--- | :--- | :--- |
| OneID Guest Controller (PROD) | `https://registerdisney.go.com/jgc/v8/client/` | `com/disney/id/android/EnvironmentConfiguration.java` |
| OneID Bundler / CDN (PROD) | `https://cdn.registerdisney.go.com` | same |
| OneID Logging (PROD) | `https://log.go.com/` | same |
| OAuth authorization (Vendomatic) | `https://authorization.go.com` | `com/disney/cruise/disneycruise/utils/AtHomeUrlsProviderImpl.java` |
| DCL portal | `https://disneycruise.disney.go.com` | same |
| Online check-in (OLCI) | `https://onlinecheckin.disneycruise.disney.go.com` | same (`productionOLCIUrl`, stored without a scheme) |
| APIM (⚠️ corrupted literal) | `https://https://api.wdprapps.disney.com` | same (`productionBaseUrl`, **double `https://` — app bug**, see §8) |
| Onboard media streaming | `https://mxms.dcl.disney.go.com/html/mobile` | `onboard/data/config/model/ConfigSetting.java` |
| Chatbot auth (VGA/CCAI) | `https://dclchat-wh-316068959745.us-east1.run.app/ccai/jwt` | same (**Google Cloud Run**, non-Disney host) |
| Cruise photos | `https://oga.ourcruisephotos.com/api/v1/latest-photo` | same |
| Onboard guest-services SPA | `https://latest.guestdclm.dcl.wdpr.disney.com/dclm-product-spa/bookables/appointments` | `onboard/folio/utils/FolioConstants.java` |
| Media CDN | `https://cdn1.parksmedia.wdprapps.disney.com` | `athome/…/AtHomeEntryItem.java` |

> `latest.` is the **stage/preview** subdomain; the "onboard" prod gateway is `guestdclm.dcl.wdpr.disney.com` (`latest.` prefix removed) — to be confirmed by capture.

### 2b. Runtime-config-driven hosts (☁️ — **absent from the package**)

Most microservice hosts are injected into `athome/profile/settings/Environment.java` from the **Vendomatic** config (`MODEL_DCL_NAVIGATOR_Settings…`). **Their prod values are in neither the `.dex` nor the assets** — only the *keys* exist (`athome/vendomatic/ConfigValueConstants.java`):

`authzServiceUrl` · `baseDisneyCruiseUrl` · `baseDCLMReservationServiceV2Url` · `dclmReservationServiceContentUrl` · `baseOlciUrl` · `baseOlciClientTokenUrl` · `ociUrl` · `ociTokenUrl` · `serviceBaseUrl` · `profileServiceBaseUrl` · `apimServiceBaseUrl` · `apimExpandServiceUrl` · `assemblyServiceUrl` · `gamAssemblyServiceUrl` · `xbmsServiceUrl` · `chargeAccountWebvanUrl` · `grxUrl` · `registerURL` · `remoteConfigurationUrl` · `remoteErrorConfigurationUrl` · `umBaseServiceUrl` · `umAuthServiceUrl`

> 🎯 **To obtain these prod hosts:** intercept the `GET /lists-service/configurations/MODEL_DCL_NAVIGATOR_Settings_V1/MODEL_DCL_NAVIGATOR_Settings_Latest_V1` call (see §9).

### 2c. Hosts observed in the Flutter assets (🧩)

| Host | Context (asset) |
| :--- | :--- |
| `api.dcl.disney.go.com/products/port-adventures` | **Hybrid webview deeplink** `dcl://any/onboardhybridflow?url=…` — `flutter_assets/.../template_501.json`. *This is not a native REST endpoint* (see §7.11). |
| `latest.guestdclm.dcl.wdpr.disney.com/dclm-navigator-assembly-svc/media/image` | `flutter_assets/assets/mocks/content/template_500_mock.json` (assembly media). |
| `latest.cdnvisiondam.parksmedia.wdprapps.disney.com` | DAM media (33 occurrences). |
| `stage.dcldrmdscribeweb.dcl.wdpr.disney.com` | DRM/"dscribe" web stage (41 occurrences). |

---

## 3. Authentication

The app combines **three** identity/token systems.

### 3.1 Disney OneID (JGC v8) — environment matrix

`com/disney/id/android/EnvironmentConfiguration.java` (🔩):

| Env | Guest Controller | Bundler/CDN | Telemetry (FEET) |
| :--- | :--- | :--- | :--- |
| **PROD** | `registerdisney.go.com/jgc/v8/client/` | `cdn.registerdisney.go.com` | `log.go.com/` |
| STAGE | `stg.registerdisney.go.com/jgc/v8/client/` | `stg.cdn.registerdisney.go.com` | `feet-stg.segds.engsvc.go.com/` |
| QA | `qa.registerdisney.go.com/jgc/v8/client/` | `qa.cdn.registerdisney.go.com` | `feet-qa.segds.engsvc.go.com/` |
| VAL | `val.registerdisney.go.com/jgc/v8/client/` | `val.cdn.registerdisney.go.com` | `feet-qa.segds.engsvc.go.com/` |

* Final URL built in `com/disney/id/android/dagger/OneIDModule.java`:
  `guestControllerURL + clientId + "-" + clientIDEnvKey + "/"`.
* **The OneID `clientId` is ☁️ config-driven** (`Environment.oneIdClientId` / `oneIdEnv`) — no DCL OneID literal in the Java. `com/disney/id/android/Config.java` merely passes the `clientId` in uppercase.

### 3.2 OneID API key — **never hard-coded** (runtime swap)

* `GCService.java` declares `@Headers({"Authorization: replaceWithApiKey"})`; `AuthorizationInterceptor.java` replaces it at runtime with `APIKEY <key>`, the key being read from `SharedPreferences["api-key"]` (issued/cached server-side).
* Other placeholders replaced dynamically: `replaceWithRecoveryToken` → `BEARER <token>`; guest access token → `BEARER <token>`.
* ❌ **No** `x-api-key` literal, hard-coded Bearer or secret in the cruise code.

### 3.3 Vendomatic / LightBox (OAuth config & service tokens)

`com/go/disney/disneycruise/vendomatic/VendomaticApiService.java` + `VendomaticApiClient.java` (🔩):

```http
POST /token                       (host ☁️ = authzServiceUrl)
Content-Type: application/x-www-form-urlencoded

grant_type=assertion
assertion_type=public
client_id=<TPR-DCL-NAVIGATOR-LBSDK.AND-PROD>
→ 200  VendomaticAuthToken { access_token, ... }
```
```http
GET /lists-service/configurations/{template-id}/{config-id}
Authorization: BEARER <access_token>
```

**Hard-coded Vendomatic client_ids** (`athome/vendomatic/ConfigValueConstants.java`, `VendomaticConfigEnvironment.java`):

| Constant | Value |
| :--- | :--- |
| `VENDOMATIC_CONFIG_CLIENT_ID_PROD` | `TPR-DCL-NAVIGATOR-LBSDK.AND-PROD` |
| `VENDOMATIC_CONFIG_CLIENT_ID` / `AUTHZ_CLIENT_ID_DEFAULT` (stage) | `TPR-DCL-NAVIGATOR-LBSDK.AND-STAGE` |
| `AUTHZ_CLIENT_ID_IOS_DEFAULT` | `TPR-DCLMNAVIGATOR.IOS-STAGE` |

### 3.4 WDPR BEARER stack & OkHttp3 interceptors

* **WDPR BEARER** — `athome/network/interceptors/DclAuthenticationInterceptor.java`: `Authorization: BEARER <authManager.getAuthToken(type, swid, requiresSecureScope)>`; on `401` → `invalidateAuthToken(type)`.
* **Injected application headers** (one interceptor per header; constants in `athome/utils/WebConstants.java`):

| Header | Interceptor / source |
| :--- | :--- |
| `X-Conversation-Id` (persistent UUID) + `X-Correlation-Id` | `RequestIdentifiersInterceptor.java` |
| `x-device-type: Android` | `DeviceTypeHeaderRequestInterceptor.java` |
| `x-app-version` | `AppVersionHeaderRequestInterceptor.java` |
| `X-Reservation-Staterooms` | `AddStateroomHeaderInterceptor.java` |
| `X-Disney-Internal-VoyageNumber` | `VoyageNumberHeaderInterceptor.java` |
| `X-Disney-Internal-SystemDateOverride` | `SystemDateOverrideInterceptor.java` |
| `X-Swid` · `X-Disney-Internal-ConfigOverride` · `X-Disney-Internal-Future-To-Past-Resv` | `WebConstants.java` |
| `Force-Cache` / `If-None-Match` | `CacheControlInterceptor` / `IfNoneMatchStrippingInterceptor` |

Also registered: `ResponseErrorInterceptor`, `RetryInterceptor` (count/delay from `GtmConfig`), `FailureInterceptor`, `UnauthorizedInterceptor`, `ShipValidationInterceptor`.

---

## 4. Endpoint Index

> **Total: 26 Retrofit interfaces, ~91 endpoints.** `@Url` = full URL built at runtime (host ☁️, see §2b). All rows are 🔍 (inferred, never called).

| Domain | Interface (file) | Count | Host | Section |
| :--- | :--- | :---: | :--- | :--- |
| OneID / Auth | `id/android/services/GCService` · `BundlerService` · `LogGoService` | 7 | 🔩 registerdisney / cdn / log.go.com | [5](#5-disney-oneid-jgc-v8) |
| Vendomatic / Config | `vendomatic/VendomaticApiService` · `onboard/.../ConfigApiService` · `PlayRemoteConfigApiService` | 4 | ☁️ authz / serviceBaseUrl | [6](#6-vendomatic--configuration) |
| Onboard — Assembly/Folio/Muster/Queues | `onboard/data/assemblyservice/AssemblyServiceApiService` | 29 | ☁️ assemblyServiceUrl (`dclm-navigator-assembly-svc`, `dclm-magicband-assembly-svc`) | [7.1](#71-assemblyserviceapiservice-onboard-core--29-endpoints) |
| Onboard — Legacy folio / Content | `onboard/legacyfolio/.../FolioApiService` · `onboard/content/.../ContentApiService` | 3 | ☁️ `megalodon/v2/service/*` · `dclm-megalodon-guest-svc` | [7.2](#72-legacy-folio--content) |
| Reservations / My Plans | `cruise/disneycruise/restclient/MegalodonService` · `onboard/.../FavoritesApiService` | 9 | ☁️ `dclm-reservation-svc` · `megalodon/v2/service` | [7.3](#73-reservations--my-plans--vacation-planning) |
| Onboard — Guest / PIN / Push | `onboard/.../GuestApiService` · `PinApiService` · `xcontrol/XControlRegisterApiService` | 9 | ☁️ `dclm-megalodon-guest-svc` | [7.4](#74-onboard-guest--pin--device-registration) |
| Voyage / Quest / MBLE | `data/shipnetworkservice/VoyageApiService` · `unity/.../QuestAPIService` · `network/mble/MBleUiNASApiService` | 3 | ☁️ `dclm-navigator-assembly-svc/voyage-status` | [7.5](#75-voyage--quest-ar--mble) |
| Chat / Preferences | `chat/.../megalodon/ChatMegalodonService` · `guestmessaging/.../PreferenceCenterApiService` | 5 | ☁️ `dclm-megalodon-guest-svc/sea-chat` · `dcl-shipboard-guest-messaging-svc` | [7.6](#76-onboard-chat--preference-center) |
| Virtual assistant (VGA) | `dcl_vga/.../VirtualAssistantAuthenticationApiService` | 1 | 🔩 Cloud Run `/ccai/jwt` | [7.7](#77-virtual-assistant-vga) |
| Onboard Wi-Fi (GlobalEagle) | `onboard/data/globaleagle/.../GlobalEagleApiService` | 3 | ☁️ GlobalEagle | [7.8](#78-onboard-wi-fi-globaleagle) |
| Disney Messaging SDK | `messaging/.../{AuthZ,Guest,Inbox,List,Profile}WebService` | 18 | ☁️ `umBaseServiceUrl` (absolute paths) | [8](#8-disney-guest-messaging-sdk) |
| Hybrid Flutter / WebView | `dcl_commons` templates | — | 🧩 `api.dcl.disney.go.com`, OLCI, `mxms` | [7.11](#711-hybrid-flutter--webview-flows) |

---

## 5. Disney OneID (JGC v8)

`com/disney/id/android/services/` (🔩). Paths **relative** to the Guest Controller (§3.1).

| Method | Path | Function | Notable headers |
| :--- | :--- | :--- | :--- |
| `GET` | `guest/{swid}` | `getGuest` | `conversation-id`, `action-name` (placeholders replaced at runtime) |
| `POST` | `guest/{swid}/logout` | `logout` | `Authorization: replaceWithApiKey` → `APIKEY <key>` |
| `POST` | `guest/refresh-auth` | `refreshAuth` (2 overloads) | `X-Feature-Flag-Return-Jwt-Allowed` |

> ⚠️ **Correction**: the `Authorization: replaceWithApiKey` header is on **`logout()`**, not on `getGuest` (the previous spec attributed it to `getGuest`).

* `BundlerService.java` (`@Url`): `GET getSiteConfig` (header `transaction-id`); `GET @Streaming requestBundle` (`transaction-id`, `If-None-Match`).
* `LogGoService.java`: `GET` `sendEvent` (`@QueryMap encoded=false`) → `log.go.com` telemetry.

OneID refresh-token sharing with the other Western Disney parks is handled by `shared/oneid_auth.py` (reusable client), the DCL `client_id` having to be obtained at runtime (§3.1).

---

## 6. Vendomatic & Configuration

`com/go/disney/disneycruise/vendomatic/VendomaticApiService.java` (🔩):

| Method | Path | Detail |
| :--- | :--- | :--- |
| `POST` | `/token` | `@FormUrlEncoded`: `grant_type=assertion`, `assertion_type=public`, `client_id` → `VendomaticAuthToken` |
| `GET` | `/lists-service/configurations/{template-id}/{config-id}` | `Authorization: BEARER` → config JSON (contains the ☁️ hosts) |

**Known configs:**
`MODEL_DCL_NAVIGATOR_Settings_V1` / `MODEL_DCL_NAVIGATOR_Settings_Latest_V1` (settings) ·
`MODEL_DCLM_Navigator_Error` / `DCLM_Navigator_Error_Strings` (error labels).

* `onboard/data/config/remote/ConfigApiService.java`: `GET @Url getConfig` → resolves `/megalodon/v2/service/config`, `/static-service/megalodon/v2/service/config`.
* `…/disneyUnchartedAdventure/settings/.../PlayRemoteConfigApiService.java`: `GET @Url getData` → `PlayRemoteConfigDto`.

---

## 7. Onboard Services ("Megalodon")

Megalodon service names (path prefixes resolved on a ☁️ host):
`dclm-navigator-assembly-svc`, `dclm-magicband-assembly-svc`, `dclm-megalodon-guest-svc`, `dclm-reservation-svc`, `dcl-shipboard-guest-messaging-svc`, `dclm-static-service`, `megalodon/v2/service/*`, `megalodon/favorites-services/v2`.

### 7.1 `AssemblyServiceApiService` (onboard core — 29 endpoints)

`com/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiService.java` — all `@Url` + `Authorization`.

| Method | Path | Function |
| :--- | :--- | :--- |
| `GET` | `/orders` | `getFolioOrders` → `FolioResponse` (onboard billing) |
| `POST` | `/orders/{orderId}/gratuities` | `addFolioOrderGratuities` (`GratuityAddRequest`) |
| `GET` | `/guest/folio` | `getGuestFolioDownload` → PDF (`ResponseBody`) |
| `GET` | `/payments` | `getPaymentsMethod` → `ResponsePaymentMethodModel` |
| `GET` | `/guest/capabilities` | `getGuestCapabilities` |
| `GET` | `/virtual-queues/{queueName}` | `getVirtualQueue` |
| `PUT` | *(join)* | `joinQueue` (`PartySelectRequestBody`) |
| `DELETE` | *(leave)* | `leaveQueue` |
| `PUT` | `/assembly-station/check-in` | `checkInMusterDill` (`AssemblyStationCheckInRequestBody`) |
| `GET` | `/muster-station` | `fetchMusterDrillContent` |
| `GET` | `/screens/more/assembly-drill` | `fetchAssemblyDrillContent` |
| `PUT` | `/guest/pin` | `createPin` (`TransactionalPin`) |
| `POST` | *(validate)* | `validatePin` (`TransactionalPin`) |
| `GET` | `/minor-permissions` | `getMinorPermissions` |
| `PUT` | *(set)* | `setMinorPermissions` (`ChildPermissionsRequest`) |
| `GET` | `/acceptances/{acceptance-name}` | `getAcceptance` |
| `PUT` | `/acceptances/{acceptance-name}/{acceptance-state}` | `setAcceptance` |
| `GET` | `/screens/home` | `getHomeScreenContentInfo` |
| `GET` | `/screens/more` | `getMoreScreenContent` |
| `GET` | `/screens/dining/learn-more` | `getRotationalDiningLearnMore` |
| `GET` | `/screens/disney-uncharted-adventure/learn-more` | `getDisneyUnchartedAdventureLearnMore` |
| `GET` | `/guest-services-contacts-info` | `getVirtualGuestServiceContacts` |
| `GET` | *(MagicBand)* `/dclm-magicband-assembly-svc/screens/guide` | `fetchAssemblyMagicBandGuideContent` |
| `GET` | `/dclm-magicband-assembly-svc/screens/manage-details` | `fetchAssemblyMagicBandUpdateMediaInformation` |
| `GET` | `/dclm-magicband-assembly-svc/magicband-firmware` | `fetchAssemblyMagicBandFirmwareUpdate` (+ binary file) |
| `GET` | *(landing)* | `fetchAssemblyMagicBandContent` → `MagicBandLandingPageResponse` |
| `GET` | *(model)* | `downloadAssemblyModel` / `fetchDownloadModelInfo` → `RecognitionModel` (AR recognition, `If-None-Match`) |

> 💎 **High-value endpoints**: `getFolioOrders`, `getGuestFolioDownload`, `getPaymentsMethod`, `addFolioOrderGratuities` (billing), `getVirtualQueue`/`joinQueue`/`leaveQueue` (virtual queues), `checkInMusterDill` (evacuation drill).

### 7.2 Legacy folio & content

* `onboard/legacyfolio/data/remote/FolioApiService.java`: `GET @Url getFolio` → `/megalodon/v2/service/folio` (`Authorization` + boolean `Force-Cache` header).
* `onboard/content/data/remote/ContentApiService.java`: `GET getContentTmp` (`@Query imgRoot`); `GET getFutureCruiseContent` → `/dclm-megalodon-guest-svc/future-cruise/content`.

### 7.3 Reservations / My Plans / Vacation planning

`com/disney/cruise/disneycruise/restclient/MegalodonService.java` (legacy module, OkHttp2):

| Method | Path | Function |
| :--- | :--- | :--- |
| `POST` | *(booking)* | `createBookingOrder` (`BookingOrderBody`) → `JsonObject` |
| `GET` | `/dclm-reservation-svc/screens/my-plans` · `/megalodon/v2/service/myplans` | `getMyPlans` → `MyPlans` |
| `PUT` | `/megalodon/v2/service/guest/{guest-id}/vp-queue` | `addToVacationPlanningDeskQueue` → `PositionInLine` |
| `GET` | *(position)* | `getGuestPositionInLine` → `PositionInLine` |
| `DELETE` | *(queue)* | `removeFromQueue` |
| `PUT` | *(favorites)* | `putContent` (`FavoritesBody`, headers `x-imgRoot`, `If-None-Match`) |
| `GET` | *(content)* | `getContent` (`@Query imgRoot`) |

* `onboard/data/favorites/remote/FavoritesApiService.java`: `PUT @Url updateFavorite` → `/megalodon/favorites-services/v2/favorites/guests/{guest-id}` (`FavoriteRemote`).

> ⚠️ **Correction**: DCL booking goes through `createBookingOrder` (generic) + `my-plans`. There is **no** dedicated excursions/dining endpoint as the old spec's "Cove" section implied (see §7.11).

### 7.4 Onboard guest / PIN / Device registration

`onboard/data/guest/remote/GuestApiService.java`:

| Method | Path | Function |
| :--- | :--- | :--- |
| `POST` | *(authenticate)* | `authenticate` (`ReservationInfo` → `AuthenticationInfo`) — **reservation login** |
| `POST` | *(update)* | `updateGuest` (`UpdateGuestRequestBody`) |
| `POST` | *(pin)* | `requestPin` → `MinorStateroomGuestPin` |
| `POST` | *(deactivate)* | `deactivatePin` (`ManagePermissionPinRequestBody`) |
| `GET` | `/dclm-megalodon-guest-svc/sea-chat/guest` | `lookupGuest` → `GuestChatInfo` |
| `PUT` | `/dclm-megalodon-guest-svc/guests/{guest-id}/messaging` | `sendGcmToken` (`GcmTokenRequestBody`) |
| `DELETE` | *(logout)* | `logout` |

* `onboard/pin/data/remote/PinApiService.java`: `GET @Url getPinStatus` → `/dclm-megalodon-guest-svc/guests/{guest-id}/pin`.
* `onboard/remote/xcontrol/XControlRegisterApiService.java`: `POST @Url registerDevice` (`XControlRegisterDeviceRequest` → `XControlRegisterDeviceResponse`).

### 7.5 Voyage / Quest (AR) / MBLE

* `data/shipnetworkservice/VoyageApiService.java`: `GET @Url getVoyageStatus` → `/dclm-navigator-assembly-svc/voyage-status` → `NetworkVoyageStatus`.
* `unity/api/onboard/questengine/data/remote/QuestAPIService.java`: `POST events` `processRequest` (`DCLQuestRequest`, `Authorization`, `@HeaderMap`) → `DCLQuestResponse`.
* `com/disney/cruise/disneycruise/network/mble/MBleUiNASApiService.java`: `GET @Url getJsonResponse` → `JsonElement` (`Authorization`).

### 7.6 Onboard chat / Preference center

`chat/data/remote/megalodon/ChatMegalodonService.java`:

| Method | Path | Function |
| :--- | :--- | :--- |
| `POST` | `/dclm-megalodon-guest-svc/sea-chat/stateroom/guests` | `getStateroomGuests` (`GetStateroomGuestsRequestBody`) |
| `GET` | `/dclm-megalodon-guest-svc/sea-chat/guest` | `lookupGuest` → `Contact` |
| `POST` | `/dclm-megalodon-guest-svc/sea-chat/update` · `/dcl-shipboard-guest-messaging-svc/status/messages` | `updateMessagesStatus` (`MessagesStatusBody`) |

* `chat/feature/guestmessaging/data/remote/PreferenceCenterApiService.java`: `GET getPromoPreferenceOptions` → `Map<String,PromoPreferenceOption>`; `PUT updatePromoPreferenceOptions`.

### 7.7 Virtual assistant (VGA)

`dcl_vga/data/remote/VirtualAssistantAuthenticationApiService.java`: `POST @Url authenticate` (`@Headers user-agent: NavApp/Android`, `VirtualAssistantAuthenticationRequest` → `String` token). Auth backend = **Google Cloud Run** `dclchat-wh-316068959745.us-east1.run.app/ccai/jwt` (CCAI).

### 7.8 Onboard Wi-Fi (GlobalEagle)

`onboard/data/globaleagle/remote/GlobalEagleApiService.java`:

| Method | Function | Body / return |
| :--- | :--- | :--- |
| `POST` | `registerMacAddress` | `GlobalEagleRegisterMacAddressBody` (`Authorization`) |
| `POST` | `requestAccessToken` | `GlobalEagleRequestTokenBody` → `GlobalEagleAccessToken` |
| `GET` | `retrieveMacAddress` (`@Url`) | — |

### 7.11 Hybrid Flutter / WebView flows

The Flutter module renders **template-driven** screens that open hybrid WebViews via `dcl://any/onboardhybridflow?url=…` deeplinks (🧩, template assets):

| Target URL | Usage |
| :--- | :--- |
| `https://api.dcl.disney.go.com/products/port-adventures` | **Excursions / Port Adventures** — opened in a WebView, **not** a native REST call. *(Replaces the erroneous "Cove" section of the old spec.)* |
| `https://onlinecheckin.disneycruise.disney.go.com` | Online check-in (OLCI) in a WebView (dedicated tokens `baseOlciClientTokenUrl`/`ociTokenUrl`). |
| `https://mxms.dcl.disney.go.com/html/mobile` | Onboard messaging/streaming. |

---

## 8. Disney Guest Messaging SDK

`com/disney/messaging/mobile/android/lib/webService/` — standalone SDK, **absolute paths** on `umBaseServiceUrl` (☁️). Auth via `AuthZWebService` (separate OAuth client-credentials).

* **`authz/AuthZWebService.java`**: `POST token` `getNewToken` (`@FormUrlEncoded`: `grant_type`, `scope`, `client_id`, `client_secret`).
* **`guest/GuestWebService.java`**:
  * `POST guests` · `GET guests/{externalId}` (`If-None-Match`)
  * `POST guests/{externalId}/profiles/{profileId}/memberships?createList=false&forceUpdate=false&returnUpdatedGuest=true`
  * `POST …/memberships/{listId}/{enable|disable}` · `DELETE …/memberships/{membershipId}`
* **`inbox/InboxWebService.java`**:
  * `GET guests/{externalId}/inboxes/{inboxId}/messages/` (`@Query offset, limit`)
  * `GET …/messages/{messageId}` · `DELETE /…/messages/{messageId}`
  * `POST …/messages/{messageId}/{read|unread}`
* **`profile/ProfileWebService.java`**:
  * `POST guests/{externalId}/profiles` (`If-Match`) · `POST …/profiles/{profileId}`
  * `POST …/profiles/{profileId}/{enable|disable}` · `PUT …/profiles/{profileId}/location`
* **`list/ListWebService.java`**: `GET lists` (`@Query offset, tag, limit, includeBuProps`) · `GET lists/{id}`.

---

## 9. Methodology for Going "Live"

To turn this static spec into a verified contract (like DLP):

1. **Recover the ☁️ hosts**: intercept (mitmproxy / HTTP Toolkit on an emulator, cert pinning to bypass) the bootstrap
   `GET /lists-service/configurations/MODEL_DCL_NAVIGATOR_Settings_V1/MODEL_DCL_NAVIGATOR_Settings_Latest_V1`
   after the Vendomatic `POST /token` (`client_id=TPR-DCL-NAVIGATOR-LBSDK.AND-PROD`). The returned JSON contains `assemblyServiceUrl`, `baseDCLMReservationServiceV2Url`, `baseOlciUrl`, etc.
2. **Capture an authenticated flow**: OneID login → `GCService guest/{swid}` + `refresh-auth`, then the onboard `dclm-*` calls (often requires being physically on a ship / ship network, see `ShipValidationInterceptor`).
3. **Confirm `guestdclm.dcl.wdpr.disney.com`** (`latest.` prefix = stage; prod to be validated).
4. **Mark each endpoint `✅`** once a real response is captured, and add the observed JSON schemas.

---

## 10. Identifier Reference

| Key | Value | Source |
| :--- | :--- | :--- |
| `applicationId` | `com.disney.cruise.sept_goo` | manifest |
| `versionName` / `versionCode` | `5.53.0` / `143000` | `manifest.json` (xapk) |
| `minSdk` / `targetSdk` | `34` / `36` | `manifest.json` (xapk) |
| OneID Guest Controller (PROD) | `registerdisney.go.com/jgc/v8/client/` | `EnvironmentConfiguration.java` 🔩 |
| Vendomatic client_id (PROD) | `TPR-DCL-NAVIGATOR-LBSDK.AND-PROD` | `ConfigValueConstants.java` 🔩 |
| Vendomatic client_id (STAGE) | `TPR-DCL-NAVIGATOR-LBSDK.AND-STAGE` | same 🔩 |
| Config settings (model id) | `MODEL_DCL_NAVIGATOR_Settings(_Latest)_V1` | 🔩 |
| ThreatMetrix orgId / FP | `s5ai0yv2` / `fp.disney.go.com` | `TrustDefenderHelper.java` 🔩 |
| `Environment.getSite()` | `dlr` *(reuses the WDPR/DLR infra)* | 🔩 |
| Chatbot auth (CCAI) | `dclchat-wh-316068959745.us-east1.run.app` | 🔩 |

---

## 11. Engineering Rules for Agents ("Don't Break Anything")

1. **Never present a `☁️`/`🔍` endpoint as tested.** As long as no real capture exists, the per-service hosts are unknown.
2. **`api.dcl.disney.go.com` = hybrid WebView**, not a native REST API — do not build a REST client on it without a capture.
3. **The OneID API key and the OneID `clientId` are not in the binary** — they come from runtime (SharedPreferences / config). Do not invent values.
4. **Many onboard calls require the ship network** (`ShipValidationInterceptor`, `X-Disney-Internal-VoyageNumber`) and will not respond from the Internet.
5. **Flag the `https://https://…` bug** (`AtHomeUrlsProviderImpl.productionBaseUrl`) as dead code; do not copy it verbatim.
6. **Always cite the source file** (`package/Class.java`) for each technical claim, as above.

---

> 📎 **Provenance:** `jadx 1.5.6` decompilation of the base APK `com.disney.cruise.sept_goo` (v5.53.0, `versionCode 143000`; baseline v5.51.0, `versionCode 141000`), cross-analysis of the code (`28,643` `.java` in 5.53.0) and the assets. No network call made — **static** spec. Update to `✅` as captures are made (see §9).
