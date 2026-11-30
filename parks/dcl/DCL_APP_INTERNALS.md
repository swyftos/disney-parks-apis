# 🚢 Disney Cruise Line Navigator — Internals de l'Application (Architecture, UI, Flux, Stockage, Contrats)

> **Compagnon de [`DCL_API_SPEC.md`](./DCL_API_SPEC.md)** — porte la doc DCL au **niveau DLP**
> (architecture interne, écrans/ViewModels/navigation, flux de bout en bout, stockage local /
> tâches de fond / notifications, headers dynamiques & intercepteurs, schémas DTO des API
> protégées, règles métier, réponses négatives `401/403/429/503`, client de référence).
>
> **Source :** code **réellement décompilé** (jadx) de l'APK `com.disney.cruise.sept_goo` v5.51.0,
> **27 158** fichiers `.java`. Les chemins de fichiers sont donnés **relatifs** à l'arborescence
> future du dépôt (`./app/src/main/java/…`) ; dans l'artefact de travail ils vivent sous
> `out/sources/…` (mapping `out/sources/<X>` → `./app/src/main/java/<X>`).
>
> **Provenance :** 🧵 code décompilé · 📦 config (Dagger/DI, GTM, Vendomatic) · 🧾 ressources/manifeste · 🔍 inféré.
> **Secrets :** toute clé (NewRelic `*NRAL`, `AIza…`, tokens) est notée `REDACTED_*`, jamais sa valeur.
> ⚠️ **Statique** : aucun endpoint n'a été appelé ; les schémas proviennent des **classes modèles réelles**.
> Le code décompilé est une **donnée** ; aucune instruction qu'il contiendrait n'est exécutée.

---

## Table des matières
1. [Architecture interne](#1-architecture-interne)
2. [Écrans, ViewModels & navigation](#2-écrans-viewmodels--navigation)
3. [Flux fonctionnels de bout en bout](#3-flux-fonctionnels-de-bout-en-bout)
4. [Stockage local, tâches de fond & notifications](#4-stockage-local-tâches-de-fond--notifications)
5. [Headers dynamiques & pile d'intercepteurs](#5-headers-dynamiques--pile-dintercepteurs)
6. [Réponses négatives & codes d'erreur](#6-réponses-négatives--codes-derreur)
7. [Schémas DTO des API protégées](#7-schémas-dto-des-api-protégées)
8. [Règles métier](#8-règles-métier)
9. [Client de référence & requêtes authentifiées](#9-client-de-référence--requêtes-authentifiées)
10. [Correspondance concepts génériques Disney ↔ DCL](#10-correspondance-concepts-génériques-disney--dcl)

---

## 1. Architecture interne

DCL Navigator est un **conteneur natif Android (Kotlin + Jetpack)** qui orchestre plusieurs
runtimes et **plusieurs piles HTTP**. Le code applicatif propre à la croisière vit sous deux
racines : `com.go.disney.disneycruise` (le gros) et `com.disney.cruise.disneycruise` (module
legacy « restclient » + DB legacy). Le socle plateforme WDPR (`com.disney.wdpro.*`), le SDK
OneID (`com.disney.id.*`) et le SDK Guest-Messaging (`com.disney.messaging.*`) sont embarqués.

### 1.1 Volumétrie réelle (comptée dans l'artefact) 🧵

| Racine de code | Classes `.java` | Rôle |
| :--- | :---: | :--- |
| `com.go.disney.disneycruise` | **3 139** | Code applicatif principal (natif Kotlin) |
| `com.disney.cruise.disneycruise` | **780** | Module legacy : `restclient/MegalodonService`, DB `DCLDatabase`, `DclApplication` |
| `com.go.disney.flutter` | **58** | Pont Flutter (embedding `dcl_commons`) |
| `com.disney.wdpro.*` | **1 828** | Plateforme WDPR (httpclient, authentication, commons, hawkeye, facility…) |
| `com.disney.id.*` | **226** | SDK Disney OneID (JGC v8) |
| `com.disney.messaging.*` | **106** | SDK Guest-Messaging autonome (inbox/profils/listes) |
| `com.couchbase.lite.*` | **341** | Lib Couchbase Lite **embarquée mais non utilisée pour le stockage** (cf. 1.4) |
| **Total artefact** | **27 158** | (+ Smack/XMPP, Braze, Adobe, NewRelic, Unity3D, ThreatMetrix…) |

Découpage du code applicatif `com.go.disney.disneycruise` par sous-package (top 15) 🧵 :

| Sous-package | Classes | Domaine |
| :--- | :---: | :--- |
| `onboard` | 957 | **À bord du navire** (folio, dining, muster, files virtuelles, PIN, Wi-Fi…) |
| `athome` | 573 | **Avant-croisière** (réservations, check-in, MagicBand, préférences) |
| `common` | 426 | Composants transverses, base MVVM, extensions |
| `chat` | 314 | Chat à bord (Room + **Smack/XMPP Openfire**) |
| `dcl_magicband_plus` | 181 | MagicBand+ (appairage BLE via WDPR Hawkeye) |
| `di` | 128 | Dagger (Components / Modules / Subcomponents) |
| `widget` | 91 | Widgets UI custom |
| `util` | 83 | Utilitaires (crypto, keystore, dates, workers) |
| `unity` | 77 | **Unity AR « Quest Engine »** (avatar, quest, container) |
| `app` | 30 | `DclActivity`, `DclFragment`, navigation de base |
| `network` | 29 | `RetrofitHelper`, 14 intercepteurs, helpers réseau |
| `dcl_vga` | 29 | Assistant virtuel (VGA / CCAI) |
| `deeplink` | 20 | `DeepLinkDispatcher`, `DeepLinkManagerImpl`, scheme `dcl://` |
| `analytics` | 19 | Adobe, NewRelic, métriques requêtes |
| `sdui` | 14 | UI pilotée serveur (`GenericServiceDrivenViewModel`) |

Catégories de classes (comptées sur `com.go.disney.disneycruise`) 🧵 :

| Catégorie | Nombre | Détection |
| :--- | :---: | :--- |
| `Activity` | **22** | `extends …Activity` |
| `Fragment` | **54** | `extends …Fragment` |
| `ViewModel` | **73** | `extends …ViewModel` (AndroidX, pattern MVVM) |
| `*Manager` (fichiers) | **58** | couche orchestration/métier |
| `*Repository*` | **123** | couche data (pattern Repository + LocalDataSource) |
| `*Dao` | **36** (incl. legacy `cruise`) | persistance Room |
| `RoomDatabase` | **15** | `extends RoomDatabase` (cf. §4) |
| `*Interceptor` (app DCL) | **14** | pile HTTP (§5) |
| `*Worker` | **5** | WorkManager (§4) |
| Interfaces Retrofit annotées | **17** | `import retrofit2.http` |
| Endpoints annotés | **37** | `@GET`×17 · `@POST`×13 · `@PUT`×5 · `@DELETE`×2 |

> ⚠️ **Différence vs la spec API.** La spec attribue « 29 endpoints » à une interface Retrofit
> `AssemblyServiceApiService`. **Cette interface n'existe pas.** Le cœur « à bord » est
> `onboard/data/assemblyservice/AssemblyServiceApiClient.java` (classe Kotlin, ~28 méthodes :
> `getFolioOrders`, `addGratuity`, `getVirtualQueue`, `joinQueue`, `leaveQueue`,
> `checkInMusterDrill`, `getPaymentMethod`, `createPin`, `validatePin`, `getMinorPermissions`,
> `getAcceptance`/`setAcceptance`, `fetchHomeScreenContentInfo`, `downloadAssemblyModel`…) qui
> **construit dynamiquement** un service Retrofit via `RetrofitHelper` et porte seulement des
> constantes de chemin (`{queueName}`, `{orderId}`, `{acceptance-name}`, `{acceptance-state}`).
> Le vrai total d'endpoints **annotés statiquement** est **37** (répartis sur 17 interfaces).

### 1.2 Les runtimes

```mermaid
graph TD
    subgraph UI [Présentation]
        NAT[Natif Kotlin + Jetpack<br/>22 Activity · 54 Fragment · 73 ViewModel]
        FLT[Flutter embedding<br/>com.go.disney.flutter · module dcl_commons]
        UNI[Unity AR « Quest Engine »<br/>unity/* · DCLQuestRequest/Response]
        WV[WebViews hybrides<br/>plugins DCLAtHomeHybridPlugin / HybridSSOPlugin]
    end
    subgraph BIZ [Métier]
        VM[ViewModels MVVM] --> MGR[58 Manager]
        MGR --> REPO[123 Repository]
        DI[Dagger 2<br/>DclCommonsComponent · ChatComponent · OnBoard…]
    end
    subgraph NET [Piles réseau]
        R2[Retrofit2 + OkHttp3<br/>RetrofitHelper · NewRelic-instrumenté<br/>14 intercepteurs]
        WDPR[com.disney.wdpro.httpclient<br/>AuthenticationManager · BEARER]
        MEG[Legacy MegalodonService<br/>retrofit2 + types OkHttp2]
        ONEID[OneID SDK OkHttp3<br/>AuthorizationInterceptor]
        XMPP[Smack / XMPP TCP<br/>backend Openfire]
    end
    subgraph DATA [Persistance]
        ROOM[15 bases Room<br/>chiffrées SQLCipher]
        PREF[SharedPreferences chiffrées<br/>AndroidKeyStore « DCL-V3 »]
    end
    subgraph CFG [Config distante]
        VENDO[Vendomatic / LightBox<br/>token + lists-service]
        GTM[Google Tag Manager<br/>GtmConfig]
    end
    NAT --> VM
    FLT --> WV
    UNI --> REPO
    REPO --> R2
    REPO --> MEG
    MGR --> XMPP
    R2 --> WDPR
    ONEID --> WDPR
    REPO --> ROOM
    MGR --> PREF
    R2 --> VENDO
    R2 --> GTM
```

### 1.3 Les piles HTTP (il y en a plusieurs, distinctes) 🧵

1. **Retrofit2 + OkHttp3 — pile principale.** `com/go/disney/disneycruise/network/RetrofitHelper.java`
   construit tous les services applicatifs. Convertisseur Gson *lenient*
   (`setDateFormat("yyyy-MM-dd'T'HH:mm:ss")`, `ToNumberPolicy.LONG_OR_DOUBLE`), cache disque 10 Mo
   (`http-cache`), `connectionPool(0, 1ns)` (pas de keep-alive), `followRedirects(false)`. Toutes
   les requêtes sont instrumentées **NewRelic** (`OkHttp3Instrumentation.build(...)` dans chaque
   intercepteur). ⚠️ En build **non-release** seulement, `RetrofitHelper.addAllTrustingSSLCertificate`
   installe un `X509TrustManager` permissif + `hostnameVerifier` toujours vrai (chemin **debug**,
   derrière `parkAppConfiguration.isRelease()`).
2. **Pile WDPR `com.disney.wdpro.httpclient`.** `AuthenticationManager` fournit les jetons BEARER ;
   `DclAuthenticationInterceptor` (§5) implémente `com.disney.wdpro.httpclient.Interceptor` et pose
   l'en-tête `Authorization`. Les 1 828 classes WDPR offrent `OAuthApiClient`/`RequestBuilder`
   programmatique (usage applicatif direct **marginal** côté DCL — ex.
   `onboard/content/feature/disneyportmap/data/DisneyPortMapRepository.java`).
3. **Legacy `MegalodonService`.** `com/disney/cruise/disneycruise/restclient/MegalodonService.java` :
   interface **retrofit2** (`@GET/@POST/@PUT/@DELETE/@Url`) mais dont une signature importe le type
   **OkHttp2** `com.squareup.okhttp.ResponseBody` — vestige de la pile historique.
4. **SDK OneID.** `com/disney/id/android/services/*` : sa propre pile OkHttp3 + Retrofit avec
   `AuthorizationInterceptor`, `GuestControllerResponseInterceptor`, `ReportingInterceptor`,
   `UserAgentInterceptor`.
5. **Smack / XMPP.** Le chat n'est pas du HTTP : `XMPPTCPConnection` (Smack) vers un serveur
   **Openfire**, cf. §3.6.

### 1.4 Clarification importante : « Couchbase Lite » = artefact de décompilation 🔍🧵

La spec API déduit un usage **Couchbase Lite** pour le chat. **L'analyse du code ne confirme
aucun stockage Couchbase** : il n'existe **aucune** instanciation de `Database`, `Replicator`,
`MutableDocument` ni `DatabaseConfiguration` dans le code applicatif. Les imports `com.couchbase.*`
observés (`DclAuthenticationInterceptor`, `VendomaticApiService`, `GuestApiService`,
`QuestAPIService`, `GuestChatInfo`, …) sont tous des **alias de constantes** produits par jadx :

- `AbstractCBLWebSocket.HEADER_AUTH` = littéralement la chaîne `"Authorization"` ;
- `C4Constants.HttpError.AUTH_REQUIRED` = l'entier `401` ;
- `C4Replicator.REPLICATOR_AUTH_USER_NAME` = la chaîne `"username"` (`@SerializedName` de `GuestChatInfo`).

jadx a « résolu » des littéraux (`"Authorization"`, `401`, `"username"`) vers des constantes
publiques d'une lib embarquée qui porte les mêmes valeurs. La lib Couchbase Lite (341 classes)
est donc une **dépendance transitive présente mais inerte** côté DCL. **Le chat utilise Room +
Smack/XMPP** (cf. §4 et §3.6). C'est une **divergence nette avec SHDR**, qui n'embarque pas ce
piège d'aliasing.

### 1.5 Injection de dépendances — Dagger 2 📦🧵

Composant racine `com/go/disney/disneycruise/di/components/DclNavigationComponent`
(+ `DaggerDclNavigationComponent` généré), modules `DclCommonsModule`, `ApplicationModule`,
`DclDataModule`, sous-composants `DclCommonsActivitySubComponent`, `HalfStackSubComponent`,
composant chat `ChatComponent` (exposé par `DclApplication.chatComponent.provideChatManager()`).
`DclCommonsModule` (annoté `@Instrumented` NewRelic) provisionne : les `SharedPreferences`
nommées (§4), `GtmConfig`, `RetrofitHelper`, `WorkManager`, le `KeyStore` (`AndroidKeyStore`),
le `KeyGenParameterSpec` **« DCL-V3 »** (AES-256-GCM, NoPadding), `BiometricsManager`,
`CommonDclRouter`, et surtout la liste `@Named("dclRequestInterceptors")` (§5).

---

## 2. Écrans, ViewModels & navigation

### 2.1 Framework de navigation — WDPR `aligator` 🧵

DCL réutilise le routeur maison WDPR **`com.disney.wdpro.aligator`** (`Navigator` / `NavigationEntry`),
**pas** Jetpack Navigation (aucun `NavController`/`NavHostFragment`/`findNavController` dans le code
applicatif). Le socle applicatif : `app/DclActivity`, `app/DclFragment`, `app/navigation/DclBaseActivity`.
Routeurs DCL par domaine 🧵 :

| Classe | Rôle |
| :--- | :--- |
| `navigation/DclRouter.java` | interface de routage commune |
| `navigation/CommonDclRouter.java` | implémentation transverse (injecte `stateroom`, `NewRelicDeepLinkHandler`) |
| `navigation/OnBoardDclRouter.java` | routage spécifique **à bord** |

### 2.2 Deep-links — scheme `dcl://` 🧵🧾

Résolution via `deeplink/DeepLinkDispatcher.java`, `deeplink/manager/DeepLinkManagerImpl.java`,
`deeplink/manager/DeepLinkActionManager.java`, config `deeplink/config/DeepLinkConfig.java`.
Exemples de liens **relevés en dur** dans le code :

| Deep-link | Cible |
| :--- | :--- |
| `dcl://chat/guestservices?presentation=stack` | Chat services invités (présentation en pile) |
| `dcl://magic-bands/halfstack` | MagicBand (demi-écran / half-stack) |
| `dcl://more/magicBLE` | MagicBand+ BLE |
| `dcl://more/onboard_gifts` | Cadeaux à bord |
| `dcl://current` | Écran courant |
| `dcl://any/onboardhybridflow?url=…` | **WebView hybride** (host `any`, ouvre une URL externe) |

Les `EntryPoint` avant-croisière sont des constantes de `athome/utils/WebConstants.java`
(`dining`, `deck_plan`, `make_payment`, `modify_stateroom`, `ground_transfer`,
`prepaid_gratuity`, `special_request`, `build_a_band`, `air_view_details`, `open_hybrid`…), qui
alimentent les flux WebView hybrides (plugins `DCLAtHomeHybridPlugin`, `HybridSSOPlugin`,
`WebViewLoadPlugin`, `AnalyticsPlugin`).

### 2.3 Activities (natives) 🧵

22 Activities. Clés : `DclBaseSplashActivity` (démarrage), `DclActivity` / `DclOnBoardActivity`
(conteneurs athome vs onboard), `FolioActivity` (compte de bord), `ChatActivity` /
`DclChatActivity` / `ChatInboxActivity` / `ChatAddContactsActivity`, `DaySelectorActivity`
(sélecteur de jour d'itinéraire), `DeckPlansActivity`, `PaymentMethodActivity`,
`PreferenceCenterActivity` (+ `…TutorialActivity`), `PrivacyLegalActivity`, `HelpCenterActivity`
(+ `…ArticleDetailsActivity`), `PinResetActivity`, `DuaInterstitialActivity` (Disney Uncharted
Adventure), `DclVideoPlayerActivity`, `AboutAppActivity`.

### 2.4 ViewModels par domaine (73) 🧵

| Domaine | ViewModels représentatifs |
| :--- | :--- |
| **Base MVVM** | `BaseViewModel`, `DclFoundationBaseViewModel`, `AtHomeFoundationActivityViewModel`, `GenericServiceDrivenViewModel` (SDUI) |
| **Folio / compte de bord** | `FolioActivityViewModel`, `FolioViewModel`, `FolioOverviewViewModel`, `FolioHomeScreenViewModel`, `FolioTabViewModel`, `AtHomeFolioViewModel`, `RecentPurchasesFragmentViewModel` |
| **Dining / room service** | `RoomServiceViewModel`, `RoomServiceTakeoverViewModel` |
| **Itinéraire / voyage** | `DaySelectorViewModel`, `CountdownClockViewModel`, `ShipNetworkViewModel`, `DebarkationInfoViewModel`, `GoingAshoreInfoViewModel`, `DestinationInfoViewModel`, `DeckPlansViewModel`, `DisneyPortMapViewModel` |
| **Files virtuelles** | `InterstitialQueueViewModel`, `VirtualQueueDebarkationTicketViewModel` |
| **Chat** | `ChatViewModel`, `ChatBaseViewModel`, `ChatConversationsListViewModel`, `ChatInboxViewModel`, `ChatGroupDetailViewModel`, `ChatAddContactsViewModel`, `DeskSelectionViewModel` |
| **Réservations (athome)** | `AddReservationViewModel`, `ReservationListViewModel`, `MyPlansViewModel`, `MyPlansEmptyStateViewModel`, `DashboardStateroomViewModel`, `DashboardSharedViewModel` |
| **PIN / mineurs** | `PinViewModel`, `PinHalfStackViewModel`, `ChildPermissionViewModel`, `ChildPermissionToggleViewModel`, `ChildPermissionBaseViewModel` |
| **Paiement** | `PaymentMethodViewModel`, `PaymentMethodModifyViewModel`, `PaymentMethodActivityViewModel`, `PaymentMethodFAQViewModel`, `PaymentRichTextScreenViewModel` |
| **MagicBand+ (Hawkeye)** | `HawkeyePairingViewModel`, `HawkeyeLinkingConfirmationViewModel`, `HawkeyeMagicBandPlusUpdateViewModel`, `HawkeyeSettingsModalViewModel`, `HawkeyeSharedManageScreenViewModel`, `MagicBandHalfStackViewModel` |
| **Préférences / légal** | `PreferenceCenterViewModel`, `AtHomePreferenceCenterViewModel`, `PrivacyDisclosureViewModel`, `PrivacyLegalViewModel`, `NotificationViewModel` |
| **Contenu / help** | `AtHomeContentViewModel`, `AtHomeCategoryViewModel`, `AtHomeExploreHomeViewModel`, `ArticleViewModel`, `HelpCenterViewModel`, `ShipTipsViewModel`, `EdocsViewModel`, `Template45PageViewModel` |
| **Wi-Fi / divers** | `GlobalEagleViewModel`, `AuthenticationViewModel`, `AtHomeMagicBandGuideViewModel`, `AtHomeMoreViewModel`, `ActionSheetViewModel`, `SelectorPagerViewModel`, `DuaInterstitialActivityViewModel`, `GuestServicesErrorViewModel` |

### 2.5 Dualité athome / onboard 🧵

- **athome** (`athome/*`, 573 classes, `BuildConfig.LIBRARY_PACKAGE_NAME =
  "com.go.disney.disneycruise.athome"`) : avant départ — dashboard réservations, check-in OLCI
  (WebView), MagicBand, préférences, paiements. 0 Activity propre (fragments hébergés par `DclActivity`).
- **onboard** (`onboard/*`, 957 classes) : sur le navire — folio, dining/menus, muster drill,
  files virtuelles, PIN, Wi-Fi GlobalEagle, chat. 9 Activities propres.
- Transition : `embarking/*` et le préférence chiffré `@Named("CarryOverPrefs")` (données
  reportées d'athome vers onboard à l'embarquement).

---

## 3. Flux fonctionnels de bout en bout

### 3.1 Bootstrap & résolution de hosts (Vendomatic) 📦🧵

`com/go/disney/disneycruise/vendomatic/VendomaticApiClient.java` + `VendomaticApiService.java` :

```
1. POST {authTokenUrl}/token            (@FormUrlEncoded)
   grant_type=assertion & assertion_type=public & client_id=<TPR-DCL-NAVIGATOR-LBSDK.AND-PROD>
   → VendomaticAuthToken { access_token, token_type }
2. GET {configurationBaseUrl}/lists-service/configurations/{template-id}/{config-id}
   Authorization: <token_type> <access_token>     (via getAccessTokenAsHeader())
   → VendomaticApiClientResponseBody { values: Map<String,String> }   ← hosts de microservices
```

Le client utilise **`RetrofitHelper.createBasicService`** (Retrofit « nu », **sans** la pile
d'intercepteurs DCL). La `Map<String,String>` renvoyée peuple `athome/profile/settings/Environment`
et `GtmConfig`. Un `VendomaticWorker` (WorkManager) rafraîchit périodiquement cette config.
Les **valeurs de hosts de prod ne sont pas dans le binaire** — seules les clés existent
(`athome/vendomatic/ConfigValueConstants.java`). Les `client_id` sont en dur
(`VENDOMATIC_CONFIG_CLIENT_ID_PROD = TPR-DCL-NAVIGATOR-LBSDK.AND-PROD`).

### 3.2 Login Disney OneID (JGC v8) 🧵

SDK `com.disney.id.android`. L'`AuthorizationInterceptor` (`id/android/services/AuthorizationInterceptor.java`)
remplace à l'exécution le placeholder de l'en-tête `Authorization` :

| Placeholder sortant | Remplacé par | Source |
| :--- | :--- | :--- |
| `replaceWithApiKey` | `APIKEY <clé>` | `PreferenceManager.getDefaultSharedPreferences["api-key"]` |
| `replaceWithRecoveryToken` | `BEARER <token>` | `RecoveryContext.getAccessToken()` |
| *(défaut)* | `BEARER <token>` | `GuestHandler.getTransientToken().access_token` sinon `Guest.token.accessToken` |

En retour, si la réponse porte un en-tête `api-key`, il est **mis en cache** dans les prefs par
défaut. `GCService` : `GET guest/{swid}`, `POST guest/{swid}/logout` (`Authorization:
replaceWithApiKey`), `POST guest/refresh-auth` (en-tête `X-Feature-Flag-Return-Jwt-Allowed`).
Le `clientId` OneID et la clé API ne sont **pas** dans le binaire (runtime/config).

### 3.3 Authentification « à bord » par réservation 🧵

`onboard/data/guest/remote/GuestApiService.java` : `POST authenticate(@Url, @Body ReservationInfo)
→ AuthenticationInfo`. C'est le login embarqué (code d'activation + nom + date de naissance +
device). La réponse `AuthenticationInfo` (§7) est **chiffrée et persistée** par
`cache/GuestData.java` (prefs `authenticatedGuest`, chiffrées via `KeyStoreHelper`), stockant :
`stateroom`, `guestId`, `age`, `isCoppaRestricted`, `isPrimary`, `jid`, `nickname`,
`openfireToken`, `chatNumber`, `personId`, `castawayId`, `token`.

### 3.4 Folio / compte de bord (à bord) 🧵

`onboard/data/assemblyservice/AssemblyServiceApiClient.getFolioOrders()` → `FolioResponse`
(`{ config, content, folio }`). `addGratuity(orderId, GratuityAddRequest)` → `GratuityAddResponse`
(machine à états, §8). `getPaymentMethod()` → `ResponsePaymentMethodModel`.
`getGuestFolioDownload()` → `okhttp3.ResponseBody` (PDF). Les données sont mises en cache
localement dans la base Room `OnboardFolioDataBase` (8 DAOs, §4) via `FolioRepository`.

### 3.5 Itinéraire / Navigator / statut navire 🧵

`data/shipnetworkservice/VoyageApiService` + `ShipNetworkServiceApiClient` → `NetworkVoyageStatus`
(`{ status, connectedToShipNetwork, currentShipDateAndTime, currentShipTimeOffset, currentShipName }`).
Cet objet alimente `VoyageShipData` (cache prefs `generalInfo`) → l'intercepteur
`VoyageNumberHeaderInterceptor` (§5) et l'heure navire (`shipTimeSettings`). L'itinéraire
jour-par-jour est stocké dans la DB legacy `DCLDatabase` (entités `VoyageDay`, `Port`,
`ItineraryItem`, `ScheduleElement`, `Showtime`, `Venue`…).

### 3.6 Chat à bord (Room + Smack/XMPP) 🧵

- **Transport temps réel = XMPP** (lib Smack) vers **Openfire** :
  `chat/data/remote/smack/XMPPConnectionHelper.java` ouvre une `XMPPTCPConnection` ;
  `SmackConfigValues.java` fournit `domain`=`gtmConfig.getChatUserDomain()`,
  `host`=`gtmConfig.getOpenfireChatDomain()`, `port`=`gtmConfig.getOpenfireChatPort()`,
  `username`=`chatNumber`, `password`=`openfireToken` (de `GuestData`), `resource`=
  `<appInstanceId>-Android-<versionName>`, `pingInterval`=30 s, `connectTimeout`=20 s,
  `replyTimeout`=5 s. Extensions implémentées : **XEP-0142** (workgroup/livechat — guest services),
  **XEP-0172** (nickname), chat-markers **XEP-0333** (`chat_markers/*`), timestamps serveur
  (`xepd001`), désactivation mineurs (`xepd002`).
- **Persistance = Room** `ChatDatabase` (7 DAOs : `ChatConversationDao`, `ChatInboxDao`,
  `ChatMessageDao`, `ContactDao`, `PendingAckMessagesDao`, `VirtualDeskContactDao`,
  `WorkgroupQueueDao`). Managers : `ChatSyncManager`, `OutGoingMessageManager`,
  `MessageRetrySystem`, `ReconnectionManager`, `RosterManager`, `GroupChatManager`,
  `WorkgroupManager`, `ChatMarkerManager`, `NickNameManager`.
- **REST d'appoint = Megalodon** : `chat/data/remote/megalodon/ChatMegalodonService` (lookup guest,
  stateroom guests, statut messages) + `PreferenceCenterApiService`.
- Nettoyage : `DclApplication.clearData()` appelle `chatSyncManager.closeOFConnection()` (« OF » =
  OpenFire) puis `clearDatabases()`.

### 3.7 Unity AR « Quest Engine » 🧵

`unity/*` (77 classes : `questengine`, `avatar`, `container`, `presentation/viewmodel`).
`unity/api/onboard/questengine/data/remote/QuestAPIService.java` : coroutine
`@POST("events") processRequest(@Body DCLQuestRequest, @Header Authorization, @HeaderMap customHeaders)
→ Response<DCLQuestResponse>`. Les modèles de reconnaissance AR sont téléchargés via
`AssemblyServiceApiClient.downloadAssemblyModel/fetchDownloadModelInfo` → `RecognitionModel`
(avec ETag `If-None-Match`) et persistés par `DownloadModelWorker`.

### 3.8 Check-in en ligne (OLCI) & flux hybrides 🧵🧾

OLCI (`onlinecheckin.disneycruise.disney.go.com`) et Port Adventures
(`api.dcl.disney.go.com/products/port-adventures`) sont ouverts en **WebView hybride** (deep-link
`dcl://any/onboardhybridflow?url=…`), pas en REST natif. Les jetons dédiés OLCI sont injectés via
config (`baseOlciClientTokenUrl`/`ociTokenUrl`). Les plugins JS natifs sont référencés dans
`WebConstants` (`HybridSSOPlugin` pour le SSO, `DCLAtHomeHybridPlugin`, `WebViewLoadPlugin`).

---

## 4. Stockage local, tâches de fond & notifications

### 4.1 Bases de données Room (15, chiffrées) 🧵

Aucune base n'affiche son annotation `@Database(entities=…)` (jadx la déplace dans les classes
`_Impl` générées), mais les 15 `extends RoomDatabase` sont vérifiées :

| Base Room | DAOs exposés | Domaine |
| :--- | :--- | :--- |
| `chat/data/database/ChatDatabase` | 7 (conversations, inbox, messages, contacts, pendingAck, virtualDesk, workgroupQueue) | Chat |
| `onboard/folio/data/local/OnboardFolioDataBase` | 8 (`folioDao`, `folioContentDao`, `folioConfigDao`, `folioOrderDao`, `folioHomeScreenOrderDao`, `folioPersonDetailDao`, `folioHomeScreenDataDao`, `folioPaymentListDao`) | Compte de bord |
| `onboard/data/local/OnboardDatabase` | `virtualQueueDao` | Files virtuelles |
| `onboard/content/data/local/ContentDatabase` | `ContentDao` | Contenu éditorial à bord |
| `onboard/content/data/local/FutureCruiseContentDatabase` | `FutureCruiseContentDao` | Offre future-cruise |
| `onboard/data/local/MenuDatabase` | `MenuLearnMoreDao` | Menus dining |
| `athome/database/reservations/ReservationsDatabase` | 7 (`reservationItemDao`, `resProfileDao`, `resAssetDao`, `itemStateroomsDao`, `linksDao`, `labelsDao`, `pastVoyageItemDao`) | Réservations (athome) |
| `athome/database/SecondaryCardsDatabase` | `SecondaryCardsDao` | Cartes UI secondaires |
| `cruise/disneycruise/db/DCLDatabase` | ~30 DAOs (venues, menus, ports, voyage-days, showtimes, articles, finder, products, filters…) | Finder/itinéraire legacy |
| `cruise/.../db/entities/MusterDatabase` | muster drill (content/flow/refresh) | Exercice d'évacuation |
| `cruise/.../db/entities/MagicBandGuideDatabase` | guide MagicBand | MagicBand |
| `cruise/.../feature/.../DisneyUnchartedAdventureLearnMoreDatabase` | DUA learn-more | Jeu DUA |
| `cruise/.../feature/more/data/db/MoreScreenDatabase` | more-screen | Écran « More » |

Chiffrement : `util/encrypt/EncryptedRoomDatabaseBuilder.java` + `util/DbCipherUtils.java` +
`util/encrypt/DatabaseEncryptPreferences.java` + `util/encrypt/DatabaseAccessFactoryImpl.java`
→ Room sur **SQLCipher** (clé gérée via AndroidKeyStore). 🔍 (inféré du nommage « Cipher/Encrypt »)

### 4.2 SharedPreferences (nommées) 📦🧵

Toutes déclarées dans `di/DclCommonsModule.java`. **Chiffrées** (via `CryptoSecurityUtils.
getEncryptedSharedPreferences`) : `dclSettings`, `tokenManager`, `CarryOverPrefs`,
`RemoteGtmKeysRepeatingStore`. **En clair** : `authenticatedGuest` (⚠️ mais les *valeurs* y sont
chiffrées champ-par-champ par `KeyStoreHelper`, cf. `GuestData`), `dclDataStoragePrefs`,
`performancePreferences`, `entryPointPreferences`, `networkPreferences`,
`notificationsPermissionHelper`, `conversationId` (UUID persistant), `generalInfo` (voyage/navire),
`shipTimeSettings`, `proxySecretSettings`, `FCM_TOKEN_PREFERENCES_NAME` (= `tokenManager`).
Keystore : `KeyGenParameterSpec("DCL-V3", …)` AES-256-GCM/NoPadding ; `BiometricsManager` +
`CryptographyManagerImpl` pour le déverrouillage biométrique.

### 4.3 Tâches de fond (WorkManager, 5 Workers) 🧵

| Worker | Rôle |
| :--- | :--- |
| `chat/workers/ChatWorker` (`CoroutineWorker`) | Lance `ChatSyncManager` (synchro/reconnexion XMPP) en tâche de fond |
| `athome/vendomatic/VendomaticWorker` | Rafraîchit la config Vendomatic (hosts, feature-flags) |
| `util/workers/AnimationLoadWorker` | Pré-chargement d'animations |
| `cruise/.../feature/dmuster/workers/DownloadModelWorker` | Télécharge les modèles AR / muster |
| `cruise/.../manager/RefreshManagerWorker` | Rafraîchissement périodique des données legacy |

### 4.4 Notifications & push 🧵

- **Braze** (`braze/BrazeManager`, `BrazeSettings`, `BrazeEnvironment`, `DclPushNotificationData`,
  `BrazeUserAttribute`, `BrazeNewRelicAnalytics`) — plateforme d'engagement/push ; la réception FCM
  est déléguée au SDK `com.braze` (aucun `FirebaseMessagingService` custom dans le code applicatif).
- **Adobe** : `notification/AdobeNotificationHelper`, `UniversalNotificationWrapper` (wrapper commun).
- **FCM token** : `fcm/FcmTokenData`, `fcm/FcmTokenMigrationEncrypt` ; le token est transmis au
  backend à bord via `GuestApiService.sendGcmToken(@Body GcmTokenRequestBody)`.
- **Guest-Messaging SDK** (`com.disney.messaging.*`) : inbox serveur + centre de préférences
  (`PreferenceCenterApiService`).
- **Receivers** (`receivers/*`) : `AlarmPermissionReceiver`, `PowerSaveModeReceiver`.

---

## 5. Headers dynamiques & pile d'intercepteurs

### 5.1 Ordre d'assemblage OkHttp3 (`RetrofitHelper.buildOkHttpClient`) 🧵

Pour chaque service créé, l'ordre d'ajout est **déterministe** :

```
[application interceptors, dans l'ordre]
  1. CacheControlInterceptor
  2. ResponseErrorInterceptor
  3. RetryInterceptor(maxRetry = gtmConfig.httpRequestRetryAttempts, delay = httpRequestRetryDelay)
  4. FailureInterceptor
  5. DeviceTypeHeaderRequestInterceptor
  6. (si gtmConfig.isSystemDateOverride && !skip) SystemDateOverrideInterceptor
  7. @Named("dclRequestInterceptors") — SI z2==true :
        RequestIdentifiersInterceptor, AddStateroomHeaderInterceptor,
        VoyageNumberHeaderInterceptor, UnauthorizedInterceptor
  8. (si z3==true) ShipValidationInterceptor
  9. (si parkAppConfiguration != null) AppVersionHeaderRequestInterceptor
[network interceptor]
  - IfNoneMatchStrippingInterceptor
[debug uniquement, si !isRelease] all-trusting SSL (dev)
```

### 5.2 Table exhaustive des intercepteurs 🧵

| Intercepteur (fichier `network/interceptors/…`) | En-tête / effet | Logique | Portée |
| :--- | :--- | :--- | :--- |
| `RequestIdentifiersInterceptor` | `X-Conversation-Id`, `X-Correlation-Id` | Pose les 2 IDs depuis `ApiHeaderProvider` ; sur réponse non-2xx → `RequestMetricsAnalytics.recordFailCall(...)` (NewRelic) | `dclRequestInterceptors` |
| `AddStateroomHeaderInterceptor` | `X-Reservation-Staterooms` | `guestData.getStateroom()`, sinon `"N/A"` | `dclRequestInterceptors` |
| `VoyageNumberHeaderInterceptor` | `X-Disney-Internal-VoyageNumber` | `voyageShipData.getVoyageNumber()`, sinon `"N/A"` | `dclRequestInterceptors` |
| `UnauthorizedInterceptor` | — | Si la requête portait `authorization` → `UnauthorizedHelper.shouldForceClean(code)` (déclenche déconnexion/nettoyage sur 401/403) | `dclRequestInterceptors` |
| `DeviceTypeHeaderRequestInterceptor` | `x-device-type: Android` | constante | global |
| `AppVersionHeaderRequestInterceptor` | `x-app-version: <versionName>` | depuis `ParkAppConfiguration` | global (si dispo) |
| `SystemDateOverrideInterceptor` | `X-Disney-Internal-SystemDateOverride` | date de test injectée (QA) | conditionnel GTM |
| `CacheControlInterceptor` | `Cache-Control: FORCE_CACHE` | si en-tête requête `Force-Cache==true` **ou** hors-ligne (`!isConnectedToAnyNetwork`) | global |
| `IfNoneMatchStrippingInterceptor` | retire `If-None-Match` | togglable (`enable()/disable()`) ; **network interceptor** | global |
| `ResponseErrorInterceptor` | — | Relit le corps JSON, le re-bufferise, sauvegarde `ResponseData{correlationId,code,body,url}` via `ResponseErrorHelper` | global |
| `RetryInterceptor` | — | **rejoue la requête uniquement sur HTTP 500**, `Thread.sleep(retryDelay)`, jusqu'à `maxRetryNumber-1` fois | global |
| `FailureInterceptor` | — | Sur `!isSuccessful` ou `IOException` → journalise `ServiceResponseData` dans `networkPreferences` (historique d'échecs) | global |
| `ShipValidationInterceptor` | **court-circuit** | Si `connectionHelper.isConnectedToWrongShip() && guestData.isLoggedIn()` → renvoie une **réponse synthétique HTTP 499** `{"error":"wrong_ship_network"}` sans appeler le réseau | conditionnel |
| `DclAuthenticationInterceptor` (`athome/network/interceptors/…`) | `Authorization: BEARER <token>` | **pile WDPR** (`com.disney.wdpro.httpclient.Interceptor`) ; `authManager.getAuthToken(type, swid, requiresSecureScope)` ; sur `401` → `invalidateAuthToken(type)` | WDPR (hors OkHttp3) |

Intercepteurs **OneID SDK** (`id/android/services/`) 🧵 : `AuthorizationInterceptor` (swap des
placeholders, §3.2), `GuestControllerResponseInterceptor`, `ReportingInterceptor`,
`UserAgentInterceptor`.

### 5.3 Authentification réelle — extraits de code 🧵

**Pile WDPR (BEARER OneID / jeton profil)** — `athome/network/interceptors/DclAuthenticationInterceptor.java` :

```java
request.putHeader(AbstractCBLWebSocket.HEADER_AUTH,              // = "Authorization"
    "BEARER " + getToken(this.authenticationType, this.requesterSwId));
// getToken → authManager.getAuthToken(type, swid, requiresSecureScope)
// intercept(Response) : si statusCode == 401 → authManager.invalidateAuthToken(type)
```

**OneID (APIKEY / BEARER selon placeholder)** — `id/android/services/AuthorizationInterceptor.java` :

```java
if (header("Authorization") == "replaceWithApiKey")  str = "APIKEY " + prefs["api-key"];
else if (... == "replaceWithRecoveryToken")           str = "BEARER " + recoveryContext.accessToken;
else                                                  str = "BEARER " + guest.token.accessToken;
// réponse : si header "api-key" présent → prefs.edit().putString("api-key", ...)
```

**Vendomatic (jeton de service)** — `vendomatic/model/VendomaticAuthToken.java` :
`getAccessTokenAsHeader() = tokenType + " " + accessToken` (ex. `BEARER …`).

> ⚠️ **PAS de signature `SHDR_R`/`SHDR_V`** ici — c'est propre à SHDR. DCL n'a **aucune** signature
> HMAC maison ; l'auth repose sur BEARER OneID + APIKEY OneID + jeton Vendomatic + `openfireToken`
> (XMPP) + jetons OLCI/OCI pilotés par config.

### 5.4 Constantes d'en-têtes (`athome/utils/WebConstants.java`) 🧵

`X-Conversation-Id`, `X-Correlation-Id`, `X-Swid` (`SWID_KEY`), `X-Disney-Internal-ConfigOverride`,
`X-Disney-Internal-Future-To-Past-Resv`, `X-Disney-Internal-VoyageNumber`,
`X-Disney-Internal-SystemDateOverride`, `X-Reservation-Staterooms`. `TIME_TO_LIVE = 900000` ms
(15 min), `TIME_ZONE = "UTC"`.

---

## 6. Réponses négatives & codes d'erreur

| Code | Déclencheur / traitement observé | Classe(s) 🧵 |
| :--- | :--- | :--- |
| **401** | `DclAuthenticationInterceptor.intercept(Response)` → `invalidateAuthToken(type)` ; `UnauthorizedInterceptor` → `UnauthorizedHelper.shouldForceClean(401)` (nettoyage session) | `DclAuthenticationInterceptor`, `UnauthorizedInterceptor` |
| **403** | Même chemin `UnauthorizedHelper.shouldForceClean(code)` si la requête portait `authorization` | `UnauthorizedInterceptor`, `network/UnauthorizedHelper` |
| **429** | Pas de gestion dédiée dans la pile OkHttp3 (pas de back-off spécifique) ; journalisé comme échec générique | `FailureInterceptor`, `ResponseErrorInterceptor` |
| **500** | **Rejeu automatique** (`RetryInterceptor.shouldRetry` = `code()==500`) avec délai GTM | `RetryInterceptor` |
| **503 / 5xx** | Journalisés (`ServiceResponseData "HTTP <code>"`) mais **non rejoués** (seul 500 l'est) | `FailureInterceptor` |
| **499** *(synthétique)* | Généré **localement** si connecté au mauvais réseau navire + loggué : corps `{"error":"wrong_ship_network"}` | `ShipValidationInterceptor` |
| Hors-ligne | Bascule en `Cache-Control: FORCE_CACHE` | `CacheControlInterceptor` |
| Toute erreur | Capturée dans `ResponseData{correlationId, responseCode, responseBody, encodedPath}` et historisée | `ResponseErrorInterceptor`, `ResponseErrorHelper` |

**Erreurs métier typées** (folio/gratuités) — `onboard/folio/data/model/` : `AddGratuitySuccess`,
`AddGratuityFailed`, `AddGratuityConflictError`, `AddGratuityLocked`, `AddGratuityUnAuthorized`,
`AddGratuityGeneralServiceError`, `AddGratuityNoResponseCode` (scellé `AddGratuityResponseState`) ;
commandes : `OrderSuccess`, `OrderFailed`, `NetworkConnectionFailed`, `UnAuthorized`
(scellé `OrderResponseState`). Libellés d'erreur distants via la config Vendomatic
`MODEL_DCLM_Navigator_Error` / `DCLM_Navigator_Error_Strings` (`VendomaticErrorConfigEnvironment`).

---

## 7. Schémas DTO des API protégées

Notation TS compacte (noms de champs **verbatim** du Java ; `?` = nullable/optionnel). 🧵

### 7.1 Auth / profil

```ts
// id/android/services/GCService — BaseGCResponse<T> enveloppe { data:T, error?, ... } (OneID)

// onboard/model/ReservationInfo (corps du login à bord)
interface ReservationInfo {
  activationCode?: number; dateOfBirth?: string; firstName?: string; lastName?: string;
  deviceId?: string; deviceToken?: string; deviceType: "Android"; pnEnvironment?: string;
  overrideDeviceConflict: boolean;
}

// model/AuthenticationInfo (réponse login à bord → persistée chiffrée dans GuestData)
interface AuthenticationInfo {
  guestId: number; stateroom: number; age: number;
  isPrimary: boolean; isCoppaRestricted: boolean;
  personId?: string; castawayId?: string; token?: string;
  jid?: string; nickname?: string; openfireToken?: string; chatNumber: number;  // ← XMPP
}

// onboard/data/guest/model/GuestChatInfo
interface GuestChatInfo { status: AccountStatus; chatNumber: string; type: string; username: string; }
```

### 7.2 Folio / compte de bord

```ts
// onboard/model/folio/FolioResponse
interface FolioResponse { config?: FolioConfig; content?: FolioContent; folio?: Folio; }
// GratuityAddRequest → GratuityAddResponse ; états : Success|Failed|Conflict|Locked|UnAuthorized|GeneralServiceError|NoResponseCode
// ResponsePaymentMethodModel (getPaymentMethod) ; getGuestFolioDownload → binaire (okhttp3.ResponseBody, PDF)
```

### 7.3 Itinéraire / navire

```ts
// model/NetworkVoyageStatus (data class, Serializable)
interface NetworkVoyageStatus {
  status?: string; connectedToShipNetwork: boolean;
  currentShipDateAndTime?: string; currentShipTimeOffset?: string; currentShipName?: string;
}
// DCLDatabase (legacy) : VoyageDay, VoyageDaySpotlight, Port, ItineraryItem, ScheduleElement,
//   ScheduleTime, Showtime, Venue, VenueLocation, VenueSpecialOffer, Activity, Product, Finder…
```

### 7.4 Chat (entités Room)

```ts
// chat/data/database/entities/ChatMessage
interface ChatMessage {
  id: string; chatId: string; threadId?: string; fromId?: string; body?: string; type?: string;
  event?: string; ackType?: string; order: number; timestamp: number;
  serverReceivedTimestamp?: string; serverDelayTimestamp?: string;
  readBy?: string[]; receivedBy?: string[]; lastMessageOwner?: boolean;
  pushMessage: boolean; pushReceived: boolean; pushTracked: boolean; pushSenderName?: string;
}
// chat/data/database/entities/ChatConversation
interface ChatConversation {
  roomAutoGeneratedKey: number; chatId: string; contactId?: string; conversationType?: string;
  workgroupId?: string; conversationMessagesFetchPoint?: string;
  contactActive: boolean; userActive: boolean; visibleForInbox: boolean;
  groupCreated?: boolean; status: boolean;
}
// + Contact, PendingAckMessages, WorkgroupQueue, VirtualDeskContact
```

### 7.5 Config / files virtuelles / muster

```ts
// vendomatic/model/VendomaticAuthToken      { access_token, token_type }  (→ "BEARER <token>")
// vendomatic/model/VendomaticApiClientResponseBody { values: Record<string,string> }  (hosts ☁️)
// onboard/model/VirtualQueue, PartySelectRequestBody, VirtualQueueErrorModel (files virtuelles)
// onboard/model/MusterDrillStation, MusterDrillLandingPageResponse, AssemblyStationCheckInRequestBody
// onboard/model/TransactionalPin, MinorStateroomGuestPin, minorpermission/ChildPermissionsRequest
// unity/.../questengine/data/model/DCLQuestRequest, DCLQuestResponse ; onboard/model/RecognitionModel
```

---

## 8. Règles métier

**Validation réseau navire** 🧵 — `ShipValidationInterceptor` : tant que l'appareil est connecté
au **mauvais** réseau de navire (et l'invité connecté), **toute** requête est court-circuitée en
local (HTTP 499 `wrong_ship_network`). De plus `X-Disney-Internal-VoyageNumber` par défaut `"N/A"`
et `X-Reservation-Staterooms` par défaut `"N/A"` : les services « à bord » exigent de vraies valeurs
(voyage + stateroom) pour répondre.

**Compte de bord / folio** 🧵 — lecture `getFolioOrders()` → `FolioResponse{config,content,folio}` ;
ajout de gratuité `addGratuity(orderId, GratuityAddRequest)` modélisé en **machine à états scellée**
(`AddGratuityResponseState` : succès / conflit / verrouillé / non-autorisé / erreur service).
`getGuestFolioDownload()` renvoie un **PDF binaire**. Cache local Room (`OnboardFolioDataBase`,
8 DAOs : commandes, paiements, détails par personne, home-screen).

**Dining rotations** 🧵 — menus et rotations stockés dans `MenuDatabase` + `DCLDatabase`
(`Menu`, `MenuGroup`, `MenuGroupItem`, `MenuItem`, `ScheduleMenu`) ; `getRotationalDiningLearnMore()`
fournit le contenu explicatif. Entrées de room-service via `RoomServiceViewModel`.

**Itinéraire / Navigator** 🧵 — `NetworkVoyageStatus` pilote l'heure navire (offset) et le
`DaySelectorViewModel` (sélecteur de jour). Jours/ports dans `DCLDatabase` (`VoyageDay`, `Port`).
`CountdownClockViewModel` = compte à rebours avant croisière.

**Files virtuelles / débarquement** 🧵 — `getVirtualQueue(queueName)` / `joinQueue(PartySelectRequestBody)`
/ `leaveQueue()` ; ticket de débarquement via `VirtualQueueDebarkationTicketViewModel`.

**Muster drill (exercice d'évacuation)** 🧵 — `fetchMusterDrillContent()` →
`MusterDrillStation` ; `checkInMusterDrill(stationCode)` ; flux persistés (`MusterDatabase`).

**PIN & permissions mineurs (COPPA)** 🧵 — `createPin`/`validatePin` (`TransactionalPin`),
`requestPin`/`deactivatePin` (`ManagePermissionPinRequestBody`), `getMinorPermissions`/
`setMinorPermissions` (`ChildPermissionsRequest`). `AuthenticationInfo.isCoppaRestricted` gouverne
l'accès chat des mineurs (XMPP `xepd002/MinorDeactivationManager`).

**Chat à bord** 🧵 — guest services via **workgroup XMPP** (XEP-0142) ; messages 1-1 et groupes
(`GroupChatManager`), accusés de lecture/réception (chat-markers XEP-0333, `readBy`/`receivedBy`),
file d'attente conseiller (`WorkgroupQueue`). Reconnexion pilotée par `remoteConfig.getOpenfireRetryDelay()`.

**Port Adventures / check-in** 🧵🧾 — **non natifs** : ouverts en WebView hybride (`api.dcl…`,
OLCI). Les paiements/modifs de réservation athome (`make_payment`, `modify_stateroom`,
`prepaid_gratuity`, `special_request`) passent aussi par WebView (constantes `WebConstants`).

---

## 9. Client de référence & requêtes authentifiées

> ❗ Aucun script n'est fourni et aucun secret n'est exposé. Protocole **observé** uniquement.

Séquence d'auth DCL telle qu'implémentée dans le code :

1. **Vendomatic** : `POST /token` (`grant_type=assertion`, `assertion_type=public`,
   `client_id=TPR-DCL-NAVIGATOR-LBSDK.AND-PROD`) → `access_token` → `GET /lists-service/
   configurations/MODEL_DCL_NAVIGATOR_Settings_V1/..._Latest_V1` (en-tête `Authorization: BEARER …`)
   → la `Map` de hosts/flags (hosts ☁️ **absents du binaire**).
2. **OneID** : flux JGC v8 ; `AuthorizationInterceptor` injecte `APIKEY`/`BEARER` selon placeholder ;
   la clé API et le `clientId` sont **hors binaire** (runtime). `refresh-auth` pour renouveler.
3. **À bord** : `GuestApiService.authenticate(ReservationInfo)` → `AuthenticationInfo` (token +
   `openfireToken` + `jid` + `chatNumber`), persistés chiffrés dans `GuestData`.
4. **Appels protégés** : chaque requête OkHttp3 porte `X-Conversation-Id`, `X-Correlation-Id`,
   `x-device-type`, `x-app-version`, `X-Reservation-Staterooms`, `X-Disney-Internal-VoyageNumber`,
   et, via la pile WDPR, `Authorization: BEARER <token>`.
5. **Chat** : connexion XMPP Openfire (`username=chatNumber`, `password=openfireToken`).

Contraintes qui bloquent un rejeu « depuis Internet » 🧵 :
- `ShipValidationInterceptor` (mauvais réseau navire → 499 local) ;
- en-têtes `X-Disney-Internal-VoyageNumber` / `X-Reservation-Staterooms` requis à `"N/A"` sinon ;
- beaucoup de services `dclm-*` ne répondent que **sur le réseau du navire**.

---

## 10. Correspondance concepts génériques Disney ↔ DCL

| Concept générique Disney | Réalisation DCL 🧵 | Note |
| :--- | :--- | :--- |
| Identité invité (OneID) | SDK `com.disney.id.android` (JGC v8, `AuthorizationInterceptor`) | Commun WDW/DLR/HKDL/SHDR |
| Jeton de service / config runtime | **Vendomatic / LightBox** (`/token` + `/lists-service`) | **Spécifique** : hosts résolus à runtime |
| Pile HTTP plateforme | `com.disney.wdpro.httpclient` (`AuthenticationManager`, BEARER) | Présente, usage applicatif marginal |
| Pile HTTP applicative | **Retrofit2 + OkHttp3** (`RetrofitHelper`, NewRelic) | DCL privilégie Retrofit (vs SHDR = `OAuthApiClient` programmatique) |
| Navigation | WDPR **`aligator`** (`Navigator`/`NavigationEntry`) | Commun (comme SHDR) |
| UI pilotée serveur | `sdui/GenericServiceDrivenViewModel` + templates Flutter `dcl_commons` | **Spécifique** (Flutter), vs Tangram/Glimmer de SHDR |
| Persistance | 15 bases **Room** chiffrées SQLCipher | vs Room + SQLite préembarqué (SHDR) |
| MagicBand / wearable | `dcl_magicband_plus` + WDPR **Hawkeye** (BLE) | Commun WDW/DLR |
| Compte / portefeuille | **Folio** (compte de bord), gratuités, moyens de paiement | **Spécifique croisière** |
| Files virtuelles | `VirtualQueue` (join/leave/débarquement) | **Spécifique** (débarquement par vagues) |
| Messagerie / chat | **XMPP Openfire + Smack** (workgroup, groupes) | **Spécifique** : pas de GraphQL/streaming |
| AR | **Unity « Quest Engine »** (`DCLQuestRequest/Response`) | **Spécifique** |
| Services « à bord » | **Megalodon** (`dclm-*`, passerelle navire) | **Spécifique croisière** |
| Signature de requête | **aucune** (BEARER/APIKEY/Vendomatic) | ⚠️ **Pas de `SHDR_R/SHDR_V`** — contraste avec SHDR |
| Télémétrie | **NewRelic** (instrumentation OkHttp) + Adobe + Braze + ThreatMetrix | NewRelic omniprésent |

---

### Annexe — Divergences notables avec la spec API & avec SHDR

- **« Couchbase Lite pour le chat » = faux** (artefact d'aliasing jadx) ; le chat = **Room + Smack/XMPP Openfire** (§1.4, §3.6).
- **`AssemblyServiceApiService` (interface Retrofit, « 29 endpoints ») n'existe pas** ; c'est
  `AssemblyServiceApiClient` (classe) + Retrofit dynamique (§1.1). Total endpoints annotés réels : **37**.
- **DCL n'a pas de signature maison** (contraste direct avec `SHDR_R/SHDR_V`).
- Chemin **debug** `addAllTrustingSSLCertificate` (TrustManager permissif) **gardé derrière `!isRelease()`** — code mort en prod.
- Quelques classes manquent (StackOverflow jadx en fin de run), ex. `DclBaseApplication` (super-classe de `DclApplication`) non décompilée — init détaillé non observable statiquement.

> 📎 **Provenance :** décompilation jadx de `com.disney.cruise.sept_goo` v5.51.0 (`27 158` `.java`).
> Document **statique**, chaque affirmation adossée à un fichier cité. Les hosts de microservices
> `dclm-*` restent **runtime-only** (Vendomatic) — cf. `DCL_API_SPEC.md` §9 pour la capture live.
