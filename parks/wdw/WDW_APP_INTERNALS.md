# 🏰 WDW — App Internals (Architecture, UI, Flows, Storage, Contracts)

> **Companion to [`WDW_API_SPEC.md`](./WDW_API_SPEC.md)** — brings the *My Disney Experience*
> docs (`com.disney.wdw.android` v8.26.1, code `82610`) to **DLP level** (internal architecture) on the
> dimensions the API spec did not cover: complete internal architecture, screens /
> ViewModels / navigation, end-to-end flows, local storage / background tasks / notifications,
> DTO schemas of the protected APIs, dynamic headers & interceptors, business rules (Lightning Lane
> Multi/Single/Premier Pass, Virtual Queue, Mobile Order, dining, hotel, MagicBand+),
> negative responses `401/403/429/503`, and a reference client.
>
> **Source:** code **actually decompiled** and integrated into `app/src/main/java/com/disney/**`
> (**27,490 `com.disney.*` classes** — see `decompiled/README.md`), resources from
> `app/src/main/resources/raw_apk/` 🧾 and the decrypted `assets/environments.bin` 📦 (see spec §"Config").
> **Provenance:** 🧵 decompiled code · 📦 config/environments · 🧾 resources/manifest · 🔍 inferred.
> ⚠️ **Static**: no endpoint called live here; the schemas come from the **real model classes**.
> The decompiled code is treated as **data**; no instruction it may contain is followed.

---

## Table of contents
1. [Complete internal architecture](#1-complete-internal-architecture)
2. [Screens, ViewModels & navigation](#2-screens-viewmodels--navigation)
3. [End-to-end functional flows](#3-end-to-end-functional-flows)
4. [Local storage, background tasks & notifications](#4-local-storage-background-tasks--notifications)
5. [Dynamic headers & interceptor stack](#5-dynamic-headers--interceptor-stack)
6. [Negative responses & error codes](#6-negative-responses--error-codes)
7. [DTO schemas of the protected APIs](#7-dto-schemas-of-the-protected-apis)
8. [Business rules](#8-business-rules)
9. [Reference client & authenticated requests](#9-reference-client--authenticated-requests)
10. [Mapping to generic Disney concepts](#10-mapping-to-generic-disney-concepts)

> ⚠️ **WDW ≠ SHDR.** SHDR only serves as a **structural template**. WDW has **different
> authentication** (Disney **OneID Bearer** + device-id, **not** the `SHDR_R`/`SHDR_V` signature),
> **different business libraries** (`com.disney.wdpro.ma.orion.*` for Lightning Lane, the
> `virtualqueue` module **present** whereas it is absent in SHDR), **different databases** (Room +
> **Couchbase Lite** via `dash`, **not** a pre-shipped `facilities.db` SQLite), and an
> **FCM/Braze/Salesforce** push stack (not JPush/Huawei). The gaps are flagged **⚠️ SHDR gap** throughout the text.

---

## 1. Complete internal architecture

WDW is the **WDPR platform foundation** (`com.disney.wdpro.*`, shared with DLR/HKDL/SHDR/DCL/Aulani)
dressed up for Walt Disney World, coupled with the **Disney OneID** SDK (`com.disney.id.android`) and a
new **DPEP** Flutter/FFI layer (`com.disney.dpep_*`). Volume of the decompiled Disney application
code, **counted in `app/src/main/java/com/disney/`** 🧵:

| Category | Count | Note |
| :--- | :---: | :--- |
| `com.disney.*` classes | **27,490** | `wdpro` 26,594 · `id` (OneID) 773 · `dpep_*` ~130 · `native_wallet`/`media`/`chassis_*` 🧵 |
| WDPR modules (`wdpro/<module>`) | **75** | the largest below 🧵 |
| `*Activity` (files) | **381** | native screens 🧵 |
| `*Fragment` (files) | **754** | 🧵 |
| `*ViewModel` (files) | **238** | AndroidX MVVM 🧵 |
| `*Manager` (files) | **267** | business/orchestration layer 🧵 |
| `*ApiClient*` (files) | **300** | network layer (see §7 & spec) 🧵 |
| `*Dao`/`*DAO` (files) | **110** | persistence (Room + Couchbase) 🧵 |
| `*Interceptor` (real classes) | **~20** | HTTP stack (§5), excluding `_Factory`/`_MembersInjector` 🧵 |
| `*Worker` (WorkManager) | **15** | background tasks (§4.2) 🧵 |
| Dagger `*Component` / `*Module` | **129** / **622** | + 2,164 `*_Factory`, 560 `*_MembersInjector` 🧵 |

### 1.1 Largest WDPR modules 🧵

| Module | Classes | Role |
| :--- | :---: | :--- |
| `ma` | 6,429 | Modern "Mobile App": **`ma.orion`** (Lightning Lane / Genie), **`ma.das`** (Disability Access), `ma.detail`, `ma_auth`, crypto |
| `opp` | 2,181 | **Mobile Order** (mobile dining, "moo") |
| `eservices_ui` | 1,628 | Hotel / stay: online check-in (`olci`), `resort`, `folio`, room key (`key`), `dine_plans` |
| `recommender` | 1,501 | **Genie** / **Tip Board** recommendation engine (`RecommenderManager`, `FacilityManager`) |
| `dine` | 1,161 | Restaurant reservations (DRS) |
| `hawkeye` | 1,000 | **MagicBand+** (BLE wearable, token, pairing) |
| `photopasslib` | 763 | PhotoPass / Memory Maker |
| `mmdp` | 674 | **MagicMobile** (mobile pass, theme, Couchbase) |
| `sag` | 669 | **Scan & Go** (in-store purchase) |
| `dinecheckin` | 667 | Dining check-in, walk-up list |
| `park` | 650 | **Shell**: Splash, Finder, Settings, deep-links, FCM push |
| `facilityui` | 627 | Finder / map / POI cards |
| `support` | 532 | UI foundation (banners, FTUE, second-level navigation) |
| `ticketsandpasses` | 516 | Tickets & annual passes (wallet) |
| `virtualqueue` | 457 | **Virtual Queue** — ⚠️ **SHDR gap**: **present** here |
| `locationservices` | 463 | Geofencing, regions, crypto workers |
| `ticketcommerce` | 462 | Ticket purchase |

### 1.2 Dependency injection — **Dagger 2** 🧵

The whole foundation is wired with **Dagger 2**: generated components `*_Factory`, `*_MembersInjector`,
`*Component`, `*Module` everywhere (129 Component, 622 Module, 2,164 `_Factory`, 560
`_MembersInjector`). **Real** examples found:

- `wdpro/ma/orion/services/ea/di/OrionEaServicesModule` + `OrionEaServicesModule_ProvidesOrionVASEaApiClientFactory` + `OrionEaServiceHeaderProvider` (Lightning Lane). 🧵
- `wdpro/ma/services/di/AuthInterceptorProvider` (provides the MA auth interceptor). 🧵
- `wdpro/opp/dine/mvvm/core/di/MobileOrderDatabaseModule` (Mobile Order Room). 🧵
- `wdpro/eservices_ui/commons/component/ResortDataBaseModule` (stay Room). 🧵
- OneID: `com.disney.id.android.dependencyinjection.DIDagger` (SDK-specific component, injected into the interceptors — see `AuthorizationInterceptor` ctor). 🧵
- DPEP: `com.disney.dpep_core.di.DpepCoreSubComponent` / `DpepCoreSubComponentProvider`. 🧵

### 1.3 Network layer — **three coexisting stacks** 🧵

⚠️ **SHDR gap**: WDW does **not** have a single stack; it combines three.

1. **Classic WDPR `httpclient` (OAuthApiClient + programmatic RequestBuilder)** — the historical
   core. `com.disney.wdpro.httpclient.x` = **`OAuthApiClient`**, `com.disney.wdpro.httpclient.l`
   = **`RequestBuilder`** (with `l$d` = Builder). No Retrofit annotations: URLs and headers
   are built by hand (`requestBuilder.acceptsJson()...execute()`). This stack's interceptors
   implement the obfuscated interfaces **`v`** / **`d0`** and derive from **`f0`**
   (`interceptException`/`responseBodyStart`/`responseBodyEnd`). Evidence: `VirtualQueueServiceApiImpl`
   whose constructor receives `httpclient.x oAuthApiClient` and calls `addVQHeaders(l$d)` /
   `addSwidHeader(l$d)`. 🧵
2. **Modern `ma` controller layer** — `com.disney.wdpro.ma.services.controllers.BaseController<Payload, Response>`
   with `endpoint(params)` returning the **relative path** and `getRestRequestType()` returning
   `RestRequestType.Post`/`.Get`. All of `ma.orion` (Lightning Lane) goes through it. Auth via
   `ma_auth_http_client` (`DisneyMagicAccessAuthInterceptor`). 🧵
3. **OneID (pure OkHttp)** — `com.disney.id.android.network.*`: OkHttp3 interceptors
   (`AuthorizationInterceptor`, `OrchestrationInterceptor`, `UserAgentInterceptor`…), Kotlin
   coroutines. The `IdentityProviderService`/`DSLService` services are OneID network interfaces
   (see spec §"Disney OneID"). **Retrofit** is present (imports `retrofit2` in `id` + `ma` +
   `service`, ≥ 18 files) but a minority. 🧵

Cross-cutting framework: **`com.disney.wdpro.midichlorian`** (`CacheContextModifier`, `noCache()`,
`preload()`) — an annotated proxy/cache wrapping the ApiClients (e.g. `VirtualQueueServiceApi extends
CacheContextModifier`). **NewRelic** instrumentation (`@Instrumented`, `OkHttp3Instrumentation`)
injected on almost all networking. 🧵

### 1.4 Layer diagram

```mermaid
graph TD
    subgraph UI [UI layer]
        ACT[381 Activity / 754 Fragment]
        VM[238 MVVM ViewModel]
        NAV[aligator · NavigationEntry]
        HYB[Hybrid WebView<br/>RAHybrid / wallet / woc70 / falcon]
        FLU[Flutter · FlutterParkEngineManager<br/>+ DPEP dpep_*]
    end
    subgraph BIZ [Business layer]
        MGR[267 Manager · RecommenderManager · VmmsManager]
        CTRL[ma BaseController<br/>orion / das]
        DI[Dagger 2]
    end
    subgraph NET [Network layer — 3 stacks]
        OAC[httpclient.x OAuthApiClient<br/>+ httpclient.l RequestBuilder]
        MAH[ma_auth_http_client<br/>DisneyMagicAccessAuthInterceptor]
        OID[OneID OkHttp<br/>AuthorizationInterceptor BEARER]
        MID[midichlorian cache]
    end
    subgraph DATA [Persistence]
        ROOM[Room ×11 DB<br/>Itinerary · MobileOrder · Token · Hawkeye…]
        CB[Couchbase Lite via dash<br/>finder.cblite2 · CMS · MyPlans]
        PREF[SharedPreferences<br/>SharedPrefUserDataStorage]
        FFI[dpep_database FFI bridge]
    end
    subgraph CFG [Config]
        ENV[environments.bin AES/GCM 📦]
        REMOTE[lists-service MDX_Mobile_Settings 📦]
    end
    ACT --> VM --> MGR --> CTRL --> MAH
    MGR --> OAC
    NAV --> ACT
    HYB --> OID
    FLU --> FFI
    OAC --> MID
    OID --> MGR
    MGR --> ROOM
    MGR --> CB
    OID --> PREF
    OAC --> ENV
    MGR --> REMOTE
```

---

## 2. Screens, ViewModels & navigation

### 2.1 Navigation framework — `com.disney.wdpro.aligator` 🧵

**WDPR in-house** navigation (not Jetpack Navigation) — **identical in principle to SHDR**. Real
components present in `wdpro/aligator/`:

| Class | Role |
| :--- | :--- |
| `NavigationEntry` | abstract target |
| `FragmentNavigationEntry` | pushes a `Fragment` (anim, back-stack) |
| `IntentNavigationEntry` | launches an `Activity` via `Intent` |
| `DialogFragmentNavigationEntry` | opens a `DialogFragment` |
| `DeepLinkNavigationEntry` | resolves a deep-link → screen |
| `aligator/{a,b,c,d}` | `Navigator` and helpers (obfuscated names) |

- **Deep-links / App-Links** 🧾🧵: the hybrid config `res/raw/hybrid_config_experiences_app.json`
  (plugin `WebViewLoadPlugin`) declares the intent schemes **`mdx://*`**, **`wdw://*`**, **`dlr://*`**.
  The manifest (binary AXML) contains a `pathPattern`
  **`/trip/online-check-in/resort-reservation/.*`** (online check-in App Link) and exposes
  `android.intent.category.BROWSABLE`. The historical application prefix is **`WDW-MDX-ANDROID`**
  (`AppIdentifierInterceptor`, § 5). 🧾🧵
- **WebView hosts** 🧾: `wallet.wdprapps.disney.com` (wallet), `{env}woc70.disney.io`,
  `{env}disneydigital.com/falcon` (experiences). All `requiresSSO: true`.

### 2.2 Key screens by domain (real Activity / Fragment / ViewModel) 🧵🧾

(Excerpts; `Activity` names read from the manifest 🧾, `ViewModel`/`Fragment` from the code 🧵.)

| Domain | Screens (real excerpts) | ViewModel / logic |
| :--- | :--- | :--- |
| **Shell / Home** | `park/activities/SplashActivity`, `FinderActivity`, `SettingsActivity`, `HealthCheckActivity`, `HubCampaignActivity`, `tutorial/TutorialActivity`, `support/ftue/FtueActivity` | — |
| **Finder / Map** | `facilityui/activities/{FilterActivity,CuratedMapActivity,ParkHoursActivity,NextBusActivity,HybridPageActivity}` | multiple |
| **Lightning Lane (Genie/Orion)** | `ma/orion/ui/hub/OrionHubActivity` + `ma/orion/ui/{booking,confirm,eligible_experiences,genie,experiences,deeplink}/*Fragment` | `Orion*ViewModel` (MVVM) |
| **DAS (disability access)** | `ma/das/ui/booking/DasBookingFlowActivity`, `ma/das/ui/detail/DasDetailActivity`, `ma/das/ui/cancel/DasCancelActivity` | `Das*ViewModel` |
| **Generic detail (cancellation)** | `ma/detail/ui/cancel/MACancelActivity` | `ma/detail/*ViewModel` |
| **Virtual Queue** | `virtualqueue/ui/{select_queue,create_party,my_queues,redeem,leave_queue,conflict}/*Fragment` | `virtualqueue/core/viewmodels/*ViewModel` |
| **Mobile Order** | `opp/dine/activity/OppDineActivity`, `opp/dine/common/MyOrdersActivity` | `opp/dine/mvvm/**` (MVVM) |
| **Restaurant reservations** | `dine/mvvm/booking/DineSearchActivity`, `dinecheckin/checkin/CheckInActivity`, `dinecheckin/walkup/WalkUpListActivity` | `dine/mvvm/**ViewModel` |
| **Tickets / Passes / Linking** | `park/linking/LinkingHubActivity`, `apcommerce/ui/activities/APSalesActivity`, `ticketsandpasses/*`, `support/linking/CameraActivity` | `ticket*`, `*LinkingViewModel` |
| **Hotel / stay** | `eservices_ui/olci/*` (online check-in), `eservices_ui/resort/pdf/PdfRenderActivity`, `eservices_ui/key/*` (room key) | `eservices_ui/**viewmodels/*` |
| **MagicBand+ / MagicMobile** | `hawkeye/ui/HawkeyeContainerActivity`, `mmdp/stack/MmdpStackFlowActivity`, `mmdp/changetheme/MmdpChangeThemeActivity` | `hawkeye/ui/**`, `mmdp/**ViewModel` |
| **Wallet / payment** | `paymentsui/activities/{WalletMergeActivity,DpayBarcodeScanner}`, `paymentsui/barcodescanner/CaptureActivity` | `paymentsui/**` |
| **QR / Scan & Go** | `qr_core/display/ui/QRShowActivity`, `sag/ScanAndGoActivity`, `sag/scanner/ScannerActivity`, `sag/ScanAndGoCheckoutActivity` | `sag/**ViewModel` |
| **Merchant queue** | `queueit/QueueActivity` (QueueIt — anti-overload virtual waiting room) | — |
| **Hybrid / WebView** | `experiences/HybridExperiencesActivity`, `async_messaging/salesforce/SalesForceActivity`, `com.braze.ui.BrazeWebViewActivity` | — |
| **OneID** | `com.disney.id.android.ui.IdentityActivity`, `com.disney.id.android.ui.BiometricActivity` | `GuestFlow`/`GuestHandler` |

**Pattern**: 238 AndroidX `ViewModel`s, state exposed to the `Fragment`s, logic delegated to the `Manager`s
and the `BaseController`s (`ma`). Kotlin coroutines pervasive. 🧵

---

## 3. End-to-end functional flows

> Each flow: **screen → Manager/Controller/ApiClient → endpoint → model**. All 🔍 (inferred from
> code, never called live). Bases from the decrypted `environments.bin` 📦 (spec).

### 3.1 **Disney OneID** login (PKCE / JGC) 🧵
`IdentityActivity` (OneID SDK) → `IdentityProviderService`:
1. `GET authorize` with `clientId`, `responseType`, `redirectUri`, `scope`, `state`, `nonce`,
   **`codeChallenge` + `codeChallengeMethod`** (PKCE), `transactionId`, `conversationId`,
   `reportingBase64` (spec §OneID). **JGC** host `registerdisney.go.com/jgc/v8/client/`;
   config `registerdisney.go.com/v4/config/mobile/`. 🧵
2. `POST token` (code + PKCE `codeVerifier`) → access token + `refresh_token`.
3. Token stored in the OneID session (`Session`/`Token`/`Guest`, `com.disney.id.android.core.token.Token`).
4. Every subsequent call: `AuthorizationInterceptor` sets **`Authorization: BEARER <accessToken>`**
   and, outside `/token` and `/finish-authorize`, the **`Device-ID`**,
   **`X-Disney-Identity-Device-Token`**, **`x-disney-identity-device-id`** headers (§5.1). 🧵
*(Biometrics: `BiometricActivity`; web login possible via `login.disney.com` — spec.)*
⚠️ **SHDR gap**: no `ctoken-service`, no one-tap operator login; this is **OAuth2/PKCE OneID**.

### 3.2 **Lightning Lane Multi Pass** (ex-Genie+, module `ma.orion.services.ea`) 🧵
Screen `OrionHubActivity`/`ma.orion.ui.*` → `OrionVASEaApiClientImpl` (`BaseController` controllers):
1. **Eligible dates**: `GET api/v1/products/genie-plus/dates` (`GetProductsEligibleDatesController`).
2. **Product availability**: `GET api/v1/products/genie-plus/availability` (`GetProductsAvailabilityController`),
   detail `GET api/v1/products/genie-plus` (`GetProductDetailsController`).
3. **Offer**: `POST api/v2/products/flex/offers` (`CreateFlexOfferV2Controller`) → `Offer`
   (windows `startTime`/`endTime`, `status`, `changeStatus`).
4. **Order**: `POST api/v2/products/genie-plus/orders` (`UpsertOrderController`) /
   `POST api/v1/products/genie-plus/orders` (`CreateGeniePlusOrderController`).
5. **Booking**: `POST api/v2/products/flex/bookings` (`CreateFlexBookingV2Controller`) **or**
   `POST api/v2/products/genie-plus/bookings` (`CreateGeniePlusBookingController`) — body
   `CreateGeniePlusBookingRequestBody{orderId, paymentClientId, paymentSessionToken}` → `GeniePlusBookingResponse`.
6. **Modification**: `POST api/v1/products/modifications/flex/offers`,
   `POST api/v2/products/modifications/flex/bookings`. **Deletion**:
   `DELETE api/v1/products/flex/offers/{id}`.

### 3.3 **Lightning Lane Single Pass** (Individual LL, `ma.orion.services.ea.client.individuals*`) 🧵
1. **Offer**: `POST api/v2/products/individuals/offers` (`individualsv2/CreateIndividualOfferController`).
2. **Times**: `GET api/v1/products/individuals/{...}` (`GetIndividualAvailableTimesController`,
   `GetIndividualTimeSelectionEligibilityController`).
3. **Basket**: `POST api/v1/baskets` (`general/CreateBasketController`).
4. **Order**: `POST api/v1/products/individuals/orders` (`CreateIndividualOrderController`).
5. **Booking**: `POST api/v1/products/individuals/bookings` (`CreateIndividualBookingController`)
   — body `CreateIndividualBookingRequestBody{basketId, orderId, paymentClientId, paymentSessionToken}`.
6. **Modification**: `…/modifications/individuals/{offers,bookings,times}`.

### 3.4 **Lightning Lane Premier Pass** & planned purchases (`planningpurchase*`) 🧵
"Planning" purchase flow (buy ahead):
- `POST planning/api/v1/purchase/orders/checkout/initialize` (`PlanningInitializeCheckoutController`)
  then `…/checkout/fulfill` (`PlanningFulfillCheckoutController`) — body
  `PlanningOrderFulfillmentRequest{orderId, paymentClientId, paymentSessionToken}`.
- **GLL** variants (Genie+/Multi, `planningpurchasemodificationgll`), **ILL** (Single,
  `…ill`) and **`ultimateorder`** (= **Premier Pass**/Premier Order:
  `PlanningPurchaseModificationPremierOrderResource`, `planningpurchaseultimateorder`). 🧵
- The spec confirms the embedded paths `/v1/passes/premier/availability/dates`,
  `/v1/passes/premier/homeBanner`, `/v3/passes/multipass/homeBanner`. 📦

### 3.5 **Virtual Queue** (`com.disney.wdpro.virtualqueue`) 🧵
⚠️ **SHDR gap**: module **present** (absent in SHDR, which used Standby Pass).
`virtualqueue/ui/*` → `VirtualQueueServiceApiImpl` (on the `OAuthApiClient` `httpclient.x`), base
**`virtualQueueServiceUrl = https://vqguest-svc-wdw.wdprapps.disney.com/application/v1/`** 📦.
Real methods of `VirtualQueueServiceApi`:
`getQueues()`, `getLinkedGuests(queueId, applyPlanningPartyFilter, requestType, includeTripParty)`,
`getPositions()`, `joinQueue(queueId, guestIds)`, `joinAnonymousQueue(queueId, anonymousPartySize)`,
`leaveQueue(queueId, guestIds)`, `updateAnonymousPartySize(queueId, size)`. VQ headers (§5):
`swid`, `x-user-id`, `X-VQ-Guest-App-Version`, `X-VQ-Geolocation-Current-Regions`,
`X-VQ-Guest-Active-Network`, `X-Correlation-Id`. **Couchbase** persistence (`virtualqueue/couchbase/dao`). 🧵

### 3.6 **Mobile Order** (`com.disney.wdpro.opp`, "moo") 🧵
`OppDineActivity`/`MyOrdersActivity` → `MobileOrderApiClientImpl` / `VnApiClient` /
`OrderPlatformApiClient`, base **`mobileOrderOrchestrationUrl =
https://moo.wdprapps.disney.com/mobile-ordering-orchestration-service/api/`** 📦. Paths = enum
**`MooApiPath`**: `availability`, `guests`, `destinations`, `order-total`, `ddp-entitlements`,
`custom-applicability`, `default-applicability`, `orders`, `pickup-material`, `status`,
`menu-items`, `inventory`. Interceptors `OppDineRequestIDInterceptor` (+ `OppMooRequestInterceptor`).
**Room** persistence `MobileOrderDatabase`. Menu browsing via `MenuApiClientImpl`. 🧵

### 3.7 **Tip Board** (`ma.orion.services.tipboard` + `recommender`) 🧵
Base **`orionTipBoardVasBaseUrl = https://disneyworld.disney.go.com/tipboard-vas`** 📦. GET
controllers (code in `decompiled/`):
- `GetParksController` → `api/v1/parks` (params `userId`, `lastSelectedParkId`,
  `lastSelectedParkDateTime`, `date`).
- `GetExperiencesController` → `api/v1/parks/{parkId}/experiences` (`guestIds`, `eligibilityGuestIds`,
  `includeAssets`, `date`).
- `GetDiningController` → `api/v1/parks/{parkId}/dining`.
Required header **`x-user-id`** (a GET without it returns `400`, see spec). The recommendation engine
`recommender/core/manager/RecommenderManager` orders the experiences. 🧵📦

### 3.8 **Dining / reservations (DRS)** 🧵
`dine/mvvm/booking/DineSearchActivity` → `dine` clients on `dineBookingBaseUrl =
https://bookingdine.wdprapps.disney.com` 📦. On-site check-in: `dinecheckin` (`CheckInActivity`,
`WalkUpListActivity`). Embedded paths `/v2/finder/dining-availability/`, `/v1/dine-entitlements`. 📦

### 3.9 **Hotel / stay** (`eservices_ui`) 🧵
- **Online check-in (OLCI)**: module `olci` + `DisneyOlciEligibility`; paths
  `/v1/reservations/olci-details`, `/v1/olci-guest-room/`. 📦
- **Room details**: `RoomDetailsApiClientImpl` → `RoomDetails` (DTO); `/v1/room-details`. 🧵📦
- **Folio**: module `folio`; `/v1/folio-information`. 🧵📦
- **Digital room key**: module `key` + `key/jobs/ActivationService` (BLE activation,
  **ASSA ABLOY/Allegion** library `com.assaabloy.mobilekeys`). 🧵🧾

### 3.10 **MagicBand+ / MagicMobile / wallet** 🧵
- **MagicBand+** (`hawkeye`): `HawkeyeGetMagicBandPlusDetailsUseCase`, BLE pairing,
  `HawkeyeTokenRefreshWorker`. Tokens stored in **Room** (`HawkeyeTokensDatabase`,
  `HawkeyeDeviceStatesDatabase`). 🧵
- **MagicMobile / BLE entry** (`mblecore`): `VmmsManager`/`VmmsTokenApiInvoker` fetch VMMS
  tokens (**Room** `TokenDatabase`/`TokenDao`), `MbleAdvertiserService` broadcasts over BLE for the
  readers; auth `MbleAuthInterceptor` (Bearer). `magicble` orchestrates beacons/geofences/broadcast. 🧵🧾
- **Wallet / payment**: `native_wallet`, `paymentsui` (`WalletMergeActivity`, `dpay`),
  WebView `wallet.wdprapps.disney.com` (`requiresSSO`). 🧵🧾

### 3.11 **Notifications** 🧵🧾
At startup, `park` registers the device with **FCM** (`park/monitor/ParkLibMessagingService extends
FirebaseMessagingService`). Messaging stack: **Braze** (`park/braze/BrazeBroadcastReceiver`,
`BrazeWebViewActivity`, `ContentCardsActivity`), **`ref_unify_messaging`**
(`ui/PushNotificationPopupActivity`, unified inbox), **Salesforce**
(`async_messaging/salesforce/SalesForceActivity`, `com.salesforce.android.smi`), **Adobe**
(`assets/ADBMobileConfig.json`). 🧵🧾 ⚠️ **SHDR gap**: no JPush/Huawei.

---

## 4. Local storage, background tasks & notifications

### 4.1 Persistence 🧵

**Room databases** (class `extends androidx.room.RoomDatabase`, generated `_Impl`):

| Room database | Module | Content |
| :--- | :--- | :--- |
| `ItineraryDatabase` (`"itinerary_cache"`) | `itinerary_cache` | **18 DAOs**: Dining, FastPass, FlexEntitlement, GeniePlus, Guest, LineEntitlement, PremiumEntitlement, PersonalSchedule, VirtualQueue, Resort/ResortHotelBenefit, NonBookable, NDRE, FDS, ItineraryResponse… |
| `MobileOrderDatabase` | `opp` | mobile orders |
| `TokenDatabase` | `mblecore` | VMMS tokens (BLE entry) |
| `HawkeyeTokensDatabase`, `HawkeyeDeviceStatesDatabase` | `hawkeye` | MagicBand+ |
| `ResortDatabase` | `eservices_ui` | stay/hotel |
| `DisneyGeofenceDatabase`, `LocationRegionsDatabase` | `locationservices` | geofences/regions |
| `AnalyticsDatabase` | `lambdareportinglib` | analytics queue |
| `TelemetryDatabase` | `id` (OneID) | SDK telemetry |
| `ScanAndGoDatabase` | `sag` | Scan & Go |

**Couchbase Lite** — central framework **`com.disney.wdpro.dash`** (`dash/couchbase/*`, 37
`com.couchbase.lite` imports): ⚠️ **SHDR gap** (SHDR: Room + SQLite `facilities.db`; WDW: Room +
**Couchbase Lite**).

| Couchbase usage | Classes / files |
| :--- | :--- |
| **Offline Finder data** | `assets/finder.82610.en_us.cblite2` / `…es_us.cblite2` 🧾 (POI/hours, synced by `dash/couchbase/session_sync`) |
| **Server-driven CMS content** | `ma/orion/cms/dynamicdata/OrionCouchbaseChannel`, `ma/das/cms/.../MADetailCouchbaseChannel` |
| **MyPlans / itinerary** | `itinerary_cache/couchbase/MyPlansCouchbaseDBName` |
| **MagicMobile / MagicAccess** | `mmdp/data/common/couchbase/MmdpCouchbaseDatabase`, `ma/support/couchbase/MagicAccessCouchbaseDatabase` |
| **Commerce/ticket resources** | `ticketcommerce`/`ticketsandpasses`/`commercecheckout` `CouchbaseResourceConstants`; stay `eservices_ui/resort/config/CouchBaseChannels` |

**SharedPreferences**: storage of public/JWT tokens (`SharedPrefUserDataStorage` →
`DisneyAccountManager`, keys `com.disney.account.user`, `com.disney.account.applications_data`),
VQ preferences, flags. 🧵
**Android AccountManager**: the manifest declares `android.accounts.AccountAuthenticator` +
`WRITE_SYNC_SETTINGS` 🧾, but `DisneyAccountManager.isSSOEnabled()` returns **`false`** and the
effective token persistence is done via `UserDataStorage`/SharedPreferences. 🧵
⚠️ **SHDR gap**: SHDR exposed **account types** `…mdx.guest`/`.refresh`/`.public`; here the
guest token lifecycle is carried by the **OneID SDK** (`Session`/`Token`), and `DisneyAccountManager`
only handles **public tokens** (`PublicToken{value, expired}`) and **named JWTs**.
**DPEP / FFI**: `com.disney.dpep_database` exposes `DpepDatabaseFFIBridge`/`DpepDatabasePlugin` —
a native database driven by **FFI** (the Flutter/Rust **DPEP** layer, see §1 and Flutter). 🧵

### 4.2 Background tasks — **WorkManager** (⚠️ SHDR gap: SHDR had none) 🧵

**15 real `*Worker`s**:

| Worker | Module | Role |
| :--- | :--- | :--- |
| `PeriodicSCALPBundlerWorker` | `id` (OneID) | periodic SCALP telemetry upload |
| `AnalyticEnqueueWorker`, `AnalyticsUploadWorker` | `lambdareportinglib` | analytics enqueue + upload |
| `HawkeyeTokenRefreshWorker` | `hawkeye` | refresh of MagicBand+ tokens |
| `BeaconGeofenceTransitionWorker` | `beaconservices` | geofence/beacon transitions |
| `LocationUpdateWorker` | `park` | location update |
| `DownLoadFileWorker` | `park` | downloads |
| `DownloadMediaWorker`, `MediaWorker` | `photopasslib` | PhotoPass media |
| `AESCryptoWorker`, `RSACryptoWorker`, `CryptoWorker` | `locationservices` | region crypto |
| `MACryptoWorker`, `MAAESCryptoWorker`, `MARSACryptoWorker` | `ma/crypto` | Magic Access crypto |

Background services: `mblecore/services/MbleAdvertiserService` (BLE), `eservices_ui/key/jobs/ActivationService`
(key), `magicble/services/{GeofenceUpdateScheduler,MbleStartAdvertScheduler}`,
`locationservices/.../DisneyLocationJobScheduler` (+ receiver `DisneyLocationReceiver`),
`geofence/broadcast/BootCompleteReceiver`. 🧵🧾

### 4.3 Push notifications 🧵🧾

| Component | Role |
| :--- | :--- |
| `park/monitor/ParkLibMessagingService` | **FCM** service (`FirebaseMessagingService`) |
| `park/braze/BrazeBroadcastReceiver` | Braze reception; `BrazeWebViewActivity`, `ContentCardsActivity` |
| `ref_unify_messaging/ui/PushNotificationPopupActivity` | unified messaging (inbox) |
| `async_messaging/salesforce/SalesForceActivity` | Salesforce messaging (`com.salesforce.android.smi`) |
| `assets/ADBMobileConfig.json` | Adobe Experience Platform (analytics/messaging) 🧾 |

Associated manifest permissions: `com.google.android.c2dm.intent.RECEIVE`, `POST_NOTIFICATIONS`,
`com.braze.push.intent.NOTIFICATION_{RECEIVED,OPENED,DELETED}`. 🧾

---

## 5. Dynamic headers & interceptor stack

⚠️ **WDW does NOT use** SHDR's `SHDR_R`/`SHDR_V`/`x-disney-ctoken` signature. The real mechanism
is **OneID Bearer + device identity**, complemented by per-stack/per-module interceptors.
**Exhaustive** table of the real `*Interceptor` classes (excluding `_Factory`/`_MembersInjector`):

| Interceptor | Stack | Header(s) set | Logic / scope |
| :--- | :--- | :--- | :--- |
| `id/…/AuthorizationInterceptor` | OneID OkHttp | `Authorization: BEARER <token>`, `Device-ID`, `X-Disney-Identity-Device-Token`, `x-disney-identity-device-id` | auth core (see §5.1); device headers **skipped** on `/token` and `/finish-authorize` |
| `id/…/GraphAuthorizationInterceptor` | OneID | `Authorization` (GraphQL) | auth of OneID GraphQL calls |
| `id/…/UserAgentInterceptor` | OneID | `User-Agent: IdentitySDK/<ver> (Build 2024; Android <rel>; <make> <model>)` | SDK UA |
| `id/…/OrchestrationInterceptor` | OneID | — (response) | normalizes empty body → `{}`, parses `OrchestrationResponse.errors` |
| `id/…/IdentityConfigHeaderOverrideInterceptor`, `SessionProviderHeaderOverrideInterceptor` | OneID | configurable overrides | header injection via config/session |
| `id/…/HttpStatusTelemetryInterceptor`, `NetworkLoggingInterceptor`, `services/ReportingInterceptor` | OneID | — | telemetry / logging |
| `id/services/GuestControllerResponseInterceptor` | OneID | — (response) | post-processing of "guest" responses |
| `ma_auth_http_client/DisneyMagicAccessAuthInterceptor` | `ma` (httpclient `v`) | `Authorization: BEARER <token>` | Magic Access; `interceptResponse` on **401/403** |
| `mblecore/common/MbleAuthInterceptor` | legacy `v` | `Authorization: BEARER <token>` | BLE entry; **401/403**; `getToken()` abstract |
| `opp/…/OppDineRequestIDInterceptor` | legacy `v` | `X-Correlation-ID` (UUID), `X-Conversation-Id` (UUID) | Mobile Order, request identifiers |
| `opp/…/OppMooRequestInterceptor` | legacy `v` | `X-Disney-Internal-MobileOrder-App-Version` | inherits the previous |
| `ticket_sales_base_lib/…/AppIdentifierInterceptor` | legacy `d0` | `appVersion: WDW-MDX-ANDROID-<ver>` | ticketing (only `WebStoreId.WDW_MOBILE`) |
| `ticket_sales_base_lib/…/ConversationIdInterceptor` | legacy | `X-Conversation-Id` | ticketing |
| `ticketcommerce/…/SoftLaunchInterceptor` | legacy | soft-launch pool override | ticketing |
| `dinecheckin/interceptor/DineCheckInInterceptor` | legacy | check-in headers | dining |
| *(VQ, via `addVQHeaders`/`addSwidHeader`)* | legacy `httpclient.l` | `swid`, `x-user-id`, `X-VQ-Guest-App-Version`, `X-VQ-Geolocation-Current-Regions`, `X-VQ-Guest-Active-Network`, `X-Correlation-Id` | Virtual Queue |
| *(commons/service — built by `RequestBuilder`)* | legacy | `X-Conversation-ID`, `X-Cache-Control`, `X-Origin-System-ID`, `X-Disney-Internal-Oneview-Env`, `X-Disney-Internal-Service-FeatureToggle`, `x-app-integration` | cross-cutting headers |

> Base interfaces of the legacy stack (obfuscated): **`v`** and **`d0`** (RequestInterceptor),
> **`f0`** (base: `interceptException`/`responseBodyStart`/`responseBodyEnd`), **`e0`** (response),
> **`c0`** (request), **`u`** (exception), **`x`** (OAuthApiClient), **`l`** (RequestBuilder). 🧵

### 5.1 OneID auth core — `AuthorizationInterceptor` (real excerpt, `classes32.dex`) 🧵

```java
// com.disney.id.android.network.interceptors.AuthorizationInterceptor
public static final String DEVICE_ID_HEADER            = "Device-ID";
public static final String DEVICE_TOKEN_HEADER         = "X-Disney-Identity-Device-Token";
public static final String X_DISNEY_DEVICE_ID_HEADER   = "x-disney-identity-device-id";
public static final String HEADER_NAME_AUTHORIZATION   = "Authorization";
public static final String BEARER_PREFIX               = "BEARER";

// intercept(): outside /token and /finish-authorize, if a device "grant" exists:
builder.addHeader(DEVICE_TOKEN_HEADER, grant.getAssertion());
String deviceID = GrantExtensionsKt.getDeviceID(grant);
builder.addHeader(DEVICE_ID_HEADER, deviceID);
builder.addHeader(X_DISNEY_DEVICE_ID_HEADER, deviceID);
// + additional headers from SessionProvider.getAdditionalHeaders()

// addAuthorizationHeader(): refreshes if needed then sets the Bearer
Token token = session.guest().getToken();
if (token.needsRefresh(serverTime.correctedNowMillis()))
    session.refreshTokenInStorage(..., "source(interceptor_idp)", ...);   // reactive refresh
else
    authorizationValue = "BEARER " + token.getAccessToken();
builder.removeHeader("Authorization");
builder.header("Authorization", authorizationValue);
```

- `withPublicAuthentication` (legacy): application **public** token (`DisneyAccountManager.getAuthToken`).
- `ma` calls: `DisneyMagicAccessAuthInterceptor` sets `BEARER <accessToken>` from
  `DisneyMagicAccessAuthProvider.getAccessToken()`, and throws `u("No Token provided.")` if absent. 🧵

---

## 6. Negative responses & error codes

Real handling (decompiled code):

| Code | Handling (real classes) 🧵 |
| :---: | :--- |
| **401** Unauthorized | **OneID**: `AuthorizationInterceptor.addAuthorizationHeader` checks `Token.needsRefresh()` **before** the call and triggers `Session.refreshTokenInStorage(source="source(interceptor_idp)")`; `isRefreshTokenRequest()` avoids the loop on `/token?grant_type=refresh_token`. If the token cannot be obtained → `IOException("Failed to retrieve token during the interceptor process.")`. **Legacy**: `DisneyMagicAccessAuthInterceptor`/`MbleAuthInterceptor.interceptResponse(401)` = `true`, `shouldRetryRequest()` = `false` (⇒ re-auth handled upstream, no loop retry). |
| **403** Forbidden | same `interceptResponse([401,403])` on the MA/MBLE side → invalidation/re-auth. On the public side, `DisneyAccountManager.getAuthToken` removes the expired `PublicToken` (`expired < now` ⇒ `deletePublicToken`). |
| **429** Too Many Requests | merchant overload handled upstream by **QueueIt** (`queueit/QueueActivity`, virtual waiting room); error banners via `support` (UI banners); configurable messages via remote config `lists-service … MDX_Mobile_Settings`. 📦 |
| **503** Service Unavailable | observed live on `api.wdpro.disney.go.com` (Akamai "Service Unavailable" — spec §Checks); the app falls back on the **Couchbase**/`midichlorian` cache (`preload()`/`noCache()`). |
| **Business errors** | `OrchestrationInterceptor` (OneID) parses `OrchestrationResponse.errors`; on the `ma` side, models `Errors`/`OrderErrors`/`FailedOffer`/`UserConflict` (§7). |
| 2xx | Gson decoding (`LocalDate`/`LocalTime`/`LocalDateTime` adapters in `ma.orion.services.ea.adapters`). |

---

## 7. DTO schemas of the protected APIs

> Excerpts from the **real model classes** (`com.disney.wdpro.ma.orion.services.ea.models.*`,
> `…httpclient.authentication.model.*`, etc.). Kotlin/Java types → compact TS notation, real fields.

### 7.1 Lightning Lane — booking / fulfilment body (`ea/models`) 🧵

```ts
// POST api/v2/products/genie-plus/bookings  (Multi Pass)
interface CreateGeniePlusBookingRequestBody {
  orderId: string; paymentClientId: string; paymentSessionToken: string;   // all @NotNull
}
// POST api/v1/products/individuals/bookings  (Single Pass)
interface CreateIndividualBookingRequestBody {
  basketId: string; orderId: string; paymentClientId: string; paymentSessionToken: string;
}
// POST planning/api/v1/purchase/orders/checkout/fulfill  (Premier / planned purchases)
interface PlanningOrderFulfillmentRequest {
  orderId: string; paymentClientId: string; paymentSessionToken: string;
}
// Neighbors: CreateFlexOfferRequestBodyV2, CreateFlexBookingRequestBodyV2,
//   CreateIndividualOfferRequestBodyV2, CreateBasketRequestBody, UpsertOrderRequestBody,
//   CreateOrderRequestBody, EntitlementBody, CreatePlanningOrderRequest.
```

### 7.2 Lightning Lane — offer (`ea/models/Offer`) 🧵

```ts
interface Offer {
  id: string;
  date: LocalDate; displayDate: string;
  startTime: LocalTime; displayStartTime: string;
  endTime: LocalTime;   displayEndTime: string;
  pricePer?: float;  displayPricePer?: string;
  totalPrice?: float; displayTotalPrice?: string;
  status: "ACTIVE" | "DELETED";
  changeStatus: "PARK_HOPPING" | "CHANGED" | "NONE";
}
// Neighboring responses: Booking, BookingResponse, GeniePlusBooking(Response),
//   IndividualOfferResponse(V2), ModificationOfferResponse, Order, OrderWithItems,
//   PlanningOffer(sResponse), PlanningOrder(DetailsResponse), EligibleDatesResponse,
//   GuestEligibilityResponse, InventorySlotAvailability, PricingSummary, PaymentSession.
```

### 7.3 Virtual Queue (`virtualqueue/service/model`) 🧵

```ts
GetQueuesResponse                         // list of queues
GetPositionsResponse                      // guest's positions / boarding groups
GetLinkedGuestsResponse                   // eligible linked guests (requestType, includeTripParty)
LeaveQueueResponse
UpdateAnonymousPartySizeResponse
enum GetLinkedGuestsRequestType { DEFAULT, ... }
// join: joinQueue(queueId, guestIds[]) / joinAnonymousQueue(queueId, anonymousPartySize)
```

### 7.4 Mobile Order (`opp`) 🧵
Paths = enum `MooApiPath` (§3.6). Bodies built by `OrderTotalApiRequestBodyBuilderImpl`;
DTOs `DdpEntitlements*`, `CartUpsell*`, `OrderTotal*`. (A number of bodies are untyped statically ⇒
to be completed by runtime capture.)

### 7.5 Auth / tokens 🧵
```ts
// com.disney.wdpro.httpclient.authentication.model
DisneyToken { value?, ttl?, type? }           // → PublicToken{ value, expired: long }
DisneyUser  { swid?, email?, jwts: Map<string,string>, data? }
DisneyApplication { appId, clientId, isInformationRequired }
// OneID: Token{ accessToken, needsRefresh(now) }, Guest{ token }, Session, Grant{ assertion, deviceID }
```

### 7.6 Hotel (`eservices_ui`) 🧵
`RoomDetails` (DTO of `RoomDetailsApiClientImpl`), `DatabaseInfoEntity`, `DisneyOlciEligibility`.
Paths: `/v1/room-details`, `/v1/reservations/olci-details`, `/v1/folio-information`,
`/v1/olci-guest-room/`. 📦

---

## 8. Business rules

### 8.1 Lightning Lane (Multi / Single / Premier) 🧵
- **Common pipeline**: *eligible dates → offer (`Offer`) → basket/order (`basket`/`order`) →
  booking (`booking`) → payment*. The **payment** is materialized by the triple
  `orderId` + `paymentClientId` + `paymentSessionToken` (present in **all** booking and
  fulfilment bodies — §7.1), which implies a prior **payment session** (`PaymentSession`). 🧵
- **Multi Pass** (`flex`/`geniev2`): **timed** offers (`Offer.startTime/endTime`), booking
  one experience at a time, then a new offer; handling of **park-hopping**
  (`Offer.changeStatus = PARK_HOPPING`) and of **modifications** (`…/modifications/flex/*`). 🧵
- **Single Pass** (`individuals`): goes through a **`basketId`** (mandatory basket step,
  `CreateBasketController`), per-unit purchase, times via
  `GetIndividualAvailableTimes`/`TimeSelectionEligibility`. 🧵
- **Premier / planned purchases** (`planningpurchase*`, `ultimateorder`): *initialize → fulfill*
  flow with **GLL** (Multi), **ILL** (Single), **Premier**
  (`PlanningPurchaseModificationPremierOrderResource`) variants; `homeBanner` banners (spec). 🧵📦
- **Conflicts / eligibility**: `UserConflict`, `GuestConflict`, `IneligibleGuest`,
  `GuestEligibilityResponse`, `PlanningExperienceEligibility`, `FailedOffer`/`FailedItinerary`. 🧵

### 8.2 Virtual Queue 🧵
- *Join → position/boarding group → redeem/leave*. Party built from the linked guests
  (`getLinkedGuests`), **anonymous** option (`joinAnonymousQueue` + `updateAnonymousPartySize`).
  "Planning party" filter (`applyPlanningPartyFilter`) and trip party (`includeTripParty`).
  Positions read via `getPositions()`; state cached in **Couchbase** and proxied by `midichlorian`. 🧵
- Geo-analysis headers (`X-VQ-Geolocation-Current-Regions`, `X-VQ-Guest-Active-Network`) ⇒
  participation is **contextualized** (regions/network) 🔍.

### 8.3 Mobile Order 🧵
- Browsing **availability/menu-items/inventory** by destination/restaurant, **order-total**
  computation (with **ddp-entitlements** = Disney Dining meal plans), **orders** creation,
  **status** tracking, **pickup-material** collection. Idempotence/tracing via `X-Correlation-ID` +
  `X-Conversation-Id` (UUID per request). Local **Room** persistence `MobileOrderDatabase`. 🧵

### 8.4 Dining (DRS) & check-in 🧵
- Reservations via `dine` (base `bookingdine.wdprapps.disney.com`), availability
  `/v2/finder/dining-availability/`; check-in / walk-up via `dinecheckin`. 🧵📦

### 8.5 Wallet / tickets / MagicBand+ 🧵
- **Tickets & passes** linked to the account (`park/linking/LinkingHubActivity`, `ticketsandpasses`,
  `apcommerce` for annual passes); guest QR via `qr_core` (profile `profile-service/v4/.../vault/qrcode/*`, spec).
- **MagicBand+** (`hawkeye`) and **MagicMobile** (`mmdp`, VMMS tokens `mblecore`) = contactless
  entry/payment: **Room** tokens, refreshed by `HawkeyeTokenRefreshWorker`, broadcast over **BLE**
  (`MbleAdvertiserService`) and triggered by **geofence** (`magicble`). Digital room key via
  **ASSA ABLOY** (`com.assaabloy.mobilekeys`, `eservices_ui/key`). 🧵🧾

### 8.6 Security / anti-abuse 🧵🧾
- **Akamai Bot Manager / Cyberfend**: `com.cyberfend.cyfsecurity.{CCADialogActivity,CYFWebViewService}` (manifest) 🧾.
- **reCAPTCHA**: `recaptcha.properties`, site key in `wallet_hybrid_config.json`
  (`RECAP_SITE_KEY = REDACTED_RECAPTCHA_SITE_KEY`). 🧾
- **QueueIt**: merchant virtual waiting room (`queueit`). 🧾
- **Local crypto**: `locationservices`/`ma/crypto` (AES/RSA workers); encrypted Maps key
  (`assets/google_map_api_key_properties.bin`), encrypted environments (`environments.bin`, AES/GCM —
  spec). Values not published: `REDACTED_*`. 🧵🧾

---

## 9. Reference client & authenticated requests

A WDW reference client **uses no `SHDR_*` signature**. The **observed** protocol is:

1. **Obtain a OneID token** via OAuth2/PKCE (`GET authorize` + `POST token` with `codeVerifier`),
   JGC host `registerdisney.go.com/jgc/v8/client/`. The `codeChallenge`/`codeVerifier` follows PKCE.
2. **Set the headers** on each protected request (exactly like `AuthorizationInterceptor`):
   - `Authorization: BEARER <accessToken>`;
   - `Device-ID: <deviceId>`, `X-Disney-Identity-Device-Token: <grant.assertion>`,
     `x-disney-identity-device-id: <deviceId>` (except on `/token` and `/finish-authorize`);
   - depending on the service: `swid`, `x-user-id` (Tip Board/VQ), `X-Conversation-Id`/`X-Correlation-ID`
     (UUID), `appVersion: WDW-MDX-ANDROID-<ver>` (ticketing),
     `X-Disney-Internal-MobileOrder-App-Version` (Mobile Order).
3. **Refresh** before expiry: `POST token` `grant_type=refresh_token` (OneID), or
   `profile-service/v4/clients/.../guests/refresh-auth/{refreshToken}?generateJwt=true` (hybrid, 🧾).
4. **Production bases** from `environments.bin` (§3, spec): `api.wdpro.disney.go.com`,
   `vqguest-svc-wdw.wdprapps.disney.com`, `moo.wdprapps.disney.com`, `disneyworld.disney.go.com/tipboard-vas`…

> ⚠️ No secret is embedded in this doc: `accessToken`, `deviceId`, `swid`, `userId` and
> bases are **parameters**. **Static**: no request was issued from here. Any real request
> must respect the applicable rules (own account, no load scenarios, no automation/scanning).
> This document is **purely descriptive** (architecture).

---

## 10. Mapping to generic Disney concepts

| Generic Disney concept | WDW implementation (real classes/bases) | Gap vs SHDR |
| :--- | :--- | :--- |
| **OneID / MyDisney** | SDK `com.disney.id.android` (OAuth2/PKCE, JGC `registerdisney.go.com/jgc/v8`), Bearer + device-id | ⚠️ SHDR = `ctoken-service` + operator login; **here OneID** |
| **Lightning Lane Multi Pass** | `ma.orion.services.ea.client.{flexv2,geniev2}` → `api/v2/products/{flex,genie-plus}/{offers,bookings}` | SHDR = DPA via `dlr/fastpass_lib` |
| **Lightning Lane Single Pass** | `…/individuals*` → `api/v{1,2}/products/individuals/{offers,bookings,orders}` (+ `basketId`) | — |
| **Lightning Lane Premier Pass** | `planningpurchaseultimateorder` / `PremierOrderResource`, `/v1/passes/premier/*` | absent SHDR |
| **Virtual Queue** | module `virtualqueue` → `vqguest-svc-wdw…/application/v1/` (`getQueues/joinQueue/getPositions`) | ⚠️ SHDR = **Standby Pass**; VQ **absent** in SHDR |
| **Mobile Order** | module `opp` → `moo.wdprapps.disney.com` (enum `MooApiPath`) | SHDR = H5 commerce |
| **Tip Board / recommendations** | `ma.orion.services.tipboard` + `recommender` → `tipboard-vas/api/v1/parks/*` | — |
| **Dining (DRS)** | `dine` + `dinecheckin` → `bookingdine.wdprapps.disney.com` | SHDR = menus + mobile order (no DRS) |
| **Hotel / stay** | `eservices_ui` (OLCI, folio, room-details, ASSA ABLOY key) | SHDR = H5 hotels |
| **Wallet / tickets** | `ticketsandpasses` + `apcommerce` + `qr_core` + `park/linking` | scan/number linking in SHDR |
| **MagicBand / room key** | `hawkeye` (MagicBand+), `mblecore`/`magicble` (VMMS BLE), `assaabloy` (key) | ⚠️ SHDR = — (no Allegion BLE) |
| **Push** | **FCM** (`ParkLibMessagingService`) + **Braze** + **Salesforce** + **Adobe** | ⚠️ SHDR = **JPush + Huawei** |
| **Server-driven UI** | **Couchbase Lite** CMS (`dash`, `*CouchbaseChannel`) + **Flutter/DPEP** (`dpep_*`, FFI) | SHDR = Tangram/Glimmer |
| **Offline storage** | Room (×11) + **Couchbase** (`finder.cblite2`) | ⚠️ SHDR = Room + SQLite `facilities.db` |
| **Background tasks** | **WorkManager** (15 Worker) + BLE/geofence services | ⚠️ SHDR = **no WorkManager** |
| **Anti-abuse / gateway** | **Akamai/Cyberfend** + **reCAPTCHA** + **QueueIt** | SHDR = TigerTally + `SHDR_V` + RSA |
| **Analytics / APM** | **NewRelic** (`@Instrumented`) + **Adobe** + **Braze** + **Apptentive** + **Heap** | SHDR = SensorsData + TingYun |

---

> 📎 **Provenance**: decompiled `com.disney.*` code (`decompiled/README.md`), `app/src/main/resources/raw_apk/`
> resources 🧾, and the decrypted `environments.bin` 📦 (spec). **Static** —
> no network call issued from here. The untyped JSON bodies (some Mobile Order, DAS and H5 hybrid
> flows, and the **Flutter/DPEP** core that is not Java-decompilable) remain to be completed by
> **runtime capture** over time.
