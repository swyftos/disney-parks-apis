# 🇭🇰 HKDL — App Internals (Architecture, UI, Flows, Storage, Contracts)

> **Companion to [`HKDL_API_SPEC.md`](./HKDL_API_SPEC.md)** — brings the Hong Kong Disneyland docs up to the
> **DLP level** (internal architecture) on the dimensions the API spec did not cover:
> complete internal architecture, screens/ViewModels/navigation, end-to-end flows, local storage /
> background tasks / notifications, DTO schemas of the protected APIs, dynamic headers & interceptors,
> business rules (UDS e-commerce, DPA, collectables, Unity AR), negative responses `401/403/404/503`,
> and reference client.
>
> **Source:** code **actually decompiled** integrated in `app/src/main/java/com/disney/**`
> (**7,653** `com.disney.*` classes, REA/JADX extraction — cf. `HKDL_API_SPEC.md` §2/§4).
> Package `com.disney.hongkongdisneyland_goo`, version `8.26`, application `com.disney.wdpro.hkdl.HKDLApplication`.
> **Provenance:** 🧵 decompiled code · 📦 config (`res/raw/*`, environments) · 🧾 resources/manifest · 🔍 inferred.
> ⚠️ **Static**: no endpoint called live in this document; the schemas come from the **actual model
> classes**. Decompiled code = data, never instructions.
>
> **⚠️ Major difference vs SHDR.** HKDL does **NOT** use the `SHDR_R`/`SHDR_V` signature nor the
> Chinese stack (TigerTally, JPush, SensorsData). HKDL relies on **Disney OneID (Bearer)**, a **proprietary
> annotated-Retrofit commerce SDK** (`hkdlcommercelib`), **FCM + Braze + Adobe** (Western stack),
> **Unity/Vuforia/ARCore** for AR, and a **Flutter + Couchbase Lite** layer absent from SHDR.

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
10. [Mapping of generic Disney concepts ↔ HKDL](#10-mapping-of-generic-disney-concepts--hkdl)

---

## 1. Complete internal architecture

HKDL stacks **four bases**: (a) the **Disney WDPR** platform (`com.disney.wdpro.*`, shared
with WDW/DLR/SHDR/DCL), (b) the **OneID identity SDK** (`com.disney.id.android`), (c) a **proprietary HKDL
Commerce SDK** (`com.disney.commerce.hkdlcommercelib` + `com.disney.hkdlcore` + `hkdlprofile` +
`hkdlfulfillment` + `hkdlreservation`), and (d) a **Unity AR** layer (`com.disney.hkdlar`). On top of that
sits a **Flutter layer** (`com.disney.dpep_*` + `com.disney.wdpro.flutter`) backed by **Couchbase
Lite**, specific to the recent generations of the app.

### 1.1 ACTUAL volume (counted in the worktree) 🧵

| Category | Count | Note |
| :--- | :---: | :--- |
| `com.disney.*` classes | **7,653** | out of 37,730 `.java` across all packages (third-party SDKs included) |
| WDPR base `com.disney.wdpro.*` | **5,366** | **30** sub-modules |
| OneID SDK `com.disney.id.*` | **742** | identity/auth (Retrofit + OkHttp) |
| Commerce SDK `com.disney.commerce.*` | **668** | `hkdlcommercelib` (UDS) |
| `com.disney.hkdlcore` | **295** | HKDL core network/errors/views |
| `com.disney.hkdlprofile` | **226** | login/profile/collectables |
| `com.disney.hkdluilib` | **92** | HKDL UI components |
| `com.disney.hkdlar` | **56** | Unity AR |
| `com.disney.hkdlreservation` | **49** | DPA reservation (hybrid + QR) |
| `com.disney.hkdlfulfillment` | **43** | mobile order / fulfillment |
| `com.disney.dpep_*` (9 modules) | **~103** | **Flutter** plugins (database, profile, core, plans, analytics, badge, nav, networking, ui) |
| `Activity` (`*Activity.java` files) | **153** | native screens 🧵 |
| `Fragment` | **173** | 🧵 |
| `ViewModel` (AndroidX) | **54** | MVVM 🧵 |
| `*Manager` | **56** | business/orchestration layer 🧵 |
| `*ApiClient*` | **42** | WDPR network layer (OAuthApiClient) 🧵 |
| `*Dao` / `*DAO` | **23** | Room + Couchbase 🧵 |
| `*Interceptor` (named) | **11** | OneID + hkdlcore HTTP stack (§5) 🧵 |
| **Annotated Retrofit interfaces** | **14** | `import retrofit2.http` (§3, §5) 🧵 |
| `*Component` / `*Module` (Dagger) | **28 / 182** | DI |
| `*_Factory` (Dagger generated) | **553** | DI |

**The 30 largest WDPR sub-modules** 🧵:

| Module | Classes | Role |
| :--- | :---: | :--- |
| `ma` | **1,737** | **Magic Access / DAS** (Disability Access Service) + park pass details |
| `mmdp` | **674** | mobile pass / themes (`Mmdp*FlowActivity`), stored in **Couchbase** |
| `virtualqueue` | **457** | **Virtual Queue** (virtual queue — **present**, unlike SHDR) |
| `locationservices` | **432** | geofencing/regions, crypto, location upload |
| `profile_ui` | **300** | WDPR profile/account |
| `support` | **295** | common UI, badging, FTUE |
| `facility` | **293** | facility/POI model |
| `service` | **214** | WDPR service layer |
| `park` | **177** | app shell (Splash, Finder, Settings, FCM messaging) |
| `commons` | **123** | utilities, socket httpClient |
| `itinerary_cache` | **95** | itinerary cache (Room) |
| `opp` | **72** | **Mobile Order** dining (`opp.dine`) |
| `facilityui` | **70** | Finder, maps, park hours |
| `paymentsui` / `flutter` | **62 / 62** | wallet/payment · Flutter embedding |
| `httpclient` | **57** | **OAuthApiClient** (WDPR network base, obfuscated classes) |
| `dinecheckin` | **48** | dining check-in / walk-up |
| `commerce_hybrid_ui` | **38** | commerce WebViews (tickets, AP, park reservations) |
| *(others)* | — | `dash` 28, `recommender` 26, `eservices_ui` 19, `baidu` 18, `midichlorian` 16, `payments` 15, `fnb` 14, `aligator` 9, `hkdl` 5, `queueit` 2 … |

### 1.2 Layers & diagram

```mermaid
graph TD
    subgraph UI [Native + hybrid UI layer]
        ACT[153 Activity / 173 Fragment]
        VM[54 AndroidX ViewModel]
        NAV[aligator · Navigator / NavigationEntry]
        HYB[hybrid WebViews<br/>RAHybrid · commerce_hybrid_ui · hkdlreservation]
        FLT[Flutter embedding<br/>dpep_* plugins · wdpro/flutter]
        UNITY[Unity / Vuforia / ARCore<br/>hkdlar]
    end
    subgraph BIZ [Business layer]
        MGR[56 Manager]
        DI[Dagger 2 DI<br/>28 Component · 182 Module · 553 _Factory]
    end
    subgraph NET [Network layer — 4 stacks]
        RETRO[Annotated Retrofit<br/>HKDLRetrofitManager: uds / commonResource / profile]
        NC[hkdlcore.NetworkClient<br/>wraps WDPR httpclient.l]
        ONEID[OneID Retrofit + OkHttp<br/>AuthorizationInterceptor BEARER]
        OAC[WDPR OAuthApiClient<br/>httpclient.* obfuscated]
        INT[11 Interceptors §5]
    end
    subgraph DATA [Persistence]
        ROOM[Room: HKDLCommerceDatabase · Itinerary · Das · Mmdp · MobileOrder · BadgeCounter · Telemetry]
        CB[Couchbase Lite: MagicAccess* · Mmdp* · dpep_database FFI]
        PREF[SharedPreferences · AccountManager · OneID Token store]
    end
    subgraph THIRD [Third-party SDKs]
        FCM[FCM + Braze + Adobe Experience Platform]
        APM[NewRelic · Contentsquare · Heap · Salesforce SMI]
        AKA[Akamai BMP / cyfsecurity]
    end
    ACT --> VM --> MGR
    NAV --> ACT
    HYB --> MGR
    FLT --> CB
    UNITY --> RETRO
    MGR --> RETRO
    MGR --> NC
    MGR --> OAC
    MGR --> ONEID
    RETRO --> INT
    ONEID --> INT
    NC --> OAC
    MGR --> ROOM
    MGR --> CB
    ONEID --> PREF
    MGR --> FCM
```

- **Dependency injection**: **Dagger 2** generated everywhere (`*_Factory`, `*_MembersInjector`,
  `*Component`, `*Module`). Actual examples: `NetworkClient_Factory`, `HKDLRetrofitManager_Factory`
  (`@Singleton`, `@Inject` constructor), `HKDLARComponent`/`ArActivityBuilderModule_ContributesUnityPlayerActivity`,
  `ReservationActivityBuilderModule_ContributesBaseCameraActivity`. 🧵
- **Network = 4 distinct stacks** (details §5): (1) **annotated Retrofit** for commerce/profile/AR
  (`@GET`/`@POST`, via `HKDLRetrofitManager`), (2) `hkdlcore.NetworkClient` which **wraps** the WDPR client
  `httpclient.l` programmatically, (3) **OneID** (Retrofit + OkHttp interceptors), (4) the WDPR base
  **`OAuthApiClient`** (package `httpclient`, obfuscated class names `a.java`…`z0.java`). 🧵
- **Hybrid**: the **RAHybrid** framework (`com.wdpr.ee.ra.rahybrid.RAHybridInitProvider` + `ContentSyncManager`
  🧾) + `commerce_hybrid_ui` (checkout/tickets/AP) + `hkdlreservation`/`hkdlprofile` WebViews. 🧵🧾
- **Flutter**: `io.flutter` embedding (55 files); `dpep_*` plugins (e.g. `dpep_database`
  `DpepDatabasePlugin` + `DpepDatabaseFFIBridge` + `FacilityInfoDao` via Couchbase method-channels). 🧵
- **AR**: **Unity** (`com.unity3d.player.UnityPlayerActivity`, `HKDLARCustomUnityPlayer`), **Vuforia**
  (`VuforiaContentProvider` 🧾) and **ARCore** (`com.google.ar.core` 🧾). 🧵🧾

---

## 2. Screens, ViewModels & navigation

### 2.1 Navigation framework — `com.disney.wdpro.aligator` 🧵

WDPR in-house navigation (not Jetpack Navigation), identical to the SHDR/WDW base:

| Class | Role |
| :--- | :--- |
| `NavigationEntry` | abstract target |
| `FragmentNavigationEntry` | pushes a `Fragment` (anim, back-stack) |
| `IntentNavigationEntry` | launches an `Activity` via `Intent` |
| `DialogFragmentNavigationEntry` | opens a `DialogFragment` |
| `DeepLinkNavigationEntry` | resolves a deep link → screen |

- Each HKDL module publishes its entries via a `*NavEntriesBuilderProvider`
  (e.g. `HKDLARNavEntriesBuilderProvider` / `…Impl` + `…Impl_Factory`). 🧵
- **Deep links / App Links** 🧾 (extracted from the decoded binary manifest):
  - `pathPattern = /trip/online-check-in/resort-reservation/.*` → hotel reservation check-in;
  - App Links `https://www.hongkongdisneyland.com/**` including **`/ar-assets`** (AR base) and **`/dpa-tnc/`**
    (DPA terms) — cf. `HKDL_API_SPEC.md` §1;
  - `taskAffinity = com.disney.mdx.wdw.google` (WDPR base's shared affinity);
  - `scheme`/`host`/`pathPattern` declared in the manifest's `intent-filter`s 🧾.

### 2.2 Key screens by domain (from the `application` manifest) 🧾🧵

| Domain | Actual screens (`android:name`) | VM / backing |
| :--- | :--- | :--- |
| **Shell / Home** | `wdpro.park.activities.SplashActivity` · `FinderActivity` · `SettingsActivity` · `HubCampaignActivity` · `flutter.park.activities.NotificationCenterActivity` | — |
| **Commerce (UDS)** | `commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity` · `…mypurchase.MyPurchaseActivity` · `…collectable.CollectableActivity` · `…checkout.payment.webview.WebPaymentActivity` | `*ViewModel` (54) |
| **Profile / Login** | `hkdlprofile.login.views.SignInActivity` · `…weblogin.WebLoginActivity` · `…profile.views.ProfileQrCodeActivity` · `…WebViewLifecyclePluginActivity` | `HKDLBaseViewModel` |
| **HKDL core** | `hkdlcore.views.scanner.ScannerTicketActivity` · `…selfie.SelfieActivity` · `…maintenance.MaintenanceActivity` | 🧵 |
| **Reservation / DPA** | `hkdlreservation.activities.ReservationHybridWebViewActivity` · `…camera.ReservationQRCodeScanActivity` · `…camera.ReservationCameraActivity` · `…view.scanner.ScannerActivity` | `HKDLBaseViewModel` |
| **Fulfillment (mobile order)** | `hkdlfulfillment.view.myexperience.MyExperienceActivity` · `…order.OrderHistoryActivity` | 🧵 |
| **AR (Unity)** | `hkdlar.activities.HKDLARUnityActivity` (+ `HKDLARUnityFragment`, `HKDLARLoadingFragment`, `HKDLARLoginPopUpFragment`) | coroutines `handleAPICall$…` |
| **OneID** | `id.android.lightbox.LightboxActivity` · `…ui.IdentityActivity` · `…ui.BiometricActivity` | OneID SDK |
| **DAS / Magic Access** | `wdpro.ma.das.ui.booking.DasBookingFlowActivity` · `…cancel.DasCancelActivity` · `…detail.DasDetailActivity` · `ma.detail.ui.detail.standard.MAParkPassDetailsActivity` | `ma/*ViewModel` |
| **Virtual Queue** | `wdpro.virtualqueue.core.VirtualQueueFoundationActivity` · `…VirtualQueueStackActivity` | 🧵 |
| **Mobile Order** | `wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity` · `…MenuListDiningActivity` · `…router.presentation.MobileOrderRouterActivity` | MVVM |
| **Dining / hotel check-in** | `wdpro.dinecheckin.checkin.CheckInActivity` · `…walkup.WalkUpListActivity` · `eservices_ui.olci.ui.activities.ResortCheckInActivity` | 🧵 |
| **Hybrid commerce** | `wdpro.commerce_hybrid_ui.*`: `TicketSalesHybridActivity` · `APHybridActivity` · `ParkReservationsActivity` · `DineHybridActivity` · `UniversalCheckoutActivity` | WebView |
| **Payment / Wallet** | `wdpro.paymentsui.activities.AddCreditCardActivity` · `DpayOpenWalletActivity` · `WalletMergeActivity` · `barcodescanner.CaptureActivity` | 🧵 |

- **Pattern**: **54 AndroidX `ViewModel`s**, state exposed to the `Fragment`s, logic delegated to the
  `Manager`s (56) and repositories; Kotlin coroutines everywhere (classes `…$handleAPICall$response$1`,
  `…$onStart$2$1$1`). 🧵 Difference vs SHDR: no Tangram/Glimmer engine; the dynamic UI goes through
  **Flutter** and **RAHybrid WebViews**.

---

## 3. End-to-end functional flows

> Each flow: **screen → Retrofit service/Manager → endpoint → model**. All 🔍 inferred from the code,
> never called live here. The commerce routes `/uds/svc/*` are **verified publicly** in
> `HKDL_API_SPEC.md` §3; the OneID/AR routes are **extracted from the bytecode, untested**.

### 3.1 OneID authentication (Bearer) 🧵

The `com.disney.id.android` SDK (742 classes) drives the whole cycle. Two generations of Retrofit
services coexist:

- **`GCService`** (JGC legacy, host `registerdisney.go.com/jgc/v8/client/`) — 11 actual routes:
  `POST guest-flow`, `POST guest/login`, `POST guest/login/recoveryToken`, `POST guest/register`
  (`@Query autogenerateUsername`), `GET guest/{swid}`, `POST guest/{swid}`, `POST guest/{swid}/logout`,
  `POST guest/refresh-auth` (two overloads, one with `@Header X-Feature-Flag-Return-Jwt-Allowed`),
  `POST notification/otp/recovery`, `POST otp/redeem`, `POST clickback-token/change-password`,
  `POST marketing`. The headers `Authorization: replaceWithApiKey` / `replaceWithRecoveryToken` and
  `replaceWithConversationId` / `deleteMe` are **placeholders** replaced by an interceptor at
  runtime (see `ReportingInterceptor`/`AuthorizationInterceptor` §5). 🧵
- **`OrchestrationGraphService`** (GraphQL, `POST|GET /api/graphql/`, host `disney.api.edge.bamgrid.com`)
  — 16 actual operations: `getSiteConfig` (GET), `performLoginRequest`, `performRegisterRequest`,
  `getGuest`, `getUser`, `updateGuest`, `updateMarketing`, `updatePassword`, `createConsentToken`,
  `generateMagicLink`, `migrateToken`, `checkAuthorization`, `redeemAuthenticatedOtp`,
  `redeemUnauthenticatedOtp`, `redeemSmsOtpForVerifyMobile`, `registerDevice`. Each call carries
  `x-disney-identity-client-id`, `x-disney-identity-language-preference`, `g-recaptcha-token`,
  `CORRELATION-ID`, `CONVERSATION-ID`, `OneID-Reporting`, `X-Disney-Identity-Passwordless-Support`. 🧵
- **`IdentityProviderService`** (OAuth2): `GET authorize`, `POST token` (×3: code, refresh, other),
  `POST finish-authorize`, `POST migrate-token`, `POST revoke`. 🧵
- **`DSLService`**: `POST /flows/v1/{flow}` (server declarative flows). **`FEETService`**: `POST v5/log`
  (OneID telemetry → `TelemetryDatabase`). 🧵
- **Result**: a **Bearer access token** (`Token.getAccessToken()`), refreshed on the fly by
  `AuthorizationInterceptor.addAuthorizationHeader()` → header `Authorization: BEARER <token>` (§5.1).
  The **device** registration (`registerDevice` / `POST /device`) produces a **grant** whose assertion
  feeds `X-Disney-Identity-Device-Token` and the device id `x-disney-identity-device-id`. 🧵

### 3.2 UDS Commerce (catalog → basket → purchases) 🧵

Via the `hkdlcommercelib` SDK and `HKDLRetrofitManager.uds()` (base `https://www.hongkongdisneyland.com/`):

1. **Catalog**: `ProductService.list` → `GET /uds/svc/v2/products/?productChannel=MOBILE_APP`
   (`@Query("lang")`) → `BaseServiceListResponse<ProductResponse>` (**476** products in prod, §API §3.1).
2. **Inventory**: `ProductService.inventory` → `GET /uds/svc/products/{productId}/inventory/?skipDetails=true`
   → `BaseServiceResponse<ProductInventoryResponse>`.
3. **Basket**: `BasketService.create` → `POST /uds/svc/basket/` (`@Body BasketCreateRequest`) →
   `BaseServiceResponse<BasketCreateResponse>` (returns `basketId`), persisted in **Room**
   (`HKDLCommerceDatabase` / `BasketDao`, table `BasketItemEntity`).
4. **Payment**: WebView `WebPaymentActivity` (hybrid checkout, `WebPaymentMessage`) + UniversalCheckout.
5. **Purchases**: `MyPurchaseService.purchaseList` → `GET /uds/svc/my-purchase/` (`@Header x-disney-hkdl-a2sAccessToken`)
   → `BaseServiceListResponse<MyPurchaseResponse>`.
6. **Fulfillment**: `hkdlfulfillment` module (`MyExperienceActivity`, `OrderHistoryActivity`,
   `FulfillmentOrder*`, `FulfillmentQRCode`) for pickup / the purchased experience.

### 3.3 Collectables (profile) 🧵

`ProfileApiService.getCollectables` → `GET uds/svc/collectables/` (`@Header a2sAccessToken`) →
`BaseServiceListResponse<GetCollectablesResponse>` (`collectableId`, `createdDatetime`, `updatedDatetime`).
Displayed by `CollectableActivity` + `ProfileQrCodeActivity`. Collectible items tied to AR events
(cf. `ARWorld.frozen1stAnniversaryWithCollectible`, §8.4).

### 3.4 DPA — Disney Premier Access / reservations 🧵📦

- Feature flag **`ENABLE_DPA`** present in `hkdlcore.models.responses.FeatureConfig` and in
  `res/raw/_configs_mobile_feature_config.json` 📦 (with `ENABLE_DSP`, `PRODUCT_ORDER_API_VERSION: "v2"`).
- **Hybrid** journey: `hkdlreservation.ReservationHybridWebViewActivity` (WebView) + **QR scan**
  (`ReservationQRCodeScanActivity` → `QRCodeImageAnalyzer` + `QRCodeFoundListener`, CameraX camera) +
  `ScannerActivity`. **facility → product** mapping provided by `res/raw/_webc_store_hkdl_mobile_facility.json`
  (**40** `facilityId` → `productId`, cf. §API §4). 🧾

### 3.5 Unity AR 🧵

`HKDLARUnityActivity` (contributed by `ArActivityBuilderModule_ContributesUnityPlayerActivity`) loads
`HKDLARCustomUnityPlayer`. Network calls from Unity go through the Retrofit interface
**`HKDLARHttpAPI`**: `getRequest(@Header a2s, @Url, …)` and `postRequest/postGenericRequest/postArrayRequest`
(`@POST @Url @Body`), returning `BaseServiceResponse<Object>`. Authentication is done with the header
**`x-disney-hkdl-a2sAccessToken`** (= `HKDLARConstants.API_KEY_NAME.A2S_TOKEN_HEADER`). The actual AR
"worlds" (`ARWorld`): `duffy`, `frozen`, `frozen1stAnniversary`, `frozen1stAnniversaryWithCollectible`,
`frozenEvent1/2`, `kaiTakEvent`/`kaiTakEvent2`, `magicalHeadband`. AR login via `HKDLARLoginPopUpFragment`.

### 3.6 Reused WDPR services 🧵

- **Virtual Queue** (`virtualqueue`, 457 classes): virtual queue — **present** (≠ SHDR).
- **Mobile Order** (`opp.dine`): `MobileOrderHomeActivity` → `MenuListDiningActivity` → order.
- **DAS / Magic Access** (`ma`, 1,737 classes): `DasBookingFlowActivity` (accessible-access booking),
  stored in **Couchbase** (`MagicAccessCouchbaseDatabase`).
- **Check-in**: dining (`dinecheckin`) + hotel OLCI (`eservices_ui.olci.ResortCheckInActivity`).
- **Finder / maps / hours** (`facilityui`, `facility`) backed by `dpep_database` (Couchbase/Flutter).

---

## 4. Local storage, background tasks & notifications

### 4.1 Persistence 🧵

| Mechanism | Actual detail |
| :--- | :--- |
| **Room** | `commerce.hkdlcommercelib.repos.database.HKDLCommerceDatabase` (`extends androidx.room.f0`, `DATABASE_NAME="HKDLCommerceDatabase"`, `BasketDao`, tables `BasketItemEntity` / `item_option_entity` / `item_option_group_entity`, migrations `HKDLAutoMigration` · `QuantityMigration` · `QuantityMigrationV2`) · `itinerary_cache.ItineraryDatabase` · `ma.das.cms.DasDatabase` · `ma.detail.cms.MADetailCMSDatabase` · `mmdp.data.di.MmdpDatabase` · `opp.dine.data.db.MobileOrderDatabase` · `support.badging.BadgeCounterDatabase` · `eservices_ui.ResortDatabase` · `locationservices` (`DisneyGeofenceDatabase`, `LocationRegionsDatabase`) · `id.android.telemetry.persistence.TelemetryDatabase` |
| **Couchbase Lite** | `ma.support.couchbase.MagicAccessCouchbaseDatabase` / `MagicAccessDocumentDatabase` · `mmdp.data.common.couchbase.MmdpCouchbaseDatabase` / `MmdpDocumentDatabase` · `dpep_database` (`DpepDatabaseFFIBridge`, `FacilityInfoDao`, `DocumentObservationManager`) exposed to **Flutter** via method-channels. ⚠️ The import `com.couchbase.lite.internal.core.C4Constants` appears in ~1,190 files but mostly serves as the **constant `LogDomain.DEFAULT=""`** in the JADX `@Metadata` (decompilation artifact) — the Couchbase dependency is real but its effective use is concentrated in `ma`/`mmdp`/`dpep_database`. 🔍 |
| **SharedPreferences** | application preferences/flags (WDPR base) |
| **AccountManager (native)** | permission `android.permission.AUTHENTICATE_ACCOUNTS` 🧾; `wdpro.park.httpclient.authentication.ParkAuthenticationService` (authenticator); account type tied to the affinity `com.disney.mdx.wdw.google` |
| **OneID Token store** | `com.disney.id.android.core.token.Token` (+ `needsRefresh$IdentitySDK_release()`); device grant via `RegisteredDeviceHolder` |
| **HTTP cache** | `OkHttpClient.cache` = **5 MB** (`HKDLRetrofitManager.okHttpClient`, `Cache(cacheDir, 5242880L)`) |

Difference vs SHDR: no pre-embedded `facilities.db` SQLite nor `TangramRoomDataBase`; the offline POIs/hours
go through **Couchbase + Flutter** (`dpep_database`).

### 4.2 Background tasks 🧵🧾

- **WorkManager present** (unlike SHDR): full `androidx.work.impl.*` in the manifest
  (`SystemJobService`, `SystemAlarmService`, `SystemForegroundService`, `DiagnosticsReceiver`). Actual
  workers: `id.android.PeriodicSCALPBundlerWorker` (OneID SCALP config refresh),
  `locationservices.…crypto_workers.{AESCryptoWorker,RSACryptoWorker,CryptoWorker}`,
  `ma.crypto.{MACryptoWorker,MAAESCryptoWorker,MARSACryptoWorker}`, `park.monitor.LocationUpdateWorker`,
  `park.workmanager.DownLoadFileWorker`. 🧵
- **JobScheduler / Services**: `locationservices.…sync.DisneyLocationJobScheduler`,
  `DisneyUploadLocationJobScheduler`, `DisneyLocationReceiver` (GEOFENCE/LOCATION). 🧾
- `androidx.room.MultiInstanceInvalidationService` (multi-process Room invalidation). 🧾

### 4.3 Push notifications 🧵🧾

**Western** stack (≠ SHDR's JPush/Huawei):

| Component (manifest) | Role |
| :--- | :--- |
| `com.google.firebase.messaging.FirebaseMessagingService` · `FirebaseInstanceIdReceiver` | **FCM** (push); permissions `C2D_MESSAGE`, `com.google.android.c2dm.*` |
| `com.disney.wdpro.park.monitor.ParkLibMessagingService` | WDPR application `FirebaseMessagingService` |
| `com.braze.push.BrazePushReceiver` · `BrazeBootReceiver` · `wdpro.hkdl.braze.BrazeContentCardActivity` · `wdpro.park.braze.BrazeBroadcastReceiver` | **Braze** (engagement, content cards, push) |
| `wdpro.ref_unify_messaging.ui.PushNotificationPopupActivity` · `SubscriptionListsActivity` | WDPR unified messaging (subscriptions) |
| `com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity` | Adobe push tracking |
| `wdpro.opp.dine.notification.OppNotificationClickedReceiver` | Mobile Order notifications |
| `wdpro.park.monitor.NotificationDismissedReceiver` · `NotificationTrampolineActivity` | notification lifecycle |

---

## 5. Dynamic headers & interceptor stack

**11 named interceptors** (actual code) spread over the **OneID** and **hkdlcore** stacks, plus the
**anonymous** interceptors built in `HKDLRetrofitManager` and `NetworkClient`. ⚠️ **No `SHDR_R`/`SHDR_V`
signature**: HKDL = **OneID Bearer** + **device-id** + **random conversation-id** + **a2sToken**.

### 5.1 OneID stack (`com.disney.id.android.network.interceptors` & `…services`) 🧵

| Interceptor | Header(s) set | Logic |
| :--- | :--- | :--- |
| `network/AuthorizationInterceptor` | `Authorization: BEARER <token>`, `X-Disney-Identity-Device-Token`, `Device-ID`, `x-disney-identity-device-id` | see 5.1.a |
| `network/GraphAuthorizationInterceptor` | `Authorization` (GraphQL) | auth on `/api/graphql/` |
| `network/OrchestrationInterceptor` | orchestration / reporting headers | replaces the `replaceWith*` placeholders |
| `network/IdentityConfigHeaderOverrideInterceptor` | config overrides | SCALP/site-config |
| `network/UserAgentInterceptor` · `services/UserAgentInterceptor` | `User-Agent` | OneID UA |
| `network/NetworkLoggingInterceptor` | — | debug log |
| `services/AuthorizationInterceptor` | `Authorization` (JGC) | injects apiKey/recovery token |
| `services/GuestControllerResponseInterceptor` | — (response) | JGC post-processing |
| `services/ReportingInterceptor` | `CONVERSATION-ID`, `CORRELATION-ID`, `OneID-Reporting` | correlates the calls |

**5.1.a — `AuthorizationInterceptor.intercept()` (actual code) 🧵**:

```java
public static final String BEARER_PREFIX              = "BEARER";
public static final String DEVICE_ID_HEADER           = "Device-ID";
public static final String DEVICE_TOKEN_HEADER        = "X-Disney-Identity-Device-Token";
public static final String X_DISNEY_DEVICE_ID_HEADER  = "x-disney-identity-device-id";
public static final String HEADER_NAME_AUTHORIZATION  = "Authorization";
// paths exempt from device headers:
private static final String PATH_FINISH_AUTHORIZE = "/finish-authorize";
private static final String PATH_TOKEN            = "/token";
private static final String PATH_REGISTER_DEVICE  = "/device";

// 1) except on /finish-authorize and /token, if a device grant exists:
builder.addHeader(DEVICE_TOKEN_HEADER, grant.getAssertion());
builder.addHeader(DEVICE_ID_HEADER,          deviceID);
builder.addHeader(X_DISNEY_DEVICE_ID_HEADER, deviceID);
// 2) additional headers from the SessionProvider (SIResult.Success -> Map<String,String>)
// 3) except on a refresh request, sets the Bearer:
String authorizationValue = "BEARER " + token.getAccessToken();   // prior refresh if token.needsRefresh()
builder.removeHeader("Authorization"); builder.header("Authorization", authorizationValue);

// isRefreshTokenRequest = url.endsWith("/token") && request.toString().contains("refresh_token")
```

### 5.2 Commerce / AR stack — `HKDLRetrofitManager` (anonymous interceptors) 🧵

`sharedBuilder()` assembles an `OkHttpClient` (5 MB cache, `callTimeout/connect/read/write = 30 s`) and, for
**`uds()` / `commonResource()` / `profile()`** (base = `env.getHKDLBaseUrl()` = `https://www.hongkongdisneyland.com`),
adds:

| Interceptor (anonymous) | Header set | Value |
| :--- | :--- | :--- |
| UA interceptor | `User-Agent` | `"<packageName>/Android/<versionName>/<MANUFACTURER MODEL>/<RELEASE>"` |
| Conversation-id interceptor | `x-disney-conversation-id` | `UUID.randomUUID()` (per request) |
| Cache interceptor | `Cache-Control: public, max-age=604800` | if `HEADER_CACHE_LAST_UPDATED_AT` is past (otherwise removed) |
| `HttpLoggingInterceptor` | — | level **HEADERS** |
| A2S header (per call) | `x-disney-hkdl-a2sAccessToken` | A2S token (constant `HEADER_A2S_ACCESS_TOKEN`) |

### 5.3 hkdlcore stack — `NetworkClient.createRequest()` (actual code) 🧵

Wraps the WDPR client `httpclient.l` (`OAuthApiClient` family) **programmatically**:

```java
// NetworkConstant.HEADER_CONVERSATION_ID = "x-disney-conversation-id"
l.d<T> b = builder
    .t(NetworkConstant.HEADER_CONVERSATION_ID, UUID.randomUUID().toString()) // random conversation-id
    .t("Cache-Control", "no-cache")                                           // no-cache
    .q(apiTimeoutSeconds * 1000)                                              // timeout 30 s
    .w(this.userAgentHeaderInterceptor)                                       // User-Agent
    .r(AkamaiUDSErrorResponse.class).m();                                     // Akamai error deserializer
if (withAkamaiHeader)  b = b.o();                                             // Akamai handling (BMP)
// custom headers (non-null filtered) ...
if (profileA2SAccessToken != null)
    b = b.t("x-disney-hkdl-a2sAccessToken", "Bearer " + profileA2SAccessToken); // A2S -> Bearer
// query params + JSON body (Gson) + decoder (JSONObject / NullableJSONObject / PlainText)
```

- The **A2S token** (`x-disney-hkdl-a2sAccessToken`), **if provided**, becomes `Bearer <token>`.
  This is the actual mechanism of the AR "API key" header: **`HKDLARConstants.API_KEY_NAME` is a header NAME**
  (`"x-disney-hkdl-a2sAccessToken"`), **not** a literal secret. The actual AR token value is noted
  **`REDACTED_A2S_TOKEN`** in this document (never published; obtained at runtime via OneID). 🔒
- **Anti-bot**: `AkamaiUDSErrorResponse` + Akamai handling (`.o()`) + manifest providers
  `com.cyberfend.cyfsecurity.*` (Akamai Bot Manager) and `com.disney.hongkongdisneyland_goo.akamai.webviewinit`. 🧾

### 5.4 WDPR base stack — `OAuthApiClient` 🧵

Package `com.disney.wdpro.httpclient` (`AuthenticationManager`, `OAuthAuthenticationManager`,
`DisneyAccountManager`, models `DisneyToken`/`PublicToken`/`AccessTokenStatus`/`TrustLevel`). Request
construction is **programmatic** (no annotations); obfuscated class names (`a.java`…`z0.java`,
`BulkHttpApiClient`). This is the base that `NetworkClient` wraps (§5.3).

---

## 6. Negative responses & error codes

Actual handling (from `hkdlcore.networks.NetworkClient.handleException()` / `request()`) 🧵:

| Code | Handling (actual code) | Error class |
| :---: | :--- | :--- |
| **200** | success → Moshi/JSONObject decoding | `HttpResult.Success` |
| **304** | not modified | `NotModifiedError` |
| **401** | if `errorCode == ERROR_DOWNSTREAM_AUTHENTICATION_FAILED` → expired session, otherwise unauthorized; message localized via `ErrorMessageHelper.localizeErrorMessage(401)` | `SessionExpiredError` / `UnauthorizedError` |
| **403** | forbidden | `ForbiddenError` |
| **404** | not found | `NotFoundError` |
| others (**≥400**, incl. **503**) | localized message | `GenericError` |
| I/O exception | localized message/`localizedMessage` | `GenericError` |

- On the **OneID** side, a **401** on an authenticated request triggers a token **refresh**
  (`token.needsRefresh$IdentitySDK_release()` → `Session.refreshTokenInStorage()`), then re-signs
  `Authorization: BEARER <new>` via `AuthorizationInterceptor.addAuthorizationHeader()`; a refresh request
  itself (`/token` + `refresh_token`) is exempt to avoid recursion. 🧵
- The UDS error bodies are modeled by `AkamaiUDSErrorResponse` (+ `GenericError`, `ForbiddenError`,
  `NotFoundError`, `SessionExpiredError`, `UnauthorizedError`, `NotModifiedError` in
  `hkdlcore.data.datasource.entity`). 🧵
- Screen `hkdlcore.views.maintenance.MaintenanceActivity` for unavailability (503/maintenance). 🧵🧾
- Public evidence (API §3.3): `/uds/svc/products/` without an id → **404 `RESOURCE_NOT_FOUND`**; `/ar-assets`
  → **403 `AccessDenied`** (S3 XML). 🔍

---

## 7. DTO schemas of the protected APIs

> Extracted from the **actual model classes** (decompiled Kotlin `data class`es). Compact TS notation.
> `?` = nullable in the decompiled constructor.

### 7.1 Commerce — products (`commerce.hkdlcommercelib.models.responses`) 🧵

```ts
// Generic envelopes
interface BaseServiceResponse<T>     { conversationId: string; data: T }
interface BaseServiceListResponse<T> { conversationId: string; data: T[]; paging?: Paging }

// ProductResponse (Parcelable, 22 fields) — GET /uds/svc/v2/products/?productChannel=MOBILE_APP
interface ProductResponse {
  signature: string; productId: string; productCode: string;
  productType: string; productSubType: string; productTag?: string[];
  productName: string; productNameEn: string; productDescription: string;
  productDetail: ProductDetail;
  imageURL: string; additionalImageURLs?: string[]; thumbnailURL: string;
  unitPrice: number;            // double
  displayOrder: number; maxQtyAllowedPerOrder: number;  // int
  items: Item[];
  tncURL?: string; cancelPolicyURL?: string; unit?: string;
  poiLocationsForSales?: POILocationsForSales[];
  analyticsKey?: string;
}

// ProductInventoryResponse — GET /uds/svc/products/{productId}/inventory/?skipDetails=true
interface ProductInventoryResponse { productId: string; available: boolean; poiList: POIInventory[] }
interface POIInventory { poiCode: string; timeslots: POIShowtime[]; type: POIType }
```

> ⚠️ Model vs raw-JSON gap: the **live** response observed (API §3.2) also exposes `salesProgram`
> (int) and `resourceId` (int) at the root of `data`; the app's **typed model** keeps only
> `productId`/`available`/`poiList` (the other fields are ignored by Moshi). 🔍

### 7.2 Commerce — basket & purchases 🧵

```ts
// POST /uds/svc/basket/
interface BasketCreateRequest {
  salesChannel?: string;                 // e.g. "MOBILE_APP"
  products: BasketCreateProductItem[];
  vouchers?: BasketCreateVoucher[];
  card?: CardResponse;                   // membership
  orderOptions?: BasketCreateOrderOption;
  fulfillmentLocation?: string;
}
interface BasketCreateProductItem {
  signature: string; referenceId: string; quantity: number;
  detail: BasketCreateProductDetail[];
}
interface BasketCreateResponse { basketId: string }

// GET /uds/svc/my-purchase/   (@Header x-disney-hkdl-a2sAccessToken)
interface MyPurchaseResponse {
  productId: string; productType: string;
  active: boolean; guestCount: number;
  guests: MyPurchaseProductGuest[];
  validDate: Date;                        // Rfc3339
}
```

### 7.3 Profile — collectables (`hkdlprofile.profile.apimodels`) 🧵

```ts
// GET uds/svc/collectables/   (@Header x-disney-hkdl-a2sAccessToken)
interface GetCollectablesResponse { collectableId: string; createdDatetime: string; updatedDatetime: string }
```

### 7.4 AR (`hkdlar`, via `HKDLARHttpAPI`) 🧵

```ts
// @GET @Url / @POST @Url, header x-disney-hkdl-a2sAccessToken
getRequest(a2sToken: string, url: string): BaseServiceResponse<any>
postRequest(a2sToken, url, params: Map<string,any>): BaseServiceResponse<any>
postArrayRequest(a2sToken, url, body: string[]): BaseServiceResponse<any>
```

### 7.5 OneID (`com.disney.id.android.model`) 🧵

Strongly typed GraphQL: `GraphQuery<T>` / `GraphMutation<T>` → `OrchestrationResponse<R>`.
Actual request/response pairs: `LoginMutation→LoginResponse`, `RegisterMutation→RegisterResponse`,
`GetGuestQuery→GetGuestResponse`, `UpdateGuestMutation→UpdateGuestResponse`,
`CreateConsentTokenMutation→ConsentTokenResponse`, `ExchangeLegacyTokenMutation→ExchangeLegacyTokenResponse`,
`GenerateMagicLinkMutation→GenerateMagicLinkResponse`, `RegisterDeviceMutation→RegisterIdentityDeviceResponse`,
`Redeem{Authenticated,Unauthenticated,SmsOtpForVerifyMobile}…`, `CheckAuthorizationQuery→CheckAuthorizationResponse`.
The JGC (`GCService`) returns `BaseGCResponse<JsonElement>` (untyped bodies → `JsonObject`/`Map`). 🔍

---

## 8. Business rules

### 8.1 UDS e-commerce (HKDL core) 🧵
- **Mobile catalog** filtered by `productChannel=MOBILE_APP`; each product carries `productType`/
  `productSubType` (including `FOOD_AND_BEVERAGE`), `unitPrice`, `maxQtyAllowedPerOrder`, `items`,
  `poiLocationsForSales` (where to buy) and a **`signature`** reused in the basket (`BasketCreateProductItem.signature`)
  → catalog→basket integrity chaining. 🧵
- **Inventory** by `salesProgram`/`resourceId` (raw JSON) and availability by **POI** + timeslots
  (`POIInventory.timeslots`), called with `skipDetails=true`. 🧵🔍
- **Basket** persisted in **Room** (`BasketItemEntity`); the `QuantityMigration(V2)` migrations **purge**
  `BasketItemEntity`/`item_option_entity`/`item_option_group_entity` (basket reset on schema
  change). 🧵
- **Purchases / fulfillment**: `my-purchase` lists the entitlements (`active`, `validDate`, `guests`); the
  `hkdlfulfillment` module handles pickup (`FulfillmentQRCode`, `MyExperienceResponse`). 🧵
- **Membership**: `CardResponse` (member card) injectable into `BasketCreateRequest.card`,
  `RemoteProfileRoleBenefitsDataSource` (role benefits). 🧵

### 8.2 Facility → product mapping & DPA 🧾🧵
- `res/raw/_webc_store_hkdl_mobile_facility.json` maps **40** `facilityId` (`destination=hkdl`) to
  `productId`s (23 attractions, 15 entertainment, 2 POIs; `lastUpdated 2026-09-18`). 📦
- **`ENABLE_DPA`** (`FeatureConfig` + raw feature-config) enables Disney Premier Access; a
  **hybrid WebView + QR scan** journey (`hkdlreservation`). Terms at `…/dpa-tnc/`. 🧵🧾

### 8.3 Collectables & AR 🧵
- `collectables` = collectible items attached to the profile (`collectableId` + timestamps), unlocked by
  **Unity AR experiences** (`ARWorld.frozen1stAnniversaryWithCollectible`, `magicalHeadband`,
  `kaiTakEvent`). AR authenticates with an **A2S token** (header `x-disney-hkdl-a2sAccessToken`). 🧵

### 8.4 Park services (WDPR) 🧵
- **Virtual Queue** (`virtualqueue`): free virtual queue (present ≠ SHDR).
- **DAS / Magic Access** (`ma`): accessible-access booking (`DasBookingFlowActivity`), **Couchbase** storage.
- **Mobile Order** (`opp.dine`): dining order; restaurant **check-in** (`dinecheckin`) and
  **hotel** (OLCI `eservices_ui`). 🧵

### 8.5 Wallet & payment 🧵🧾
- `paymentsui` (DPay, wallet, add card, barcode scanner) + **Braintree**/PopupBridge + **Google Wallet NFC** +
  **microblink BlinkCard** (card OCR) + **UniversalCheckout**/Chase/DVIC (hybrid checkout). 🧾

---

## 9. Reference client & authenticated requests

> **No script provided** (per the request). Authentication protocol **observed**
> (statically, not executed):

- **Public commerce request** (catalog/inventory): `GET` on `https://www.hongkongdisneyland.com/uds/svc/*`
  with `Accept: application/json`, `x-disney-conversation-id: <UUID>`, `User-Agent`
  `<pkg>/Android/<versionName>/<device>` — **no** token required (verified public, API §3). 🔍
- **Protected commerce request** (`my-purchase`, `collectables`, AR): adds the **A2S header**
  `x-disney-hkdl-a2sAccessToken: Bearer REDACTED_A2S_TOKEN` (via `NetworkClient` or `@Header`). 🔒
- **OneID request**: `Authorization: BEARER REDACTED_ACCESS_TOKEN` + device headers
  (`X-Disney-Identity-Device-Token: REDACTED_ASSERTION`, `Device-ID` / `x-disney-identity-device-id`) +
  `x-disney-identity-client-id` + `CONVERSATION-ID`/`CORRELATION-ID` + `OneID-Reporting`. Refresh via
  `POST /token` (`grant_type=refresh_token`) or `guest/refresh-auth`. 🧵🔒
- **Rules**: **static use only** in this repository; issue a real request only in strict
  compliance with the rules of the program concerned (asset in scope, out of maintenance, identification),
  never scanning/automation. **No secret** is embedded: tokens/keys = `REDACTED_*`, parameters.

> ⚠️ **Secrets**: keys `AIza…`, `…NRAL`, device assertions, A2S token and private keys → systematically
> `REDACTED_*`. `HKDLARConstants.API_KEY_NAME` is **not** a secret but a **header name**.

---

## 10. Mapping of generic Disney concepts ↔ HKDL

> **UDS e-commerce** + **Unity AR** emphasis; **Western** stack (≠ SHDR's Chinese stack).

| Generic Disney concept | HKDL equivalent | Note |
| :--- | :--- | :--- |
| **Disney OneID / MyDisney** auth | **`com.disney.id.android`** (Bearer): JGC `GCService` + GraphQL `OrchestrationGraphService` + OAuth2 `IdentityProviderService` | §3.1; **no** in-house signature |
| Auth header | `Authorization: BEARER <token>` + `x-disney-identity-device-id` | §5.1 (≠ `SHDR_R`/`SHDR_V`) |
| Ticketing / store | **UDS Commerce** `hkdlcommercelib` (`/uds/svc/*`, annotated Retrofit) | §3.2, §7 |
| Premier Access / Lightning Lane | **DPA** (`ENABLE_DPA`, `hkdlreservation` hybrid + QR) | §3.4, §8.2 |
| Virtual Queue | **`wdpro.virtualqueue`** (present) | §3.6 — ≠ SHDR (absent) |
| Disability Access / accessible access | **DAS** (`wdpro.ma.das`), Couchbase | §8.4 |
| Mobile Order (dining) | **`wdpro.opp.dine`** + `dinecheckin` | §8.4 |
| Wallet / payment | **`wdpro.paymentsui`** + Braintree + Google Wallet + BlinkCard | §8.5 |
| Digital collection | **Collectables** (`uds/svc/collectables/`) + AR | §3.3, §8.3 |
| AR | **Unity** + **Vuforia** + **ARCore** (`hkdlar`, `HKDLARHttpAPI`) | §3.5 — ≠ SHDR (Zootopia/Glimmer) |
| Mapping | **Google Maps** + **Baidu** (both) | manifest 🧾 |
| Push | **FCM** + **Braze** + Adobe Messaging + `ref_unify_messaging` | §4.3 — ≠ SHDR (JPush/Huawei) |
| Analytics / APM | **Adobe Experience Platform** + NewRelic + Contentsquare + Heap + Salesforce SMI | ≠ SHDR (SensorsData/TingYun) |
| Anti-bot / gateway | **Akamai BMP** (`cyfsecurity`, `AkamaiUDSErrorResponse`) | §5.3 — ≠ SHDR (TigerTally) |
| Server-driven UI | **Flutter** (`dpep_*`) + **RAHybrid** WebViews | §1 — ≠ SHDR (Tangram/Glimmer) |
| Offline storage | **Couchbase Lite** (`ma`/`mmdp`/`dpep_database`) + Room | §4.1 — ≠ SHDR (SQLite `facilities.db`) |

---

> 📎 **Provenance**: decompiled `com.disney.*` code (**7,653** classes, worktree `reverse/hkdl-full-export`),
> cross-referenced with `HKDL_API_SPEC.md`, `res/raw/*` 📦 and the decoded binary manifest 🧾. **Static** — no
> network call issued from this document. Markers: 🧵 decompiled · 📦 config · 🧾 resources/manifest ·
> 🔍 inferred · 🔒 redacted secret.
> **To be completed by runtime capture**: untyped JSON bodies (`GCService` → `JsonObject`, AR → `Object`),
> inventory values `salesProgram`/`resourceId`, complete `ProductDetail`/`Item`/`POIShowtime` schemas,
> and DPA/reservation endpoints served inside the hybrid WebViews.
