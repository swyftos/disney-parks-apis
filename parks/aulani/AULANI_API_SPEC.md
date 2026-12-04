# 🌺 Aulani, A Disney Resort & Spa — Relevé API (`v2.4.0`)

> **Package ID :** `com.disney.myaulanimobile_goo` (Google Play : `com.disney.disneysaulani_goo`)  
> **Version analysée :** `2.4.0` (`minSdkVersion 31` / Android 12+)  
> **Architecture :** Native Android (37 648 classes chargées par REA/JADX, OneID + Assa Abloy BLE Mobile Key) + Flutter (`libapp.so`)

> **Voir aussi :** [`AULANI_APP_INTERNALS.md`](./AULANI_APP_INTERNALS.md) (architecture, flux, intercepteurs, DTO) et l'export complet dans [`app/`](./app/README.md). La logique métier est du Flutter AOT (`libapp.so`) : non décompilable en source fiable, seules les chaînes du snapshot sont exploitées.

---

## 1. Domaines & Infrastructure de Production

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **API principale de l'application Flutter** | `https://ore-m.wdprapps.disney.com` (valeur `baseUrl` de `assets/flutter_assets/assets/app_config.json`) |
| **Plateforme WDPRO complémentaire** | `https://api.wdpro.disney.go.com` |
| **Mobile Room Key (GEM)** | `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/mobile-key` |
| **Itinéraire Web API** | `https://itinerary.apis.disney.com/itinerary-web-api/api/v1` |
| **OneID Orchestration (Next-Gen)** | `https://login.disney.com/orchestration-adapter/v1/client/` |
| **OneID JGC v8 (Legacy/Standard)** | `https://registerdisney.go.com/jgc/v8/client/` · `https://cdn.registerdisney.go.com` |
| **ORE / QR** | `https://ore-m.wdprapps.disney.com` · `https://qr.disneyaulani.com` |

---

## 2. Interfaces Retrofit Décompilées (`com.disney.id.android`)

### A. OneID Next-Gen (`OrchestrationService.java` & `MigrationService.java`)
Base URL : `https://login.disney.com/orchestration-adapter/v1/client/`
* `GET {clientId}/configuration/site`
* `GET {clientId}/one-trust-token/swid/{swid}`
* `GET {clientId}/user/swid/{swid}` · `POST {clientId}/user/swid/{swid}`
* `POST {clientId}/device` · `POST {clientId}/device/swid/{swid}`
* `POST {clientId}/user/marketing-assertions`
* `POST {clientId}/exchange-legacy-token/swid/{swid}`

### B. OneID JGC v8 (`GCService.java`)
Base URL : `https://registerdisney.go.com/jgc/v8/client/`
* `POST guest-flow` · `POST guest/login` · `POST guest/login/recoveryToken` · `POST guest/register`
* `GET guest/{swid}` · `POST guest/{swid}` · `POST guest/{swid}/logout`
* `POST guest/refresh-auth`
* `POST notification/otp/recovery` · `POST otp/redeem` · `POST clickback-token/change-password`

---

## 3. Modules Flutter (`libapp.so`) & Clé Mobile BLE
* **GraphQL & APIs Flutter :** `/api/graphql`, `activities_remote_source`, `browse_spa_remote_source`, `cast_compliments_remote_source`, `facilities_remote_source`, `favorites_remote_source`, `fnf_pin_reset_remote_source`, `checkout_remote_source`, `make_plans_remote_source`.
* **Clé de chambre Bluetooth (BLE) :** SDK natif **Assa Abloy** (`com.assaabloy.*`) alimenté par `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/mobile-key`.

---

## 4. Provenance et niveaux de preuve (nouveau relevé 2026-11-28 UTC)

| Artefact | SHA-256 | Observation |
| --- | --- | --- |
| XAPK `Aulani+Resort_2.4.0_APKPure.xapk` | `bd8a074da680de90b7dc090249a38731a7f72d9097e8028d71565261e6e90df2` | Inventaire REA `inspect-artifact` |
| APK de base `com.disney.myaulanimobile_goo.apk` | `360788c53933df17dcb3b5dfbc03260c0327618400b0dce84c7f193f533e6689` | Contient `assets/flutter_assets/assets/app_config.json` |
| Split `config.arm64_v8a.apk` | `c5b940dbb3630c86a5ddb48b91b0d7e888451461e20d2f5a69aac69f6ab510a5` | Contient `libapp.so`, analysé par `rea inspect-dart-aot` (preuve `ev_e9e1de0ac318c88d916f349f80014f5fac371fff952ae5a521f45196f6251459`) |

La configuration embarquée donne `baseUrl=https://ore-m.wdprapps.disney.com`, `oneIdClientId=TPR-ORE-MOBILE` et `oneIdEnvironment=prod`. REA relève le snapshot Dart `78da37fed6bf1489361a312568249f3f`. Les chemins de la section 6 sont des chaînes du binaire Flutter ; leur présence ne prouve ni la méthode HTTP, ni le schéma courant, ni l'absence d'authentification. Les chemins de la section 5 ont été effectivement appelés sans jeton.

REA/JADX a inspecté l'APK de base : package `com.disney.myaulanimobile_goo`, versionCode `2217`, minSdk `31`, targetSdk `36`, 37 648 classes et 1 851 ressources (preuve `ev_18d600aa6813c35e2e7630751e7aeeec30ef6da028497d98e71b37d08792997e`). La classe native `com.disney.id.android.services.GCService` est présente (inventaire `ev_23d7629d6e0a1634b7799783ef7578a40bd55414f3d924ffcfebb170ffb42535`, résumé `ev_ba787445665ccb820dc526daa661a8f8cc4453dfb884e184a10a602470f97b32`) ; deux surcharges `refreshAuth` existent, dont une inspectée avec REA (`ev_73059c35483a0f8b499a15ae8cc0422fd727b62a7e2af6628ea6149c84618ba9`). Il s'agit d'observations statiques, pas d'une preuve que Flutter appelle ce flux en production.

Les chaînes `X-ORE-AppInstance-ID`, `X-Disney-Content-Lang`, `x-disney-conversation-id`, `proxy-authorization` et les modules Dart `activities_remote_source.dart`, `facilities_remote_source.dart`, `browse_spa_remote_source.dart` apparaissent dans le snapshot. Leur application exacte par endpoint reste à établir. Les interfaces natives OneID listées plus haut ne prouvent pas que tous ces flux sont utilisés par l'application Aulani.

## 5. GET publics testés en direct

Base : `https://ore-m.wdprapps.disney.com`. Chaque appel a retourné `HTTP 200` et `Content-Type: application/json` le 2026-11-28 UTC avec `Accept: application/json` et `User-Agent: AulaniApp/2.4.0`, sans compte. Les tailles peuvent varier.

| Chemin | Forme et clés observées | Taille observée |
| --- | --- | ---: |
| `/api/v1/appconfig` | Objet : `ConfigSettings` | au moins 1 Ko |
| `/api/v1/resort/aulani/activities` | Tableau : `id`, `originalActivityId`, `categoryId` sur le premier élément | au moins 1 Ko |
| `/api/v1/resort/aulani/facilities` | Tableau : `id`, `categoryId`, `title` sur le premier élément | au moins 1 Ko |
| `/api/v1/resort/aulani/categories` | Objet : `resortCategories` | au moins 1 Ko |
| `/api/v1/resort/aulani/dashboard` | Objet : `dashboardWidgets` | 12 859 octets |
| `/api/v1/resort/aulani/feature-gate/app-permissions` | Tableau de 5 éléments | 7 317 octets |
| `/api/v1/resort/aulani/prefs-disclosures` | Objet : `tiles`, `listItemSections` | 5 455 octets |
| `/api/v1/resort/aulani/bookables/spa/landing` | Objet : `title`, `subtitle`, `locationId`, `serviceType`, `heroMedia`, `widgets` | 8 829 octets |
| `/api/v1/mobileorder/config/aul` | Objet : `mobileOrderEnabled`, `configOverrides` | 11 663 octets |
| `/api/v1/mobileorder/locations/aul` | Objet : `siteCode`, `entry`, `skipVenues`, `locations` | 120 406 octets |

Reproduction : [`requests/public.http`](./requests/public.http) ou `python tools/verify_endpoints.py --json`. Le vérificateur contrôle le statut et quelques champs sans enregistrer les réponses complètes.

Trois sondes délimitent les contrats anonymes : `GET /api/v1/resort/aulani` a renvoyé `404 NotFoundError`, `GET /api/v1/resort/aulani/cast-compliments` a renvoyé `400` sans paramètres et `GET /api/v1/resort/aulani/dining/reservation/status` a renvoyé `401` sans session. Ces chemins ne sont pas des GET publics validés.

## 6. Catalogue complémentaire extrait du snapshot Flutter

Méthodes, paramètres, en-têtes et schémas **non vérifiés**, sauf pour les chemins du tableau précédent. Les marqueurs `%resourceType`, `%resourceId`, `%activityId` et `%reservationNumber` sont présents tels quels dans le binaire.

| Famille | Chemins extraits |
| --- | --- |
| Activités et contenu | `/api/v1/resort/aulani/activities/daterange`, `/api/v1/resort/aulani/activity/%activityId/schedule`, `/api/v1/resort/aulani/%resourceType/details/%resourceId`, `/api/v1/resort/aulani/generic/%genericId` |
| Dining | `/api/v1/resort/aulani/dining/reservation/{availability,next-availability,book,special-request,status}` |
| Spa | `/api/v1/resort/aulani/bookables/spa/{browse,book,summary,fnfcontent}` |
| Plans et favoris | `/api/v1/resort/aulani/myplans/{browse,get,next-plan,make-plans,save,update,delete,custom-plan-images}`, `/api/v1/resort/aulani/favorites/{get,save,delete}` |
| Mobile order | `/api/v1/mobileorder/{arrivalwindows/,orders,order/,order/create,order/total,guest/pin/validate}` |
| Séjour | `/api/v1/resort/aulani/{guest/validate,reservation/claim,reservations/olco,itinerary/room-details,fnf,fnf/bookables,fnf/spa,fnf/magicbands}` |
| MagicBand et clé | `/api/v1/resort/aulani/{magicband/claim,magicband/validate,magicband/retrieve-bands,magicband/pre-selfencode,magicband/post-selfencode,magicband/unassigned-selfencode,check-dk-eligibility/}` |
| Profil | `/api/v1/resort/aulani/{barcode,profile/pronunciation,profile/pronunciation/ui,preferences-toggles/get,preferences-toggles/update,charge-account/pin/content,charge-account/pin/fnf,charge-account/pin/update}` |
| Autres | `/api/graphql`, `/api/v1/resort/aulani/appointment/save`, `/api/v1/resort/aulani/cast-compliments/save`, `/api/v1/resort/aulani/send-welcome-message/%reservationNumber/`, `/api/v1/reservations/assign-guests`, `/api/v1/guest/add-managed-guest` |

Les accolades dans ce tableau regroupent des chemins distincts pour la lecture ; elles ne sont pas copiables telles quelles dans une URL. Les mocks embarqués ne constituent pas une preuve du contrat de production. Aucun appel de réservation, commande, paiement ou clé de chambre n'a été exécuté. Une capture d'une session Aulani autorisée reste nécessaire pour documenter correctement les opérations privées.
