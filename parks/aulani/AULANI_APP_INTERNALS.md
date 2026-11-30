# 🌺 Aulani — Internals de l'Application (Architecture, UI Flutter, Flux, Stockage, Contrats)

> **Compagnon de [`AULANI_API_SPEC.md`](./AULANI_API_SPEC.md)** — porte la doc Aulani au **niveau DLP**
> (architecture interne, routing/widgets Flutter, flux de bout en bout, stockage local / tâches de fond /
> notifications, schémas DTO, headers dynamiques & intercepteurs, règles métier, réponses négatives,
> client de référence) sur les dimensions que le spec API ne couvrait pas.
>
> **Spécificité majeure — application HYBRIDE Flutter.** À la différence de SHDR (100 % natif WDPR,
> packé SecNeo), **la logique métier d'Aulani est écrite en Dart et compilée AOT dans `libapp.so`**,
> qui **n'est pas décompilable** en source fiable. La source Java native (**1 989 classes `com.disney.*`**)
> couvre surtout le **shell natif** : **OneID** (`com.disney.id.android`), la **clé de chambre BLE
> Assa Abloy** (`com.assaabloy.*`), les **plugins-ponts Flutter** et le bootstrap Android.
>
> **Provenance (marqueurs utilisés dans tout le document) :**
> 🧵 natif décompilé (JADX) · 🎯 chaîne/snapshot Dart (`libapp.so`) · 📦 config (`app_config.json`) ·
> 🧾 ressources (`flutter_assets`) · 🔍 inféré.
> ⚠️ **Statique** : aucun endpoint appelé en live ici ; les artefacts sont traités comme des **données**.
> Ce qui exige une **capture runtime** est signalé explicitement (voir §7 et §11).

---

## Table des matières
1. [Architecture interne](#1-architecture-interne)
2. [UI Flutter & navigation](#2-ui-flutter--navigation)
3. [Flux fonctionnels de bout en bout](#3-flux-fonctionnels-de-bout-en-bout)
4. [Stockage local, tâches de fond & notifications](#4-stockage-local-tâches-de-fond--notifications)
5. [Headers dynamiques & intercepteurs](#5-headers-dynamiques--intercepteurs)
6. [Réponses négatives & codes d'erreur](#6-réponses-négatives--codes-derreur)
7. [Schémas DTO des API protégées](#7-schémas-dto-des-api-protégées)
8. [Règles métier](#8-règles-métier)
9. [Client de référence & requêtes authentifiées](#9-client-de-référence--requêtes-authentifiées)
10. [Correspondance concepts génériques Disney ↔ Aulani](#10-correspondance-concepts-génériques-disney--aulani)
11. [Limites & ce qui exige une capture runtime](#11-limites--ce-qui-exige-une-capture-runtime)

---

## 1. Architecture interne

Aulani (`com.disney.myaulanimobile_goo`, versionCode `2217`, `minSdk 31`, `targetSdk 36`) est une
**application hybride Flutter** : une coquille native Android héberge un **moteur Flutter** (Dart AOT)
qui porte quasiment toute l'UI et la logique métier. Le natif se limite au bootstrap, à l'authentification
OneID et aux capacités matérielles (BLE/NFC).

### 1.1 Volumétrie RÉELLE des artefacts présents 🧵🧾

| Couche | Élément | Nombre | Source |
| :--- | :--- | :---: | :--- |
| **Natif Java** | Classes `com.disney.*` décompilées | **1 989** | `app/src/main/java/com/disney/**` 🧵 |
| ↳ OneID | `com.disney.id.android.*` | 490 | SDK d'identité Disney 🧵 |
| ↳ clé BLE | `com.assaabloy.*` (mobilekeys 157 + seos 180) | **337** | SDK Assa Abloy / Seos 🧵 |
| ↳ ponts Flutter | `com.disney.flutter*` + `com.disney.ore_*`/`wdpr_digital_key_plugin`/`orem` | 36 + 53 | plugins Dart↔natif 🧵 |
| ↳ modules WDPR | `wdpro/support` 556 · `facility` 303 · `commons` 199 · `digital_key_core` 114 · `httpclient` 51 · `self_encode_core` 43 · `scanner` 26 · `hawkeye` 17 · `mobileorder` 16 · `aligator` 10 | — | 🧵 |
| **Dart (Flutter)** | Snapshot AOT `libapp.so` (SHA-256 `a692484155e41f36…`) | 1 snapshot | 🎯 non décompilable |
| ↳ identité REA | ID snapshot Dart | `78da37fed6bf1489361a312568249f3f` | REA `inspect-dart-aot` 🎯 |
| ↳ chaînes de routes API | chaînes `/api/v1/...` extraites | **73** | [`decompiled/flutter_aot_routes.txt`](./decompiled/flutter_aot_routes.txt) 🎯 |
| ↳ packages Dart embarqués | dossiers `flutter_assets/packages/` | **14** | 🧾 (voir §2.1) |
| ↳ modules `*_remote_source` | sources réseau Dart recensées | ≥ 9 | 🎯 (spec §3, snapshot) |
| **Ressources** | tables SQLite offline (schéma `assets/sql/`) | **14** | 🧾 (voir §4.1) |

> **Contraste avec SHDR.** SHDR = 4 485 classes `com.disney.wdpro.*` natives (tout le métier en Java,
> navigation `aligator`, UI serveur Tangram/Glimmer, signature `SHDR_R`/`SHDR_V`). Aulani ne réutilise
> qu'une **fraction** de WDPR en natif (support/facility/commons/digital_key/httpclient), le reste du
> métier étant **en Dart**. Il n'y a **aucune signature de requête `SHDR_R`/`SHDR_V`** côté Aulani (voir §5).

### 1.2 Configuration embarquée 📦

`assets/flutter_assets/assets/app_config.json` (lu par le Dart au démarrage) fixe :

| Clé | Valeur (prod) |
| :--- | :--- |
| `baseUrl` | `https://ore-m.wdprapps.disney.com` (ORE Mobile) |
| `oneIdClientId` | `TPR-ORE-MOBILE` |
| `oneIdEnvironment` | `prod` |
| `dkMobileKeyUrl` | `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/mobile-key` |
| `selfEncodeMobileUrl` | `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/self-encode` |
| `oneIdCssUrl` / `oneIdv4CssUrl` | lightbox CSS `cdn1.parksmedia.wdprapps.disney.com` |
| `adobeCampaignId` | `1b439b897261/3e21381d247b/launch-3347483d15d6` |
| `newRelicIdAnd` / `newRelicIdIos` | identifiants New Relic APM |
| `onetrust_domain_identifier(_android)` | OneTrust (bandeau de consentement) |
| `branchApiKey` | `REDACTED_BRANCH_KEY` (Branch.io deep-links) |
| `scheme` (Branch) | `dseetaulani` |

Le variant [`app_config_development.json`](./app/src/main/resources/raw_apk/com.disney.myaulanimobile_goo/assets/flutter_assets/assets/app_config_development.json) 🧾 révèle les
environnements alternatifs : `baseUrl` ∈ { `latest.ore-m…`, `stage.ore-m…`, `ore-m…` } et
`dkMobileKeyUrl`/`selfEncodeMobileUrl` sur `stage.gem-svc…`. **Aucune clé n'est reproduite ici** :
les secrets sont marqués `REDACTED_*`.

### 1.3 Diagramme des couches 🔍

```mermaid
graph TD
    subgraph NATIF [Shell natif Android · com.disney.* 1 989 classes]
        MA[MainActivity : FlutterActivity 🧵]
        APP[OreApplication 🧵]
        FCM[OreFirebaseMessagingService 🧵]
        OIDSDK[OneID SDK<br/>com.disney.id.android · Retrofit 🧵]
        AA[Assa Abloy MobileKeys<br/>com.assaabloy.* · BLE/Seos 🧵]
        NFC[self_encode_core + hawkeye<br/>NFC MagicBand 🧵]
    end
    subgraph BRIDGE [Ponts MethodChannel / EventChannel]
        MC1["disney.flutter.app" 🧵]
        MC2["digitalKeyMethodChannel" 🧵]
        MC3["oneid_flutter / flutter_identity" 🧵]
        MC4["ore_self_encode_plugin" 🧵]
        EV["disney.flutter.app.notifications" 🧵]
    end
    subgraph DART [Moteur Flutter · libapp.so AOT 🎯 non décompilable]
        UI[Widgets / routing Flutter]
        RS["*_remote_source.dart<br/>(Dio/HTTP)"]
        DB[(sqflite offline<br/>14 tables 🧾)]
    end
    subgraph CLOUD [Backends de production]
        ORE[ore-m.wdprapps.disney.com<br/>/api/v1/... 73 chemins]
        LOGIN[login.disney.com<br/>orchestration-adapter]
        JGC[registerdisney.go.com<br/>jgc/v8]
        GEM[gem-svc.wdprapps.disney.com<br/>mobile-key / self-encode]
    end
    MA --> MC1 & MC2 & MC3 & MC4
    MA --> EV
    FCM --> EV
    MC3 --> OIDSDK --> LOGIN & JGC
    MC2 --> AA
    MC4 --> NFC
    UI --> RS --> ORE
    RS -. invitation code .-> GEM
    GEM -. code .-> MC2
    UI --> DB
    APP --> MA
```

- **DI natif : Dagger 2** — générés `*_Component`, `*_Module`, `*_Factory`, `*_MembersInjector`
  partout (ex. `digital_key_core/di/DigitalKeyComponent`, `DigitalKeyModule_ProvideMobileKeysApiFactory`). 🧵
- **Pas de UI serveur type Tangram/Glimmer** (absent d'Aulani) : l'UI est 100 % Flutter côté Dart. 🔍
- **Bus d'événements natif** : Otto `StickyEventBus` (`com.squareup.otto`) pour la machine à états de la clé. 🧵

---

## 2. UI Flutter & navigation

L'UI est écrite en **Dart** et n'est donc **pas décompilable** en source fiable : on documente ici ce qui
est **observable** (packages Dart embarqués, chaînes de routes API, ponts natifs, écrans natifs résiduels).

### 2.1 Packages Dart embarqués 🧾

Le dossier `flutter_assets/packages/` liste **14 packages Dart** (preuve matérielle, pas inférence) :

| Package | Rôle probable 🔍 |
| :--- | :--- |
| `ore_ui_lib` | **design system ORE** (polices Inspire TWDC, icônes peptasia — cf. `FontManifest.json`) |
| `ore_logging_lib` | logging ORE (voir New Relic) |
| `ore_mobile_digitalkey_ui` | **UI Flutter de la clé de chambre** (pont vers natif, §3.5) |
| `dse_mobile_order` | **mobile order** (fonts Inspire propres, icônes) |
| `my_plans` | **plans & itinéraire** (offline, §4.1) |
| `hyperion_components` | composants Disney « Hyperion » |
| `flutter_inappwebview` (+ `_web`) | WebView embarquée (lightbox OneID, contenus H5) |
| `flutter_map` | **cartographie** (tuiles custom, cf. table `map_info`) |
| `html_editor_enhanced` | rendu/édition HTML |
| `new_relic` | APM (plugin New Relic) |
| `flex_color_picker`, `icons`, `timezone` | utilitaires UI / fuseaux |

Polices (🧾 `FontManifest.json`) : `aulaniIcons` (`Master_Icon_Font.otf`), `InspireTWDC-*`,
`castlife`, `hyperion`, `locations`, `map`, `misc` → confirme un **thème de marque Aulani/ORE**.

### 2.2 Modules `*_remote_source` Dart (couche réseau métier) 🎯

Recensés dans le snapshot (spec §3) — ce sont les **sources de données réseau** côté Dart :
`activities_remote_source`, `facilities_remote_source`, `browse_spa_remote_source`,
`cast_compliments_remote_source`, `favorites_remote_source`, `fnf_pin_reset_remote_source`,
`checkout_remote_source`, `make_plans_remote_source`, plus un client `/api/graphql`.
> ⚠️ Ces noms sont des **chaînes du binaire** : leur signature exacte (méthode HTTP, corps, headers)
> n'est **pas** récupérable en statique (voir §7, §11). On ne fabrique **aucune** classe Dart.

### 2.3 Routing Flutter & deep-links 🧵

Le routing Flutter interne n'est pas exposé en clair, mais le **pont natif** révèle les destinations.
`MainActivity.parseUriFromDestination()` ([`MainActivity.java`](./app/src/main/java/com/disney/myaulanimobile_goo/MainActivity.java)) mappe les URI entrantes vers un
objet **`OreRouting`** passé au Dart :

| Hôte / segment d'URI | `destinationType` produit |
| :--- | :--- |
| `digital_key`, `aulani-resort-app` | `digitalkey` |
| `selfencode` | `inapprouting` (URL self-encode) |
| autre (`?OreRouting=…`) | valeur du paramètre `OreRouting` |

- **Deep-links Branch.io** : liens `app.link` / `test-app.link` / **`qr.disneyaulani.com`** détectés et
  « taggés » (`_isBranchLink`, `_branchUrl`) avant transmission au Dart ; scheme Branch **`dseetaulani`** 📦.
- Les notifications poussent un payload `oreRouting`/`destination` consommé via l'**EventChannel**
  `disney.flutter.app.notifications` (§4.3).

### 2.4 Méthodes de pont exposées au Dart 🧵

**MethodChannel `disney.flutter.app`** (natif appelé par Dart, extrait du `switch` de `MainActivity`) :
`restart_app`, `close_app`, `getQRDestination`, `destination`, `launch` (ouvre une **Custom Tab**),
`get_adobe_token`, `notifications_enabled`, `camera_was_denied`, `settings` (dont `isForNFC`),
`general_settings`, `has_email_app`, `open_email_app`, `request_in_app_review`,
`request_automatic_pass_suppression` / `end_automatic_pass_suppression`.
Un `MethodChannel` **OneTrust** (`OnetrustConsentHandler.CHANNEL_NAME`) gère le consentement.

### 2.5 Écrans natifs résiduels 🧵

Hors Flutter, le natif ne porte que : `MainActivity` (hôte Flutter), `OnetrustPreferenceCenterActivity`
(centre de préférences de confidentialité), et les **lightbox WebView OneID**
(`com.disney.id.android.lightbox.LightboxActivity`, login/register/change-password). La capture QR passe
par `com.disney.wdpro.scanner.zxing` (ZXing) exposé en plugin.

---

## 3. Flux fonctionnels de bout en bout

> Chaque flux : **UI Dart → pont natif ou remote_source → endpoint → modèle**. Les endpoints `ore-m`
> viennent des chaînes du snapshot (🎯) ; les flux OneID et clé BLE viennent du natif décompilé (🧵).

### 3.1 Authentification OneID (next-gen + legacy) 🧵

Le SDK natif `com.disney.id.android` est piloté depuis le Dart via le plugin **`oneid_flutter`**
([`Method.java`](./app/src/main/java/com/disney/flutter/oneid_flutter/Method.java)) :
méthodes `Initialize`, `Login`, `CreateAccount`, `Logout`, `GetSessionData`, `IsLoggedIn`,
`IsLowTrust`, `LaunchProfile`. Trois services Retrofit sont présents :

1. **Orchestration next-gen** — base `https://login.disney.com/orchestration-adapter/v1/client/`
   ([`OrchestrationService.java`](./decompiled/java/com/disney/id/android/network/OrchestrationService.java)) :
   `GET {clientId}/configuration/site`, `GET {clientId}/one-trust-token/swid/{swid}`,
   `GET {clientId}/user/swid/{swid}` (refresh guest), `POST {clientId}/device[/swid/{swid}]`
   (enregistrement device, corps `Fingerprint`), `POST {clientId}/user/swid/{swid}` (update),
   `POST {clientId}/user/marketing-assertions`. Headers de corrélation : `transaction-id`,
   `conversation-id`, `OneID-Reporting` (cf. `ReportingHeaders`).
2. **JGC v8 (legacy/standard)** — base `https://registerdisney.go.com/jgc/v8/client/`
   ([`GCService.java`](./decompiled/java/com/disney/id/android/services/GCService.java)) :
   `POST guest-flow`, `POST guest/login`, `POST guest/login/recoveryToken`, `POST guest/register`,
   `GET guest/{swid}`, `POST guest/{swid}`, `POST guest/{swid}/logout`, `POST guest/refresh-auth`
   (deux surcharges, dont une avec header `X-Feature-Flag-Return-Jwt-Allowed`),
   `POST notification/otp/recovery`, `POST otp/redeem`, `POST clickback-token/change-password`,
   `POST marketing`. Auth par header `Authorization` (`replaceWithApiKey` / `replaceWithRecoveryToken`
   substitués par un intercepteur), `CONVERSATION-ID`, `CORRELATION-ID`.
3. **Migration** — [`MigrationService.java`](./decompiled/java/com/disney/id/android/network/MigrationService.java) :
   `POST {clientId}/exchange-legacy-token/swid/{swid}` (corps `MigrateTokenRequestBody`, header
   `Authorization`) → échange d'un ancien jeton vers le format OneID next-gen.

> La session (SWID + jetons) est produite par ce SDK et renvoyée au Dart via `GetSessionData`. Le Dart
> s'en sert ensuite comme **bearer** sur les appels `ore-m` (§5).

### 3.2 Navigation séjour / contenu (`ore-m`) 🎯

Depuis les widgets Flutter via `*_remote_source` sur `https://ore-m.wdprapps.disney.com` :
- **Config & gating** : `GET /api/v1/appconfig`, `/api/v1/resort/aulani/feature-gate/app-permissions`,
  `/api/v1/resort/aulani/prefs-disclosures`.
- **Activités** : `/activities`, `/activities/daterange`, `/activity/%activityId/schedule`,
  `/%resourceType/details/%resourceId`, `/generic/%genericId`.
- **Facilities / catégories / dashboard** : `/facilities`, `/categories`, `/dashboard`.
- **Favoris & plans** : `/favorites/{get,save,delete}`,
  `/myplans/{browse,get,next-plan,make-plans,save,update,delete,custom-plan-images}`.
- **Spa** : `/bookables/spa/{landing,browse,book,summary,fnfcontent}`.
- **Dining** : `/dining/reservation/{availability,next-availability,book,special-request,status}`.
- **Cast compliments** : `/cast-compliments`, `/cast-compliments/save`.

### 3.3 Séjour, invités & profil 🎯

`/guest/validate`, `/reservation/claim`, `/reservations/olco`, `/itinerary/room-details`,
`/fnf`, `/fnf/bookables`, `/fnf/spa`, `/fnf/magicbands`, `/fnf/updateShare`,
`/send-welcome-message/%reservationNumber/`, `/reservations/assign-guests`, `/guest/add-managed-guest`,
`/barcode`, `/profile/pronunciation[/ui]`, `/preferences-toggles/{get,update}`,
`/charge-account/pin/{content,fnf,update}`. (FNF = *Friends & Family*.)

### 3.4 Mobile order 🎯🧵

Chemins `ore-m` : `/api/v1/mobileorder/{config/aul, locations/aul, arrivalwindows/, orders, order/,
order/create, order/total, guest/pin/validate}`. Côté UI : package Dart **`dse_mobile_order`** (🧾).
Des **modèles natifs** résiduels existent aussi (`com/disney/wdpro/mobileorder/model/*` : 16 classes —
`MobileOrderConfiguration`, `MobileOrderSummary`, `MobileOrderMenu`, `MobileOrderItemDetails`,
`MobileOrderArrivalWindow`…) et un `MobileOrderConfigurationRepository`. 🔍 Le chemin de vérité à l'exécution
est à confirmer par capture (§11).

### 3.5 Clé de chambre BLE (Assa Abloy) 🧵

Flux **entièrement natif** piloté par le Dart via **MethodChannel `digitalKeyMethodChannel`** +
**EventChannel `digitalKeyCoreStateStream`** ([`MethodChannelConstants.java`](./app/src/main/java/com/disney/wdpr_digital_key_plugin/utils/MethodChannelConstants.java)) :

1. Le Dart récupère l'**invitation code** auprès de `gem-svc…/mobile-key` (via `ore_mobile_digitalkey_ui`
   / un remote_source) puis déclenche l'enregistrement natif.
2. [`DigitalKeyService.java`](./app/src/main/java/com/disney/wdpro/digital_key_core/services/DigitalKeyService.java)
   (un `android.app.Service`) orchestre le SDK **`com.assaabloy.mobilekeys.api.MobileKeys`** :
   - `endpointSetup(callback, invitationCode, EndpointSetupConfiguration)` → enregistre le device ;
   - `isEndpointSetupComplete()` / `listMobileKeys()` → vérifie la présence de clés locales ;
   - `endpointUpdate(callback)` → **active** (télécharge) les clés ;
   - `unregisterEndpoint(callback)` → supprime l'endpoint existant avant un nouveau setup.
3. **Machine à états** (`DigitalKeyManagerImpl.State`) : `STATE_NONE` → `STATE_REQUESTING_INVITATION_CODE`
   → `STATE_REGISTERING` → `STATE_REGISTERED` → `STATE_ACTIVATING` → activée / `STATE_ACTIVATION_ERROR`.
   Les transitions sont publiées sur un `StickyEventBus` (Otto) et relayées au Dart par l'EventChannel.
   Les **états UI** (cf. `ConstantsKt`) incluent `RoomReadyState`, `UnlockSuccessState`, `AtWrongDoorState`,
   `DeadBoltDoorState`, `BluetoothOffInactiveState`, `AndroidLocationPermissionOffState`, etc.
4. **Push silencieux** (§4.3) : `DIGITAL_KEY_NEW_KEY` → `WdprDigitalKeyPlugin.activateKeysBySilentPush()`,
   `DIGITAL_KEY_DEACTIVATED` → `deactivateKeysBySilentPush()`.

Actions natives : `ACTION_REGISTER`, `ACTION_INVITATION`, `ACTION_ACTIVATE` (extras `extra_resort_item`
= `ResortReservation`, `extra_invitation_code`). Permissions demandées par `MainActivity` :
`BLUETOOTH_SCAN`, `BLUETOOTH_CONNECT`, `BLUETOOTH_ADVERTISE` (+ legacy `BLUETOOTH`/`BLUETOOTH_ADMIN`).

### 3.6 MagicBand : claim / validate / self-encode (NFC) 🧵🎯

- Côté `ore-m` (🎯) : `/magicband/{claim,validate,retrieve-bands,pre-selfencode,post-selfencode,
  unassigned-selfencode}`, `/check-dk-eligibility/`.
- **Self-encode NFC natif** : plugin `ore_self_encode_plugin` (MethodChannel) → `self_encode_core`
  + `hawkeye/headless/nfc` (lecteurs ISO-DEP / MIFARE UltraLight-C / NDEF). L'interface
  `SelfEncodeEnvironment.getSelfEncodeUrl()` pointe vers `selfEncodeMobileUrl`
  (`gem-svc…/self-encode` 📦). `EncodeRemote.retrieveTrackInfo(muId)` récupère les données de piste
  à écrire, `updateEncodingStatus(muId, status, message)` remonte le résultat. Le téléphone **écrit**
  la piste RFID sur le bracelet via NFC (`NfcEncoder`).

### 3.7 QR 🧵

`MainActivity.getQRDestination()` lit un payload `qr_payload` (issu d'un deep-link `qr.disneyaulani.com`
ou d'un scan ZXing) et le renvoie au Dart pour routage.

---

## 4. Stockage local, tâches de fond & notifications

### 4.1 Persistance Flutter — SQLite via `sqflite` (schéma embarqué) 🧾

Le Dart embarque **14 tables SQLite** sous forme de **scripts SQL bruts** dans
`flutter_assets/assets/sql/` (preuve matérielle directe — pas de DB préremplie, le schéma est créé à
l'exécution). Schémas réels (`CREATE TABLE`) :

| Table | Colonnes clés (réelles) |
| :--- | :--- |
| `facility` | `id, categoryId` (PK), `card, contentType, displayOrder, latitude, longitude, nameHtml, nameText, icon, subType, type, title` + index (categoryId), (lat,lng) |
| `resort_activity` | `id` (PK), `card, categoryId, facilityId, originalActivityId, title, moduleSubOrder, startTime` |
| `time_period` | `endTime, scheduleDate, startTime, ownerId→resort_activity(id), subScheduleTypeName, timezone` |
| `category` | `id` (PK), `categoryFilterType, fontIcon, mediaType, title` |
| `dashboard_info` | `data` (JSON), `updateDate` (PK) |
| `detail` | `resourceId, resourceType` (PK), `details` (JSON) |
| `plan` | `id` (PK), `isOffResort, offResortLabel, guests, iconData, cancelled, primaryCta, mediaIcon, originalId, time, title, activityId, startTime, labelIndicator` |
| `plan_detail` | `id` (PK), `details` (JSON) |
| `favorite_activity` | `id` (PK), `isOffResort, offResortLabel, title, icon, mediaIcon, labelIndicator, serviceType, locationId, isBookable` |
| `map_info` | `name` (PK), `centerLat, centerLng, tiles, northEast/southWestBounds*, zoomInitial/Max/Min` |
| `dismissible_alert` | `alertId` (PK), `alertValue` |
| `permission` | `name` (PK), `permission` |
| `preferences` | `resortCode` (PK), `data` (JSON) |
| `internationalization` | `idValue, idType, firstName, lastName, createdAt` |

→ **cache offline** des POI, activités, horaires, plans, favoris, carte et préférences. Les colonnes
`data`/`details` stockent du **JSON opaque** (réponses `ore-m` mises en cache). 🔍 Le moteur est `sqflite`
(SQL brut, pas de Room natif ici — contraste SHDR).

### 4.2 Stockage natif 🧵

- **OneID** : jetons/SWID gérés par le SDK `com.disney.id.android` (lightbox + session), consommés via
  `GetSessionData`. La couche `wdpro/httpclient/authentication` fournit aussi
  `SharedPrefUserDataStorage`, `DisneyAccountManager`, `DisneyToken`, `PublicToken` (réutilisés par le
  socle WDPR). 🔍 La source d'autorité côté Aulani est le SDK OneID.
- **Clé BLE** : `PreferencesUtils` (digital_key_core) mémorise l'email enregistré et le flag
  « activation nécessaire » ; les **clés Seos** sont stockées par le SDK Assa Abloy (secure element /
  HCE). 🧵
- **Branch / OneTrust** : état de consentement OneTrust (`OnetrustConsentHandler`), `branch.json`
  (`deferInitForPluginRuntime: true`). 🧾

### 4.3 Tâches de fond & notifications 🧵

- **Push = Firebase Cloud Messaging** (pas de JPush/Huawei, contraste SHDR) :
  [`OreFirebaseMessagingService.java`](./app/src/main/java/com/disney/myaulanimobile_goo/OreFirebaseMessagingService.java)
  (`extends FirebaseMessagingService`). Le token FCM est poussé à **Adobe** via
  `MobileCore.setPushIdentifier(token)`. Le tracking passe par **Adobe Campaign Classic**
  (`CampaignClassic.trackNotification*`) + **New Relic** (`recordCustomEvent("Mobile_ORE", …)`).
- **Payload de notification** (clés réelles) : `oreRouting`, `destination`/`destinationType`
  (`digitalkey` | `inapprouting`), `bodyText`, `buttonText`, `CMP`, `_dId`/`_mId` (delivery/broadlog
  Adobe), `campaignId`, `sendingSystem` (`ACC`), `uri`, `adb_title`/`adb_body`.
- **Push silencieux** (`feature=SILENT`) → pilote la **clé numérique** en arrière-plan
  (`DIGITAL_KEY_NEW_KEY`/`DIGITAL_KEY_DEACTIVATED`, §3.5) **sans** afficher de notification.
- **Routage** : app au premier plan → broadcast `disney.flutter.app.notifications` → EventChannel → Dart ;
  app en arrière-plan → `PendingIntent` vers `MainActivity` (canal `default_notification_channel_id`,
  « Aulani Notifications »). `NotificationDismissedReceiver` traite le *dismiss*.
- **Pas de WorkManager observé** ; le travail asynchrone repose sur l'`android.app.Service`
  `DigitalKeyService`, le push silencieux et les coroutines Kotlin. 🔍

---

## 5. Headers dynamiques & intercepteurs

### 5.1 Côté Dart (API `ore-m`) — 🎯 observé en chaînes, non lié par endpoint

Les en-têtes applicatifs vivent dans le **snapshot Dart** (client HTTP Dart de type **Dio**, 🔍 non
confirmé en source) : `X-ORE-AppInstance-ID`, `X-Disney-Content-Lang`, `x-disney-conversation-id`,
`proxy-authorization`, et le `User-Agent` **`AulaniApp/2.4.0`** (confirmé par les relevés GET,
[`requests/public.http`](./requests/public.http)). L'authentification des endpoints privés se fait par
**bearer OneID** (jeton obtenu via le SDK natif, §3.1). 
> ⚠️ **Ces chaînes ne sont pas présentes dans le Java natif** (vérifié par recherche : seules les classes
> OneID portent des en-têtes, cf. §5.2). Leur **application exacte par endpoint** (quels appels portent
> quel header, format du bearer) **n'est pas déterminable en statique** → capture requise (§11).
> **Il n'existe AUCUNE signature `SHDR_R`/`SHDR_V`** ni intercepteur de signature RSA côté Aulani
> (contraste total avec SHDR).

### 5.2 Côté natif (OneID) — 🧵 observé dans le bytecode

| Service | En-têtes posés | Rôle |
| :--- | :--- | :--- |
| `GCService` (JGC v8) | `Authorization` (apiKey / recoveryToken substitués), `CONVERSATION-ID`, `CORRELATION-ID`, `OneID-Reporting`, `X-Feature-Flag-Return-Jwt-Allowed`, `automation-token` | login/register/refresh |
| `OrchestrationService` | `transaction-id`, `conversation-id`, `OneID-Reporting`, `Content-Type: application/json`, `langPref` (query) | orchestration next-gen |
| `MigrationService` | `Authorization` | échange de jeton legacy |

L'en-tête `api-key` est renvoyé par le serveur (`RESPONSE_HEADER_NAME_APIKEY`) et réinjecté. Le socle
`wdpro/httpclient` fournit `AuthenticationInterceptor`, `ConnectivityInterceptor`, `Interceptor`
(base OkHttp/`HttpUrlConnectionClientAdapter`) — réutilisés par la couche d'auth WDPR, **pas** par les
appels métier Dart. 🧵

### 5.3 Côté Assa Abloy (clé BLE) 🧵

`ApiConfiguration` (builder : `applicationId`, `applicationDescription`, `environment`, `nfcParameters`,
`networkParameters`, `eventParameters`, `appIdForNotification`) configure le SDK, qui parle à son propre
**TSM** (`com.assaabloy.mobilekeys.api.tsm`, `Environment`, `SetupAkeKey`) via `NetworkConfiguration`.
Ces échanges sont internes au SDK et chiffrés (Seos) — non documentables en clair.

---

## 6. Réponses négatives & codes d'erreur

### 6.1 API `ore-m` (sondes réelles, spec §5) 🎯

| Code | Chemin sondé | Interprétation |
| :---: | :--- | :--- |
| **404** `NotFoundError` | `GET /api/v1/resort/aulani` (racine sans sous-ressource) | pas de contrat à ce niveau ; le modèle d'erreur renvoie un objet `{…Error}` nommé |
| **400** | `GET /api/v1/resort/aulani/cast-compliments` (sans paramètres) | paramètres requis manquants → *Bad Request* |
| **401** | `GET /api/v1/resort/aulani/dining/reservation/status` (sans session) | endpoint **protégé** : nécessite un bearer OneID |

→ Le backend ORE renvoie des **erreurs JSON typées** (`NotFoundError`, …). Les GET publics vérifiés
(appconfig, activities, facilities, categories, dashboard, feature-gate, prefs-disclosures, spa/landing,
mobileorder config/locations) répondent `200 application/json` **sans compte**.

### 6.2 OneID (natif) 🧵

`GCService`/`OrchestrationService` renvoient des enveloppes typées `BaseGCResponse<T>` /
`OrchestrationResponse<T>` et, en erreur, `NetworkError` / `NetworkErrorResponse`
(`NetworkResponse<Success, Error>`). Le cycle **refresh** (`guest/refresh-auth`,
`user/swid/{swid}`) et le flux **recovery** (`recoveryToken`, `otp/redeem`,
`notification/otp/recovery`) sont les voies de récupération de session.

### 6.3 Clé BLE (natif) 🧵

Erreurs centralisées par `ErrorCodeUtils` → objet `Error{code, message}` publié via les événements
`RegistrationErrorEvent`/`ActivationErrorEvent`, et tracées dans **New Relic**
(`NewRelicUtils.trackError`, catégories `REGISTRATION`, `ACTIVATION`, `DEVICE_NOT_SUPPORTED`,
`MISSING_KEYS`). États d'arrêt dur : `HardStopRegisterState`, `HardStopActivatingState`,
`HardStopUnlockState`, `HardStopWrongDoorState`, `HardStopDeadBoltState`.

---

## 7. Schémas DTO des API protégées

> **Deux niveaux de preuve.** (a) **DTO natifs** (🧵, champs réels du bytecode) pour OneID, clé BLE,
> self-encode ; (b) **schémas inférés du cache SQLite** (🧾) pour le contenu `ore-m`. Les **corps des
> endpoints `ore-m` protégés** (réservations, commandes, paiement) **ne sont pas typables en statique**
> (logique en Dart AOT) → marqués « **corps non vérifiés** ».

### 7.1 Contenu `ore-m` — inféré du schéma SQLite (🧾, corps non vérifiés)

```ts
// GET /resort/aulani/facilities  → mis en cache dans `facility`
interface Facility { id:number; categoryId:string; title:string; type:string; subType:string;
  contentType:string; card:string; icon:string; displayOrder:number;
  latitude:number; longitude:number; nameText:string; nameHtml:string; }

// GET /resort/aulani/activities  → `resort_activity` (+ `time_period`)
interface ResortActivity { id:string; originalActivityId:string; categoryId:string;
  facilityId:string; title:string; card:string; moduleSubOrder:number; startTime:string;
  schedule?: TimePeriod[]; }
interface TimePeriod { startTime:string; endTime:string; scheduleDate:number;
  subScheduleTypeName:string; timezone:string; }

// GET /resort/aulani/categories  → `resortCategories` (spec) → `category`
interface Category { id:string; title:string; categoryFilterType:string; fontIcon:string; mediaType:string; }

// GET /resort/aulani/myplans/*  → `plan` / `plan_detail`
interface Plan { id:string; title:string; activityId:string; originalId:number; time:string;
  startTime:string; guests:string; isOffResort:string; offResortLabel:string; cancelled:number;
  primaryCta:string; mediaIcon:string; iconData:string; labelIndicator:string; }

// GET /resort/aulani/favorites/get  → `favorite_activity`
interface Favorite { id:string; title:string; icon:string; mediaIcon:string; serviceType:string;
  locationId:string; isBookable:number; isOffResort:string; offResortLabel:string; labelIndicator:string; }

// map (flutter_map)  → `map_info`
interface MapInfo { name:string; centerLat:number; centerLng:number; tiles:string;
  northEastBoundsLat:number; northEastBoundsLng:number; southWestBoundsLat:number;
  southWestBoundsLng:number; zoomInitial:number; zoomMin:number; zoomMax:number; }
```

### 7.2 OneID (natif, 🧵)

```ts
// OrchestrationService
POST {clientId}/device[/swid/{swid}]   body: Fingerprint            → RegisterIdentityDeviceResponse
GET  {clientId}/user/swid/{swid}                                    → OrchestrationResponse<GuestWrapper>
GET  {clientId}/one-trust-token/swid/{swid}                         → ConsentTokenResponse
POST {clientId}/user/swid/{swid}       body: UpdateGuestRequestBody  → GuestWrapper
POST {clientId}/user/marketing-assertions body: UpdateMarketingRequestBody → Unit
// MigrationService
POST {clientId}/exchange-legacy-token/swid/{swid} body: MigrateTokenRequestBody → MigrationTokenResponseBody
// GCService (JGC v8) : corps Map<String,Object> / JsonObject, réponses BaseGCResponse<JsonElement>
```

### 7.3 Clé de chambre (natif, 🧵)

```ts
interface ResortReservation { userEmail:string; userSwid:string; reservationNumber:string;
  startDateTime:Date; endDateTime:Date; facilityId:string; guestServicesPhone:string;
  isEligibleForDK:boolean; }                     // extra_resort_item (clé BLE)
interface DeviceRegistrationInfo { applicationName; deviceVersion; deviceIdType; deviceToken;
  swid; username; }  // → serializeDeviceModel(): Map<String,Object>  (envoyé à gem-svc/mobile-key)
interface DeviceActivationInfo { /* mêmes champs */ }
interface DeviceStatusResponse { deviceStatus:string; deviceRegistrationStatus:string; activationStatus:string; }
interface Accommodation { guests: Guest[]; }     interface Guest { guestId:string; }
// statuts: DEVICE_STATUS_ACTIVE/EMPTY ; ACTIVATION_STATUS_ISSUED/ISSUING ; INVITATION_PENDING
```

### 7.4 Self-encode MagicBand (natif, 🧵)

```ts
interface TrackInfo { diversifiedKey:string; rfidData:string; }   // piste écrite en NFC
interface EncodingDetails { encodingStatus:string; encodingMessage:string; }
interface MediaDetails { mediaProductId:string; mediaIdentifiers: MediaIdentifier[]; }
interface MediaIdentifier { type:string; value:string; }
// endpoints source: gem-svc…/self-encode  (SelfEncodeEnvironment.getSelfEncodeUrl)
```

---

## 8. Règles métier

### 8.1 Séjour & réservation 🎯🧵
- **Claim/validate** du séjour : `/reservation/claim`, `/guest/validate`, `/reservations/olco`
  (*online check-out/in* 🔍), `/itinerary/room-details`. Le modèle natif `ResortReservation` porte
  `isEligibleForDK` (éligibilité clé) et `startDateTime/endDateTime` (fenêtre de séjour).
- **Welcome message** : `/send-welcome-message/%reservationNumber/`.

### 8.2 MagicBand 🎯🧵
- Cycle `/magicband/{claim,validate,retrieve-bands}` puis **self-encode**
  (`pre-selfencode` → écriture NFC native `TrackInfo{diversifiedKey, rfidData}` → `post-selfencode`,
  variante `unassigned-selfencode`). `/check-dk-eligibility/` conditionne la clé numérique.

### 8.3 Charge-account (PIN) 🎯
- `/charge-account/pin/{content,fnf,update}` : création/mise à jour d'un **PIN de compte-dépense** du
  séjour, avec variante *Friends & Family* (`/pin/fnf`). Validation PIN mobile order :
  `/mobileorder/guest/pin/validate`.

### 8.4 Spa 🎯
- Parcours `/bookables/spa/{landing,browse,book,summary,fnfcontent}` : vitrine → recherche de créneaux →
  réservation → récapitulatif, avec contenu F&F (`fnfcontent`). Le `landing` renvoie
  `{title, subtitle, locationId, serviceType, heroMedia, widgets}` (GET public vérifié).

### 8.5 Dining 🎯
- `/dining/reservation/{availability,next-availability,book,special-request,status}` : disponibilités →
  réservation → demande spéciale. `status` est **protégé** (401 sans session, §6.1).

### 8.6 Mobile order 🎯🧵
- `/mobileorder/{config/aul, locations/aul, arrivalwindows/, order/create, order/total, orders, order/}`
  + `guest/pin/validate`. `config/aul` renvoie `{mobileOrderEnabled, configOverrides}` ; `locations/aul`
  (~120 Ko) : `{siteCode, entry, skipVenues, locations}`. Code site **`aul`**.

### 8.7 Favoris & plans 🎯🧾
- `/favorites/{get,save,delete}` et `/myplans/*` avec **cache offline** (`favorite_activity`, `plan`,
  `plan_detail`) et images personnalisées (`/myplans/custom-plan-images`). Support *off-resort*
  (`isOffResort`).

### 8.8 Clé de chambre (BLE) 🧵
- **Pré-requis** : device éligible (`DeviceUtils.isDeviceEligible`), Bluetooth ON, permission de
  localisation. **Enregistrement** (invitation code → `endpointSetup`), **activation**
  (`endpointUpdate` + clés locales présentes), **déverrouillage** (états `RoomReadyState`/
  `UnlockSuccessState`, gestion `AtWrongDoorState`/`DeadBoltDoorState`). Activation/désactivation
  pilotables par **push silencieux**. Clés gérées par le SDK **Assa Abloy Seos** (337 classes).

---

## 9. Client de référence & requêtes authentifiées

**Aucun script n'est créé** et **aucun secret n'est embarqué** (clés → `REDACTED_*`).

Protocole d'authentification Aulani **observé** (statique) :
1. Obtenir une **session OneID** (SWID + jetons) via le SDK natif `com.disney.id.android` — flux
   orchestration (`login.disney.com/orchestration-adapter/v1/client/TPR-ORE-MOBILE/…`) ou JGC v8
   (`registerdisney.go.com/jgc/v8/client/guest/login`). 🧵
2. Appeler `ore-m` avec `Accept: application/json`, `User-Agent: AulaniApp/2.4.0`, et — pour les chemins
   protégés — un **bearer OneID** plus les en-têtes ORE (`X-ORE-AppInstance-ID`,
   `X-Disney-Content-Lang`, `x-disney-conversation-id`). 🎯
3. La clé BLE utilise l'**invitation code** de `gem-svc…/mobile-key`, consommé **nativement** par le SDK
   Assa Abloy (jamais une simple requête HTTP rejouable). 🧵

> ⚠️ Le **format exact du bearer** et la **liaison header↔endpoint** ne sont pas déterminables en
> statique (logique Dart AOT) : voir §11. Toute reproduction doit respecter les règles du programme
> (asset en scope, hors maintenance, pas d'automatisation).

---

## 10. Correspondance concepts génériques Disney ↔ Aulani

| Concept générique Disney | Équivalent Aulani | Note |
| :--- | :--- | :--- |
| **Architecture app** | **Flutter hybride** (`libapp.so` Dart + shell natif) | contraste SHDR/WDW = natif WDPR |
| **Disney OneID / MyDisney** | SDK natif `com.disney.id.android` : orchestration next-gen + **JGC v8** + migration | §3.1 ; `oneIdClientId=TPR-ORE-MOBILE` |
| **Clé de chambre BLE** | **Assa Abloy / Seos** (`com.assaabloy.*`, 337 cl.) | DLR/WDW historiquement **Allegion/HID** ; Aulani = **Assa Abloy** |
| **MagicBand / self-encode** | `self_encode_core` + `hawkeye` NFC + `gem-svc…/self-encode` | écriture RFID native |
| **Mobile Order** | `dse_mobile_order` (Dart) + `/api/v1/mobileorder/*` (site `aul`) | §8.6 |
| **Premier Access / Lightning Lane** | **absent** d'Aulani (resort, pas parc à attractions) | — |
| **Virtual Queue** | **absent** | — |
| **Plateforme API** | **ORE Mobile** (`ore-m.wdprapps.disney.com`) + WDPRO (`api.wdpro.disney.go.com`) | §1.2 |
| **UI serveur (Tangram/Glimmer)** | **absente** ; UI 100 % Flutter | contraste SHDR |
| **Push** | **FCM** + Adobe Campaign Classic + New Relic | contraste SHDR (JPush/Huawei) |
| **Deep-links / attribution** | **Branch.io** (`dseetaulani`, `qr.disneyaulani.com`) | §2.3 |
| **Consentement / privacy** | **OneTrust** (`OnetrustConsentHandler`) | §4.2 |
| **Analytics / APM** | **Adobe** (`MobileCore`, Campaign Classic) + **New Relic** | §4.3 |
| **Cartographie** | `flutter_map` + tuiles custom (`map_info`) | pas de Google/Baidu natif observé |

---

## 11. Limites & ce qui exige une capture runtime

**Observable en statique (ce document).** Shell natif complet : OneID (3 services Retrofit, en-têtes,
DTO), clé BLE Assa Abloy (machine à états, SDK, DTO `ResortReservation`/`DeviceRegistrationInfo`/…),
self-encode NFC (DTO `TrackInfo`/…), ponts MethodChannel/EventChannel, FCM + Adobe + OneTrust + Branch,
config `app_config.json`, **73 chemins `/api/v1/...`**, schéma des **14 tables SQLite** offline, et les
**10 GET publics** déjà vérifiés (spec §5).

**NON décompilable → capture d'une session autorisée nécessaire :**
1. **Toute la logique métier Dart** de `libapp.so` (snapshot `78da37…`) : le corps des `*_remote_source`,
   la construction des requêtes, la gestion d'état des écrans. Aucune source Dart fiable n'existe.
2. **Méthode HTTP + corps + réponse par endpoint `ore-m` privé** (`/reservation/claim`, `/dining/*/book`,
   `/bookables/spa/book`, `/mobileorder/order/create`, `/charge-account/pin/*`, `/magicband/*`, `/myplans/*`,
   `/cast-compliments/save`, `/api/graphql`, …). Les chemins sont des **chaînes** ; ni le verbe, ni le
   schéma, ni l'auth ne sont prouvés.
3. **En-têtes ORE par endpoint** : format exact du bearer OneID, valeurs de `X-ORE-AppInstance-ID` /
   `X-Disney-Content-Lang` / `x-disney-conversation-id` / `proxy-authorization`, et quels appels les
   portent. Présents en chaînes, **pas** reliés aux routes en statique.
4. **Échanges `gem-svc…/mobile-key` et `…/self-encode`** : corps de l'invitation code et du track NFC
   (consommés nativement par les SDK Assa Abloy / self-encode).
5. **Interactions GraphQL** (`/api/graphql`) : opérations/variables inconnues en statique.

> 📎 **Provenance.** 🧵 Java décompilé (`app/src/main/java/com/disney/**`, `decompiled/java/**`) ·
> 🎯 chaînes du snapshot Dart (`libapp.so`, [`flutter_aot_routes.txt`](./decompiled/flutter_aot_routes.txt)) ·
> 📦 [`app_config.json`](./app/src/main/resources/raw_apk/com.disney.myaulanimobile_goo/assets/flutter_assets/assets/app_config.json) ·
> 🧾 ressources `flutter_assets` (packages, fonts, schéma SQL) · 🔍 inféré. Croisé avec
> [`AULANI_API_SPEC.md`](./AULANI_API_SPEC.md). **Statique — aucun appel réseau émis.**
