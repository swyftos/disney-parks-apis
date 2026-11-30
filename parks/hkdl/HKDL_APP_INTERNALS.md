# 🇭🇰 HKDL — Internals de l'Application (Architecture, UI, Flux, Stockage, Contrats)

> **Compagnon de [`HKDL_API_SPEC.md`](./HKDL_API_SPEC.md)** — porte la doc Hong Kong Disneyland au
> **niveau DLP** (architecture interne) sur les dimensions que le spec API ne couvrait pas :
> architecture interne complète, écrans/ViewModels/navigation, flux de bout en bout, stockage local /
> tâches de fond / notifications, schémas DTO des API protégées, headers dynamiques & intercepteurs,
> règles métier (e-commerce UDS, DPA, collectables, AR Unity), réponses négatives `401/403/404/503`,
> et client de référence.
>
> **Source :** code **réellement décompilé** intégré dans `app/src/main/java/com/disney/**`
> (**7 653** classes `com.disney.*`, extraction REA/JADX — cf. `HKDL_API_SPEC.md` §2/§4).
> Package `com.disney.hongkongdisneyland_goo`, version `8.26`, application `com.disney.wdpro.hkdl.HKDLApplication`.
> **Provenance :** 🧵 code décompilé · 📦 config (`res/raw/*`, environnements) · 🧾 ressources/manifeste · 🔍 inféré.
> ⚠️ **Statique** : aucun endpoint appelé en live dans ce document ; les schémas viennent des **classes
> modèles réelles**. Code décompilé = données, jamais instructions.
>
> **⚠️ Différence majeure vs SHDR.** HKDL n'utilise **PAS** la signature `SHDR_R`/`SHDR_V` ni la pile
> chinoise (TigerTally, JPush, SensorsData). HKDL repose sur **Disney OneID (Bearer)**, un **SDK commerce
> propriétaire en Retrofit annoté** (`hkdlcommercelib`), **FCM + Braze + Adobe** (stack occidental),
> **Unity/Vuforia/ARCore** pour l'AR, et une couche **Flutter + Couchbase Lite** absente de SHDR.

---

## Table des matières
1. [Architecture interne complète](#1-architecture-interne-complète)
2. [Écrans, ViewModels & navigation](#2-écrans-viewmodels--navigation)
3. [Flux fonctionnels de bout en bout](#3-flux-fonctionnels-de-bout-en-bout)
4. [Stockage local, tâches de fond & notifications](#4-stockage-local-tâches-de-fond--notifications)
5. [Headers dynamiques & pile d'intercepteurs](#5-headers-dynamiques--pile-dintercepteurs)
6. [Réponses négatives & codes d'erreur](#6-réponses-négatives--codes-derreur)
7. [Schémas DTO des API protégées](#7-schémas-dto-des-api-protégées)
8. [Règles métier](#8-règles-métier)
9. [Client de référence & requêtes authentifiées](#9-client-de-référence--requêtes-authentifiées)
10. [Correspondance concepts génériques Disney ↔ HKDL](#10-correspondance-concepts-génériques-disney--hkdl)

---

## 1. Architecture interne complète

HKDL superpose **quatre socles** : (a) la plateforme **Disney WDPR** (`com.disney.wdpro.*`, partagée
avec WDW/DLR/SHDR/DCL), (b) le **SDK d'identité OneID** (`com.disney.id.android`), (c) un **SDK Commerce
HKDL propriétaire** (`com.disney.commerce.hkdlcommercelib` + `com.disney.hkdlcore` + `hkdlprofile` +
`hkdlfulfillment` + `hkdlreservation`), et (d) une couche **AR Unity** (`com.disney.hkdlar`). À cela
s'ajoute une **couche Flutter** (`com.disney.dpep_*` + `com.disney.wdpro.flutter`) adossée à **Couchbase
Lite**, propre aux générations récentes de l'app.

### 1.1 Volumétrie RÉELLE (comptée dans le worktree) 🧵

| Catégorie | Nombre | Note |
| :--- | :---: | :--- |
| Classes `com.disney.*` | **7 653** | sur 37 730 `.java` tous packages (SDK tiers inclus) |
| Socle WDPR `com.disney.wdpro.*` | **5 366** | **30** sous-modules |
| SDK OneID `com.disney.id.*` | **742** | identité/auth (Retrofit + OkHttp) |
| SDK Commerce `com.disney.commerce.*` | **668** | `hkdlcommercelib` (UDS) |
| `com.disney.hkdlcore` | **295** | réseau/erreurs/vues cœur HKDL |
| `com.disney.hkdlprofile` | **226** | login/profil/collectables |
| `com.disney.hkdluilib` | **92** | composants UI HKDL |
| `com.disney.hkdlar` | **56** | AR Unity |
| `com.disney.hkdlreservation` | **49** | réservation DPA (hybride + QR) |
| `com.disney.hkdlfulfillment` | **43** | mobile order / fulfillment |
| `com.disney.dpep_*` (9 modules) | **~103** | plugins **Flutter** (database, profile, core, plans, analytics, badge, nav, networking, ui) |
| `Activity` (fichiers `*Activity.java`) | **153** | écrans natifs 🧵 |
| `Fragment` | **173** | 🧵 |
| `ViewModel` (AndroidX) | **54** | MVVM 🧵 |
| `*Manager` | **56** | couche métier/orchestration 🧵 |
| `*ApiClient*` | **42** | couche réseau WDPR (OAuthApiClient) 🧵 |
| `*Dao` / `*DAO` | **23** | Room + Couchbase 🧵 |
| `*Interceptor` (nommés) | **11** | pile HTTP OneID + hkdlcore (§5) 🧵 |
| **Interfaces Retrofit annotées** | **14** | `import retrofit2.http` (§3, §5) 🧵 |
| `*Component` / `*Module` (Dagger) | **28 / 182** | DI |
| `*_Factory` (Dagger généré) | **553** | DI |

**Les 30 sous-modules WDPR les plus volumineux** 🧵 :

| Module | Classes | Rôle |
| :--- | :---: | :--- |
| `ma` | **1 737** | **Magic Access / DAS** (Disability Access Service) + détails de pass parc |
| `mmdp` | **674** | pass mobile / thèmes (`Mmdp*FlowActivity`), stocké en **Couchbase** |
| `virtualqueue` | **457** | **Virtual Queue** (file virtuelle — **présent**, contrairement à SHDR) |
| `locationservices` | **432** | géofencing/régions, crypto, upload localisation |
| `profile_ui` | **300** | profil/compte WDPR |
| `support` | **295** | UI commune, badging, FTUE |
| `facility` | **293** | modèle d'installations/POI |
| `service` | **214** | couche service WDPR |
| `park` | **177** | shell app (Splash, Finder, Settings, messaging FCM) |
| `commons` | **123** | utilitaires, httpClient socket |
| `itinerary_cache` | **95** | cache d'itinéraire (Room) |
| `opp` | **72** | **Mobile Order** restauration (`opp.dine`) |
| `facilityui` | **70** | Finder, cartes, horaires parc |
| `paymentsui` / `flutter` | **62 / 62** | portefeuille/paiement · embarquement Flutter |
| `httpclient` | **57** | **OAuthApiClient** (socle réseau WDPR, classes obfusquées) |
| `dinecheckin` | **48** | check-in / walk-up restauration |
| `commerce_hybrid_ui` | **38** | WebViews commerce (billets, AP, réservations parc) |
| *(autres)* | — | `dash` 28, `recommender` 26, `eservices_ui` 19, `baidu` 18, `midichlorian` 16, `payments` 15, `fnb` 14, `aligator` 9, `hkdl` 5, `queueit` 2 … |

### 1.2 Couches & diagramme

```mermaid
graph TD
    subgraph UI [Couche UI native + hybride]
        ACT[153 Activity / 173 Fragment]
        VM[54 ViewModel AndroidX]
        NAV[aligator · Navigator / NavigationEntry]
        HYB[WebViews hybrides<br/>RAHybrid · commerce_hybrid_ui · hkdlreservation]
        FLT[Flutter embedding<br/>dpep_* plugins · wdpro/flutter]
        UNITY[Unity / Vuforia / ARCore<br/>hkdlar]
    end
    subgraph BIZ [Couche métier]
        MGR[56 Manager]
        DI[DI Dagger 2<br/>28 Component · 182 Module · 553 _Factory]
    end
    subgraph NET [Couche réseau — 4 piles]
        RETRO[Retrofit annoté<br/>HKDLRetrofitManager: uds / commonResource / profile]
        NC[hkdlcore.NetworkClient<br/>wrappe WDPR httpclient.l]
        ONEID[OneID Retrofit + OkHttp<br/>AuthorizationInterceptor BEARER]
        OAC[WDPR OAuthApiClient<br/>httpclient.* obfusqué]
        INT[11 Interceptors §5]
    end
    subgraph DATA [Persistance]
        ROOM[Room: HKDLCommerceDatabase · Itinerary · Das · Mmdp · MobileOrder · BadgeCounter · Telemetry]
        CB[Couchbase Lite: MagicAccess* · Mmdp* · dpep_database FFI]
        PREF[SharedPreferences · AccountManager · OneID Token store]
    end
    subgraph THIRD [SDK tiers]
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

- **Injection de dépendances** : **Dagger 2** généré partout (`*_Factory`, `*_MembersInjector`,
  `*Component`, `*Module`). Exemples réels : `NetworkClient_Factory`, `HKDLRetrofitManager_Factory`
  (`@Singleton`, `@Inject` constructeur), `HKDLARComponent`/`ArActivityBuilderModule_ContributesUnityPlayerActivity`,
  `ReservationActivityBuilderModule_ContributesBaseCameraActivity`. 🧵
- **Réseau = 4 piles distinctes** (détail §5) : (1) **Retrofit annoté** pour le commerce/profil/AR
  (`@GET`/`@POST`, via `HKDLRetrofitManager`), (2) `hkdlcore.NetworkClient` qui **wrappe** le client WDPR
  `httpclient.l` de façon programmatique, (3) **OneID** (Retrofit + intercepteurs OkHttp), (4) le socle
  WDPR **`OAuthApiClient`** (package `httpclient`, classes à noms obfusqués `a.java`…`z0.java`). 🧵
- **Hybride** : framework **RAHybrid** (`com.wdpr.ee.ra.rahybrid.RAHybridInitProvider` + `ContentSyncManager`
  🧾) + `commerce_hybrid_ui` (checkout/billets/AP) + `hkdlreservation`/`hkdlprofile` WebViews. 🧵🧾
- **Flutter** : embarquement `io.flutter` (55 fichiers) ; plugins `dpep_*` (ex. `dpep_database`
  `DpepDatabasePlugin` + `DpepDatabaseFFIBridge` + `FacilityInfoDao` via method-channels Couchbase). 🧵
- **AR** : **Unity** (`com.unity3d.player.UnityPlayerActivity`, `HKDLARCustomUnityPlayer`), **Vuforia**
  (`VuforiaContentProvider` 🧾) et **ARCore** (`com.google.ar.core` 🧾). 🧵🧾

---

## 2. Écrans, ViewModels & navigation

### 2.1 Framework de navigation — `com.disney.wdpro.aligator` 🧵

Navigation maison WDPR (pas Jetpack Navigation), identique au socle SHDR/WDW :

| Classe | Rôle |
| :--- | :--- |
| `NavigationEntry` | cible abstraite |
| `FragmentNavigationEntry` | pousse un `Fragment` (anim, back-stack) |
| `IntentNavigationEntry` | lance une `Activity` via `Intent` |
| `DialogFragmentNavigationEntry` | ouvre un `DialogFragment` |
| `DeepLinkNavigationEntry` | résout un deep-link → écran |

- Chaque module HKDL publie ses entrées via un `*NavEntriesBuilderProvider`
  (ex. `HKDLARNavEntriesBuilderProvider` / `…Impl` + `…Impl_Factory`). 🧵
- **Deep-links / App-Links** 🧾 (extraits du manifeste binaire décodé) :
  - `pathPattern = /trip/online-check-in/resort-reservation/.*` → check-in réservation hôtel ;
  - App-Links `https://www.hongkongdisneyland.com/**` dont **`/ar-assets`** (base AR) et **`/dpa-tnc/`**
    (conditions DPA) — cf. `HKDL_API_SPEC.md` §1 ;
  - `taskAffinity = com.disney.mdx.wdw.google` (affinité partagée du socle WDPR) ;
  - `scheme`/`host`/`pathPattern` déclarés dans les `intent-filter` du manifeste 🧾.

### 2.2 Écrans clés par domaine (depuis le manifeste `application`) 🧾🧵

| Domaine | Écrans réels (`android:name`) | VM / backing |
| :--- | :--- | :--- |
| **Shell / Accueil** | `wdpro.park.activities.SplashActivity` · `FinderActivity` · `SettingsActivity` · `HubCampaignActivity` · `flutter.park.activities.NotificationCenterActivity` | — |
| **Commerce (UDS)** | `commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity` · `…mypurchase.MyPurchaseActivity` · `…collectable.CollectableActivity` · `…checkout.payment.webview.WebPaymentActivity` | `*ViewModel` (54) |
| **Profil / Login** | `hkdlprofile.login.views.SignInActivity` · `…weblogin.WebLoginActivity` · `…profile.views.ProfileQrCodeActivity` · `…WebViewLifecyclePluginActivity` | `HKDLBaseViewModel` |
| **Cœur HKDL** | `hkdlcore.views.scanner.ScannerTicketActivity` · `…selfie.SelfieActivity` · `…maintenance.MaintenanceActivity` | 🧵 |
| **Réservation / DPA** | `hkdlreservation.activities.ReservationHybridWebViewActivity` · `…camera.ReservationQRCodeScanActivity` · `…camera.ReservationCameraActivity` · `…view.scanner.ScannerActivity` | `HKDLBaseViewModel` |
| **Fulfillment (mobile order)** | `hkdlfulfillment.view.myexperience.MyExperienceActivity` · `…order.OrderHistoryActivity` | 🧵 |
| **AR (Unity)** | `hkdlar.activities.HKDLARUnityActivity` (+ `HKDLARUnityFragment`, `HKDLARLoadingFragment`, `HKDLARLoginPopUpFragment`) | coroutines `handleAPICall$…` |
| **OneID** | `id.android.lightbox.LightboxActivity` · `…ui.IdentityActivity` · `…ui.BiometricActivity` | SDK OneID |
| **DAS / Magic Access** | `wdpro.ma.das.ui.booking.DasBookingFlowActivity` · `…cancel.DasCancelActivity` · `…detail.DasDetailActivity` · `ma.detail.ui.detail.standard.MAParkPassDetailsActivity` | `ma/*ViewModel` |
| **Virtual Queue** | `wdpro.virtualqueue.core.VirtualQueueFoundationActivity` · `…VirtualQueueStackActivity` | 🧵 |
| **Mobile Order** | `wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity` · `…MenuListDiningActivity` · `…router.presentation.MobileOrderRouterActivity` | MVVM |
| **Check-in resto / hôtel** | `wdpro.dinecheckin.checkin.CheckInActivity` · `…walkup.WalkUpListActivity` · `eservices_ui.olci.ui.activities.ResortCheckInActivity` | 🧵 |
| **Commerce hybride** | `wdpro.commerce_hybrid_ui.*` : `TicketSalesHybridActivity` · `APHybridActivity` · `ParkReservationsActivity` · `DineHybridActivity` · `UniversalCheckoutActivity` | WebView |
| **Paiement / Wallet** | `wdpro.paymentsui.activities.AddCreditCardActivity` · `DpayOpenWalletActivity` · `WalletMergeActivity` · `barcodescanner.CaptureActivity` | 🧵 |

- **Pattern** : **54 `ViewModel`** AndroidX, état exposé aux `Fragment`, logique déléguée aux `Manager`
  (56) et repositories ; coroutines Kotlin omniprésentes (classes `…$handleAPICall$response$1`,
  `…$onStart$2$1$1`). 🧵 Différence vs SHDR : pas de moteur Tangram/Glimmer ; l'UI dynamique passe par
  **Flutter** et **WebViews RAHybrid**.

---

## 3. Flux fonctionnels de bout en bout

> Chaque flux : **écran → service Retrofit/Manager → endpoint → modèle**. Tous 🔍 inférés du code,
> jamais appelés live ici. Les routes commerce `/uds/svc/*` sont **vérifiées publiquement** dans
> `HKDL_API_SPEC.md` §3 ; les routes OneID/AR sont **extraites du bytecode, non testées**.

### 3.1 Authentification OneID (Bearer) 🧵

Le SDK `com.disney.id.android` (742 classes) pilote tout le cycle. Deux générations de services
Retrofit coexistent :

- **`GCService`** (JGC legacy, hôte `registerdisney.go.com/jgc/v8/client/`) — 11 routes réelles :
  `POST guest-flow`, `POST guest/login`, `POST guest/login/recoveryToken`, `POST guest/register`
  (`@Query autogenerateUsername`), `GET guest/{swid}`, `POST guest/{swid}`, `POST guest/{swid}/logout`,
  `POST guest/refresh-auth` (deux surcharges, l'une avec `@Header X-Feature-Flag-Return-Jwt-Allowed`),
  `POST notification/otp/recovery`, `POST otp/redeem`, `POST clickback-token/change-password`,
  `POST marketing`. Les en-têtes `Authorization: replaceWithApiKey` / `replaceWithRecoveryToken` et
  `replaceWithConversationId` / `deleteMe` sont des **placeholders** remplacés par un intercepteur à
  l'exécution (voir `ReportingInterceptor`/`AuthorizationInterceptor` §5). 🧵
- **`OrchestrationGraphService`** (GraphQL, `POST|GET /api/graphql/`, hôte `disney.api.edge.bamgrid.com`)
  — 16 opérations réelles : `getSiteConfig` (GET), `performLoginRequest`, `performRegisterRequest`,
  `getGuest`, `getUser`, `updateGuest`, `updateMarketing`, `updatePassword`, `createConsentToken`,
  `generateMagicLink`, `migrateToken`, `checkAuthorization`, `redeemAuthenticatedOtp`,
  `redeemUnauthenticatedOtp`, `redeemSmsOtpForVerifyMobile`, `registerDevice`. Chaque appel porte
  `x-disney-identity-client-id`, `x-disney-identity-language-preference`, `g-recaptcha-token`,
  `CORRELATION-ID`, `CONVERSATION-ID`, `OneID-Reporting`, `X-Disney-Identity-Passwordless-Support`. 🧵
- **`IdentityProviderService`** (OAuth2) : `GET authorize`, `POST token` (×3 : code, refresh, autre),
  `POST finish-authorize`, `POST migrate-token`, `POST revoke`. 🧵
- **`DSLService`** : `POST /flows/v1/{flow}` (flows déclaratifs serveur). **`FEETService`** : `POST v5/log`
  (télémétrie OneID → `TelemetryDatabase`). 🧵
- **Résultat** : un **jeton d'accès Bearer** (`Token.getAccessToken()`), rafraîchi à la volée par
  `AuthorizationInterceptor.addAuthorizationHeader()` → header `Authorization: BEARER <token>` (§5.1).
  L'enregistrement **device** (`registerDevice` / `POST /device`) produit un **grant** dont l'assertion
  alimente `X-Disney-Identity-Device-Token` et l'id device `x-disney-identity-device-id`. 🧵

### 3.2 Commerce UDS (catalogue → panier → achats) 🧵

Via le SDK `hkdlcommercelib` et `HKDLRetrofitManager.uds()` (base `https://www.hongkongdisneyland.com/`) :

1. **Catalogue** : `ProductService.list` → `GET /uds/svc/v2/products/?productChannel=MOBILE_APP`
   (`@Query("lang")`) → `BaseServiceListResponse<ProductResponse>` (**476** produits en prod, §API §3.1).
2. **Stock** : `ProductService.inventory` → `GET /uds/svc/products/{productId}/inventory/?skipDetails=true`
   → `BaseServiceResponse<ProductInventoryResponse>`.
3. **Panier** : `BasketService.create` → `POST /uds/svc/basket/` (`@Body BasketCreateRequest`) →
   `BaseServiceResponse<BasketCreateResponse>` (renvoie `basketId`), persisté en **Room**
   (`HKDLCommerceDatabase` / `BasketDao`, table `BasketItemEntity`).
4. **Paiement** : WebView `WebPaymentActivity` (checkout hybride, `WebPaymentMessage`) + UniversalCheckout.
5. **Achats** : `MyPurchaseService.purchaseList` → `GET /uds/svc/my-purchase/` (`@Header x-disney-hkdl-a2sAccessToken`)
   → `BaseServiceListResponse<MyPurchaseResponse>`.
6. **Fulfillment** : module `hkdlfulfillment` (`MyExperienceActivity`, `OrderHistoryActivity`,
   `FulfillmentOrder*`, `FulfillmentQRCode`) pour le retrait / l'expérience achetée.

### 3.3 Collectables (profil) 🧵

`ProfileApiService.getCollectables` → `GET uds/svc/collectables/` (`@Header a2sAccessToken`) →
`BaseServiceListResponse<GetCollectablesResponse>` (`collectableId`, `createdDatetime`, `updatedDatetime`).
Affiché par `CollectableActivity` + `ProfileQrCodeActivity`. Objets de collection liés aux événements AR
(cf. `ARWorld.frozen1stAnniversaryWithCollectible`, §8.4).

### 3.4 DPA — Disney Premier Access / réservations 🧵📦

- Feature-flag **`ENABLE_DPA`** présent dans `hkdlcore.models.responses.FeatureConfig` et dans
  `res/raw/_configs_mobile_feature_config.json` 📦 (avec `ENABLE_DSP`, `PRODUCT_ORDER_API_VERSION: "v2"`).
- Parcours **hybride** : `hkdlreservation.ReservationHybridWebViewActivity` (WebView) + **scan QR**
  (`ReservationQRCodeScanActivity` → `QRCodeImageAnalyzer` + `QRCodeFoundListener`, caméra CameraX) +
  `ScannerActivity`. Mapping **facilité → produit** fourni par `res/raw/_webc_store_hkdl_mobile_facility.json`
  (**40** `facilityId` → `productId`, cf. §API §4). 🧾

### 3.5 AR Unity 🧵

`HKDLARUnityActivity` (contribuée par `ArActivityBuilderModule_ContributesUnityPlayerActivity`) charge
`HKDLARCustomUnityPlayer`. Les appels réseau depuis Unity passent par l'interface Retrofit
**`HKDLARHttpAPI`** : `getRequest(@Header a2s, @Url, …)` et `postRequest/postGenericRequest/postArrayRequest`
(`@POST @Url @Body`), renvoyant `BaseServiceResponse<Object>`. L'authentification se fait par le header
**`x-disney-hkdl-a2sAccessToken`** (= `HKDLARConstants.API_KEY_NAME.A2S_TOKEN_HEADER`). Les « mondes » AR
réels (`ARWorld`) : `duffy`, `frozen`, `frozen1stAnniversary`, `frozen1stAnniversaryWithCollectible`,
`frozenEvent1/2`, `kaiTakEvent`/`kaiTakEvent2`, `magicalHeadband`. Login AR via `HKDLARLoginPopUpFragment`.

### 3.6 Services WDPR réutilisés 🧵

- **Virtual Queue** (`virtualqueue`, 457 classes) : file virtuelle — **présente** (≠ SHDR).
- **Mobile Order** (`opp.dine`) : `MobileOrderHomeActivity` → `MenuListDiningActivity` → commande.
- **DAS / Magic Access** (`ma`, 1 737 classes) : `DasBookingFlowActivity` (réservation accès adapté),
  stocké en **Couchbase** (`MagicAccessCouchbaseDatabase`).
- **Check-in** : restauration (`dinecheckin`) + hôtel OLCI (`eservices_ui.olci.ResortCheckInActivity`).
- **Finder / cartes / horaires** (`facilityui`, `facility`) adossés à `dpep_database` (Couchbase/Flutter).

---

## 4. Stockage local, tâches de fond & notifications

### 4.1 Persistance 🧵

| Mécanisme | Détail réel |
| :--- | :--- |
| **Room** | `commerce.hkdlcommercelib.repos.database.HKDLCommerceDatabase` (`extends androidx.room.f0`, `DATABASE_NAME="HKDLCommerceDatabase"`, `BasketDao`, tables `BasketItemEntity` / `item_option_entity` / `item_option_group_entity`, migrations `HKDLAutoMigration` · `QuantityMigration` · `QuantityMigrationV2`) · `itinerary_cache.ItineraryDatabase` · `ma.das.cms.DasDatabase` · `ma.detail.cms.MADetailCMSDatabase` · `mmdp.data.di.MmdpDatabase` · `opp.dine.data.db.MobileOrderDatabase` · `support.badging.BadgeCounterDatabase` · `eservices_ui.ResortDatabase` · `locationservices` (`DisneyGeofenceDatabase`, `LocationRegionsDatabase`) · `id.android.telemetry.persistence.TelemetryDatabase` |
| **Couchbase Lite** | `ma.support.couchbase.MagicAccessCouchbaseDatabase` / `MagicAccessDocumentDatabase` · `mmdp.data.common.couchbase.MmdpCouchbaseDatabase` / `MmdpDocumentDatabase` · `dpep_database` (`DpepDatabaseFFIBridge`, `FacilityInfoDao`, `DocumentObservationManager`) exposé à **Flutter** par method-channels. ⚠️ L'import `com.couchbase.lite.internal.core.C4Constants` apparaît dans ~1 190 fichiers mais sert surtout de **constante `LogDomain.DEFAULT=""`** dans les `@Metadata` JADX (artefact de décompilation) — la dépendance Couchbase est réelle mais son usage effectif se concentre dans `ma`/`mmdp`/`dpep_database`. 🔍 |
| **SharedPreferences** | préférences/flags applicatifs (socle WDPR) |
| **AccountManager (natif)** | permission `android.permission.AUTHENTICATE_ACCOUNTS` 🧾 ; `wdpro.park.httpclient.authentication.ParkAuthenticationService` (authenticator) ; type de compte lié à l'affinité `com.disney.mdx.wdw.google` |
| **OneID Token store** | `com.disney.id.android.core.token.Token` (+ `needsRefresh$IdentitySDK_release()`) ; device grant via `RegisteredDeviceHolder` |
| **Cache HTTP** | `OkHttpClient.cache` = **5 Mo** (`HKDLRetrofitManager.okHttpClient`, `Cache(cacheDir, 5242880L)`) |

Différence vs SHDR : pas de `facilities.db` SQLite pré-embarquée ni de `TangramRoomDataBase` ; les POI/horaires
hors-ligne transitent par **Couchbase + Flutter** (`dpep_database`).

### 4.2 Tâches de fond 🧵🧾

- **WorkManager présent** (contrairement à SHDR) : `androidx.work.impl.*` complet dans le manifeste
  (`SystemJobService`, `SystemAlarmService`, `SystemForegroundService`, `DiagnosticsReceiver`). Workers
  réels : `id.android.PeriodicSCALPBundlerWorker` (rafraîchissement de config OneID SCALP),
  `locationservices.…crypto_workers.{AESCryptoWorker,RSACryptoWorker,CryptoWorker}`,
  `ma.crypto.{MACryptoWorker,MAAESCryptoWorker,MARSACryptoWorker}`, `park.monitor.LocationUpdateWorker`,
  `park.workmanager.DownLoadFileWorker`. 🧵
- **JobScheduler / Services** : `locationservices.…sync.DisneyLocationJobScheduler`,
  `DisneyUploadLocationJobScheduler`, `DisneyLocationReceiver` (GEOFENCE/LOCATION). 🧾
- `androidx.room.MultiInstanceInvalidationService` (invalidation Room multi-process). 🧾

### 4.3 Notifications push 🧵🧾

Pile **occidentale** (≠ JPush/Huawei de SHDR) :

| Composant (manifeste) | Rôle |
| :--- | :--- |
| `com.google.firebase.messaging.FirebaseMessagingService` · `FirebaseInstanceIdReceiver` | **FCM** (push) ; permissions `C2D_MESSAGE`, `com.google.android.c2dm.*` |
| `com.disney.wdpro.park.monitor.ParkLibMessagingService` | `FirebaseMessagingService` applicatif WDPR |
| `com.braze.push.BrazePushReceiver` · `BrazeBootReceiver` · `wdpro.hkdl.braze.BrazeContentCardActivity` · `wdpro.park.braze.BrazeBroadcastReceiver` | **Braze** (engagement, content cards, push) |
| `wdpro.ref_unify_messaging.ui.PushNotificationPopupActivity` · `SubscriptionListsActivity` | messagerie unifiée WDPR (abonnements) |
| `com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity` | tracking push Adobe |
| `wdpro.opp.dine.notification.OppNotificationClickedReceiver` | notifications Mobile Order |
| `wdpro.park.monitor.NotificationDismissedReceiver` · `NotificationTrampolineActivity` | cycle de vie des notifications |

---

## 5. Headers dynamiques & pile d'intercepteurs

**11 intercepteurs nommés** (code réel) répartis sur les piles **OneID** et **hkdlcore**, plus les
intercepteurs **anonymes** construits dans `HKDLRetrofitManager` et `NetworkClient`. ⚠️ **Aucune signature
`SHDR_R`/`SHDR_V`** : HKDL = **OneID Bearer** + **device-id** + **conversation-id aléatoire** + **a2sToken**.

### 5.1 Pile OneID (`com.disney.id.android.network.interceptors` & `…services`) 🧵

| Intercepteur | Header(s) posé(s) | Logique |
| :--- | :--- | :--- |
| `network/AuthorizationInterceptor` | `Authorization: BEARER <token>`, `X-Disney-Identity-Device-Token`, `Device-ID`, `x-disney-identity-device-id` | voir 5.1.a |
| `network/GraphAuthorizationInterceptor` | `Authorization` (GraphQL) | auth sur `/api/graphql/` |
| `network/OrchestrationInterceptor` | en-têtes d'orchestration / reporting | remplace les placeholders `replaceWith*` |
| `network/IdentityConfigHeaderOverrideInterceptor` | overrides de config | SCALP/site-config |
| `network/UserAgentInterceptor` · `services/UserAgentInterceptor` | `User-Agent` | UA OneID |
| `network/NetworkLoggingInterceptor` | — | log debug |
| `services/AuthorizationInterceptor` | `Authorization` (JGC) | injecte apiKey/recovery token |
| `services/GuestControllerResponseInterceptor` | — (réponse) | post-traitement JGC |
| `services/ReportingInterceptor` | `CONVERSATION-ID`, `CORRELATION-ID`, `OneID-Reporting` | corrèle les appels |

**5.1.a — `AuthorizationInterceptor.intercept()` (code réel) 🧵** :

```java
public static final String BEARER_PREFIX              = "BEARER";
public static final String DEVICE_ID_HEADER           = "Device-ID";
public static final String DEVICE_TOKEN_HEADER        = "X-Disney-Identity-Device-Token";
public static final String X_DISNEY_DEVICE_ID_HEADER  = "x-disney-identity-device-id";
public static final String HEADER_NAME_AUTHORIZATION  = "Authorization";
// chemins exemptés de device-headers :
private static final String PATH_FINISH_AUTHORIZE = "/finish-authorize";
private static final String PATH_TOKEN            = "/token";
private static final String PATH_REGISTER_DEVICE  = "/device";

// 1) sauf sur /finish-authorize et /token, si un grant device existe :
builder.addHeader(DEVICE_TOKEN_HEADER, grant.getAssertion());
builder.addHeader(DEVICE_ID_HEADER,          deviceID);
builder.addHeader(X_DISNEY_DEVICE_ID_HEADER, deviceID);
// 2) headers additionnels du SessionProvider (SIResult.Success -> Map<String,String>)
// 3) sauf requête de refresh, pose le Bearer :
String authorizationValue = "BEARER " + token.getAccessToken();   // refresh préalable si token.needsRefresh()
builder.removeHeader("Authorization"); builder.header("Authorization", authorizationValue);

// isRefreshTokenRequest = url.endsWith("/token") && request.toString().contains("refresh_token")
```

### 5.2 Pile Commerce / AR — `HKDLRetrofitManager` (intercepteurs anonymes) 🧵

`sharedBuilder()` monte un `OkHttpClient` (cache 5 Mo, `callTimeout/connect/read/write = 30 s`) et, pour
**`uds()` / `commonResource()` / `profile()`** (base = `env.getHKDLBaseUrl()` = `https://www.hongkongdisneyland.com`),
ajoute :

| Intercepteur (anonyme) | Header posé | Valeur |
| :--- | :--- | :--- |
| UA interceptor | `User-Agent` | `"<packageName>/Android/<versionName>/<MANUFACTURER MODEL>/<RELEASE>"` |
| Conversation-id interceptor | `x-disney-conversation-id` | `UUID.randomUUID()` (par requête) |
| Cache interceptor | `Cache-Control: public, max-age=604800` | si `HEADER_CACHE_LAST_UPDATED_AT` dépassé (sinon retiré) |
| `HttpLoggingInterceptor` | — | niveau **HEADERS** |
| Header A2S (par appel) | `x-disney-hkdl-a2sAccessToken` | token A2S (constante `HEADER_A2S_ACCESS_TOKEN`) |

### 5.3 Pile hkdlcore — `NetworkClient.createRequest()` (code réel) 🧵

Wrappe le client WDPR `httpclient.l` (famille `OAuthApiClient`) de façon **programmatique** :

```java
// NetworkConstant.HEADER_CONVERSATION_ID = "x-disney-conversation-id"
l.d<T> b = builder
    .t(NetworkConstant.HEADER_CONVERSATION_ID, UUID.randomUUID().toString()) // conversation-id aléatoire
    .t("Cache-Control", "no-cache")                                           // no-cache
    .q(apiTimeoutSeconds * 1000)                                              // timeout 30 s
    .w(this.userAgentHeaderInterceptor)                                       // User-Agent
    .r(AkamaiUDSErrorResponse.class).m();                                     // désérialiseur d'erreur Akamai
if (withAkamaiHeader)  b = b.o();                                             // traitement Akamai (BMP)
// headers personnalisés (filtrés non-null) ...
if (profileA2SAccessToken != null)
    b = b.t("x-disney-hkdl-a2sAccessToken", "Bearer " + profileA2SAccessToken); // A2S -> Bearer
// query params + body JSON (Gson) + décodeur (JSONObject / NullableJSONObject / PlainText)
```

- Le **jeton A2S** (`x-disney-hkdl-a2sAccessToken`), **s'il est fourni**, devient `Bearer <token>`.
  C'est le mécanisme réel du header « API key » AR : **`HKDLARConstants.API_KEY_NAME` est un NOM d'en-tête**
  (`"x-disney-hkdl-a2sAccessToken"`), **pas** un secret littéral. La valeur du jeton AR réel est notée
  **`REDACTED_A2S_TOKEN`** dans ce document (jamais publiée ; obtenue à l'exécution via OneID). 🔒
- **Anti-bot** : `AkamaiUDSErrorResponse` + traitement Akamai (`.o()`) + providers manifeste
  `com.cyberfend.cyfsecurity.*` (Akamai Bot Manager) et `com.disney.hongkongdisneyland_goo.akamai.webviewinit`. 🧾

### 5.4 Pile WDPR socle — `OAuthApiClient` 🧵

Package `com.disney.wdpro.httpclient` (`AuthenticationManager`, `OAuthAuthenticationManager`,
`DisneyAccountManager`, modèles `DisneyToken`/`PublicToken`/`AccessTokenStatus`/`TrustLevel`). Construction
de requêtes **programmatique** (pas d'annotations) ; classes à noms obfusqués (`a.java`…`z0.java`,
`BulkHttpApiClient`). C'est la base que `NetworkClient` enveloppe (§5.3).

---

## 6. Réponses négatives & codes d'erreur

Gestion réelle (depuis `hkdlcore.networks.NetworkClient.handleException()` / `request()`) 🧵 :

| Code | Traitement (code réel) | Classe d'erreur |
| :---: | :--- | :--- |
| **200** | succès → décodage Moshi/JSONObject | `HttpResult.Success` |
| **304** | non modifié | `NotModifiedError` |
| **401** | si `errorCode == ERROR_DOWNSTREAM_AUTHENTICATION_FAILED` → session expirée, sinon non-autorisé ; message localisé via `ErrorMessageHelper.localizeErrorMessage(401)` | `SessionExpiredError` / `UnauthorizedError` |
| **403** | interdit | `ForbiddenError` |
| **404** | introuvable | `NotFoundError` |
| autres (**≥400**, dont **503**) | message localisé | `GenericError` |
| exception I/O | message localisé/`localizedMessage` | `GenericError` |

- Côté **OneID**, le **401** sur une requête authentifiée déclenche un **refresh** du token
  (`token.needsRefresh$IdentitySDK_release()` → `Session.refreshTokenInStorage()`), puis re-signature
  `Authorization: BEARER <new>` par `AuthorizationInterceptor.addAuthorizationHeader()` ; une requête de
  refresh elle-même (`/token` + `refresh_token`) est exemptée pour éviter la récursion. 🧵
- Les corps d'erreur UDS sont modélisés par `AkamaiUDSErrorResponse` (+ `GenericError`, `ForbiddenError`,
  `NotFoundError`, `SessionExpiredError`, `UnauthorizedError`, `NotModifiedError` dans
  `hkdlcore.data.datasource.entity`). 🧵
- Écran `hkdlcore.views.maintenance.MaintenanceActivity` pour les indisponibilités (503/maintenance). 🧵🧾
- Preuves publiques (API §3.3) : `/uds/svc/products/` sans id → **404 `RESOURCE_NOT_FOUND`** ; `/ar-assets`
  → **403 `AccessDenied`** (XML S3). 🔍

---

## 7. Schémas DTO des API protégées

> Extraits des **classes modèles réelles** (`data class` Kotlin décompilées). Notation TS compacte.
> `?` = nullable dans le constructeur décompilé.

### 7.1 Commerce — produits (`commerce.hkdlcommercelib.models.responses`) 🧵

```ts
// Enveloppes génériques
interface BaseServiceResponse<T>     { conversationId: string; data: T }
interface BaseServiceListResponse<T> { conversationId: string; data: T[]; paging?: Paging }

// ProductResponse (Parcelable, 22 champs) — GET /uds/svc/v2/products/?productChannel=MOBILE_APP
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

> ⚠️ Écart modèle vs JSON brut : la réponse **live** observée (API §3.2) expose aussi `salesProgram`
> (int) et `resourceId` (int) à la racine de `data` ; le **modèle typé** de l'app n'en conserve que
> `productId`/`available`/`poiList` (les autres champs sont ignorés par Moshi). 🔍

### 7.2 Commerce — panier & achats 🧵

```ts
// POST /uds/svc/basket/
interface BasketCreateRequest {
  salesChannel?: string;                 // ex. "MOBILE_APP"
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

### 7.3 Profil — collectables (`hkdlprofile.profile.apimodels`) 🧵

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

GraphQL fortement typé : `GraphQuery<T>` / `GraphMutation<T>` → `OrchestrationResponse<R>`.
Paires requête/réponse réelles : `LoginMutation→LoginResponse`, `RegisterMutation→RegisterResponse`,
`GetGuestQuery→GetGuestResponse`, `UpdateGuestMutation→UpdateGuestResponse`,
`CreateConsentTokenMutation→ConsentTokenResponse`, `ExchangeLegacyTokenMutation→ExchangeLegacyTokenResponse`,
`GenerateMagicLinkMutation→GenerateMagicLinkResponse`, `RegisterDeviceMutation→RegisterIdentityDeviceResponse`,
`Redeem{Authenticated,Unauthenticated,SmsOtpForVerifyMobile}…`, `CheckAuthorizationQuery→CheckAuthorizationResponse`.
Le JGC (`GCService`) renvoie `BaseGCResponse<JsonElement>` (corps non typés → `JsonObject`/`Map`). 🔍

---

## 8. Règles métier

### 8.1 E-commerce UDS (cœur HKDL) 🧵
- **Catalogue mobile** filtré par `productChannel=MOBILE_APP` ; chaque produit porte `productType`/
  `productSubType` (dont `FOOD_AND_BEVERAGE`), `unitPrice`, `maxQtyAllowedPerOrder`, `items`,
  `poiLocationsForSales` (où acheter) et une **`signature`** reprise dans le panier (`BasketCreateProductItem.signature`)
  → chaînage d'intégrité catalogue→panier. 🧵
- **Inventaire** par `salesProgram`/`resourceId` (JSON brut) et disponibilité par **POI** + créneaux
  (`POIInventory.timeslots`), appelé avec `skipDetails=true`. 🧵🔍
- **Panier** persistant en **Room** (`BasketItemEntity`) ; les migrations `QuantityMigration(V2)` **purgent**
  `BasketItemEntity`/`item_option_entity`/`item_option_group_entity` (réinitialisation panier au changement
  de schéma). 🧵
- **Achats / fulfillment** : `my-purchase` liste les droits (`active`, `validDate`, `guests`) ; le module
  `hkdlfulfillment` gère le retrait (`FulfillmentQRCode`, `MyExperienceResponse`). 🧵
- **Membership** : `CardResponse` (carte membre) injectable dans `BasketCreateRequest.card`,
  `RemoteProfileRoleBenefitsDataSource` (bénéfices rôle). 🧵

### 8.2 Mapping facilité → produit & DPA 🧾🧵
- `res/raw/_webc_store_hkdl_mobile_facility.json` associe **40** `facilityId` (`destination=hkdl`) à des
  `productId` (23 attractions, 15 divertissements, 2 POI ; `lastUpdated 2026-09-18`). 📦
- **`ENABLE_DPA`** (`FeatureConfig` + feature-config raw) active le Disney Premier Access ; parcours
  **hybride WebView + scan QR** (`hkdlreservation`). Conditions à `…/dpa-tnc/`. 🧵🧾

### 8.3 Collectables & AR 🧵
- `collectables` = objets de collection rattachés au profil (`collectableId` + horodatages), débloqués par
  des **expériences AR Unity** (`ARWorld.frozen1stAnniversaryWithCollectible`, `magicalHeadband`,
  `kaiTakEvent`). L'AR s'authentifie par **jeton A2S** (header `x-disney-hkdl-a2sAccessToken`). 🧵

### 8.4 Services parc (WDPR) 🧵
- **Virtual Queue** (`virtualqueue`) : file virtuelle gratuite (présente ≠ SHDR).
- **DAS / Magic Access** (`ma`) : réservation d'accès adapté (`DasBookingFlowActivity`), stockage **Couchbase**.
- **Mobile Order** (`opp.dine`) : commande de restauration ; **check-in** restaurant (`dinecheckin`) et
  **hôtel** (OLCI `eservices_ui`). 🧵

### 8.5 Portefeuille & paiement 🧵🧾
- `paymentsui` (DPay, wallet, add card, barcode scanner) + **Braintree**/PopupBridge + **Google Wallet NFC** +
  **microblink BlinkCard** (OCR carte) + **UniversalCheckout**/Chase/DVIC (checkout hybride). 🧾

---

## 9. Client de référence & requêtes authentifiées

> **Aucun script fourni** (conformément à la demande). Protocole d'authentification **observé**
> (statique, non exécuté) :

- **Requête commerce publique** (catalogue/stock) : `GET` sur `https://www.hongkongdisneyland.com/uds/svc/*`
  avec `Accept: application/json`, `x-disney-conversation-id: <UUID>`, `User-Agent`
  `<pkg>/Android/<versionName>/<device>` — **pas** de jeton requis (vérifié public, API §3). 🔍
- **Requête commerce protégée** (`my-purchase`, `collectables`, AR) : ajoute le **header A2S**
  `x-disney-hkdl-a2sAccessToken: Bearer REDACTED_A2S_TOKEN` (via `NetworkClient` ou `@Header`). 🔒
- **Requête OneID** : `Authorization: BEARER REDACTED_ACCESS_TOKEN` + device headers
  (`X-Disney-Identity-Device-Token: REDACTED_ASSERTION`, `Device-ID` / `x-disney-identity-device-id`) +
  `x-disney-identity-client-id` + `CONVERSATION-ID`/`CORRELATION-ID` + `OneID-Reporting`. Refresh via
  `POST /token` (`grant_type=refresh_token`) ou `guest/refresh-auth`. 🧵🔒
- **Règles** : usage **statique uniquement** dans ce dépôt ; n'émettre une requête réelle que dans le
  respect strict des règles du programme concerné (asset en scope, hors maintenance, identification),
  jamais de scan/automatisation. **Aucun secret** n'est embarqué : jetons/clés = `REDACTED_*`, paramètres.

> ⚠️ **Secrets** : clés `AIza…`, `…NRAL`, assertions device, jeton A2S et clés privées → systématiquement
> `REDACTED_*`. `HKDLARConstants.API_KEY_NAME` n'est **pas** un secret mais un **nom d'en-tête**.

---

## 10. Correspondance concepts génériques Disney ↔ HKDL

> Accent **e-commerce UDS** + **AR Unity** ; stack **occidental** (≠ pile chinoise SHDR).

| Concept générique Disney | Équivalent HKDL | Note |
| :--- | :--- | :--- |
| Auth **Disney OneID / MyDisney** | **`com.disney.id.android`** (Bearer) : JGC `GCService` + GraphQL `OrchestrationGraphService` + OAuth2 `IdentityProviderService` | §3.1 ; **pas** de signature maison |
| En-tête d'auth | `Authorization: BEARER <token>` + `x-disney-identity-device-id` | §5.1 (≠ `SHDR_R`/`SHDR_V`) |
| Billetterie / boutique | **Commerce UDS** `hkdlcommercelib` (`/uds/svc/*`, Retrofit annoté) | §3.2, §7 |
| Premier Access / Lightning Lane | **DPA** (`ENABLE_DPA`, `hkdlreservation` hybride + QR) | §3.4, §8.2 |
| Virtual Queue | **`wdpro.virtualqueue`** (présent) | §3.6 — ≠ SHDR (absent) |
| Disability Access / accès adapté | **DAS** (`wdpro.ma.das`), Couchbase | §8.4 |
| Mobile Order (restauration) | **`wdpro.opp.dine`** + `dinecheckin` | §8.4 |
| Portefeuille / paiement | **`wdpro.paymentsui`** + Braintree + Google Wallet + BlinkCard | §8.5 |
| Collection numérique | **Collectables** (`uds/svc/collectables/`) + AR | §3.3, §8.3 |
| AR | **Unity** + **Vuforia** + **ARCore** (`hkdlar`, `HKDLARHttpAPI`) | §3.5 — ≠ SHDR (Zootopia/Glimmer) |
| Cartographie | **Google Maps** + **Baidu** (les deux) | manifeste 🧾 |
| Push | **FCM** + **Braze** + Adobe Messaging + `ref_unify_messaging` | §4.3 — ≠ SHDR (JPush/Huawei) |
| Analytics / APM | **Adobe Experience Platform** + NewRelic + Contentsquare + Heap + Salesforce SMI | ≠ SHDR (SensorsData/TingYun) |
| Anti-bot / gateway | **Akamai BMP** (`cyfsecurity`, `AkamaiUDSErrorResponse`) | §5.3 — ≠ SHDR (TigerTally) |
| UI dynamique serveur | **Flutter** (`dpep_*`) + WebViews **RAHybrid** | §1 — ≠ SHDR (Tangram/Glimmer) |
| Stockage hors-ligne | **Couchbase Lite** (`ma`/`mmdp`/`dpep_database`) + Room | §4.1 — ≠ SHDR (SQLite `facilities.db`) |

---

> 📎 **Provenance** : code décompilé `com.disney.*` (**7 653** classes, worktree `reverse/hkdl-full-export`),
> croisé avec `HKDL_API_SPEC.md`, `res/raw/*` 📦 et le manifeste binaire décodé 🧾. **Statique** — aucun
> appel réseau émis depuis ce document. Marqueurs : 🧵 décompilé · 📦 config · 🧾 ressources/manifeste ·
> 🔍 inféré · 🔒 secret redacté.
> **À compléter par capture runtime** : corps JSON non typés (`GCService` → `JsonObject`, AR → `Object`),
> valeurs d'inventaire `salesProgram`/`resourceId`, schémas `ProductDetail`/`Item`/`POIShowtime` complets,
> et endpoints DPA/réservation servis dans les WebViews hybrides.
