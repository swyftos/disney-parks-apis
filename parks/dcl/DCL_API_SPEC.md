# 🚢 Disney Cruise Line Navigator — Spécification API Complète (`v5.51.0`)

> **Package ID :** `com.disney.cruise.sept_goo`
> **Version analysée :** `5.51.0` (`versionCode 141000`, `minSdkVersion 30` / Android 11+, `targetSdkVersion 35`)
> **Architecture :** Application **multi-runtime** — Android natif (Kotlin + Retrofit2/OkHttp3) **+ Flutter** (module `dcl_commons`, UI pilotée par templates) **+ Unity** (moteur AR *Quest Engine*). Chat temps réel = **Room + XMPP/Openfire** (la lib Couchbase Lite est embarquée mais **inerte** — voir [`DCL_APP_INTERNALS.md`](./DCL_APP_INTERNALS.md) §1.4).
> **Artefact :** base APK extrait du `.xapk` APKPure — `28 660` fichiers `.java` décompilés avec `jadx 1.5.6` + `771` assets inspectés.

---

## 0. Méthode, Portée & Niveau de Confiance

> ⚠️ **À lire avant toute utilisation.** Contrairement à la spec Disneyland Paris (`parks/dlp/`), **aucun endpoint DCL n'a été appelé en production**. Tout ce document est **déduit statiquement** de l'artefact décompilé (interfaces Retrofit, constantes, assets Flutter). Les corps de requête/réponse sont des **types Java/DTO**, pas des captures réseau réelles.

**Légende — Provenance de la valeur** (où la donnée a été lue dans l'artefact) :

| Marque | Signification |
| :---: | :--- |
| 🔩 | **En dur dans le code** décompilé (constante Java / `@GET`/`@POST`) — fiable. |
| 🧩 | Présent uniquement dans un **asset Flutter / contenu mock** (`assets/flutter_assets/…`) — indicatif. |
| ☁️ | **Livré à runtime** via la config Vendomatic (`lists-service`) — **absent du package**, valeur de prod non récupérable statiquement. |

**Légende — Statut de vérification :** 🔍 inféré de la décompilation, **jamais appelé en live** (s'applique à **tous** les endpoints ci-dessous).

**Fiabilité globale :** la **documentation des interfaces Retrofit est solide** (chemins relevés verbatim, cités par fichier). La **cartographie des domaines est partielle par conception** : l'app résout la plupart des hosts de services à l'exécution depuis un JSON Vendomatic qui ne se trouve ni dans le `.dex` ni dans les assets (cf. §2b). Récupérer ces hosts exige une capture réseau live (cf. §9).

---

## 1. Architecture Interne de l'Application Mobile

L'application DCL Navigator est un conteneur natif Android orchestrant **quatre runtimes** et **deux piles HTTP distinctes**.

```mermaid
graph TD
    subgraph UI [Couches de présentation]
        Native[Natif Kotlin + Jetpack<br/>com.go.disney.disneycruise]
        Flutter[Flutter / Dart<br/>flutter_assets · package dcl_commons<br/>UI pilotée par templates + deeplinks webview]
        Unity[Unity AR<br/>Quest Engine · assets/bin/Data]
    end

    subgraph HTTP [Piles réseau]
        R2[Retrofit2 + OkHttp3<br/>RetrofitHelper · NewRelic-instrumenté]
        WDPR[com.disney.wdpro.httpclient<br/>AuthenticationManager · BEARER]
        OK2[OkHttp2 legacy<br/>MegalodonClient]
        XMPP[Smack XMPP / Openfire + Room<br/>chat temps réel]
    end

    subgraph Cloud [Infrastructure Disney]
        OneID[Disney OneID JGC v8<br/>registerdisney.go.com]
        Vendo[Vendomatic / LightBox<br/>authorization.go.com + lists-service]
        Guestdclm[Passerelle à bord<br/>guestdclm.dcl.wdpr.disney.com<br/>services Megalodon dclm-*]
        OLCI[Check-in en ligne<br/>onlinecheckin.disneycruise.disney.go.com]
        Hybrid[WebViews hybrides<br/>api.dcl.disney.go.com · mxms.dcl.disney.go.com]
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

### 1.1 Disposition réelle des packages (corrige la spec précédente)

| Package | Rôle réel |
| :--- | :--- |
| `com.go.disney.disneycruise` | **Code applicatif principal** (sous-arbres `athome`, `onboard`, `chat`, `vendomatic`, `network`, `di`, `dcl_vga`, `unity`…). `BuildConfig.LIBRARY_PACKAGE_NAME = "com.go.disney.disneycruise.athome"`. |
| `com.disney.cruise.disneycruise` | Module secondaire **legacy** : `restclient/MegalodonClient`+`MegalodonService`, `utils/AtHomeUrlsProviderImpl`, `utils/TrustDefenderHelper` (ThreatMetrix). |
| `com.disney.cruise.sept_goo` | **`applicationId` uniquement** — ne contient que `R.java` (ressources). *Ce n'est pas une racine de code.* |
| `com.disney.id.android` | SDK **Disney OneID** vendu (identité visiteur). |
| `com.disney.wdpro.*` | Librairies **WDPR** vendues : `httpclient` (pile HTTP custom), `authentication.AuthenticationManager`, `commons`, `service`, `facility`, `hawkeye`, `friendsservices`, `analytics`. |
| `com.disney.messaging.mobile.android.lib` | SDK autonome **Disney Guest Messaging** (inbox / profils / listes / push). |

### 1.2 Composants natifs notables

* **Couchbase Lite** — bibliothèque embarquée (341 classes) mais **non utilisée** : aucune instanciation de `Database` ni de `Replicator`. Le nom d'en-tête `Authorization` vient de la constante `AbstractCBLWebSocket.HEADER_AUTH`, par aliasing JADX. Le chat repose sur **Room + Smack/XMPP (Openfire)** ; voir [`DCL_APP_INTERNALS.md`](./DCL_APP_INTERNALS.md) §1.4.
* **Unity** — moteur AR *Quest Engine* (`com/go/disney/disneycruise/unity/api/onboard/questengine/…`, blobs `assets/bin/Data/`).
* **ThreatMetrix** — `TrustDefenderHelper` : `orgId = s5ai0yv2`, `fpServer = fp.disney.go.com` (empreinte anti-fraude).
* **NewRelic** — instrumente toutes les requêtes OkHttp (`OkHttp3Instrumentation.build`).
* **Pas de GraphQL / bamgrid / edge** — l'app est **100 % REST**, contrairement aux apps Disney à streaming.

---

## 2. Domaines & Infrastructure de Production

> 🔎 **Provenance avant tout.** Chaque host ci-dessous est étiqueté par *où* il a été lu. La spec précédente attribuait toute la table à `AtHomeUrlsProviderImpl.java` — **faux** : ce fichier ne contient que **4** constantes (§2a).

### 2a. Hosts en dur dans le code (🔩)

| Rôle | Host / Base URL | Fichier source |
| :--- | :--- | :--- |
| OneID Guest Controller (PROD) | `https://registerdisney.go.com/jgc/v8/client/` | `com/disney/id/android/EnvironmentConfiguration.java` |
| OneID Bundler / CDN (PROD) | `https://cdn.registerdisney.go.com` | idem |
| OneID Logging (PROD) | `https://log.go.com/` | idem |
| Autorisation OAuth (Vendomatic) | `https://authorization.go.com` | `com/disney/cruise/disneycruise/utils/AtHomeUrlsProviderImpl.java` |
| Portail DCL | `https://disneycruise.disney.go.com` | idem |
| Check-in en ligne (OLCI) | `https://onlinecheckin.disneycruise.disney.go.com` | idem (`productionOLCIUrl`, stocké sans schéma) |
| APIM (⚠️ littéral corrompu) | `https://https://api.wdprapps.disney.com` | idem (`productionBaseUrl`, **double `https://` — bug de l'app**, cf. §8) |
| Streaming média à bord | `https://mxms.dcl.disney.go.com/html/mobile` | `onboard/data/config/model/ConfigSetting.java` |
| Auth chatbot (VGA/CCAI) | `https://dclchat-wh-316068959745.us-east1.run.app/ccai/jwt` | idem (**Google Cloud Run**, host non-Disney) |
| Photos de croisière | `https://oga.ourcruisephotos.com/api/v1/latest-photo` | idem |
| SPA services invités à bord | `https://latest.guestdclm.dcl.wdpr.disney.com/dclm-product-spa/bookables/appointments` | `onboard/folio/utils/FolioConstants.java` |
| CDN média | `https://cdn1.parksmedia.wdprapps.disney.com` | `athome/…/AtHomeEntryItem.java` |

> `latest.` est le sous-domaine **stage/preview** ; la passerelle de prod « à bord » est `guestdclm.dcl.wdpr.disney.com` (préfixe `latest.` retiré) — à confirmer par capture.

### 2b. Hosts pilotés par config à runtime (☁️ — **absents du package**)

La plupart des hosts de microservices sont injectés dans `athome/profile/settings/Environment.java` depuis la config **Vendomatic** (`MODEL_DCL_NAVIGATOR_Settings…`). **Leurs valeurs de prod ne sont ni dans le `.dex` ni dans les assets** — seules les *clés* existent (`athome/vendomatic/ConfigValueConstants.java`) :

`authzServiceUrl` · `baseDisneyCruiseUrl` · `baseDCLMReservationServiceV2Url` · `dclmReservationServiceContentUrl` · `baseOlciUrl` · `baseOlciClientTokenUrl` · `ociUrl` · `ociTokenUrl` · `serviceBaseUrl` · `profileServiceBaseUrl` · `apimServiceBaseUrl` · `apimExpandServiceUrl` · `assemblyServiceUrl` · `gamAssemblyServiceUrl` · `xbmsServiceUrl` · `chargeAccountWebvanUrl` · `grxUrl` · `registerURL` · `remoteConfigurationUrl` · `remoteErrorConfigurationUrl` · `umBaseServiceUrl` · `umAuthServiceUrl`

> 🎯 **Pour obtenir ces hosts de prod :** intercepter l'appel `GET /lists-service/configurations/MODEL_DCL_NAVIGATOR_Settings_V1/MODEL_DCL_NAVIGATOR_Settings_Latest_V1` (cf. §9).

### 2c. Hosts observés dans les assets Flutter (🧩)

| Host | Contexte (asset) |
| :--- | :--- |
| `api.dcl.disney.go.com/products/port-adventures` | **Deeplink webview hybride** `dcl://any/onboardhybridflow?url=…` — `flutter_assets/.../template_501.json`. *Ce n'est pas un endpoint REST natif* (cf. §7.11). |
| `latest.guestdclm.dcl.wdpr.disney.com/dclm-navigator-assembly-svc/media/image` | `flutter_assets/assets/mocks/content/template_500_mock.json` (média assembly). |
| `latest.cdnvisiondam.parksmedia.wdprapps.disney.com` | DAM média (33 occurrences). |
| `stage.dcldrmdscribeweb.dcl.wdpr.disney.com` | Web DRM/« dscribe » stage (41 occurrences). |

---

## 3. Authentification

L'app combine **trois** systèmes d'identité/jetons.

### 3.1 Disney OneID (JGC v8) — matrice d'environnements

`com/disney/id/android/EnvironmentConfiguration.java` (🔩) :

| Env | Guest Controller | Bundler/CDN | Télémétrie (FEET) |
| :--- | :--- | :--- | :--- |
| **PROD** | `registerdisney.go.com/jgc/v8/client/` | `cdn.registerdisney.go.com` | `log.go.com/` |
| STAGE | `stg.registerdisney.go.com/jgc/v8/client/` | `stg.cdn.registerdisney.go.com` | `feet-stg.segds.engsvc.go.com/` |
| QA | `qa.registerdisney.go.com/jgc/v8/client/` | `qa.cdn.registerdisney.go.com` | `feet-qa.segds.engsvc.go.com/` |
| VAL | `val.registerdisney.go.com/jgc/v8/client/` | `val.cdn.registerdisney.go.com` | `feet-qa.segds.engsvc.go.com/` |

* URL finale construite dans `com/disney/id/android/dagger/OneIDModule.java` :
  `guestControllerURL + clientId + "-" + clientIDEnvKey + "/"`.
* **Le `clientId` OneID est ☁️ piloté par config** (`Environment.oneIdClientId` / `oneIdEnv`) — pas de littéral DCL OneID dans le Java. `com/disney/id/android/Config.java` se contente de passer le `clientId` en majuscules.

### 3.2 Clé API OneID — **jamais en dur** (swap à runtime)

* `GCService.java` déclare `@Headers({"Authorization: replaceWithApiKey"})` ; `AuthorizationInterceptor.java` remplace à l'exécution par `APIKEY <key>`, la clé étant lue depuis `SharedPreferences["api-key"]` (émise/cachée côté serveur).
* Autres placeholders remplacés dynamiquement : `replaceWithRecoveryToken` → `BEARER <token>` ; jeton d'accès visiteur → `BEARER <token>`.
* ❌ **Aucun** littéral `x-api-key`, Bearer en dur ou secret dans le code cruise.

### 3.3 Vendomatic / LightBox (OAuth config & jetons de service)

`com/go/disney/disneycruise/vendomatic/VendomaticApiService.java` + `VendomaticApiClient.java` (🔩) :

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

**client_ids Vendomatic en dur** (`athome/vendomatic/ConfigValueConstants.java`, `VendomaticConfigEnvironment.java`) :

| Constante | Valeur |
| :--- | :--- |
| `VENDOMATIC_CONFIG_CLIENT_ID_PROD` | `TPR-DCL-NAVIGATOR-LBSDK.AND-PROD` |
| `VENDOMATIC_CONFIG_CLIENT_ID` / `AUTHZ_CLIENT_ID_DEFAULT` (stage) | `TPR-DCL-NAVIGATOR-LBSDK.AND-STAGE` |
| `AUTHZ_CLIENT_ID_IOS_DEFAULT` | `TPR-DCLMNAVIGATOR.IOS-STAGE` |

### 3.4 Pile WDPR BEARER & intercepteurs OkHttp3

* **BEARER WDPR** — `athome/network/interceptors/DclAuthenticationInterceptor.java` : `Authorization: BEARER <authManager.getAuthToken(type, swid, requiresSecureScope)>` ; sur `401` → `invalidateAuthToken(type)`.
* **En-têtes applicatifs injectés** (un intercepteur par en-tête ; constantes dans `athome/utils/WebConstants.java`) :

| En-tête | Intercepteur / source |
| :--- | :--- |
| `X-Conversation-Id` (UUID persistant) + `X-Correlation-Id` | `RequestIdentifiersInterceptor.java` |
| `x-device-type: Android` | `DeviceTypeHeaderRequestInterceptor.java` |
| `x-app-version` | `AppVersionHeaderRequestInterceptor.java` |
| `X-Reservation-Staterooms` | `AddStateroomHeaderInterceptor.java` |
| `X-Disney-Internal-VoyageNumber` | `VoyageNumberHeaderInterceptor.java` |
| `X-Disney-Internal-SystemDateOverride` | `SystemDateOverrideInterceptor.java` |
| `X-Swid` · `X-Disney-Internal-ConfigOverride` · `X-Disney-Internal-Future-To-Past-Resv` | `WebConstants.java` |
| `Force-Cache` / `If-None-Match` | `CacheControlInterceptor` / `IfNoneMatchStrippingInterceptor` |

Également enregistrés : `ResponseErrorInterceptor`, `RetryInterceptor` (compte/délai depuis `GtmConfig`), `FailureInterceptor`, `UnauthorizedInterceptor`, `ShipValidationInterceptor`.

---

## 4. Index des Endpoints

> **Total : 26 interfaces Retrofit, ~91 endpoints.** `@Url` = URL complète construite à runtime (host ☁️, cf. §2b). Toutes les lignes sont 🔍 (inféré, jamais appelé).

| Domaine | Interface (fichier) | Nb | Host | Section |
| :--- | :--- | :---: | :--- | :--- |
| OneID / Auth | `id/android/services/GCService` · `BundlerService` · `LogGoService` | 7 | 🔩 registerdisney / cdn / log.go.com | [5](#5-disney-oneid-jgc-v8) |
| Vendomatic / Config | `vendomatic/VendomaticApiService` · `onboard/.../ConfigApiService` · `PlayRemoteConfigApiService` | 4 | ☁️ authz / serviceBaseUrl | [6](#6-vendomatic--configuration) |
| À bord — Assembly/Folio/Muster/Queues | `onboard/data/assemblyservice/AssemblyServiceApiService` | 29 | ☁️ assemblyServiceUrl (`dclm-navigator-assembly-svc`, `dclm-magicband-assembly-svc`) | [7.1](#71-assemblyserviceapiservice-cœur-à-bord--29-endpoints) |
| À bord — Folio legacy / Contenu | `onboard/legacyfolio/.../FolioApiService` · `onboard/content/.../ContentApiService` | 3 | ☁️ `megalodon/v2/service/*` · `dclm-megalodon-guest-svc` | [7.2](#72-folio-legacy--contenu) |
| Réservations / My Plans | `cruise/disneycruise/restclient/MegalodonService` · `onboard/.../FavoritesApiService` | 9 | ☁️ `dclm-reservation-svc` · `megalodon/v2/service` | [7.3](#73-réservations--my-plans--vacation-planning) |
| À bord — Guest / PIN / Push | `onboard/.../GuestApiService` · `PinApiService` · `xcontrol/XControlRegisterApiService` | 9 | ☁️ `dclm-megalodon-guest-svc` | [7.4](#74-guest-à-bord--pin--enregistrement-appareil) |
| Voyage / Quest / MBLE | `data/shipnetworkservice/VoyageApiService` · `unity/.../QuestAPIService` · `network/mble/MBleUiNASApiService` | 3 | ☁️ `dclm-navigator-assembly-svc/voyage-status` | [7.5](#75-voyage--quest-ar--mble) |
| Chat / Préférences | `chat/.../megalodon/ChatMegalodonService` · `guestmessaging/.../PreferenceCenterApiService` | 5 | ☁️ `dclm-megalodon-guest-svc/sea-chat` · `dcl-shipboard-guest-messaging-svc` | [7.6](#76-chat-à-bord--centre-de-préférences) |
| Assistant virtuel (VGA) | `dcl_vga/.../VirtualAssistantAuthenticationApiService` | 1 | 🔩 Cloud Run `/ccai/jwt` | [7.7](#77-assistant-virtuel-vga) |
| Wi-Fi à bord (GlobalEagle) | `onboard/data/globaleagle/.../GlobalEagleApiService` | 3 | ☁️ GlobalEagle | [7.8](#78-wi-fi-à-bord-globaleagle) |
| SDK Messaging Disney | `messaging/.../{AuthZ,Guest,Inbox,List,Profile}WebService` | 18 | ☁️ `umBaseServiceUrl` (chemins absolus) | [8](#8-sdk-disney-guest-messaging) |
| Flutter hybride / WebView | templates `dcl_commons` | — | 🧩 `api.dcl.disney.go.com`, OLCI, `mxms` | [7.11](#711-flux-hybrides-flutter--webview) |

---

## 5. Disney OneID (JGC v8)

`com/disney/id/android/services/` (🔩). Chemins **relatifs** au Guest Controller (§3.1).

| Méthode | Chemin | Fonction | En-têtes notables |
| :--- | :--- | :--- | :--- |
| `GET` | `guest/{swid}` | `getGuest` | `conversation-id`, `action-name` (placeholders remplacés à runtime) |
| `POST` | `guest/{swid}/logout` | `logout` | `Authorization: replaceWithApiKey` → `APIKEY <key>` |
| `POST` | `guest/refresh-auth` | `refreshAuth` (2 surcharges) | `X-Feature-Flag-Return-Jwt-Allowed` |

> ⚠️ **Correction** : l'en-tête `Authorization: replaceWithApiKey` est sur **`logout()`**, pas sur `getGuest` (la spec précédente l'attribuait à `getGuest`).

* `BundlerService.java` (`@Url`) : `GET getSiteConfig` (en-tête `transaction-id`) ; `GET @Streaming requestBundle` (`transaction-id`, `If-None-Match`).
* `LogGoService.java` : `GET` `sendEvent` (`@QueryMap encoded=false`) → télémétrie `log.go.com`.

Le partage de refresh-token OneID avec les autres parcs Disney occidentaux est géré par `shared/oneid_auth.py` (client réutilisable), le `client_id` DCL devant être récupéré à runtime (§3.1).

---

## 6. Vendomatic & Configuration

`com/go/disney/disneycruise/vendomatic/VendomaticApiService.java` (🔩) :

| Méthode | Chemin | Détail |
| :--- | :--- | :--- |
| `POST` | `/token` | `@FormUrlEncoded` : `grant_type=assertion`, `assertion_type=public`, `client_id` → `VendomaticAuthToken` |
| `GET` | `/lists-service/configurations/{template-id}/{config-id}` | `Authorization: BEARER` → JSON de config (contient les hosts ☁️) |

**Configs connues :**
`MODEL_DCL_NAVIGATOR_Settings_V1` / `MODEL_DCL_NAVIGATOR_Settings_Latest_V1` (settings) ·
`MODEL_DCLM_Navigator_Error` / `DCLM_Navigator_Error_Strings` (libellés d'erreur).

* `onboard/data/config/remote/ConfigApiService.java` : `GET @Url getConfig` → résout `/megalodon/v2/service/config`, `/static-service/megalodon/v2/service/config`.
* `…/disneyUnchartedAdventure/settings/.../PlayRemoteConfigApiService.java` : `GET @Url getData` → `PlayRemoteConfigDto`.

---

## 7. Services À Bord (« Megalodon »)

Noms de services Megalodon (préfixes de chemin résolus sur un host ☁️) :
`dclm-navigator-assembly-svc`, `dclm-magicband-assembly-svc`, `dclm-megalodon-guest-svc`, `dclm-reservation-svc`, `dcl-shipboard-guest-messaging-svc`, `dclm-static-service`, `megalodon/v2/service/*`, `megalodon/favorites-services/v2`.

### 7.1 `AssemblyServiceApiService` (cœur à bord — 29 endpoints)

`com/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiService.java` — tous `@Url` + `Authorization`.

| Méthode | Chemin | Fonction |
| :--- | :--- | :--- |
| `GET` | `/orders` | `getFolioOrders` → `FolioResponse` (facturation à bord) |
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
| `GET` | `/dclm-magicband-assembly-svc/magicband-firmware` | `fetchAssemblyMagicBandFirmwareUpdate` (+ fichier binaire) |
| `GET` | *(landing)* | `fetchAssemblyMagicBandContent` → `MagicBandLandingPageResponse` |
| `GET` | *(modèle)* | `downloadAssemblyModel` / `fetchDownloadModelInfo` → `RecognitionModel` (reconnaissance AR, `If-None-Match`) |

> 💎 **Endpoints à forte valeur** : `getFolioOrders`, `getGuestFolioDownload`, `getPaymentsMethod`, `addFolioOrderGratuities` (facturation), `getVirtualQueue`/`joinQueue`/`leaveQueue` (files virtuelles), `checkInMusterDill` (exercice d'évacuation).

### 7.2 Folio legacy & Contenu

* `onboard/legacyfolio/data/remote/FolioApiService.java` : `GET @Url getFolio` → `/megalodon/v2/service/folio` (`Authorization` + en-tête booléen `Force-Cache`).
* `onboard/content/data/remote/ContentApiService.java` : `GET getContentTmp` (`@Query imgRoot`) ; `GET getFutureCruiseContent` → `/dclm-megalodon-guest-svc/future-cruise/content`.

### 7.3 Réservations / My Plans / Vacation-Planning

`com/disney/cruise/disneycruise/restclient/MegalodonService.java` (module legacy, OkHttp2) :

| Méthode | Chemin | Fonction |
| :--- | :--- | :--- |
| `POST` | *(booking)* | `createBookingOrder` (`BookingOrderBody`) → `JsonObject` |
| `GET` | `/dclm-reservation-svc/screens/my-plans` · `/megalodon/v2/service/myplans` | `getMyPlans` → `MyPlans` |
| `PUT` | `/megalodon/v2/service/guest/{guest-id}/vp-queue` | `addToVacationPlanningDeskQueue` → `PositionInLine` |
| `GET` | *(position)* | `getGuestPositionInLine` → `PositionInLine` |
| `DELETE` | *(queue)* | `removeFromQueue` |
| `PUT` | *(favorites)* | `putContent` (`FavoritesBody`, en-têtes `x-imgRoot`, `If-None-Match`) |
| `GET` | *(content)* | `getContent` (`@Query imgRoot`) |

* `onboard/data/favorites/remote/FavoritesApiService.java` : `PUT @Url updateFavorite` → `/megalodon/favorites-services/v2/favorites/guests/{guest-id}` (`FavoriteRemote`).

> ⚠️ **Correction** : la réservation DCL passe par `createBookingOrder` (générique) + `my-plans`. Il n'y a **pas** d'endpoint dédié excursions/dining comme le laissait entendre la section « Cove » de l'ancienne spec (cf. §7.11).

### 7.4 Guest à bord / PIN / Enregistrement appareil

`onboard/data/guest/remote/GuestApiService.java` :

| Méthode | Chemin | Fonction |
| :--- | :--- | :--- |
| `POST` | *(authenticate)* | `authenticate` (`ReservationInfo` → `AuthenticationInfo`) — **login par réservation** |
| `POST` | *(update)* | `updateGuest` (`UpdateGuestRequestBody`) |
| `POST` | *(pin)* | `requestPin` → `MinorStateroomGuestPin` |
| `POST` | *(deactivate)* | `deactivatePin` (`ManagePermissionPinRequestBody`) |
| `GET` | `/dclm-megalodon-guest-svc/sea-chat/guest` | `lookupGuest` → `GuestChatInfo` |
| `PUT` | `/dclm-megalodon-guest-svc/guests/{guest-id}/messaging` | `sendGcmToken` (`GcmTokenRequestBody`) |
| `DELETE` | *(logout)* | `logout` |

* `onboard/pin/data/remote/PinApiService.java` : `GET @Url getPinStatus` → `/dclm-megalodon-guest-svc/guests/{guest-id}/pin`.
* `onboard/remote/xcontrol/XControlRegisterApiService.java` : `POST @Url registerDevice` (`XControlRegisterDeviceRequest` → `XControlRegisterDeviceResponse`).

### 7.5 Voyage / Quest (AR) / MBLE

* `data/shipnetworkservice/VoyageApiService.java` : `GET @Url getVoyageStatus` → `/dclm-navigator-assembly-svc/voyage-status` → `NetworkVoyageStatus`.
* `unity/api/onboard/questengine/data/remote/QuestAPIService.java` : `POST events` `processRequest` (`DCLQuestRequest`, `Authorization`, `@HeaderMap`) → `DCLQuestResponse`.
* `com/disney/cruise/disneycruise/network/mble/MBleUiNASApiService.java` : `GET @Url getJsonResponse` → `JsonElement` (`Authorization`).

### 7.6 Chat à bord / Centre de préférences

`chat/data/remote/megalodon/ChatMegalodonService.java` :

| Méthode | Chemin | Fonction |
| :--- | :--- | :--- |
| `POST` | `/dclm-megalodon-guest-svc/sea-chat/stateroom/guests` | `getStateroomGuests` (`GetStateroomGuestsRequestBody`) |
| `GET` | `/dclm-megalodon-guest-svc/sea-chat/guest` | `lookupGuest` → `Contact` |
| `POST` | `/dclm-megalodon-guest-svc/sea-chat/update` · `/dcl-shipboard-guest-messaging-svc/status/messages` | `updateMessagesStatus` (`MessagesStatusBody`) |

* `chat/feature/guestmessaging/data/remote/PreferenceCenterApiService.java` : `GET getPromoPreferenceOptions` → `Map<String,PromoPreferenceOption>` ; `PUT updatePromoPreferenceOptions`.

### 7.7 Assistant virtuel (VGA)

`dcl_vga/data/remote/VirtualAssistantAuthenticationApiService.java` : `POST @Url authenticate` (`@Headers user-agent: NavApp/Android`, `VirtualAssistantAuthenticationRequest` → `String` token). Backend d'auth = **Google Cloud Run** `dclchat-wh-316068959745.us-east1.run.app/ccai/jwt` (CCAI).

### 7.8 Wi-Fi à bord (GlobalEagle)

`onboard/data/globaleagle/remote/GlobalEagleApiService.java` :

| Méthode | Fonction | Corps / retour |
| :--- | :--- | :--- |
| `POST` | `registerMacAddress` | `GlobalEagleRegisterMacAddressBody` (`Authorization`) |
| `POST` | `requestAccessToken` | `GlobalEagleRequestTokenBody` → `GlobalEagleAccessToken` |
| `GET` | `retrieveMacAddress` (`@Url`) | — |

### 7.11 Flux hybrides Flutter / WebView

Le module Flutter rend des écrans **template-driven** qui ouvrent des WebViews hybrides via deeplinks `dcl://any/onboardhybridflow?url=…` (🧩, assets de templates) :

| URL cible | Usage |
| :--- | :--- |
| `https://api.dcl.disney.go.com/products/port-adventures` | **Excursions / Port Adventures** — ouvert en WebView, **pas** un appel REST natif. *(Remplace la section « Cove » erronée de l'ancienne spec.)* |
| `https://onlinecheckin.disneycruise.disney.go.com` | Check-in en ligne (OLCI) en WebView (jetons dédiés `baseOlciClientTokenUrl`/`ociTokenUrl`). |
| `https://mxms.dcl.disney.go.com/html/mobile` | Messagerie/streaming à bord. |

---

## 8. SDK Disney Guest Messaging

`com/disney/messaging/mobile/android/lib/webService/` — SDK autonome, **chemins absolus** sur `umBaseServiceUrl` (☁️). Auth via `AuthZWebService` (OAuth client-credentials distinct).

* **`authz/AuthZWebService.java`** : `POST token` `getNewToken` (`@FormUrlEncoded` : `grant_type`, `scope`, `client_id`, `client_secret`).
* **`guest/GuestWebService.java`** :
  * `POST guests` · `GET guests/{externalId}` (`If-None-Match`)
  * `POST guests/{externalId}/profiles/{profileId}/memberships?createList=false&forceUpdate=false&returnUpdatedGuest=true`
  * `POST …/memberships/{listId}/{enable|disable}` · `DELETE …/memberships/{membershipId}`
* **`inbox/InboxWebService.java`** :
  * `GET guests/{externalId}/inboxes/{inboxId}/messages/` (`@Query offset, limit`)
  * `GET …/messages/{messageId}` · `DELETE /…/messages/{messageId}`
  * `POST …/messages/{messageId}/{read|unread}`
* **`profile/ProfileWebService.java`** :
  * `POST guests/{externalId}/profiles` (`If-Match`) · `POST …/profiles/{profileId}`
  * `POST …/profiles/{profileId}/{enable|disable}` · `PUT …/profiles/{profileId}/location`
* **`list/ListWebService.java`** : `GET lists` (`@Query offset, tag, limit, includeBuProps`) · `GET lists/{id}`.

---

## 9. Méthodologie pour Passer en « Live »

Pour transformer cette spec statique en contrat vérifié (comme DLP) :

1. **Récupérer les hosts ☁️** : intercepter (mitmproxy / HTTP Toolkit sur émulateur, cert pinning à contourner) le bootstrap
   `GET /lists-service/configurations/MODEL_DCL_NAVIGATOR_Settings_V1/MODEL_DCL_NAVIGATOR_Settings_Latest_V1`
   après le `POST /token` Vendomatic (`client_id=TPR-DCL-NAVIGATOR-LBSDK.AND-PROD`). Le JSON renvoyé contient `assemblyServiceUrl`, `baseDCLMReservationServiceV2Url`, `baseOlciUrl`, etc.
2. **Capturer un flux authentifié** : login OneID → `GCService guest/{swid}` + `refresh-auth`, puis les appels `dclm-*` à bord (nécessite souvent d'être physiquement sur un navire / réseau ship, cf. `ShipValidationInterceptor`).
3. **Confirmer `guestdclm.dcl.wdpr.disney.com`** (préfixe `latest.` = stage ; prod à valider).
4. **Marquer chaque endpoint `✅`** une fois une réponse réelle capturée, et ajouter les schémas JSON observés.

---

## 10. Référentiel des Identifiants

| Clé | Valeur | Source |
| :--- | :--- | :--- |
| `applicationId` | `com.disney.cruise.sept_goo` | manifest |
| `versionName` / `versionCode` | `5.51.0` / `141000` | `manifest.json` (xapk) |
| `minSdk` / `targetSdk` | `30` / `35` | `manifest.json` (xapk) |
| OneID Guest Controller (PROD) | `registerdisney.go.com/jgc/v8/client/` | `EnvironmentConfiguration.java` 🔩 |
| client_id Vendomatic (PROD) | `TPR-DCL-NAVIGATOR-LBSDK.AND-PROD` | `ConfigValueConstants.java` 🔩 |
| client_id Vendomatic (STAGE) | `TPR-DCL-NAVIGATOR-LBSDK.AND-STAGE` | idem 🔩 |
| Config settings (model id) | `MODEL_DCL_NAVIGATOR_Settings(_Latest)_V1` | 🔩 |
| ThreatMetrix orgId / FP | `s5ai0yv2` / `fp.disney.go.com` | `TrustDefenderHelper.java` 🔩 |
| `Environment.getSite()` | `dlr` *(réutilise l'infra WDPR/DLR)* | 🔩 |
| Auth chatbot (CCAI) | `dclchat-wh-316068959745.us-east1.run.app` | 🔩 |

---

## 11. Règles d'Ingénierie pour Agents ("Ne Rien Casser")

1. **Ne jamais présenter un endpoint `☁️`/`🔍` comme testé.** Tant qu'aucune capture réelle n'existe, les hosts par-service sont inconnus.
2. **`api.dcl.disney.go.com` = WebView hybride**, pas une API REST native — ne pas bâtir de client REST dessus sans capture.
3. **La clé API OneID et le `clientId` OneID ne sont pas dans le binaire** — ils viennent du runtime (SharedPreferences / config). Ne pas inventer de valeurs.
4. **Beaucoup d'appels à bord exigent le réseau du navire** (`ShipValidationInterceptor`, `X-Disney-Internal-VoyageNumber`) et ne répondront pas depuis Internet.
5. **Signaler le bug `https://https://…`** (`AtHomeUrlsProviderImpl.productionBaseUrl`) comme code mort, ne pas le recopier tel quel.
6. **Toujours citer le fichier source** (`package/Classe.java`) pour chaque affirmation technique, comme ci-dessus.

---

> 📎 **Provenance :** décompilation `jadx 1.5.6` du base APK `com.disney.cruise.sept_goo` (v5.51.0, `versionCode 141000`), analyse croisée du code (`28 660` `.java`) et des assets (`771`). Aucun appel réseau émis — spec **statique**. Mettre à jour vers `✅` au fil des captures (cf. §9).
