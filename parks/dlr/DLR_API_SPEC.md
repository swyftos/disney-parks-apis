# Disneyland Resort California — API et preuves (`8.26.1`)

Documentation non officielle. Une chaîne dans l'APK prouve qu'un chemin est embarqué, mais ne confirme ni son hôte, ni sa méthode HTTP, ni son accessibilité anonyme. Les réponses JSON du calendrier ci-dessous sont des observations du **site Web Disneyland**, dont le bundle est une source distincte.

## Provenance

| Source | Constat |
| --- | --- |
| APK de base | `com.disney.wdpro.dlr`, version `8.26.1` (`82610`), `minSdk 29`, `targetSdk 37`, 35 DEX ; SHA-256 `43c54dfec506a9c3be564a67524df431709f50b70bb249e4223eb20f223a6a2b`. |
| REA/JADX | `rea inspect-android-package`, JADX headless `0.7.1`, Java 21, tas 4096 MiB : 64 740 classes, 5 935 ressources. Evidence `ev_80d66e4e06ca97958b61f61de3e8a21358610bc9ed29c84ecbff0d7ee8c0c5ae`. |
| Méthode | `AvailabilityResourceImpl.getExperienceAvailability(GetExperienceAvailabilityPayload)` délègue à `GetExperienceAvailabilityController.execute(request)` ; cette seule méthode ne révèle pas le contrat réseau. Evidence `ev_7f4d300f4e96af16f5d65c7ac020167ef802b549943b7694131811cbeabc912f`. |
| Inventaire | Chaînes décodées depuis les tables `string_ids` des 35 DEX du même APK ; leur présence ne prouve pas qu'un flux soit encore actif. |
| Configuration | `res/raw/default_config.json` sélectionne `production` ; `assets/environments.bin` a été déchiffré avec l'algorithme de `en.a` isolé dans le DEX WDW de la même plateforme. La branche `production` DLR fournit les bases ci-dessous. Le JSON intégral contient aussi des valeurs sensibles et reste hors dépôt. |
| Calendrier Web | La réponse HTML de `https://disneyland.disney.go.com/calendars/day/` expose `webApiUrl: /finder/api`, `webApiDefaultVersion: v1`, `siteId: dlr` et le bundle `advanced-finder-spa/v8.10.0-5076`. Le bundle construit `explorer-service/calendar/{siteId}/{destinationId}/{date}/{viewType}/` ; sa constante DLR vaut `80008297;entityType=destination`. Ce contrat est celui du Web, sans preuve d'utilisation par l'APK. |

## APK : hôtes et chemins extraits

| Famille | Chaînes exactes pertinentes | Statut |
| --- | --- | --- |
| Disponibilité | `api/v1/availability/experiences`, `api/v2/availability/experiences`, `api/v3/availability/experiences/`, `api/v1/availability/parks/`, `api/v2/availability/parks/` (`classes6.dex`) | Extraction seulement ; aucun schéma d'attente vérifié. |
| Restauration | `explorer-service/public/v2/finder/dining-availability/%s`, `mobile-service/public/dining-availability` (`classes26.dex`) | Extraction seulement ; `%s` et paramètres non établis. |
| Lightning Lane | `api/v1/products/flex/offers/`, `api/v2/products/flex/bookings`, `api/v1/products/individuals/offers/`, `api/v1/passes/premier/availability/dates` (`classes11.dex`, `classes25.dex`) | Offres/réservations non appelées. |
| Authentification | `iamessage/v1/authorization/authenticated/accessToken`, `iamessage/v1/authorization/renewToken` ; `registerdisney.go.com/jgc/v8/client/`, `login.disney.com` | Compte requis ; aucun jeton réel dans ce dépôt. |
| Files virtuelles | `queue.disneyparks.disney.go.com` (`classes22.dex`) | Hôte seul ; aucun contrat de file confirmé. |
| Disponibilité billets DLR | `https://[environment]avail-calendar-dlr.wdprapps.disney.com/?locale=en-us&segments=tickets,resorts&defaultSegment=tickets` (`classes3.dex`, `classes30.dex`) | L'appel direct au domaine de production renvoie 403 depuis cet environnement. |
| Hôte général configuré | `api.wdpro.disney.go.com` (`classes26.dex`, et `serviceBaseUrl` déchiffré) | Base confirmée dans la configuration embarquée ; l'essai de disponibilité renvoie 503 et la route exacte de destinations renvoie 403 sans identifiants. |

### Bases de production déchiffrées

Le déchiffrement authentifié de `assets/environments.bin` donne notamment les champs suivants. `en.a` utilise `AES/GCM/NoPadding`, un tag de 128 bits, une clé dérivée de lettres et de `Math.PI`, et son inversion comme nonce ; voir la section de configuration [WDW](../wdw/WDW_API_SPEC.md) pour la méthode d'extraction. Ces valeurs établissent les bases embarquées, sans prouver qu'un chemin de l'inventaire ci-dessus est accessible anonymement.

| Champ | Valeur de production extraite |
| --- | --- |
| `serviceBaseUrl` | `https://api.wdpro.disney.go.com` |
| `explorersBaseUrl` | `https://api.wdpro.disney.go.com/mobile-service/public/destinations` |
| `remoteConfigurationUrl` | `lists-service/configurations/MODEL_DLR_MOBILE_SETTINGS/DLR_Mobile_Settings_V1` (chemin relatif) |
| `dineBookingBaseUrl` | `https://bookingdine.wdprapps.disney.com` |
| `fastPassServiceUrl` | `https://selection-svcs.fastpass.disneyland.disney.go.com/gxp-services/services` |
| `orionTipBoardVasBaseUrl` | `https://disneyland.disney.go.com/tipboard-vas` |
| `virtualQueueServiceUrl` | `https://vqguest-svc.wdprapps.disney.com/application/v1/` |
| `mobileOrderOrchestrationUrl` | `https://moo-dlr.wdprapps.disney.com/mobile-ordering-orchestration-service/api/` |
| `locationServicesBaseUrl` | `https://locationsvc-dlr.wdprapps.disney.com/location-service/api/v1/` |

### Tip Board : routes et contrôle d'accès

Dans `classes11.dex`, `OrionTipBoardEnvironmentKt.toMATipBoardServiceEnvironment()` passe `getOrionVASTipBoardBaseUrl()` à `getMAServicesBaseUrl()`. `GetParksController` déclare un GET relatif `api/v1/parks` avec paramètres facultatifs `userId`, `lastSelectedParkId`, `lastSelectedParkDateTime`, `date`. `GetExperiencesController` déclare un GET `api/v1/parks/{parkId}/experiences` avec `userId`, `guestIds`, `eligibilityGuestIds`, `includeAssets`, `date` ; `parkId` est encodé. La base `production` correspondante figure dans le tableau ci-dessus. Le GET anonyme de `/tipboard-vas/api/v1/parks` répond `400 application/json` en demandant `x-user-id` ; la valeur fictive `anonymous` conduit à `401` sans corps. Aucun temps d'attente n'a été obtenu.

`res/raw/wallet_hybrid_config.json` déclare `https://wallet.wdprapps.disney.com/` et `/consentModal` avec `requiresSSO: true`. `res/raw/hybrid_config_experiences_app.json` déclare aussi ses points d'entrée Web avec `requiresSSO: true`. La coque HTML anonyme de Wallet n'est pas une réponse de compte. `assets/ADBMobileConfig.json` contient un ancien lien vers `/calendars/day/` ; il ne démontre pas que le client mobile appelle l'API JSON du calendrier.

## API publique observée : calendrier Web

`GET https://disneyland.disney.go.com/finder/api/v1/explorer-service/calendar/dlr/80008297;entityType=destination/{date}/{viewType}/`

- `{date}` : `YYYY-MM-DD` ; les vérifications reproductibles utilisent la date UTC courante. Le choix d'une date passée ou trop lointaine peut changer la réponse.
- `{viewType}` : `day` ou `five-day`, valeurs reliées aux routes de l'application Web.
- Aucun jeton, cookie ni identifiant de compte n'a été fourni aux essais.
- Le JSON contient `viewType` et `locations`. Chaque lieu a un `id`, un `title` et des `schedules` ; `schedules[].schedules` est indexé par date. Les heures sont des **chaînes affichables** telles que `8:00 AM to 12:00 AM`, sans fuseau explicite dans ce champ. La réponse contient aussi des labels, filtres et parfois des fermetures/événements ; ces champs sont susceptibles de varier.
- Les identifiants observés des deux parcs sont `330339;entityType=theme-park` (Disneyland Park) et `336894;entityType=theme-park` (Disney California Adventure Park).

La vue Web de restauration construit `explorer-service/dining-availability-list/...`, mais son appel passe par `authenticationService.getSWID(false)`. Ce flux n'est pas présenté comme une API anonyme. Le bundle montre des champs de temps d'attente dans des cartes de recherche ; il ne fournit pas, à lui seul, un endpoint public d'attente vérifié.

## Essais en production

Requêtes `GET` bornées à 10–12 secondes, sans compte. Les dates et schémas sont des observations ponctuelles, pas une garantie de disponibilité future.

| UTC | URL / ressource | HTTP et contenu observé |
| --- | --- | --- |
| 2026-11-28 04:23:26 | `avail-calendar-dlr.wdprapps.disney.com/?locale=en-us&segments=tickets,resorts&defaultSegment=tickets` | `403 text/html`, page `Access Denied`. |
| 2026-11-28 04:23:27 | `disneyland.disney.go.com/calendars/day/` et `/calendars/park-hours/` | Chacun `200 text/html; charset=utf-8`, même coque SPA de 31 651 octets, pas un schéma d'horaires JSON. |
| 2026-11-28 04:23:28 | `wallet.wdprapps.disney.com/consentModal` | `200 text/html`, coque de 1 846 octets ; la configuration impose SSO à l'entrée Wallet. |
| 2026-11-28 04:23:28 | Image d'avatar `avatar_125x125_Aurora.png` du CDN `cdn1.parksmedia.wdprapps.disney.com` | `200 image/jpeg`, 6 302 octets ; ressource statique, malgré l'extension `.png`. |
| 2026-11-28 04:23:29 | `api.wdpro.disney.go.com/api/v1/availability/experiences` | `503 text/html`, erreur Akamai `Service Unavailable - DNS failure` ; aucun JSON d'attente. Cette combinaison hôte/chemin était un essai, pas un lien confirmé par l'APK. |
| 2026-11-28 UTC | `api.wdpro.disney.go.com/mobile-service/public/destinations` | `403 text/html`, sans identifiants ; URL exacte de `explorersBaseUrl`, mais accès anonyme refusé. |
| 2026-11-28 UTC | `api.wdpro.disney.go.com/lists-service/configurations/MODEL_DLR_MOBILE_SETTINGS/DLR_Mobile_Settings_V1` | `401 application/json`, sans identifiants ; chemin relatif configuré sur `serviceBaseUrl`. |
| 2026-11-28 UTC | `disneyland.disney.go.com/tipboard-vas/api/v1/parks` | `400 application/json` sans `x-user-id`, puis `401` avec valeur fictive `anonymous` ; route décompilée, aucune donnée publique obtenue. |
| 2026-11-28 04:25:30 | Calendrier JSON DLR, date `2026-11-27`, vue `day` | `200 application/json`, 38 475 octets ; clés `labels`, `links`, `datePicker`, `icons`, `viewType`, `switchButton`, `showFilters`, `filters`, `locations`, `expandClosedFacilities`, `locales` ; quatre lieux, dont les deux parcs. |
| 2026-11-28 04:25:48 | Même calendrier, vue `five-day` | `200 application/json`, `viewType: five-day`, quatre lieux. |
| 2026-11-28 04:26:51 | Calendrier JSON, date UTC courante `2026-11-28`, vues `day` et `five-day` | Chacune `200 application/json`, `viewType` conforme, quatre lieux ; les deux parcs présents. |

`requests/public.http` et `tools/verify_endpoints.py` ne rejouent que les deux requêtes JSON du calendrier. `openapi.yaml` décrit ce contrat observé ; les chemins mobiles non vérifiés restent dans l'inventaire ci-dessus.

Dernière exécution du vérificateur public : **2026-11-28 05:16 UTC**, vues `day` et `five-day` en `200 application/json`, quatre lieux chacune.
