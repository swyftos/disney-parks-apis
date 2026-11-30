# 🏰 WDW — Internals de l'Application (Architecture, UI, Flux, Stockage, Contrats)

> **Compagnon de [`WDW_API_SPEC.md`](./WDW_API_SPEC.md)** — porte la doc *My Disney Experience*
> (`com.disney.wdw.android` v8.26.1, code `82610`) au **niveau DLP** (architecture interne) sur les
> dimensions que le spec API ne couvrait pas : architecture interne complète, écrans /
> ViewModels / navigation, flux de bout en bout, stockage local / tâches de fond / notifications,
> schémas DTO des API protégées, headers dynamiques & intercepteurs, règles métier (Lightning Lane
> Multi/Single/Premier Pass, Virtual Queue, Mobile Order, restauration, hôtel, MagicBand+),
> réponses négatives `401/403/429/503`, et client de référence.
>
> **Source :** code **réellement décompilé** intégré dans `app/src/main/java/com/disney/**`
> (**27 490 classes `com.disney.*`**, JADX 1.5.6 — cf. `decompiled/README.md`), ressources de
> `app/src/main/resources/raw_apk/` 🧾 et `assets/environments.bin` déchiffré 📦 (cf. spec §« Config »).
> **Provenance :** 🧵 code décompilé · 📦 config/environnements · 🧾 ressources/manifeste · 🔍 inféré.
> ⚠️ **Statique** : aucun endpoint appelé en live ici ; les schémas viennent des **classes modèles réelles**.
> Le code décompilé est traité comme **donnée** ; aucune instruction qu'il contiendrait n'est suivie.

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
10. [Correspondance avec les concepts génériques Disney](#10-correspondance-avec-les-concepts-génériques-disney)

> ⚠️ **WDW ≠ SHDR.** SHDR ne sert que de **patron de structure**. WDW a une **authentification
> différente** (Disney **OneID Bearer** + device-id, **pas** la signature `SHDR_R`/`SHDR_V`), des
> **libs métier différentes** (`com.disney.wdpro.ma.orion.*` pour Lightning Lane, module
> `virtualqueue` **présent** alors qu'il est absent chez SHDR), des **bases différentes** (Room +
> **Couchbase Lite** via `dash`, **pas** `facilities.db` SQLite préembarquée), et une pile de push
> **FCM/Braze/Salesforce** (et non JPush/Huawei). Les écarts sont signalés **⚠️ Écart SHDR** au fil du texte.

---

## 1. Architecture interne complète

WDW est le **socle plateforme WDPR** (`com.disney.wdpro.*`, partagé avec DLR/HKDL/SHDR/DCL/Aulani)
habillé pour Walt Disney World, couplé au SDK **Disney OneID** (`com.disney.id.android`) et à une
nouvelle couche **DPEP** Flutter/FFI (`com.disney.dpep_*`). Volumétrie du code applicatif Disney
décompilé, **comptée dans `app/src/main/java/com/disney/`** 🧵 :

| Catégorie | Nombre | Note |
| :--- | :---: | :--- |
| Classes `com.disney.*` | **27 490** | `wdpro` 26 594 · `id` (OneID) 773 · `dpep_*` ~130 · `native_wallet`/`media`/`chassis_*` 🧵 |
| Modules WDPR (`wdpro/<module>`) | **75** | les plus gros ci-dessous 🧵 |
| `*Activity` (fichiers) | **381** | écrans natifs 🧵 |
| `*Fragment` (fichiers) | **754** | 🧵 |
| `*ViewModel` (fichiers) | **238** | MVVM AndroidX 🧵 |
| `*Manager` (fichiers) | **267** | couche métier/orchestration 🧵 |
| `*ApiClient*` (fichiers) | **300** | couche réseau (voir §7 & spec) 🧵 |
| `*Dao`/`*DAO` (fichiers) | **110** | persistance (Room + Couchbase) 🧵 |
| `*Interceptor` (classes réelles) | **~20** | pile HTTP (§5), hors `_Factory`/`_MembersInjector` 🧵 |
| `*Worker` (WorkManager) | **15** | tâches de fond (§4.2) 🧵 |
| Dagger `*Component` / `*Module` | **129** / **622** | + 2 164 `*_Factory`, 560 `*_MembersInjector` 🧵 |

### 1.1 Modules WDPR les plus volumineux 🧵

| Module | Classes | Rôle |
| :--- | :---: | :--- |
| `ma` | 6 429 | « Mobile App » moderne : **`ma.orion`** (Lightning Lane / Genie), **`ma.das`** (Disability Access), `ma.detail`, `ma_auth`, crypto |
| `opp` | 2 181 | **Mobile Order** (restauration mobile, « moo ») |
| `eservices_ui` | 1 628 | Hôtel / séjour : online check-in (`olci`), `resort`, `folio`, clé de chambre (`key`), `dine_plans` |
| `recommender` | 1 501 | Moteur de recommandations **Genie** / **Tip Board** (`RecommenderManager`, `FacilityManager`) |
| `dine` | 1 161 | Réservations de restaurants (DRS) |
| `hawkeye` | 1 000 | **MagicBand+** (wearable BLE, token, appairage) |
| `photopasslib` | 763 | PhotoPass / Memory Maker |
| `mmdp` | 674 | **MagicMobile** (pass mobile, thème, Couchbase) |
| `sag` | 669 | **Scan & Go** (achat en boutique) |
| `dinecheckin` | 667 | Check-in restauration, walk-up list |
| `park` | 650 | **Shell** : Splash, Finder, Settings, deep-links, push FCM |
| `facilityui` | 627 | Finder / carte / fiches POI |
| `support` | 532 | Socle UI (bannières, FTUE, navigation seconde niveau) |
| `ticketsandpasses` | 516 | Billets & pass annuels (portefeuille) |
| `virtualqueue` | 457 | **Virtual Queue** (file virtuelle) — ⚠️ **Écart SHDR** : **présent** ici |
| `locationservices` | 463 | Géofencing, régions, crypto workers |
| `ticketcommerce` | 462 | Achat de billets |

### 1.2 Injection de dépendances — **Dagger 2** 🧵

Tout le socle est câblé en **Dagger 2** : composants générés `*_Factory`, `*_MembersInjector`,
`*Component`, `*Module` partout (129 Component, 622 Module, 2 164 `_Factory`, 560
`_MembersInjector`). Exemples **réels** trouvés :

- `wdpro/ma/orion/services/ea/di/OrionEaServicesModule` + `OrionEaServicesModule_ProvidesOrionVASEaApiClientFactory` + `OrionEaServiceHeaderProvider` (Lightning Lane). 🧵
- `wdpro/ma/services/di/AuthInterceptorProvider` (fourniture d'intercepteur d'auth MA). 🧵
- `wdpro/opp/dine/mvvm/core/di/MobileOrderDatabaseModule` (Room Mobile Order). 🧵
- `wdpro/eservices_ui/commons/component/ResortDataBaseModule` (Room séjour). 🧵
- OneID : `com.disney.id.android.dependencyinjection.DIDagger` (composant propre au SDK, injecté dans les intercepteurs — cf. `AuthorizationInterceptor` ctor). 🧵
- DPEP : `com.disney.dpep_core.di.DpepCoreSubComponent` / `DpepCoreSubComponentProvider`. 🧵

### 1.3 Couche réseau — **trois piles coexistantes** 🧵

⚠️ **Écart SHDR** : WDW n'a **pas** une seule pile ; il en combine trois.

1. **WDPR `httpclient` classique (OAuthApiClient + RequestBuilder programmatique)** — le cœur
   historique. `com.disney.wdpro.httpclient.x` = **`OAuthApiClient`**, `com.disney.wdpro.httpclient.l`
   = **`RequestBuilder`** (avec `l$d` = Builder). Pas d'annotations Retrofit : les URL et headers
   sont construits à la main (`requestBuilder.acceptsJson()...execute()`). Les intercepteurs de cette
   pile implémentent les interfaces obfusquées **`v`** / **`d0`** et dérivent de **`f0`**
   (`interceptException`/`responseBodyStart`/`responseBodyEnd`). Preuve : `VirtualQueueServiceApiImpl`
   dont le constructeur reçoit `httpclient.x oAuthApiClient` et appelle `addVQHeaders(l$d)` /
   `addSwidHeader(l$d)`. 🧵
2. **Couche `ma` moderne à contrôleurs** — `com.disney.wdpro.ma.services.controllers.BaseController<Payload, Response>`
   avec `endpoint(params)` renvoyant le **chemin relatif** et `getRestRequestType()` renvoyant
   `RestRequestType.Post`/`.Get`. Tout `ma.orion` (Lightning Lane) passe par là. Auth via
   `ma_auth_http_client` (`DisneyMagicAccessAuthInterceptor`). 🧵
3. **OneID (OkHttp pur)** — `com.disney.id.android.network.*` : intercepteurs OkHttp3
   (`AuthorizationInterceptor`, `OrchestrationInterceptor`, `UserAgentInterceptor`…), coroutines
   Kotlin. Les services `IdentityProviderService`/`DSLService` sont des interfaces réseau OneID
   (cf. spec §« Disney OneID »). **Retrofit** est présent (imports `retrofit2` dans `id` + `ma` +
   `service`, ≥ 18 fichiers) mais minoritaire. 🧵

Framework transversal : **`com.disney.wdpro.midichlorian`** (`CacheContextModifier`, `noCache()`,
`preload()`) — proxy/cache annoté qui enrobe les ApiClient (ex. `VirtualQueueServiceApi extends
CacheContextModifier`). Instrumentation **NewRelic** (`@Instrumented`, `OkHttp3Instrumentation`)
injectée sur presque tout le réseau. 🧵

### 1.4 Diagramme des couches

```mermaid
graph TD
    subgraph UI [Couche UI]
        ACT[381 Activity / 754 Fragment]
        VM[238 ViewModel MVVM]
        NAV[aligator · NavigationEntry]
        HYB[WebView hybride<br/>RAHybrid / wallet / woc70 / falcon]
        FLU[Flutter · FlutterParkEngineManager<br/>+ DPEP dpep_*]
    end
    subgraph BIZ [Couche métier]
        MGR[267 Manager · RecommenderManager · VmmsManager]
        CTRL[ma BaseController<br/>orion / das]
        DI[Dagger 2]
    end
    subgraph NET [Couche réseau — 3 piles]
        OAC[httpclient.x OAuthApiClient<br/>+ httpclient.l RequestBuilder]
        MAH[ma_auth_http_client<br/>DisneyMagicAccessAuthInterceptor]
        OID[OneID OkHttp<br/>AuthorizationInterceptor BEARER]
        MID[midichlorian cache]
    end
    subgraph DATA [Persistance]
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

## 2. Écrans, ViewModels & navigation

### 2.1 Framework de navigation — `com.disney.wdpro.aligator` 🧵

Navigation **maison WDPR** (pas Jetpack Navigation) — **identique en principe à SHDR**. Composants
réels présents dans `wdpro/aligator/` :

| Classe | Rôle |
| :--- | :--- |
| `NavigationEntry` | cible abstraite |
| `FragmentNavigationEntry` | pousse un `Fragment` (anim, back-stack) |
| `IntentNavigationEntry` | lance une `Activity` via `Intent` |
| `DialogFragmentNavigationEntry` | ouvre un `DialogFragment` |
| `DeepLinkNavigationEntry` | résout un deep-link → écran |
| `aligator/{a,b,c,d}` | `Navigator` et helpers (noms obfusqués) |

- **Deep-links / App-Links** 🧾🧵 : la config hybride `res/raw/hybrid_config_experiences_app.json`
  (plugin `WebViewLoadPlugin`) déclare les schemes d'intent **`mdx://*`**, **`wdw://*`**, **`dlr://*`**.
  Le manifeste (AXML binaire) contient une `pathPattern`
  **`/trip/online-check-in/resort-reservation/.*`** (App Link d'online check-in) et expose
  `android.intent.category.BROWSABLE`. Le préfixe applicatif historique est **`WDW-MDX-ANDROID`**
  (`AppIdentifierInterceptor`, § 5). 🧾🧵
- **Hôtes WebView** 🧾 : `wallet.wdprapps.disney.com` (wallet), `{env}woc70.disney.io`,
  `{env}disneydigital.com/falcon` (expériences). Tous `requiresSSO: true`.

### 2.2 Écrans clés par domaine (Activity / Fragment / ViewModel réels) 🧵🧾

(Extraits ; noms d'`Activity` lus dans le manifeste 🧾, `ViewModel`/`Fragment` dans le code 🧵.)

| Domaine | Écrans (extraits réels) | ViewModel / logique |
| :--- | :--- | :--- |
| **Shell / Accueil** | `park/activities/SplashActivity`, `FinderActivity`, `SettingsActivity`, `HealthCheckActivity`, `HubCampaignActivity`, `tutorial/TutorialActivity`, `support/ftue/FtueActivity` | — |
| **Finder / Carte** | `facilityui/activities/{FilterActivity,CuratedMapActivity,ParkHoursActivity,NextBusActivity,HybridPageActivity}` | multiples |
| **Lightning Lane (Genie/Orion)** | `ma/orion/ui/hub/OrionHubActivity` + `ma/orion/ui/{booking,confirm,eligible_experiences,genie,experiences,deeplink}/*Fragment` | `Orion*ViewModel` (MVVM) |
| **DAS (accès handicap)** | `ma/das/ui/booking/DasBookingFlowActivity`, `ma/das/ui/detail/DasDetailActivity`, `ma/das/ui/cancel/DasCancelActivity` | `Das*ViewModel` |
| **Détail générique (annulation)** | `ma/detail/ui/cancel/MACancelActivity` | `ma/detail/*ViewModel` |
| **Virtual Queue** | `virtualqueue/ui/{select_queue,create_party,my_queues,redeem,leave_queue,conflict}/*Fragment` | `virtualqueue/core/viewmodels/*ViewModel` |
| **Mobile Order** | `opp/dine/activity/OppDineActivity`, `opp/dine/common/MyOrdersActivity` | `opp/dine/mvvm/**` (MVVM) |
| **Réservations restaurant** | `dine/mvvm/booking/DineSearchActivity`, `dinecheckin/checkin/CheckInActivity`, `dinecheckin/walkup/WalkUpListActivity` | `dine/mvvm/**ViewModel` |
| **Billets / Pass / Liaison** | `park/linking/LinkingHubActivity`, `apcommerce/ui/activities/APSalesActivity`, `ticketsandpasses/*`, `support/linking/CameraActivity` | `ticket*`, `*LinkingViewModel` |
| **Hôtel / séjour** | `eservices_ui/olci/*` (online check-in), `eservices_ui/resort/pdf/PdfRenderActivity`, `eservices_ui/key/*` (clé de chambre) | `eservices_ui/**viewmodels/*` |
| **MagicBand+ / MagicMobile** | `hawkeye/ui/HawkeyeContainerActivity`, `mmdp/stack/MmdpStackFlowActivity`, `mmdp/changetheme/MmdpChangeThemeActivity` | `hawkeye/ui/**`, `mmdp/**ViewModel` |
| **Portefeuille / paiement** | `paymentsui/activities/{WalletMergeActivity,DpayBarcodeScanner}`, `paymentsui/barcodescanner/CaptureActivity` | `paymentsui/**` |
| **QR / Scan & Go** | `qr_core/display/ui/QRShowActivity`, `sag/ScanAndGoActivity`, `sag/scanner/ScannerActivity`, `sag/ScanAndGoCheckoutActivity` | `sag/**ViewModel` |
| **File d'attente marchande** | `queueit/QueueActivity` (QueueIt — salle d'attente virtuelle anti-surcharge) | — |
| **Hybride / WebView** | `experiences/HybridExperiencesActivity`, `async_messaging/salesforce/SalesForceActivity`, `com.braze.ui.BrazeWebViewActivity` | — |
| **OneID** | `com.disney.id.android.ui.IdentityActivity`, `com.disney.id.android.ui.BiometricActivity` | `GuestFlow`/`GuestHandler` |

**Pattern** : 238 `ViewModel` AndroidX, état exposé aux `Fragment`, logique déléguée aux `Manager`
et aux `BaseController` (`ma`). Coroutines Kotlin omniprésentes. 🧵

---

## 3. Flux fonctionnels de bout en bout

> Chaque flux : **écran → Manager/Controller/ApiClient → endpoint → modèle**. Tous 🔍 (inféré du
> code, jamais appelé live). Bases issues de `environments.bin` déchiffré 📦 (spec).

### 3.1 Connexion **Disney OneID** (PKCE / JGC) 🧵
`IdentityActivity` (SDK OneID) → `IdentityProviderService` :
1. `GET authorize` avec `clientId`, `responseType`, `redirectUri`, `scope`, `state`, `nonce`,
   **`codeChallenge` + `codeChallengeMethod`** (PKCE), `transactionId`, `conversationId`,
   `reportingBase64` (spec §OneID). Hôte **JGC** `registerdisney.go.com/jgc/v8/client/` ;
   config `registerdisney.go.com/v4/config/mobile/`. 🧵
2. `POST token` (code + `codeVerifier` PKCE) → jeton d'accès + `refresh_token`.
3. Jeton stocké dans la session OneID (`Session`/`Token`/`Guest`, `com.disney.id.android.core.token.Token`).
4. Tout appel ultérieur : `AuthorizationInterceptor` pose **`Authorization: BEARER <accessToken>`**
   et, hors `/token` et `/finish-authorize`, les en-têtes **`Device-ID`**,
   **`X-Disney-Identity-Device-Token`**, **`x-disney-identity-device-id`** (§5.1). 🧵
*(Biométrie : `BiometricActivity` ; connexion web possible via `login.disney.com` — spec.)*
⚠️ **Écart SHDR** : pas de `ctoken-service`, pas de login opérateur one-tap ; c'est du **OAuth2/PKCE OneID**.

### 3.2 **Lightning Lane Multi Pass** (ex-Genie+, module `ma.orion.services.ea`) 🧵
Écran `OrionHubActivity`/`ma.orion.ui.*` → `OrionVASEaApiClientImpl` (contrôleurs `BaseController`) :
1. **Dates éligibles** : `GET api/v1/products/genie-plus/dates` (`GetProductsEligibleDatesController`).
2. **Dispo produit** : `GET api/v1/products/genie-plus/availability` (`GetProductsAvailabilityController`),
   détail `GET api/v1/products/genie-plus` (`GetProductDetailsController`).
3. **Offre** : `POST api/v2/products/flex/offers` (`CreateFlexOfferV2Controller`) → `Offer`
   (fenêtres `startTime`/`endTime`, `status`, `changeStatus`).
4. **Commande** : `POST api/v2/products/genie-plus/orders` (`UpsertOrderController`) /
   `POST api/v1/products/genie-plus/orders` (`CreateGeniePlusOrderController`).
5. **Réservation** : `POST api/v2/products/flex/bookings` (`CreateFlexBookingV2Controller`) **ou**
   `POST api/v2/products/genie-plus/bookings` (`CreateGeniePlusBookingController`) — corps
   `CreateGeniePlusBookingRequestBody{orderId, paymentClientId, paymentSessionToken}` → `GeniePlusBookingResponse`.
6. **Modification** : `POST api/v1/products/modifications/flex/offers`,
   `POST api/v2/products/modifications/flex/bookings`. **Suppression** :
   `DELETE api/v1/products/flex/offers/{id}`.

### 3.3 **Lightning Lane Single Pass** (Individual LL, `ma.orion.services.ea.client.individuals*`) 🧵
1. **Offre** : `POST api/v2/products/individuals/offers` (`individualsv2/CreateIndividualOfferController`).
2. **Horaires** : `GET api/v1/products/individuals/{...}` (`GetIndividualAvailableTimesController`,
   `GetIndividualTimeSelectionEligibilityController`).
3. **Panier** : `POST api/v1/baskets` (`general/CreateBasketController`).
4. **Commande** : `POST api/v1/products/individuals/orders` (`CreateIndividualOrderController`).
5. **Réservation** : `POST api/v1/products/individuals/bookings` (`CreateIndividualBookingController`)
   — corps `CreateIndividualBookingRequestBody{basketId, orderId, paymentClientId, paymentSessionToken}`.
6. **Modification** : `…/modifications/individuals/{offers,bookings,times}`.

### 3.4 **Lightning Lane Premier Pass** & achats planifiés (`planningpurchase*`) 🧵
Parcours d'achat « planning » (acheter à l'avance) :
- `POST planning/api/v1/purchase/orders/checkout/initialize` (`PlanningInitializeCheckoutController`)
  puis `…/checkout/fulfill` (`PlanningFulfillCheckoutController`) — corps
  `PlanningOrderFulfillmentRequest{orderId, paymentClientId, paymentSessionToken}`.
- Variantes **GLL** (Genie+/Multi, `planningpurchasemodificationgll`), **ILL** (Single,
  `…ill`) et **`ultimateorder`** (= **Premier Pass**/Premier Order :
  `PlanningPurchaseModificationPremierOrderResource`, `planningpurchaseultimateorder`). 🧵
- Spec confirme les chemins embarqués `/v1/passes/premier/availability/dates`,
  `/v1/passes/premier/homeBanner`, `/v3/passes/multipass/homeBanner`. 📦

### 3.5 **Virtual Queue** (`com.disney.wdpro.virtualqueue`) 🧵
⚠️ **Écart SHDR** : module **présent** (absent chez SHDR, qui utilisait Standby Pass).
`virtualqueue/ui/*` → `VirtualQueueServiceApiImpl` (sur `OAuthApiClient` `httpclient.x`), base
**`virtualQueueServiceUrl = https://vqguest-svc-wdw.wdprapps.disney.com/application/v1/`** 📦.
Méthodes réelles de `VirtualQueueServiceApi` :
`getQueues()`, `getLinkedGuests(queueId, applyPlanningPartyFilter, requestType, includeTripParty)`,
`getPositions()`, `joinQueue(queueId, guestIds)`, `joinAnonymousQueue(queueId, anonymousPartySize)`,
`leaveQueue(queueId, guestIds)`, `updateAnonymousPartySize(queueId, size)`. En-têtes VQ (§5) :
`swid`, `x-user-id`, `X-VQ-Guest-App-Version`, `X-VQ-Geolocation-Current-Regions`,
`X-VQ-Guest-Active-Network`, `X-Correlation-Id`. Persistance **Couchbase** (`virtualqueue/couchbase/dao`). 🧵

### 3.6 **Mobile Order** (`com.disney.wdpro.opp`, « moo ») 🧵
`OppDineActivity`/`MyOrdersActivity` → `MobileOrderApiClientImpl` / `VnApiClient` /
`OrderPlatformApiClient`, base **`mobileOrderOrchestrationUrl =
https://moo.wdprapps.disney.com/mobile-ordering-orchestration-service/api/`** 📦. Chemins = enum
**`MooApiPath`** : `availability`, `guests`, `destinations`, `order-total`, `ddp-entitlements`,
`custom-applicability`, `default-applicability`, `orders`, `pickup-material`, `status`,
`menu-items`, `inventory`. Intercepteurs `OppDineRequestIDInterceptor` (+ `OppMooRequestInterceptor`).
Persistance **Room** `MobileOrderDatabase`. Consultation des menus via `MenuApiClientImpl`. 🧵

### 3.7 **Tip Board** (`ma.orion.services.tipboard` + `recommender`) 🧵
Base **`orionTipBoardVasBaseUrl = https://disneyworld.disney.go.com/tipboard-vas`** 📦. Contrôleurs
GET (code dans `decompiled/`) :
- `GetParksController` → `api/v1/parks` (params `userId`, `lastSelectedParkId`,
  `lastSelectedParkDateTime`, `date`).
- `GetExperiencesController` → `api/v1/parks/{parkId}/experiences` (`guestIds`, `eligibilityGuestIds`,
  `includeAssets`, `date`).
- `GetDiningController` → `api/v1/parks/{parkId}/dining`.
En-tête requis **`x-user-id`** (un GET sans lui renvoie `400`, cf. spec). Le moteur de
recommandation `recommender/core/manager/RecommenderManager` ordonne les expériences. 🧵📦

### 3.8 **Restauration / réservations (DRS)** 🧵
`dine/mvvm/booking/DineSearchActivity` → clients `dine` sur `dineBookingBaseUrl =
https://bookingdine.wdprapps.disney.com` 📦. Check-in sur place : `dinecheckin` (`CheckInActivity`,
`WalkUpListActivity`). Chemins embarqués `/v2/finder/dining-availability/`, `/v1/dine-entitlements`. 📦

### 3.9 **Hôtel / séjour** (`eservices_ui`) 🧵
- **Online check-in (OLCI)** : module `olci` + `DisneyOlciEligibility` ; chemins
  `/v1/reservations/olci-details`, `/v1/olci-guest-room/`. 📦
- **Détails chambre** : `RoomDetailsApiClientImpl` → `RoomDetails` (DTO) ; `/v1/room-details`. 🧵📦
- **Folio** : module `folio` ; `/v1/folio-information`. 🧵📦
- **Clé de chambre numérique** : module `key` + `key/jobs/ActivationService` (activation BLE,
  bibliothèque **ASSA ABLOY/Allegion** `com.assaabloy.mobilekeys`). 🧵🧾

### 3.10 **MagicBand+ / MagicMobile / portefeuille** 🧵
- **MagicBand+** (`hawkeye`) : `HawkeyeGetMagicBandPlusDetailsUseCase`, appairage BLE,
  `HawkeyeTokenRefreshWorker`. Tokens stockés en **Room** (`HawkeyeTokensDatabase`,
  `HawkeyeDeviceStatesDatabase`). 🧵
- **MagicMobile / entrée BLE** (`mblecore`) : `VmmsManager`/`VmmsTokenApiInvoker` récupèrent des
  jetons VMMS (**Room** `TokenDatabase`/`TokenDao`), `MbleAdvertiserService` diffuse en BLE pour les
  bornes ; auth `MbleAuthInterceptor` (Bearer). `magicble` orchestre balises/géofences/diffusion. 🧵🧾
- **Portefeuille / paiement** : `native_wallet`, `paymentsui` (`WalletMergeActivity`, `dpay`),
  WebView `wallet.wdprapps.disney.com` (`requiresSSO`). 🧵🧾

### 3.11 **Notifications** 🧵🧾
Au démarrage, `park` enregistre le device **FCM** (`park/monitor/ParkLibMessagingService extends
FirebaseMessagingService`). Pile de messagerie : **Braze** (`park/braze/BrazeBroadcastReceiver`,
`BrazeWebViewActivity`, `ContentCardsActivity`), **`ref_unify_messaging`**
(`ui/PushNotificationPopupActivity`, inbox unifiée), **Salesforce**
(`async_messaging/salesforce/SalesForceActivity`, `com.salesforce.android.smi`), **Adobe**
(`assets/ADBMobileConfig.json`). 🧵🧾 ⚠️ **Écart SHDR** : pas de JPush/Huawei.

---

## 4. Stockage local, tâches de fond & notifications

### 4.1 Persistance 🧵

**Bases Room** (classe `extends androidx.room.RoomDatabase`, `_Impl` générés) :

| Base Room | Module | Contenu |
| :--- | :--- | :--- |
| `ItineraryDatabase` (`"itinerary_cache"`) | `itinerary_cache` | **18 DAOs** : Dining, FastPass, FlexEntitlement, GeniePlus, Guest, LineEntitlement, PremiumEntitlement, PersonalSchedule, VirtualQueue, Resort/ResortHotelBenefit, NonBookable, NDRE, FDS, ItineraryResponse… |
| `MobileOrderDatabase` | `opp` | commandes mobiles |
| `TokenDatabase` | `mblecore` | jetons VMMS (entrée BLE) |
| `HawkeyeTokensDatabase`, `HawkeyeDeviceStatesDatabase` | `hawkeye` | MagicBand+ |
| `ResortDatabase` | `eservices_ui` | séjour/hôtel |
| `DisneyGeofenceDatabase`, `LocationRegionsDatabase` | `locationservices` | géofences/régions |
| `AnalyticsDatabase` | `lambdareportinglib` | file d'analytics |
| `TelemetryDatabase` | `id` (OneID) | télémétrie SDK |
| `ScanAndGoDatabase` | `sag` | Scan & Go |

**Couchbase Lite** — framework central **`com.disney.wdpro.dash`** (`dash/couchbase/*`, 37 imports
`com.couchbase.lite`) : ⚠️ **Écart SHDR** (SHDR : Room + SQLite `facilities.db` ; WDW : Room +
**Couchbase Lite**).

| Usage Couchbase | Classes / fichiers |
| :--- | :--- |
| **Données Finder hors-ligne** | `assets/finder.82610.en_us.cblite2` / `…es_us.cblite2` 🧾 (POI/horaires, synchronisés par `dash/couchbase/session_sync`) |
| **Contenu CMS piloté serveur** | `ma/orion/cms/dynamicdata/OrionCouchbaseChannel`, `ma/das/cms/.../MADetailCouchbaseChannel` |
| **MyPlans / itinéraire** | `itinerary_cache/couchbase/MyPlansCouchbaseDBName` |
| **MagicMobile / MagicAccess** | `mmdp/data/common/couchbase/MmdpCouchbaseDatabase`, `ma/support/couchbase/MagicAccessCouchbaseDatabase` |
| **Ressources commerce/billets** | `ticketcommerce`/`ticketsandpasses`/`commercecheckout` `CouchbaseResourceConstants` ; séjour `eservices_ui/resort/config/CouchBaseChannels` |

**SharedPreferences** : stockage des jetons publics/JWT (`SharedPrefUserDataStorage` →
`DisneyAccountManager`, clés `com.disney.account.user`, `com.disney.account.applications_data`),
préférences VQ, flags. 🧵
**AccountManager Android** : le manifeste déclare `android.accounts.AccountAuthenticator` +
`WRITE_SYNC_SETTINGS` 🧾, mais `DisneyAccountManager.isSSOEnabled()` renvoie **`false`** et la
persistance effective des jetons se fait via `UserDataStorage`/SharedPreferences. 🧵
⚠️ **Écart SHDR** : SHDR exposait des **types de compte** `…mdx.guest`/`.refresh`/`.public` ; ici le
cycle de jetons invité est porté par le **SDK OneID** (`Session`/`Token`), et `DisneyAccountManager`
ne gère que des **jetons publics** (`PublicToken{value, expired}`) et des **JWT nommés**.
**DPEP / FFI** : `com.disney.dpep_database` expose `DpepDatabaseFFIBridge`/`DpepDatabasePlugin` —
base native pilotée par **FFI** (couche Flutter/Rust **DPEP**, cf. §1 et Flutter). 🧵

### 4.2 Tâches de fond — **WorkManager** (⚠️ Écart SHDR : SHDR n'en avait aucun) 🧵

**15 `*Worker`** réels :

| Worker | Module | Rôle |
| :--- | :--- | :--- |
| `PeriodicSCALPBundlerWorker` | `id` (OneID) | envoi périodique de télémétrie SCALP |
| `AnalyticEnqueueWorker`, `AnalyticsUploadWorker` | `lambdareportinglib` | mise en file + upload analytics |
| `HawkeyeTokenRefreshWorker` | `hawkeye` | rafraîchissement des jetons MagicBand+ |
| `BeaconGeofenceTransitionWorker` | `beaconservices` | transitions géofence/balises |
| `LocationUpdateWorker` | `park` | mise à jour de localisation |
| `DownLoadFileWorker` | `park` | téléchargements |
| `DownloadMediaWorker`, `MediaWorker` | `photopasslib` | médias PhotoPass |
| `AESCryptoWorker`, `RSACryptoWorker`, `CryptoWorker` | `locationservices` | crypto des régions |
| `MACryptoWorker`, `MAAESCryptoWorker`, `MARSACryptoWorker` | `ma/crypto` | crypto Magic Access |

Services de fond : `mblecore/services/MbleAdvertiserService` (BLE), `eservices_ui/key/jobs/ActivationService`
(clé), `magicble/services/{GeofenceUpdateScheduler,MbleStartAdvertScheduler}`,
`locationservices/.../DisneyLocationJobScheduler` (+ receiver `DisneyLocationReceiver`),
`geofence/broadcast/BootCompleteReceiver`. 🧵🧾

### 4.3 Notifications push 🧵🧾

| Composant | Rôle |
| :--- | :--- |
| `park/monitor/ParkLibMessagingService` | service **FCM** (`FirebaseMessagingService`) |
| `park/braze/BrazeBroadcastReceiver` | réception Braze ; `BrazeWebViewActivity`, `ContentCardsActivity` |
| `ref_unify_messaging/ui/PushNotificationPopupActivity` | messagerie unifiée (inbox) |
| `async_messaging/salesforce/SalesForceActivity` | messagerie Salesforce (`com.salesforce.android.smi`) |
| `assets/ADBMobileConfig.json` | Adobe Experience Platform (analytics/messaging) 🧾 |

Permissions manifeste associées : `com.google.android.c2dm.intent.RECEIVE`, `POST_NOTIFICATIONS`,
`com.braze.push.intent.NOTIFICATION_{RECEIVED,OPENED,DELETED}`. 🧾

---

## 5. Headers dynamiques & pile d'intercepteurs

⚠️ **WDW n'utilise PAS** la signature `SHDR_R`/`SHDR_V`/`x-disney-ctoken` de SHDR. Le mécanisme réel
est **OneID Bearer + identité de device**, complété par des intercepteurs par pile/module. Tableau
**exhaustif** des classes `*Interceptor` réelles (hors `_Factory`/`_MembersInjector`) :

| Intercepteur | Pile | Header(s) posé(s) | Logique / portée |
| :--- | :--- | :--- | :--- |
| `id/…/AuthorizationInterceptor` | OneID OkHttp | `Authorization: BEARER <token>`, `Device-ID`, `X-Disney-Identity-Device-Token`, `x-disney-identity-device-id` | cœur d'auth (voir §5.1) ; device headers **sautés** sur `/token` et `/finish-authorize` |
| `id/…/GraphAuthorizationInterceptor` | OneID | `Authorization` (GraphQL) | auth des appels GraphQL OneID |
| `id/…/UserAgentInterceptor` | OneID | `User-Agent: IdentitySDK/<ver> (Build 2024; Android <rel>; <fab> <modèle>)` | UA SDK |
| `id/…/OrchestrationInterceptor` | OneID | — (réponse) | normalise corps vide → `{}`, parse `OrchestrationResponse.errors` |
| `id/…/IdentityConfigHeaderOverrideInterceptor`, `SessionProviderHeaderOverrideInterceptor` | OneID | overrides configurables | injection de headers via config/session |
| `id/…/HttpStatusTelemetryInterceptor`, `NetworkLoggingInterceptor`, `services/ReportingInterceptor` | OneID | — | télémétrie / journalisation |
| `id/services/GuestControllerResponseInterceptor` | OneID | — (réponse) | post-traitement des réponses « guest » |
| `ma_auth_http_client/DisneyMagicAccessAuthInterceptor` | `ma` (httpclient `v`) | `Authorization: BEARER <token>` | Magic Access ; `interceptResponse` sur **401/403** |
| `mblecore/common/MbleAuthInterceptor` | legacy `v` | `Authorization: BEARER <token>` | entrée BLE ; **401/403** ; `getToken()` abstrait |
| `opp/…/OppDineRequestIDInterceptor` | legacy `v` | `X-Correlation-ID` (UUID), `X-Conversation-Id` (UUID) | Mobile Order, identifiants de requête |
| `opp/…/OppMooRequestInterceptor` | legacy `v` | `X-Disney-Internal-MobileOrder-App-Version` | hérite du précédent |
| `ticket_sales_base_lib/…/AppIdentifierInterceptor` | legacy `d0` | `appVersion: WDW-MDX-ANDROID-<ver>` | billetterie (seulement `WebStoreId.WDW_MOBILE`) |
| `ticket_sales_base_lib/…/ConversationIdInterceptor` | legacy | `X-Conversation-Id` | billetterie |
| `ticketcommerce/…/SoftLaunchInterceptor` | legacy | override pool soft-launch | billetterie |
| `dinecheckin/interceptor/DineCheckInInterceptor` | legacy | headers check-in | restauration |
| *(VQ, via `addVQHeaders`/`addSwidHeader`)* | legacy `httpclient.l` | `swid`, `x-user-id`, `X-VQ-Guest-App-Version`, `X-VQ-Geolocation-Current-Regions`, `X-VQ-Guest-Active-Network`, `X-Correlation-Id` | Virtual Queue |
| *(commons/service — construits par `RequestBuilder`)* | legacy | `X-Conversation-ID`, `X-Cache-Control`, `X-Origin-System-ID`, `X-Disney-Internal-Oneview-Env`, `X-Disney-Internal-Service-FeatureToggle`, `x-app-integration` | en-têtes transverses |

> Interfaces de base de la pile legacy (obfusquées) : **`v`** et **`d0`** (RequestInterceptor),
> **`f0`** (base : `interceptException`/`responseBodyStart`/`responseBodyEnd`), **`e0`** (réponse),
> **`c0`** (requête), **`u`** (exception), **`x`** (OAuthApiClient), **`l`** (RequestBuilder). 🧵

### 5.1 Cœur d'auth OneID — `AuthorizationInterceptor` (extrait réel, `classes32.dex`) 🧵

```java
// com.disney.id.android.network.interceptors.AuthorizationInterceptor
public static final String DEVICE_ID_HEADER            = "Device-ID";
public static final String DEVICE_TOKEN_HEADER         = "X-Disney-Identity-Device-Token";
public static final String X_DISNEY_DEVICE_ID_HEADER   = "x-disney-identity-device-id";
public static final String HEADER_NAME_AUTHORIZATION   = "Authorization";
public static final String BEARER_PREFIX               = "BEARER";

// intercept(): hors /token et /finish-authorize, si un "grant" device existe :
builder.addHeader(DEVICE_TOKEN_HEADER, grant.getAssertion());
String deviceID = GrantExtensionsKt.getDeviceID(grant);
builder.addHeader(DEVICE_ID_HEADER, deviceID);
builder.addHeader(X_DISNEY_DEVICE_ID_HEADER, deviceID);
// + en-têtes additionnels du SessionProvider.getAdditionalHeaders()

// addAuthorizationHeader(): rafraîchit si nécessaire puis pose le Bearer
Token token = session.guest().getToken();
if (token.needsRefresh(serverTime.correctedNowMillis()))
    session.refreshTokenInStorage(..., "source(interceptor_idp)", ...);   // refresh réactif
else
    authorizationValue = "BEARER " + token.getAccessToken();
builder.removeHeader("Authorization");
builder.header("Authorization", authorizationValue);
```

- `withPublicAuthentication` (legacy) : jeton **public** d'application (`DisneyAccountManager.getAuthToken`).
- Appels `ma` : `DisneyMagicAccessAuthInterceptor` pose `BEARER <accessToken>` depuis
  `DisneyMagicAccessAuthProvider.getAccessToken()`, et lève `u("No Token provided.")` si absent. 🧵

---

## 6. Réponses négatives & codes d'erreur

Gestion réelle (code décompilé) :

| Code | Traitement (classes réelles) 🧵 |
| :---: | :--- |
| **401** Unauthorized | **OneID** : `AuthorizationInterceptor.addAuthorizationHeader` vérifie `Token.needsRefresh()` **avant** l'appel et déclenche `Session.refreshTokenInStorage(source="source(interceptor_idp)")` ; `isRefreshTokenRequest()` évite la boucle sur `/token?grant_type=refresh_token`. Si le jeton ne peut être obtenu → `IOException("Failed to retrieve token during the interceptor process.")`. **Legacy** : `DisneyMagicAccessAuthInterceptor`/`MbleAuthInterceptor.interceptResponse(401)` = `true`, `shouldRetryRequest()` = `false` (⇒ ré-auth gérée en amont, pas de retry en boucle). |
| **403** Forbidden | même `interceptResponse([401,403])` côté MA/MBLE → invalidation/ré-auth. Côté public, `DisneyAccountManager.getAuthToken` supprime le `PublicToken` expiré (`expired < now` ⇒ `deletePublicToken`). |
| **429** Too Many Requests | surcharge marchande gérée en amont par **QueueIt** (`queueit/QueueActivity`, salle d'attente virtuelle) ; bannières d'erreur via `support` (bannières UI) ; messages configurables via config distante `lists-service … MDX_Mobile_Settings`. 📦 |
| **503** Service Unavailable | observé en live sur `api.wdpro.disney.go.com` (Akamai « Service Unavailable » — spec §Vérifications) ; l'app retombe sur le cache **Couchbase**/`midichlorian` (`preload()`/`noCache()`). |
| **Erreurs métier** | `OrchestrationInterceptor` (OneID) parse `OrchestrationResponse.errors` ; côté `ma`, modèles `Errors`/`OrderErrors`/`FailedOffer`/`UserConflict` (§7). |
| 2xx | décodage Gson (adaptateurs `LocalDate`/`LocalTime`/`LocalDateTime` dans `ma.orion.services.ea.adapters`). |

---

## 7. Schémas DTO des API protégées

> Extraits des **classes modèles réelles** (`com.disney.wdpro.ma.orion.services.ea.models.*`,
> `…httpclient.authentication.model.*`, etc.). Types Kotlin/Java → notation TS compacte, champs réels.

### 7.1 Lightning Lane — corps de réservation / fulfilment (`ea/models`) 🧵

```ts
// POST api/v2/products/genie-plus/bookings  (Multi Pass)
interface CreateGeniePlusBookingRequestBody {
  orderId: string; paymentClientId: string; paymentSessionToken: string;   // tous @NotNull
}
// POST api/v1/products/individuals/bookings  (Single Pass)
interface CreateIndividualBookingRequestBody {
  basketId: string; orderId: string; paymentClientId: string; paymentSessionToken: string;
}
// POST planning/api/v1/purchase/orders/checkout/fulfill  (Premier / achats planifiés)
interface PlanningOrderFulfillmentRequest {
  orderId: string; paymentClientId: string; paymentSessionToken: string;
}
// Voisins : CreateFlexOfferRequestBodyV2, CreateFlexBookingRequestBodyV2,
//   CreateIndividualOfferRequestBodyV2, CreateBasketRequestBody, UpsertOrderRequestBody,
//   CreateOrderRequestBody, EntitlementBody, CreatePlanningOrderRequest.
```

### 7.2 Lightning Lane — offre (`ea/models/Offer`) 🧵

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
// Réponses voisines : Booking, BookingResponse, GeniePlusBooking(Response),
//   IndividualOfferResponse(V2), ModificationOfferResponse, Order, OrderWithItems,
//   PlanningOffer(sResponse), PlanningOrder(DetailsResponse), EligibleDatesResponse,
//   GuestEligibilityResponse, InventorySlotAvailability, PricingSummary, PaymentSession.
```

### 7.3 Virtual Queue (`virtualqueue/service/model`) 🧵

```ts
GetQueuesResponse                         // liste des files
GetPositionsResponse                      // positions / boarding groups de l'invité
GetLinkedGuestsResponse                   // invités liés éligibles (requestType, includeTripParty)
LeaveQueueResponse
UpdateAnonymousPartySizeResponse
enum GetLinkedGuestsRequestType { DEFAULT, ... }
// join: joinQueue(queueId, guestIds[]) / joinAnonymousQueue(queueId, anonymousPartySize)
```

### 7.4 Mobile Order (`opp`) 🧵
Chemins = enum `MooApiPath` (§3.6). Corps construits par `OrderTotalApiRequestBodyBuilderImpl` ;
DTOs `DdpEntitlements*`, `CartUpsell*`, `OrderTotal*`. (Nombre de corps non typés en statique ⇒ à
compléter par capture runtime.)

### 7.5 Auth / jetons 🧵
```ts
// com.disney.wdpro.httpclient.authentication.model
DisneyToken { value?, ttl?, type? }           // → PublicToken{ value, expired: long }
DisneyUser  { swid?, email?, jwts: Map<string,string>, data? }
DisneyApplication { appId, clientId, isInformationRequired }
// OneID : Token{ accessToken, needsRefresh(now) }, Guest{ token }, Session, Grant{ assertion, deviceID }
```

### 7.6 Hôtel (`eservices_ui`) 🧵
`RoomDetails` (DTO de `RoomDetailsApiClientImpl`), `DatabaseInfoEntity`, `DisneyOlciEligibility`.
Chemins : `/v1/room-details`, `/v1/reservations/olci-details`, `/v1/folio-information`,
`/v1/olci-guest-room/`. 📦

---

## 8. Règles métier

### 8.1 Lightning Lane (Multi / Single / Premier) 🧵
- **Pipeline commun** : *dates éligibles → offre (`Offer`) → panier/commande (`basket`/`order`) →
  réservation (`booking`) → paiement*. Le **paiement** est matérialisé par le triplet
  `orderId` + `paymentClientId` + `paymentSessionToken` (présent dans **tous** les corps de booking
  et de fulfilment — §7.1), ce qui implique une **session de paiement** préalable (`PaymentSession`). 🧵
- **Multi Pass** (`flex`/`geniev2`) : offres **horaires** (`Offer.startTime/endTime`), réservation
  d'une expérience à la fois, puis nouvelle offre ; gestion du **park-hopping**
  (`Offer.changeStatus = PARK_HOPPING`) et des **modifications** (`…/modifications/flex/*`). 🧵
- **Single Pass** (`individuals`) : passe par un **`basketId`** (étape panier obligatoire,
  `CreateBasketController`), achat à l'unité, horaires via
  `GetIndividualAvailableTimes`/`TimeSelectionEligibility`. 🧵
- **Premier / achats planifiés** (`planningpurchase*`, `ultimateorder`) : parcours
  *initialize → fulfill* avec variantes **GLL** (Multi), **ILL** (Single), **Premier**
  (`PlanningPurchaseModificationPremierOrderResource`) ; bannières `homeBanner` (spec). 🧵📦
- **Conflits / éligibilité** : `UserConflict`, `GuestConflict`, `IneligibleGuest`,
  `GuestEligibilityResponse`, `PlanningExperienceEligibility`, `FailedOffer`/`FailedItinerary`. 🧵

### 8.2 Virtual Queue 🧵
- *Rejoindre → position/boarding group → redeem/leave*. Party construite à partir des invités liés
  (`getLinkedGuests`), option **anonyme** (`joinAnonymousQueue` + `updateAnonymousPartySize`).
  Filtrage « planning party » (`applyPlanningPartyFilter`) et party de séjour (`includeTripParty`).
  Positions lues via `getPositions()` ; état mis en cache **Couchbase** et proxyfié par `midichlorian`. 🧵
- En-têtes de géoanalyse (`X-VQ-Geolocation-Current-Regions`, `X-VQ-Guest-Active-Network`) ⇒ la
  participation est **contextualisée** (régions/réseau) 🔍.

### 8.3 Mobile Order 🧵
- Consultation **availability/menu-items/inventory** par destination/restaurant, calcul
  **order-total** (avec **ddp-entitlements** = plans repas Disney Dining), création **orders**,
  suivi **status**, retrait **pickup-material**. Idempotence/traçage par `X-Correlation-ID` +
  `X-Conversation-Id` (UUID par requête). Persistance locale **Room** `MobileOrderDatabase`. 🧵

### 8.4 Restauration (DRS) & check-in 🧵
- Réservations via `dine` (base `bookingdine.wdprapps.disney.com`), disponibilités
  `/v2/finder/dining-availability/` ; check-in / walk-up via `dinecheckin`. 🧵📦

### 8.5 Portefeuille / billets / MagicBand+ 🧵
- **Billets & pass** liés au compte (`park/linking/LinkingHubActivity`, `ticketsandpasses`,
  `apcommerce` pour pass annuels) ; QR invité via `qr_core` (profil `profile-service/v4/.../vault/qrcode/*`, spec).
- **MagicBand+** (`hawkeye`) et **MagicMobile** (`mmdp`, jetons VMMS `mblecore`) = entrée/paiement
  sans contact : jetons **Room**, rafraîchis par `HawkeyeTokenRefreshWorker`, diffusés en **BLE**
  (`MbleAdvertiserService`) et déclenchés par **géofence** (`magicble`). Clé de chambre numérique via
  **ASSA ABLOY** (`com.assaabloy.mobilekeys`, `eservices_ui/key`). 🧵🧾

### 8.6 Sécurité / anti-abus 🧵🧾
- **Akamai Bot Manager / Cyberfend** : `com.cyberfend.cyfsecurity.{CCADialogActivity,CYFWebViewService}` (manifeste) 🧾.
- **reCAPTCHA** : `recaptcha.properties`, clé de site dans `wallet_hybrid_config.json`
  (`RECAP_SITE_KEY = REDACTED_RECAPTCHA_SITE_KEY`). 🧾
- **QueueIt** : salle d'attente virtuelle marchande (`queueit`). 🧾
- **Crypto locale** : `locationservices`/`ma/crypto` (AES/RSA workers) ; clé Maps chiffrée
  (`assets/google_map_api_key_properties.bin`), environnements chiffrés (`environments.bin`, AES/GCM —
  spec). Valeurs non publiées : `REDACTED_*`. 🧵🧾

---

## 9. Client de référence & requêtes authentifiées

Un client de référence WDW **n'utilise aucune signature `SHDR_*`**. Le protocole **observé** est :

1. **Obtenir un jeton OneID** via OAuth2/PKCE (`GET authorize` + `POST token` avec `codeVerifier`),
   hôte JGC `registerdisney.go.com/jgc/v8/client/`. Le `codeChallenge`/`codeVerifier` suit PKCE.
2. **Poser les en-têtes** sur chaque requête protégée (exactement comme `AuthorizationInterceptor`) :
   - `Authorization: BEARER <accessToken>` ;
   - `Device-ID: <deviceId>`, `X-Disney-Identity-Device-Token: <grant.assertion>`,
     `x-disney-identity-device-id: <deviceId>` (sauf sur `/token` et `/finish-authorize`) ;
   - selon le service : `swid`, `x-user-id` (Tip Board/VQ), `X-Conversation-Id`/`X-Correlation-ID`
     (UUID), `appVersion: WDW-MDX-ANDROID-<ver>` (billetterie),
     `X-Disney-Internal-MobileOrder-App-Version` (Mobile Order).
3. **Rafraîchir** avant expiration : `POST token` `grant_type=refresh_token` (OneID), ou
   `profile-service/v4/clients/.../guests/refresh-auth/{refreshToken}?generateJwt=true` (hybride, 🧾).
4. **Bases de production** depuis `environments.bin` (§3, spec) : `api.wdpro.disney.go.com`,
   `vqguest-svc-wdw.wdprapps.disney.com`, `moo.wdprapps.disney.com`, `disneyworld.disney.go.com/tipboard-vas`…

> ⚠️ Aucun secret n'est embarqué dans cette doc : `accessToken`, `deviceId`, `swid`, `userId` et
> bases sont des **paramètres**. **Statique** : aucune requête n'a été émise d'ici. Toute requête
> réelle doit respecter les règles applicables (compte propre, hors scénarios de charge, pas
> d'automatisation/scan). Le présent document est **purement descriptif** (architecture).

---

## 10. Correspondance avec les concepts génériques Disney

| Concept générique Disney | Implémentation WDW (classes/bases réelles) | Écart vs SHDR |
| :--- | :--- | :--- |
| **OneID / MyDisney** | SDK `com.disney.id.android` (OAuth2/PKCE, JGC `registerdisney.go.com/jgc/v8`), Bearer + device-id | ⚠️ SHDR = `ctoken-service` + login opérateur ; **ici OneID** |
| **Lightning Lane Multi Pass** | `ma.orion.services.ea.client.{flexv2,geniev2}` → `api/v2/products/{flex,genie-plus}/{offers,bookings}` | SHDR = DPA via `dlr/fastpass_lib` |
| **Lightning Lane Single Pass** | `…/individuals*` → `api/v{1,2}/products/individuals/{offers,bookings,orders}` (+ `basketId`) | — |
| **Lightning Lane Premier Pass** | `planningpurchaseultimateorder` / `PremierOrderResource`, `/v1/passes/premier/*` | absent SHDR |
| **Virtual Queue** | module `virtualqueue` → `vqguest-svc-wdw…/application/v1/` (`getQueues/joinQueue/getPositions`) | ⚠️ SHDR = **Standby Pass** ; VQ **absent** chez SHDR |
| **Mobile Order** | module `opp` → `moo.wdprapps.disney.com` (enum `MooApiPath`) | SHDR = commerce H5 |
| **Tip Board / recommandations** | `ma.orion.services.tipboard` + `recommender` → `tipboard-vas/api/v1/parks/*` | — |
| **Restauration (DRS)** | `dine` + `dinecheckin` → `bookingdine.wdprapps.disney.com` | SHDR = menus + mobile order (pas de DRS) |
| **Hôtel / séjour** | `eservices_ui` (OLCI, folio, room-details, clé ASSA ABLOY) | SHDR = hôtels en H5 |
| **Portefeuille / billets** | `ticketsandpasses` + `apcommerce` + `qr_core` + `park/linking` | liaison scan/numéro chez SHDR |
| **MagicBand / clé de chambre** | `hawkeye` (MagicBand+), `mblecore`/`magicble` (VMMS BLE), `assaabloy` (clé) | ⚠️ SHDR = — (pas de BLE Allegion) |
| **Push** | **FCM** (`ParkLibMessagingService`) + **Braze** + **Salesforce** + **Adobe** | ⚠️ SHDR = **JPush + Huawei** |
| **UI dynamique serveur** | **Couchbase Lite** CMS (`dash`, `*CouchbaseChannel`) + **Flutter/DPEP** (`dpep_*`, FFI) | SHDR = Tangram/Glimmer |
| **Stockage hors-ligne** | Room (×11) + **Couchbase** (`finder.cblite2`) | ⚠️ SHDR = Room + SQLite `facilities.db` |
| **Tâches de fond** | **WorkManager** (15 Worker) + services BLE/géofence | ⚠️ SHDR = **pas de WorkManager** |
| **Anti-abus / gateway** | **Akamai/Cyberfend** + **reCAPTCHA** + **QueueIt** | SHDR = TigerTally + `SHDR_V` + RSA |
| **Analytics / APM** | **NewRelic** (`@Instrumented`) + **Adobe** + **Braze** + **Apptentive** + **Heap** | SHDR = SensorsData + TingYun |

---

> 📎 **Provenance** : code décompilé `com.disney.*` (JADX 1.5.6, `decompiled/README.md`), ressources
> `app/src/main/resources/raw_apk/` 🧾, et `environments.bin` déchiffré 📦 (spec). **Statique** —
> aucun appel réseau émis d'ici. Les corps JSON non typés (certains flux Mobile Order, DAS, hybrides
> H5, et le noyau **Flutter/DPEP** non décompilable en Java) restent à compléter par **capture
> runtime** au fil de l'eau.
