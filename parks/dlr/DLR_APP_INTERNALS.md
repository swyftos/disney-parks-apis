# 🇺🇸 DLR — Internals de l'Application (Architecture, UI, Flux, Stockage, Contrats)

> **Compagnon de [`DLR_API_SPEC.md`](./DLR_API_SPEC.md)** — porte la doc Disneyland Resort California
> au **niveau DLP** (architecture interne) sur les dimensions que le spec API ne couvrait pas :
> architecture interne complète, écrans/ViewModels/navigation, flux de bout en bout, stockage local /
> tâches de fond / notifications, schémas DTO des API protégées, headers dynamiques & intercepteurs,
> règles métier (Lightning Lane, Virtual Queue, Mobile Order, restauration, portefeuille/MagicBand,
> billetterie), réponses négatives `401/403/429/503`, et protocole d'auth de référence.
>
> **Cible :** `com.disney.wdpro.dlr` **v8.26.1** (`82610`).
> **Source :** code **réellement décompilé** intégré dans `app/src/main/java/com/disney/**`
> (**26 133** classes `com.disney.*` comptées dans ce worktree ; décompilation JADX, cf. `DLR_API_SPEC.md §Provenance`).
> **Provenance :** 🧵 code décompilé · 📦 config (`environments.bin`/BuildConfig) · 🧾 ressources/manifeste · 🔍 inféré.
> ⚠️ **Statique** : aucun endpoint appelé en live ; les schémas viennent des **classes modèles réelles**.
> Les secrets éventuels (clés `AIza…`, tokens) sont notés `REDACTED_*` ; aucun n'est reproduit ici.
>
> **Différence structurante vs SHDR** : DLR n'utilise **PAS** la signature `SHDR_R`/`SHDR_V`/`x-disney-ctoken`,
> ni l'AccountManager Android comme coffre de jetons, ni la pile China (JPush, TigerTally, Baidu, Tangram).
> DLR = **Disney OneID (Bearer OAuth2/OIDC)** + pile **MA (« Magic Access »)** + **Firebase/FCM** + Google Wallet.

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
9. [Protocole d'auth & requêtes authentifiées (référence)](#9-protocole-dauth--requêtes-authentifiées-référence)
10. [Correspondance concepts génériques Disney ↔ DLR](#10-correspondance-concepts-génériques-disney--dlr)

---

## 1. Architecture interne complète

DLR est une instance de la **plateforme Disney WDPR** (`com.disney.wdpro.*`, partagée avec WDW/HKDL/DCL/Aulani),
greffée sur le SDK d'identité **OneID** (`com.disney.id.android`) et sur une nouvelle couche socle **DPEP**
(`com.disney.dpep_*` / `com.disney.chassis_*`). Contrairement à SHDR (plateforme WDPR ré-habillée pour la
Chine), DLR embarque **toute** la pile US : Lightning Lane, Virtual Queue, Mobile Order, DRS, DAS, MagicBand+.

### 1.1 Volumétrie réelle du code Disney décompilé 🧵

| Catégorie | Nombre | Note |
| :--- | :---: | :--- |
| Classes `com.disney.*` | **26 133** | `wdpro` 25 237 · `id` (OneID) 773 · `dpep_*`/`chassis_*` ≈ 118 · `native_wallet` 7 · `media` 7 |
| `Activity` (`*Activity.java`) | **358** | écrans natifs 🧵 |
| `Fragment` (`*Fragment.java`) | **713** | 🧵 |
| `ViewModel` (`*ViewModel.java`) | **223** | pattern MVVM (AndroidX `ViewModel` + Compose) 🧵 |
| `*Manager` | **244** | couche métier/orchestration 🧵 |
| `*ApiClient*` | **267** | couche réseau (§5, §7) 🧵 |
| `*Repository*` | **789** | dépôts domaine (data layer moderne) 🧵 |
| `*Controller` | **106** | contrôleurs REST du framework MA (§3) 🧵 |
| `*Dao`/`*DAO` | **104** | persistance (dont 29 `*Dao_Impl` Room générés + 23 DAO Couchbase) 🧵 |
| `*Database` (classes) | **21** | mélange **Room** + **Couchbase Lite** (§4) 🧵 |
| `*Interceptor*` | **28** | pile HTTP OneID + WDPR (§5) 🧵 |
| `*Worker` | **14** | **WorkManager présent** (≠ SHDR = 0) 🧵 |
| `*IntentService*` | **4** | tâches legacy 🧵 |

### 1.2 Modules WDPR majeurs (par volume de classes) 🧵

| Module `wdpro/<module>` | Classes | Rôle |
| :--- | :---: | :--- |
| `ma` | **6 427** | **« Magic Access »** : Lightning Lane (`orion`), DAS (`das`), détail d'expérience (`detail`), framework de services (`services`), crypto, Compose UI |
| `opp` | **2 213** | **Mobile Order** (OPP = *Order Platform Product* / `opp.dine`) |
| `recommender` | **1 501** | moteur de recommandations / Genie « My Day » |
| `dine` | **1 189** | **restauration / DRS** (réservation de table) |
| `eservices_ui` | **1 105** | e-services (billets, résa, compte) |
| `hawkeye` | **988** | **MagicBand+** (wearable BLE, firmware/AGT) |
| `photopasslib` | **763** | PhotoPass / Memory Maker |
| `mmdp` | **674** | « My Disney … » plateforme (Couchbase) |
| `sag` | **669** | Scan & Go (achat en magasin) |
| `park` | **657** | shell applicatif, dashboard, FCM |
| `dinecheckin` | **640** | check-in restauration (walk-up / mobile) |
| `facilityui` | **610** | Finder / carte / fiches POI |
| `support` | **527** | composants UI « Hyperion », dashboard, badging |
| `ticketsandpasses` | **516** | billets & pass annuels (portefeuille) |
| `locationservices` | **463** | géofencing, régions, crypto |
| `virtualqueue` | **457** | **Virtual Queue / boarding groups** |
| `commercecheckout` | **443** | checkout commerce |
| `family_and_friends_ui` | **376** | gestion du groupe/amis |
| `dlr` | **342** | **spécifique DLR** : beacons, dashboard, settings, orion-config, location |

> ⚠️ **Important** : à la différence de SHDR, le module `wdpro/dlr` **ne contient PAS** de `fastpass_lib`.
> Il se limite au branding/config DLR (`dlr/orion`, `dlr/dashboard`, `dlr/settings`, `dlr/beacon`,
> `dlr/location`). Lightning Lane est entièrement porté par `wdpro/ma/orion` (§3.2). 🧵

### 1.3 Couche réseau 🧵

Deux piles HTTP coexistent, toutes deux sur **OkHttp** :

- **OneID SDK** (`com.disney.id.android.network`) : client OkHttp *annoté/instrumenté* avec sa propre
  chaîne d'intercepteurs (§5). Gère l'identité, les jetons OAuth2/OIDC et la messagerie GraphQL.
- **WDPR `httpclient`** (`com.disney.wdpro.httpclient`) : client **programmatique** maison (type
  `OAuthApiClient`), obfusqué en classes à lettre unique. Correspondances décodées depuis les signatures :

  | Symbole obfusqué | Rôle réel (d'après usages) |
  | :--- | :--- |
  | `httpclient.y` | **`OAuthApiClient`** (injecté sous le nom `oAuthApiClient`) 🧵 |
  | `httpclient.l` | `HttpApiClient` (base) ; `l.d` = **RequestBuilder** |
  | `httpclient.d0` | `Request` (programmatique) ; `.k(name,value)` = `putHeader` |
  | `httpclient.f0` | `Response<T>` |
  | `httpclient.w` / `e0` | **RequestInterceptor** (interface) |
  | `httpclient.g0` | base d'intercepteur (`interceptResponse(int)`, `shouldRetryRequest()`) |
  | `httpclient.v` | exception d'auth (`throw new v("No Token provided.")`) |
  | `httpclient.authentication.f` | **`AuthenticationManager`** |

  Le builder suit le style SHDR (`.get/post/put/delete(baseUrl, Type).appendEncodedPath(path)
  .asJson().withResponseDecoder(...).setInterceptor(...).execute()`), mais **sans** signature SHDR.
  Modèles d'auth WDPR : `authentication/model/DisneyToken {ttl, type, value}`, `DisneyUser`. 🧵

- **Retrofit** : **non** utilisé pour les API métier Disney. Présent uniquement pour le SDK tiers
  **Salesforce In-App Messaging** (chat support, `@POST iamessage/v1/…`, cf. §3.9 et correction §5)
  et quelques appels de télémétrie OneID — ~6 à 20 fichiers seulement. 🧵

### 1.4 Injection de dépendances 🧵

**Dagger 2** omniprésent (`*_Factory`, `*_MembersInjector`, `*Module`, `*Component`). Exemples réels :
`id/android/dagger/DaggerOneIDComponent`, `id/android/dependencyinjection/DaggerDIComponent`,
`wdpro/ma/services/di/AuthInterceptorProvider`, `wdpro/ma/orion/ui/di/OrionVASHeaderProviderModule`,
`wdpro/dine/di/DineBookingModule_ProvideDiningApiClientFactory`,
`wdpro/virtualqueue/core/di/VQCommonModules_ProvideVirtualQueueApi$virtual_queue_lib_releaseFactory`.
Le SDK OneID a son **propre** composant Dagger (`DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this)`). 🧵

### 1.5 Diagramme de couches

```mermaid
graph TD
    subgraph UI [Couche UI]
        ACT[358 Activity / 713 Fragment]
        VM[223 ViewModel + Jetpack Compose]
        NAV[aligator · Navigator / NavigationEntry]
    end
    subgraph BIZ [Couche métier / domaine]
        MGR[244 Manager · 789 Repository]
        CTRL[106 Controller · ma BaseController]
    end
    subgraph NET [Couche réseau]
        ONEID[OneID OkHttp<br/>AuthorizationInterceptor BEARER]
        OAC[WDPR httpclient.y OAuthApiClient<br/>RequestBuilder programmatique]
        INT[28 Interceptors §5]
        AUTH[AuthenticationManager · DisneyMagicAccessAuthProvider]
    end
    subgraph DATA [Persistance]
        ROOM[Room: Itinerary · MobileOrder · Hawkeye · mblecore Token …]
        CB[Couchbase Lite: MagicAccess · Mmdp · VirtualQueue · MyPlans]
        PREF[SharedPreferences · EncryptedSharedPreferences OneID]
    end
    subgraph BG [Fond]
        WM[WorkManager · 14 Worker]
        FCM[FirebaseMessagingService]
    end
    ACT --> VM --> MGR --> CTRL --> OAC
    NAV --> ACT
    ONEID --> AUTH
    OAC --> INT --> AUTH
    MGR --> ROOM
    MGR --> CB
    AUTH --> PREF
    MGR --> WM
    FCM --> MGR
```

### 1.6 Socle DPEP / chassis 🧵

Couche socle récente (hors `wdpro`), transverse : `dpep_core`, `dpep_networking`, `dpep_navigation`,
`dpep_database`, `dpep_profile`, `dpep_analytics`, `dpep_badge_counter`, `dpep_ui`, `dpep_plans`,
`chassis_camera`, `chassis_device_info`. Volumes faibles (≈118 classes) : amorçage, abstractions
device/réseau/DB réutilisées par les modules métier. 🔍 (rôle d'infra déduit des noms + petit volume).

---

## 2. Écrans, ViewModels & navigation

### 2.1 Framework de navigation — `com.disney.wdpro.aligator` 🧵

Navigation maison WDPR (identique en structure à SHDR, pas Jetpack Navigation) :

| Classe (`wdpro/aligator`) | Rôle |
| :--- | :--- |
| `NavigationEntry` | cible abstraite |
| `FragmentNavigationEntry` | pousse un `Fragment` (anim, back-stack) |
| `IntentNavigationEntry` | lance une `Activity` via `Intent` |
| `DialogFragmentNavigationEntry` | ouvre un `DialogFragment` |
| `DeepLinkNavigationEntry` | résout un deep-link → écran |

(Le `Navigator` et les classes utilitaires sont obfusqués en `a.java`…`d.java` dans ce paquet.) 🧵

### 2.2 Deep-links / App-Links réels 🧵🧾

Schemes embarqués dans le bytecode (`grep` sur chaînes littérales) :

- **`dlr://`** (DLR natif) — ex. `dlr://web_link?url=…park-reservations.html`, `dlr://hybridpage?…`.
- **`mdx://`** (scheme historique MyDisneyExperience, **réutilisé** par DLR) — routes observées :
  `mdx://magicaccess/mygenieday?tab=tip` (**Tip Board**), `mdx://magicaccess/trips`,
  `mdx://magicaccess/cancel`, `mdx://magicaccess/fds` (**DAS**), `mdx://merlin/onboarding?version=2`
  (**Genie My Day**), `mdx://virtualqueue/redeem?positionIdHash=[hash]` (**VQ**),
  `mdx://photopass/ezprints/`, `mdx://memorymaker`, `mdx://enchanting-extras/list`.
- **`wdw://`** — quelques liens hérités (`wdw://parkhours`, `wdw://photopass`).

> Le préfixe fonctionnel **`magicaccess`** désigne la famille **MA** (Lightning Lane + DAS + My Genie Day) ;
> **`merlin`** = l'onboarding/planification Genie. 🧵

### 2.3 Écrans clés par domaine 🧵

| Domaine | Écrans/paquets (extraits réels) | ViewModel / état |
| :--- | :--- | :--- |
| **Shell / Accueil** | `park/*` (dashboard, splash, settings) · `dlr/dashboard/*` | multiples |
| **Finder / Carte** | `facilityui/*` (610) — liste, carte, fiche POI | multiples |
| **Lightning Lane** | `ma/orion/ui/*` (review-and-confirm, choose-party, time-select) | `ma/orion/ui/**ViewModel` + Compose |
| **DAS** | `ma/das/*` (dynamic data CMS, booking) | `ma/das/**ViewModel` |
| **Virtual Queue** | `virtualqueue/ui/{create_party,my_queues,select_queue,leave_queue,redeem,conflict}` | `virtualqueue/core/viewmodels/*` |
| **Mobile Order** | `opp/dine/{menu_list,cart_loader,order,review,restaurant,atw}` | `opp/dine/mvvm/*` |
| **Restauration (DRS)** | `dine/*` (1189) · `dinecheckin/*` (640) | multiples |
| **Billets & Pass** | `ticketsandpasses/*` (516) · `eservices_ui/*` · `commercecheckout/*` | multiples |
| **PhotoPass** | `photopasslib/*` · `photopass/*` · `media/ar/plus/*` (AR) | multiples |
| **MagicBand+** | `hawkeye/*` (988) | `hawkeye/**ViewModel` |
| **Portefeuille natif** | `native_wallet/*` (`AddToWalletButton`, `NativeWalletPlugin`) | — |

- **Pattern** : MVVM AndroidX **+ Jetpack Compose** (`wdpro/ma/compose/*`, `ma/jetpack`), logique
  déléguée aux `Manager`/`Repository`, appels réseau via les `Controller` (framework MA) ou les
  `*ApiClientImpl`. Coroutines Kotlin généralisées. 🧵

---

## 3. Flux fonctionnels de bout en bout

> Chaque flux : **écran → Manager/Controller/ApiClient → endpoint (spec §APK) → modèle**. Tous 🔍 (inféré
> du code décompilé, jamais appelé live). Les bases de production proviennent de `environments.bin` 📦
> (cf. `DLR_API_SPEC.md`).

### 3.1 Login OneID (Bearer OAuth2 / OIDC) 🧵
`com.disney.id.android` (SDK **OneID / MyDisney**, 773 classes). Hôtes **JGC v8** :
`https://registerdisney.go.com/jgc/v8/client/` (+ `qa.`/`stg.`/`val.`), `https://login.disney.com`,
`https://cdn.registerdisney.go.com`. Le SDK combine **REST** (endpoints `/token`, `/device`,
`/finish-authorize`) et **GraphQL** (mutations/queries en dur : `getUserBySwid`, `updateUserBySwid`,
`exchangeLegacyToken`, `createOneTrustToken`). À l'issue du login, un `Token {access_token, refresh_token,
id_token, expires_in, token_type, scope, profile{sub,aud,iss,exp,iat,sid}}` est stocké (§4). Toute requête
authentifiée porte ensuite `Authorization: BEARER <access_token>` (§5.1). 🧵

### 3.2 Lightning Lane — `wdpro/ma/orion/services/ea` (codename « orion », EA = *Experience Access*) 🧵
Base : `fastPassServiceUrl = https://selection-svcs.fastpass.disneyland.disney.go.com/gxp-services/services` 📦.
Deux produits : **flex** (Genie+ multi-attractions) et **individuals** (Individual Lightning Lane payant).
Contrôleurs réels (`BaseController`, §3.10) et endpoints extraits :

| Contrôleur | Méthode / endpoint |
| :--- | :--- |
| `general/GetUserEligibilityController` | GET `api/v1/eligibility` (éligibilité du groupe) |
| `general/GetGuestsController` · `genie/GenieGetGuestsController` | guests éligibles |
| `genie/GetProductsEligibleDatesController` | dates éligibles |
| `genie/GetProductsAvailabilityController` | GET `api/v1/products/genie-plus/availability` |
| `flexv2/CreateFlexOfferV2Controller` | POST `api/v2/products/flex/offers` |
| `flexv2/CreateFlexBookingV2Controller` | POST `api/v2/products/flex/bookings` |
| `individualsv2/CreateIndividualOfferController` | POST `api/v2/products/individuals/offers` |
| `individuals/CreateIndividualBookingController` | POST `api/v1/products/individuals/bookings` |
| `individuals/GetIndividualAvailableTimesController` | créneaux ILL |
| `geniev2/CreateGeniePlusBookingController` · `genie/CreateGeniePlusOrderController` | achat/booking Genie+ |
| `flex/CreateModificationFlexOfferController` · `individuals/CreateModification…` | **modifications** (`api/v1/products/modifications/flex|individuals/*`) |
| `general/DeleteEntitlementsController` | DELETE `api/v1/entitlements/` (annulation) |
| `ordersv2/CreateCheckoutController` · `planningpurchase*/…` | checkout / **achat anticipé** de Genie+ |

Cycle : **éligibilité → offre (offer) → réservation (booking) → entitlement**, avec gestion des
conflits et modification/annulation (§8.1). 🧵

### 3.3 Virtual Queue — `wdpro/virtualqueue` 🧵
Base : `virtualQueueServiceUrl = https://vqguest-svc.wdprapps.disney.com/application/v1/` 📦.
`VirtualQueueServiceApiImpl` (injecte `oAuthApiClient` = `httpclient.y` + `authentication.f`). Endpoints
(`VirtualQueueConstants.Path`) — tous POST/GET via RequestBuilder :

| Opération | Path |
| :--- | :--- |
| Liste des files | `guest/getQueues` |
| Positions de l'invité | `guest/getPositions` |
| Invités liés | `guest/getLinkedGuests` |
| Rejoindre une file | `guest/joinQueue` (party nominative `guestIds` **ou** anonyme `anonymousPartySize`) |
| Quitter | `guest/leaveQueue` |
| MAJ taille party anonyme | `guest/updateAnonymousPartySize` |
| My Day | `merlin/getMyDay` |

Cache désactivé (`Cache-Control: no-cache, max-age=0`). Headers spécifiques VQ (§5.3). Stockage local
**Couchbase** (`virtualqueue/couchbase/{dao,dto}`). UI : création de party, mes files, sélection, départ,
**redeem** (boarding group appelé), résolution de conflits. 🧵

### 3.4 Mobile Order — `wdpro/opp/dine` (MOO) 🧵
Base : `mobileOrderOrchestrationUrl = https://moo-dlr.wdprapps.disney.com/mobile-ordering-orchestration-service/api/` 📦.
Parcours : `menu_list` → `cart_loader` → `order` → `review` → paiement → `atw` (arrival window / « I'm here »).
Intercepteurs dédiés `OppMooRequestInterceptor` (+ `OppDineRequestIDInterceptor`, §5.4). DB locale **Room**
`MobileOrderDatabase` + fichier `opp_order_data.dat`. Champs de corps (`ServicesConstants`) : `storeVNId`,
`orderVNId`, `itemVNId`, `arrivalStartTime`, `mealPeriodType`, `diningPlans`, `paymentTypes`,
`fraudDescriptor`/`fraudParameters`, `promotions`, `couponCode`, `entitlementCount`. Action d'annulation :
`reject-order`. 🧵

### 3.5 Tip Board / My Genie Day — `wdpro/ma/orion/services/tipboard` 🧵
Base : `orionTipBoardVasBaseUrl = https://disneyland.disney.go.com/tipboard-vas` 📦. Contrôleurs :
`GetParksController` (GET `api/v1/parks`, params `userId`, `lastSelectedParkId`,
`lastSelectedParkDateTime`, `date`), `GetExperiencesController` (GET
`api/v1/parks/{parkId}/experiences`, params `userId`, `guestIds`, `eligibilityGuestIds`, `includeAssets`,
`date`), `GetDiningController`, `GetFlexModificationExperiencesController`, plus `availabilityv2/*` et
`planningavailability/*`. En-tête requis à l'exécution : `x-user-id` (cf. `DLR_API_SPEC.md`, GET anonyme ⇒ 400/401). 🧵

### 3.6 DAS (Disability Access Service) — `wdpro/ma/das` 🧵
Service `ma/das/services` ; endpoints : `api/v{1,2,3}/availability/experiences`, `api/v{1,2}/availability/parks/`,
`api/v1/booking/`, `api/v{1,2}/bookings`, `api/v1/eligibility`, `api/v1/entitlements`, `api/v1/users/`.
Données dynamiques en **Couchbase** (`ma/das/cms/dynamicdata/di/DasDatabase`). Deep-link `mdx://magicaccess/fds`. 🧵

### 3.7 Restauration / DRS — `wdpro/dine` + `wdpro/dinecheckin` 🧵
Contrairement à SHDR (pas de résa de table), DLR **a** la réservation de restaurant (**DRS**) :
`dineBookingBaseUrl = https://bookingdine.wdprapps.disney.com` 📦. Clients `DineCMSApiClient(Impl)` /
`DiningApiClient` (fournis par `DineBookingModule`). Flux UI (navigation) : `tools/dining/makeareservation`,
`tools/dining/makeareservation/packages/list`, `dining/reservation`, `tools/dining/confirmation`,
`modification/dining/*` (modif/annulation), gestion de **conflits** (`tools/dining/conflict`). Check-in via
`dinecheckin` (self check-in, en-tête `x-disney-internal-time-machine` sur les chemins `svc/`, §5.5). 🧵

### 3.8 Portefeuille, billets & MagicBand 🧵
- **Billets/Pass** : `ticketsandpasses` + `eservices_ui` + `commercecheckout` ; calendrier de dispo
  `avail-calendar-dlr.wdprapps.disney.com` (🧾, 403 anonyme) ; intercepteurs ticket-sales (§5.6).
- **MagicBand+** (`hawkeye`, 988) : jetons BLE gérés via directives proto (`GetBLETokens`/`SetBLETokens`),
  Room `HawkeyeTokensDatabase` (`HawkeyeMagicBandPlusTokens`), `HawkeyeDeviceStatesDatabase`.
- **MagicBand / MagicMobile** (`mblecore` 67 + `magicble` 73) : service **VMTM**
  `GET vmtm/api/v0/ble-ids/by-guest/type/swid/value/{swid}` → `VmmsTokenListResponse` ; auth BEARER
  (`MbleAuthInterceptor`, §5.2) ; Room `TokenDatabase` + `MbleTokenEntity` + `TokenDao`.
- **Wallet natif** (`native_wallet`) : `AddToWalletButton` / `NativeWalletPlugin` / `NfcStatusResolver`
  ⇒ intégration **Google Wallet** (NFC). 🧵

### 3.9 Messagerie / support (Salesforce In-App Messaging) 🧵
Le chat support utilise le SDK **Salesforce Messaging for In-App** (`com.salesforce.android.smi`,
`APP = "iamessage"`). Endpoints **Retrofit** : `POST iamessage/v1/authorization/authenticated/accessToken`,
`…/renewToken`, `…/unauthenticated/persistedToken`, `…/revokeToken` ;
conversation : `iamessage/v1/conversation/{conversationId}/{entry,message}`,
`iamessage/v1/queries/conversation/{id}/entries`, `iamessage/v1/device/registerDeviceCapabilities`.
> ⚠️ **Correction de la spec** : `iamessage/v1/authorization/*` est l'**autorisation du chat Salesforce**,
> **pas** le login OneID. Les jetons `accessToken`/`renewToken` concernés sont ceux du SDK de messagerie,
> distincts du Bearer OneID. 🧵

### 3.10 Framework de service MA (`wdpro/ma/services/controllers`) 🧵
Tous les appels `ma` passent par `BaseController<P,R>` (abstrait) :
```java
// execute(parameters) :
//  requestBuilder = apiClient.get/post/put/delete(environment.getMAServicesBaseUrl(), R.class)
//                   .setInterceptor(config.interceptorProvider.getInterceptor())  // → auth BEARER
//                   .appendEncodedPath(endpoint(parameters))
//                   .asJson().withResponseDecoder(config.decoder)
//  appendMAHeaders(..)         // MAHeaderProvider.getMAHeaderMap()  (§5.3)
//  appendAkamaiHeaders(..)     // si config.addAkamaiHeader  → builder.o()
//  appendHeaderParamsIfPresent / appendQueryParamsIfPresent / appendRequestBodyIfPresent
//  .execute()  → f0<R>         ( .async() → Future<f0<R>> )
```
Chaque sous-service (`orion-ea`, `orion-tipboard`, `das`) fournit son `MAHeaderProvider`, son
`AuthInterceptorProvider` (→ `DisneyMagicAccessAuthInterceptor`) et son `environment` (base URL). 🧵

---

## 4. Stockage local, tâches de fond & notifications

### 4.1 Bases de données 🧵

DLR combine **Room** (SQLite typé, 29 `*Dao_Impl` générés) **et** **Couchbase Lite** (104 fichiers,
23 DAO) — distinction nette d'avec SHDR (Room + SQLite préembarquée seulement).

| Moteur | Base (classe) | DAO / contenu |
| :--- | :--- | :--- |
| **Room** | `itinerary_cache/.../ItineraryDatabase` | `ItineraryResponseDao`, `DiningItemDao`, `DlrResortItemDao`, `FastPassItemDao` (plans/itinéraire) |
| Room | `opp/dine/data/db/MobileOrderDatabase` | commandes mobile order |
| Room | `hawkeye/.../HawkeyeTokensDatabase` · `HawkeyeDeviceStatesDatabase` | jetons/états MagicBand+ |
| Room | `mblecore/data/storage/TokenDatabase` | `TokenDao`, `MbleTokenEntity` (jetons BLE) |
| Room | `eservices_ui/commons/config/ResortDatabase` | config resort |
| Room | `lambdareportinglib/.../AnalyticsDatabase` | file d'événements analytics |
| Room | `locationservices/.../DisneyGeofenceDatabase` · `LocationRegionsDatabase` | géofences / régions |
| Room | `sag/.../ScanAndGoDatabase` | Scan & Go |
| Room | `support/badging/BadgeCounterDatabase` | compteurs de badges |
| Room | `id/android/telemetry/persistence/TelemetryDatabase` | télémétrie OneID |
| **Couchbase** | `ma/support/couchbase/MagicAccessCouchbaseDatabase` · `MagicAccessDocumentDatabase` | données dynamiques MA (orion/das CMS) |
| Couchbase | `ma/orion/cms/dynamicdata/di/OrionDatabase` · `ma/das/.../DasDatabase` · `ma/detail/.../MADetailCMSDatabase` | contenu dynamique piloté serveur |
| Couchbase | `mmdp/.../MmdpCouchbaseDatabase` · `MmdpDocumentDatabase` | plateforme « My Disney » |
| Couchbase | `virtualqueue/couchbase/*` | files / positions VQ |
| Couchbase | `itinerary_cache/couchbase/CBMyPlansDAO` · `CBMyPlansDashboardDAO` | « My Plans » |

### 4.2 Préférences & stockage sécurisé 🧵
- **SharedPreferences** : très répandu (config, flags, états VQ, secrets de debug `vq_debug_key`).
- **EncryptedSharedPreferences** (AndroidX security-crypto) : coffre de jetons **OneID**
  (`id/android/localdata/EncryptedSharedPreferences`, `OneIDLocalStorage`) + migration de l'ancien
  stockage (`LegacyEncryptedSharedPreferences`, `IdentityMigrationHandler`). Clé SWID : `com.oneid.swid`.
- **AccountManager Android** : **quasi absent** (1 seule référence dans `wdpro`) ⇒ **n'est pas** le coffre
  de jetons principal. ➜ **Différence majeure vs SHDR** (qui stockait les jetons dans l'AccountManager
  `com.disney.wdpro.android.mdx.guest`). 🧵

### 4.3 Tâches de fond — **WorkManager** (14 `Worker`) 🧵

| Worker | Module | Rôle |
| :--- | :--- | :--- |
| `PeriodicSCALPBundlerWorker` | OneID | regroupement périodique SCALP (config/telemetry identité) |
| `AnalyticEnqueueWorker` · `AnalyticsUploadWorker` | lambdareporting | file & envoi d'analytics |
| `AESCryptoWorker` · `RSACryptoWorker` · `CryptoWorker` | locationservices | (dé)chiffrement régions/géofences |
| `MACryptoWorker` · `MAAESCryptoWorker` · `MARSACryptoWorker` | ma/crypto | crypto Magic Access |
| `BeaconGeofenceTransitionWorker` | beaconservices | transitions géofence/beacons |
| `LocationUpdateWorker` · `DownLoadFileWorker` | park | localisation / téléchargements |
| `DownloadMediaWorker` · `MediaWorker` | photopasslib | téléchargement médias PhotoPass |

Également 4 `IntentService` (legacy). ➜ **Différence vs SHDR** (0 Worker, tout en `IntentService`/coroutines). 🧵

### 4.4 Notifications push — **Firebase Cloud Messaging** 🧵
`wdpro/park/monitor/ParkLibMessagingService extends FirebaseMessagingService` = point d'entrée FCM
(réception des messages, routage deep-link). ➜ **Différence vs SHDR** (JPush + Huawei Push). Les
notifications locales / géolocalisées s'appuient sur `locationservices`/`beaconservices` + WorkManager. 🧵

---

## 5. Headers dynamiques & pile d'intercepteurs

**28 fichiers `*Interceptor`** au total. Deux familles : OneID (OkHttp `okhttp3.Interceptor`) et WDPR
(`httpclient.w`/`e0`). Aucune signature `SHDR_R`/`SHDR_V` : l'auth DLR est un **Bearer OneID** + headers device.

### 5.1 OneID — chaîne OkHttp (`com.disney.id.android`) 🧵

| Intercepteur | Header(s) / logique | Portée |
| :--- | :--- | :--- |
| `network/interceptors/AuthorizationInterceptor` | `Authorization: BEARER <access_token>` ; **refresh proactif** si `token.needsRefresh(serverTime)` → `Session.refreshTokenInStorage(source(interceptor_idp))` ; headers device `Device-ID`, `X-Disney-Identity-Device-Token` (= `grant.assertion`), `x-disney-identity-device-id` (**sautés** sur `/finish-authorize` et `/token`) ; en-têtes additionnels du `SessionProvider` | requêtes identité |
| `network/interceptors/GraphAuthorizationInterceptor` | auth des appels **GraphQL** OneID | GraphQL |
| `network/interceptors/OrchestrationInterceptor` | orchestration multi-appels | identité |
| `network/interceptors/HttpStatusTelemetryInterceptor` | remonte les codes HTTP en télémétrie | global OneID |
| `network/interceptors/IdentityConfigHeaderOverrideInterceptor` | override de headers par config SCALP | global OneID |
| `network/interceptors/SessionProviderHeaderOverrideInterceptor` | override via `SessionProvider` | OneID |
| `network/interceptors/NetworkLoggingInterceptor` | journalisation (`Stumper`) | debug |
| `network/interceptors/UserAgentInterceptor` · `services/UserAgentInterceptor` | `User-Agent` OneID | global OneID |
| `services/AuthorizationInterceptor` | variante « services » du Bearer | services OneID |
| `services/GuestControllerResponseInterceptor` | post-traitement des réponses guest (erreurs OneID) | réponses OneID |
| `services/ReportingInterceptor` | reporting | global OneID |

Extrait réel (cœur d'auth, `addAuthorizationHeader`) :
```java
Guest guest = sessionProvider.get().guest();
Token token = guest != null ? guest.getToken() : null;
if (token != null) {
    if (token.needsRefresh$IdentitySDK_release(serverTimeHolder.correctedNowMillis())) {
        Session.refreshTokenInStorage$default(session, null, "source(interceptor_idp)", null, false, …);
    } else {
        str = "BEARER " + token.getAccessToken();
    }
}
builder = request.newBuilder();
if (str != null) { builder.removeHeader("Authorization"); builder.header("Authorization", str); }
```
Détection de la requête de refresh : URL finissant par `/token` **et** corps contenant `refresh_token`
(`isRefreshTokenRequest`). 🧵

### 5.2 WDPR — intercepteurs Bearer métier 🧵

| Intercepteur | Header posé | Réponse |
| :--- | :--- | :--- |
| `ma_auth_http_client/DisneyMagicAccessAuthInterceptor` (`w`) | `Authorization: BEARER <accessToken>` via `DisneyMagicAccessAuthProvider.getAccessToken()` ; sinon `throw v("No Token provided.")` | `interceptResponse ∈ {401,403}` ; `shouldRetryRequest=false` |
| `mblecore/common/MbleAuthInterceptor` (`w`, abstrait) | `Authorization: BEARER <getToken()>` (jeton BLE) | idem `{401,403}` |

Le pont OneID → métier : `ma_auth/DisneyMagicAccessAuth implements DisneyMagicAccessAuthProvider`
expose `getAccessToken()` (Bearer OneID) et `getGuestSwid()` → `SwidSanitizer.getSwidWithCurlyBraces(swid)`
(le SWID est encadré d'accolades `{…}`). 🧵

### 5.3 En-têtes MA (Lightning Lane / Tip Board / DAS) — `MAVASSimpleHeaderProvider` 🧵

`BaseController.appendMAHeaders()` applique le `MAHeaderProvider` :

| Header | Valeur |
| :--- | :--- |
| `x-user-id` | SWID de l'invité (`guestSwidProvider`) |
| `x-client-id` | identifiant client |
| `x-client-version` | version client |
| `x-conversation-id` | `UUID` **par instance** de provider |
| `x-correlation-id` | `UUID` **régénéré à chaque requête** |

`appendAkamaiHeaders()` (si `config.addAkamaiHeader`) ajoute les en-têtes anti-bot **Akamai**
(`builder.o()`). 🧵

### 5.4 En-têtes Virtual Queue — `VirtualQueueConstants.Header` 🧵

| Header | Valeur |
| :--- | :--- |
| `x-user-id` | SWID (`VQ_SWID_KEY`) |
| `X-VQ-Geolocation-Current-Regions` | régions courantes jointes par `,` (`vqRegions`) |
| `X-VQ-Guest-App-Version` | version app (`parkAppConfiguration`) |
| `X-VQ-Guest-Active-Network` | type de réseau actif |
| `X-VQ-Test-Visibility-Secret` | secret de visibilité des files de test (debug) |
| `Cache-Control` | `no-cache, max-age=0` |

### 5.5 Autres intercepteurs métier 🧵

| Intercepteur | Header / logique |
| :--- | :--- |
| `dinecheckin/interceptor/DineCheckInInterceptor` (`w`) | `x-disney-internal-time-machine: <date ISO>` **uniquement** sur chemins commençant par `svc/` et si la valeur matche `^\d{4}-\d{2}-\d{2}T\d{2}:\d{2}(:\d{2})?$` (simulation de date) |
| `opp/dine/.../OppMooRequestInterceptor` (étend `OppDineRequestIDInterceptor`) | `X-Disney-Internal-MobileOrder-App-Version: <appVersion>` |
| `opp/dine/.../OppDineRequestIDInterceptor` | identifiant de requête (traçabilité) |
| `ticket_sales_base_lib/.../ConversationIdInterceptor` (`e0`) | `X-Conversation-Id: <conversationId>` |
| `ticket_sales_base_lib/.../AppIdentifierInterceptor` (`e0`) | `appVersion: WDW-MDX-ANDROID-<version>` (si `WebStoreId.WDW_MOBILE`) |

### 5.6 Synthèse de l'auth DLR (≠ SHDR)
- **Jamais** de `timestamp`/`SHDR_R`/`SHDR_V`/`x-disney-ctoken` (ceux-ci sont propres à SHDR).
- Partout : **`Authorization: BEARER <access_token OneID>`** (± SWID `x-user-id`, headers device, Akamai).
- Les sous-systèmes (MA, BLE) revalident la session sur `{401,403}` mais **ne rejouent pas** la requête
  automatiquement (`shouldRetryRequest=false`) — c'est la couche OneID qui gère le refresh (§6).

---

## 6. Réponses négatives & codes d'erreur

Gestion réelle (code décompilé). Mécanisme centré sur le pattern `httpclient.g0.interceptResponse(int)` /
`shouldRetryRequest()` + le cycle de refresh OneID.

| Code | Traitement réel 🧵 |
| :---: | :--- |
| **401** Unauthorized | **OneID** : `AuthorizationInterceptor` fait le refresh **proactif** (`token.needsRefresh` → `refreshTokenInStorage`) et **réactif** sur `/token`+`refresh_token`. Côté métier : `DisneyMagicAccessAuthInterceptor` / `MbleAuthInterceptor` déclarent `interceptResponse ∈ {401,403}` (→ la réponse est interceptée) ; la session est reconstruite via le provider OneID à l'appel suivant. |
| **403** Forbidden | même détection `{401,403}` ; pas de rejeu auto (`shouldRetryRequest=false`) ; propagation à la couche domaine. `GuestControllerResponseInterceptor` (OneID) traduit les erreurs guest (`GUEST_BLOCKED`, `GUEST_MISSING`, `TOKEN_MISSING`, `CONSENT_TOKEN_MISSING`). |
| **429 / 503** | **Pas** de bannière pilotée ACP à la SHDR. Les codes sont remontés par l'erreur HTTP standard du `httpclient` et tracés par `HttpStatusTelemetryInterceptor` (OneID). Le comportement exact (backoff/`Retry-After`) n'est pas isolable statiquement de façon fiable → **capture runtime requise**. (`DLR_API_SPEC.md` observe `api.wdpro.disney.go.com/...experiences` → 503 Akamai, `destinations` → 403.) |
| **2xx** | décodage via `withResponseDecoder(...)` propre à chaque `ApiClient`/`Controller` ; VQ ajoute un décodeur d'erreur typé `.r(JoinQueueErrorResponse.class)`. |

> ➜ **Différence vs SHDR** : SHDR affichait des messages pilotés par `ACPUtils`/`Http429ErrorCodeInterceptor`
> (bannière MulanBanner). DLR s'appuie plutôt sur le cycle Bearer/refresh OneID + décodeurs d'erreur par service. 🧵

---

## 7. Schémas DTO des API protégées

> Extraits des **classes modèles réelles**. Notation TypeScript compacte (types Java → TS).

### 7.1 Lightning Lane — `wdpro/ma/orion/services/ea/models` 🧵
```ts
// Offre (flex V2 & individuals V2) — IndividualOfferResponseV2
interface IndividualOfferResponseV2 {
  eligibleGuests: Guest[];
  ineligibleGuests: Guest[];
  offer: Offer;                 // fenêtre, expérience, prix (individuals)
  oneClickToggle: FeatureToggle;
}

// Réservation — Booking / BookingResponse
interface Booking {
  id: string;
  startDateTime: LocalDateTime;
  endDateTime: LocalDateTime;
  assignmentDetails: AssignmentDetails;
  entitlements: AbbreviatedEntitlement[];
  singleExperienceDetails?: SingleExperienceDetails;
  multiExperienceDetails?: MultiExperienceDetails;
}
interface BookingResponse { booking: Booking; paymentUsed?: PaymentResponse; }

// Voisins réels : EligibleDate / EligibleDatesResponse, AvailableTimesResponse,
//   Basket / BasketResponse, Experience / ExperienceFlexProduct / BundleExperienceProduct,
//   CreateFlexOfferRequestBodyV2, CreateIndividualBookingRequestBody,
//   CreateGeniePlusBookingRequestBody, CreatePlanningEntitlementsRequest, Errors, …
```

### 7.2 Virtual Queue — `wdpro/virtualqueue/service/model` 🧵
```ts
interface GetQueuesResponse {
  hubs: Hub[]; queues: Queue[];
  responseStatus: QueueStatus; showCastAssistanceCode: boolean;
}
interface Queue {
  queueId: string; name: string; contentId: string; categoryContentId: string;
  externalDefinitionId: string;
  dayPhase: QueueDayPhase; guestIdMode: QueueGuestIdMode;
  currentArrivingGroupStart: number; currentArrivingGroupEnd: number;
  currentArrivingGroupStartDisplayName: string; currentArrivingGroupEndDisplayName: string;
  maxPartySize: number;
  postedQueueStatus: string; postedWaitTime: string; postedWaitTimeTts: string;
  postedSummonReturnWindowMinutes: number;
  nextScheduledOpenTime: string; nextScheduledPartyCreationOpenTime: string;
  howToEnterMessage: string; legalDisclaimer: QueueLegalDisclaimer;
  requiredCurrentGeoRegionId: string;
}
interface Position {                               // = boarding group de l'invité
  queueId: string; boardingGroup: number; boardingGroupDisplayName: string;
  boardingGroupType: BoardingGroupType;
  guestIds: string[]; positionIdHash: string; displayIdentifier: string;
  queuedAt: long; queuedBy: QueuedByType; enteredStandbyAt: string; expiresAt: string;
  progress: number; waitTimeMin: number; waitTimeMax: number;
  anonymousPartySize: number;
  isSummoned: boolean; isExpired: boolean; isReleased: boolean; isImpactedByPno: boolean;
}
// Erreurs : JoinQueueErrorResponse { responseStatus: JoinQueueErrorResponseStatus }
// Party liée : LinkedGuest, LinkedGuestList, TripGuest, TripGuestIneligibleReason, …
```

### 7.3 OneID — `com.disney.id.android` 🧵
```ts
interface Token {                                   // OAuth2 / OIDC
  access_token: string; refresh_token: string; id_token: string;
  expires_in: number; refresh_expires_in: number;
  token_type: string; issued_token_type: string; scope: string;
  profile: { sub; aud; iss; exp; iat; sid };
}
// Guest/profile (GraphQL getUserBySwid) : swid, username, firstName, lastName, email,
//   dateOfBirth, ageBand, addresses[], phones[], entitlements[], linkedAccounts[], displayName, …
// Jetons dérivés : sso_token, streaming_token, consent (OneTrust via createOneTrustToken)
// WDPR wrapper : DisneyToken { ttl: string; type: string; value: string }  ·  DisneyUser
```

### 7.4 Mobile Order — `wdpro/opp/dine/.../ServicesConstants` (clés de corps) 🧵
```ts
// POST moo-dlr .../mobile-ordering-orchestration-service/api/...
interface MooOrderBody {
  storeVNId: string;           // facility (venue)
  items: { itemVNId; itemSku; productType; quantity;
           modifiers?; addOns?; parentItemSku? }[];
  arrivalStartTime: string;    // fenêtre d'arrivée
  mealPeriodType: string;
  diningPlans?: { year; couponCode; entitlementCount }[];
  paymentTypes: string[]; paymentMethodsCoverFullBalance: boolean;
  promotions?: any[]; fraudDescriptor?: string; fraudParameters?: any;
  guestMetadata?: any; appClientId; appSessionId;
}
```

### 7.5 MagicBand BLE — `wdpro/mblecore/api` 🧵
```ts
// GET vmtm/api/v0/ble-ids/by-guest/type/swid/value/{swid}
interface VmmsTokenListResponse { /* liste de jetons BLE par invité */ }
// Entité Room : MbleTokenEntity  ·  Hawkeye : HawkeyeMagicBandPlusTokens (Room)
```

---

## 8. Règles métier

### 8.1 Lightning Lane (`ma/orion`) 🧵
- **Deux produits** : *flex* (Genie+, multi-attractions, créneaux proposés) et *individuals* (ILL, payant,
  sélection de créneau). Chacun décliné **V1/V2** + flux **modification** (`modifications/flex|individuals`)
  et **achat anticipé** (`planningpurchase*`, `planningpurchaseultimateorder`).
- **Cycle** : `GetUserEligibilityController` (éligibilité) → `GetProductsEligibleDates` / `GetProductsAvailability`
  → `CreateFlexOffer`/`CreateIndividualOffer` (offre, avec `eligibleGuests`/`ineligibleGuests`) →
  `CreateFlexBooking`/`CreateIndividualBooking` (réservation → `Booking` + `entitlements`) →
  annulation `DeleteEntitlementsController`.
- **Party & conflits** : offres portant les invités éligibles/inéligibles ; `AssignmentDetails`,
  `Single/MultiExperienceDetails` décrivent l'affectation ; `oneClickToggle` active la réservation « 1 clic ».
- **Achat Genie+** : `CreateGeniePlusOrderController`/`geniev2` + checkout (`ordersv2`, `planningpurchase*`).
- ➜ Remplace la lib `fastpass_lib` de SHDR : même idée (offres → booking → entitlement) mais code,
  endpoints (`selection-svcs.fastpass…/gxp-services`) et DTO **différents**. 🧵

### 8.2 Virtual Queue (`virtualqueue`) 🧵
- Modèle **boarding group** : `Queue.currentArrivingGroupStart/End` (groupe appelé), `Position.boardingGroup`
  (groupe de l'invité), `isSummoned`/`isExpired`/`isReleased`, `expiresAt`, `postedSummonReturnWindowMinutes`.
- **Rejoindre** : party nominative (`guestIds`) **ou** anonyme (`anonymousPartySize`), limité par
  `maxPartySize` ; contrainte géographique `requiredCurrentGeoRegionId` + header géolocation.
- **Redeem** : deep-link `mdx://virtualqueue/redeem?positionIdHash=[hash]`.
- ➜ C'est la vraie « Virtual Queue » US (≠ Standby Pass SHDR). 🧵

### 8.3 Mobile Order (`opp.dine`) 🧵
- Commande multi-items (`items[].itemVNId`) rattachée à un établissement (`storeVNId`), **fenêtre d'arrivée**
  (`arrivalStartTime`, UI `atw`), période de repas (`mealPeriodType`), **dining plans** et coupons,
  contrôle anti-fraude (`fraudDescriptor`/`fraudParameters`). Annulation `reject-order`.

### 8.4 Restauration / DRS (`dine` + `dinecheckin`) 🧵
- Réservation de table (`tools/dining/makeareservation`, `dining/reservation`), **packages**,
  **modification/annulation** (`modification/dining/*`), gestion de conflits, changement d'invité
  (`tools/dining/changeguest`). Check-in self-service (`dinecheckin`, header *time machine* pour tests).
- ➜ Présent sur DLR, **absent** sur SHDR (qui n'a que menus + mobile order).

### 8.5 DAS (`ma/das`) 🧵
- Service d'accès pour invités en situation de handicap : `eligibility`, `availability/experiences`,
  `bookings`, `entitlements`, `users` ; contenu dynamique Couchbase ; deep-link `mdx://magicaccess/fds`.

### 8.6 Portefeuille / MagicBand / Wallet 🧵
- **Billets & pass** : `ticketsandpasses` + `eservices_ui` + checkout commerce (achat/upgrade/renew),
  calendrier de disponibilité `avail-calendar-dlr`.
- **MagicBand+** (`hawkeye`) : appairage BLE, jetons/états en Room, directives proto firmware.
- **MagicBand / MagicMobile** (`mblecore`/`magicble`) : jetons d'accès BLE (`vmtm/api/v0/ble-ids/...`),
  Room `TokenDatabase`, auth BEARER.
- **Google Wallet** (`native_wallet`) : ajout au portefeuille NFC.

### 8.7 Tip Board / My Genie Day (`ma/orion/tipboard`) 🧵
- Agrège parcs/expériences/restauration avec temps d'attente et éligibilité LL par invité
  (`GetParks`/`GetExperiences`/`GetDining`), requiert `x-user-id`. Entrée `mdx://magicaccess/mygenieday?tab=tip`.

---

## 9. Protocole d'auth & requêtes authentifiées (référence)

> **Aucun script fourni, aucun secret.** Description statique du protocole observé, pour comprendre
> comment une requête authentifiée DLR est formée. Toute reproduction doit respecter les règles du
> service (asset en scope, identification, hors maintenance) ; **jamais** de scan/automatisation.

1. **Obtention du jeton** : login via le SDK OneID (`registerdisney.go.com/jgc/v8/client/`,
   `login.disney.com`) → `Token {access_token, refresh_token, id_token, …}` chiffré dans
   `EncryptedSharedPreferences`. Le SWID (`com.oneid.swid`) identifie l'invité.
2. **Requête métier** (WDPR `OAuthApiClient` / `BaseController`) :
   - `Authorization: BEARER <access_token>` (posé par `DisneyMagicAccessAuthInterceptor` / `MbleAuthInterceptor`
     ou la couche OneID selon le service) ;
   - en-têtes MA : `x-user-id` = `{SWID}`, `x-client-id`, `x-client-version`, `x-conversation-id`,
     `x-correlation-id` ; en-têtes **Akamai** anti-bot si activés ;
   - en-têtes spécifiques service (VQ : `X-VQ-*` ; Mobile Order : `X-Disney-Internal-MobileOrder-App-Version` ;
     ticket sales : `X-Conversation-Id`, `appVersion`) ;
   - base URL par service (depuis `environments.bin` 📦), chemin via `appendEncodedPath`, corps JSON.
3. **Renouvellement** : jeton rafraîchi automatiquement par OneID quand `token.needsRefresh` (`/token` +
   `grant_type=refresh_token`). Les intercepteurs métier ne rejouent pas la requête eux-mêmes.
4. **Device binding** : `Device-ID` + `X-Disney-Identity-Device-Token` (grant d'enregistrement de device),
   négociés par OneID.

> ⚠️ Le détail exact des corps de login, l'ordre de la chaîne OkHttp OneID et les secrets device ne sont
> pas entièrement reconstituables statiquement → **capture runtime** nécessaire.

---

## 10. Correspondance concepts génériques Disney ↔ DLR

| Concept générique Disney | Implémentation DLR (code réel) | Note |
| :--- | :--- | :--- |
| Identité (**MyDisney / OneID**) | `com.disney.id.android` (JGC v8, Bearer OAuth2/OIDC, GraphQL) | §3.1, §5.1 |
| **Lightning Lane Multi** (Genie+) | `wdpro/ma/orion/services/ea` — *flex* | §3.2, §8.1 |
| **Individual Lightning Lane** | `wdpro/ma/orion/services/ea` — *individuals* | §8.1 |
| Achat/plan **Genie+** | `ma/orion` *genie/geniev2/planningpurchase* | §8.1 |
| **Tip Board / My Genie Day** | `ma/orion/services/tipboard` (`tipboard-vas`) | §3.5 |
| **Virtual Queue / Boarding Group** | `wdpro/virtualqueue` (`vqguest-svc`) | §3.3, §8.2 |
| **Mobile Order** | `wdpro/opp/dine` (MOO, `moo-dlr`) | §3.4, §8.3 |
| **Réservation de restaurant (DRS)** | `wdpro/dine` + `dinecheckin` (`bookingdine`) | §3.7, §8.4 |
| **DAS** (accès handicap) | `wdpro/ma/das` | §3.6, §8.5 |
| **MagicBand+** | `wdpro/hawkeye` (BLE, Room) | §3.8, §8.6 |
| **MagicBand / MagicMobile** | `wdpro/mblecore` + `magicble` (`vmtm`) | §3.8, §8.6 |
| **Portefeuille (billets/pass)** | `ticketsandpasses` + `eservices_ui` + `commercecheckout` | §3.8, §8.6 |
| **Wallet natif (NFC)** | `com.disney.native_wallet` (Google Wallet) | §3.8 |
| **PhotoPass / Memory Maker** | `wdpro/photopasslib` + `photopass` + `media/ar/plus` | §2.3 |
| Finder / horaires | `wdpro/facilityui` + calendrier Web `explorer-service/calendar/dlr/…` | `DLR_API_SPEC.md` |
| Messagerie / support | SDK **Salesforce In-App** (`iamessage/*`, Retrofit) | §3.9 |
| Push | **Firebase Cloud Messaging** (`ParkLibMessagingService`) | §4.4 |
| Tâches de fond | **WorkManager** (14 `Worker`) | §4.3 |
| Anti-bot gateway | **Akamai** (en-têtes MA) | §5.3 |

---

## Annexe — Différences saillantes SHDR ↔ DLR (toutes code-backed)

| Dimension | SHDR | DLR |
| :--- | :--- | :--- |
| Auth | signature `SHDR_R`/`SHDR_V` + `x-disney-ctoken` | **Bearer OneID** (OAuth2/OIDC) + headers device |
| Coffre de jetons | **AccountManager** Android | **EncryptedSharedPreferences** (OneID) ; AccountManager quasi absent |
| Lightning Lane | `dlr/fastpass_lib` (réutilisée) sur `shdr-gxp-service` | `ma/orion` (flex + individuals) sur `selection-svcs.fastpass` |
| File d'attente | **Standby Pass** (`SHDRStandByPass*`) | **Virtual Queue** (`virtualqueue`, boarding groups) |
| Restauration | menus + mobile order (**pas de résa table**) | **DRS** (`dine`/`dinecheckin`) + mobile order (`opp`) |
| Push | **JPush + Huawei** | **Firebase/FCM** |
| Tâches de fond | **0 Worker** (IntentService/coroutines) | **WorkManager** (14 `Worker`) |
| DB locale | Room + SQLite préembarquée | Room **+ Couchbase Lite** |
| Cartographie | **Baidu** | Google (US) |
| UI serveur | **Tangram/Glimmer** | **Jetpack Compose** + CMS Couchbase (MA) |

---

> 📎 **Provenance** : tout élément ci-dessus provient d'un `Grep`/`Read` réel dans
> `parks/dlr/app/src/main/java/com/disney/**` (26 133 classes `com.disney.*`), croisé avec
> `DLR_API_SPEC.md` (bases `environments.bin` 📦). **Statique** — aucun appel réseau émis, aucune exécution ;
> le code décompilé est traité comme **donnée**. Les corps JSON non typés et le comportement 429/503
> précis restent à compléter par **capture runtime**.
