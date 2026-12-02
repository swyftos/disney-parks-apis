# Walt Disney World — My Disney Experience (Android 8.26.1)

Spécification **non officielle** de l'APK `com.disney.wdw.android`. Une chaîne DEX prouve qu'un chemin est embarqué dans l'application ; elle ne prouve ni sa base URL de production, ni sa méthode HTTP, ni son accessibilité anonyme. Aucun flux d'achat ou de compte n'a été appelé.

## Provenance

| Élément | Constat |
| --- | --- |
| APK | `com.disney.wdw.android`, version `8.26.1` (`82610`), `minSdk 29`, `targetSdk 37` |
| SHA-256 | `cefdc75dbdd5c1dd4efa27de1b905af510af61f6371dee2bc757e4de848c928b` |
| REA | `rea inspect-android-package`, JADX headless `0.7.1`, Java 21, tas 4096 MiB ; **66 311 classes** et **6 257 ressources**. Evidence ID : `ev_66085623b0b2812fe4ae9a0c5c195ac225ee0cce43d6e2cfa5413ef6e6dccbf6`. |
| Chemins | Extraction des chaînes ASCII de `classes*.dex` du même APK. Les noms ressemblant à des chemins de classes ont été écartés. |
| Configuration | `res/raw/default_config.json` sélectionne `production`. `assets/environments.bin` a été déchiffré avec l'implémentation `en.a` de `classes35.dex` ; les URL de production sont indiquées plus bas. Le JSON intégral, qui contient aussi des valeurs sensibles, n'est pas publié. |
| Appels en direct | Sondes initiales `2026-11-28 04:16–04:19 UTC`, calendrier à 04:29 UTC, nouveaux essais Tip Board vers 05:15 UTC, vérificateur public réussi à 05:16 UTC ; `curl`/`urllib`, délai maximal 10–12 s par requête, sans identifiants. |

## Hôtes observés dans l'APK

| Hôte | Preuve et portée |
| --- | --- |
| `registerdisney.go.com/jgc/v8/client/`, `login.disney.com` | Chaînes DEX ; Disney OneID et connexion Web. |
| `wallet.wdprapps.disney.com` | `res/raw/wallet_hybrid_config.json` : `/`, `/consentModal` ; chaque entrée déclare `requiresSSO: true`. Le GET anonyme de `/consentModal` rend une coquille HTML, sans contenu de compte. |
| `cdn1.parksmedia.wdprapps.disney.com` | URL de média DEX ; un exemple de ressource a répondu publiquement. |
| `secure.parksandresorts.wdpromedia.com/media/maps/prod/` | Préfixe DEX pour les cartes ; aucun fichier précis testé. |
| `disney.api.edge.bamgrid.com`, `env2.nge.api.go.com` | Chaînes DEX ; aucun chemin WDW attribué ou appel testé. |
| `api.wdpro.disney.go.com` | `serviceBaseUrl` de l'environnement `production` déchiffré. Certaines combinaisons de chemins répondent `503` ; la route de destinations exacte répond `401` sans identifiants. Base configurée dans l'APK, sans contrat public anonyme confirmé. |

## Inventaire des chemins de service

Ces chemins sont présents dans les chaînes DEX. La famille décrit leur usage apparent ; méthode, base URL, paramètres et réponse ne sont pas établis par cette extraction. La barre oblique finale est conservée quand elle figure dans la chaîne. Les variantes de version coexistent et ne garantissent pas toutes une utilisation active.

| Famille | Chemins embarqués |
| --- | --- |
| Destinations et parcs | `/api/v1/destinations`, `/api/v2/destinations`, `/api/v3/destinations`, `/v1/parks`, `/v1/parks/`, `/v2/parks/` |
| Attente et disponibilité | `/v1/availability/experiences`, `/v2/availability/experiences`, `/v3/availability/experiences/`, `/v1/availability/parks/`, `/v2/availability/parks/` |
| Horaires et activités | `/v1/businesshours`, `/v3/activities` |
| Restaurants | `/v2/finder/dining-availability/`, `/v1/dine-entitlements` |
| Recherche et itinéraire | `/v1/discovery/query`, `/v1/discovery/search`, `/v1/entities/search`, `/v1/guest/itinerary`, `/v2/itinerary/{date}/home`, `/api/v1/itinerary-items` |
| Lightning Lane Multi Pass | `/v1/products/flex/offers/`, `/v2/products/flex/offers`, `/v2/products/flex/bookings`, `/v1/products/modifications/flex/offers`, `/v2/products/modifications/flex/bookings`, `/v3/passes/multipass/homeBanner` |
| Lightning Lane Single Pass | `/v1/products/individuals/offers/`, `/v2/products/individuals/offers`, `/v1/products/individuals/bookings`, `/v1/products/individuals/orders`, `/v1/products/modifications/individuals/bookings`, `/v1/products/modifications/individuals/offers`, `/api/v1/products/modifications/individuals/times` |
| Premier Pass | `/v1/passes/premier/availability/dates`, `/v1/passes/premier/homeBanner` |
| Compte, hôtel et séjour | `/v1/reservations/`, `/v1/reservations/olci-details`, `/v1/room-details`, `/v1/folio-information`, `/v1/olci-guest-room/` |
| Paiement | `/api/v1/purchase/orders/checkout/initialize`, `/api/v1/purchase/orders/checkout/fulfill` et variantes `mod/gll`, `mod/ill`, `ultimate` ; chemins de mutation non testés. |

## Détails décompilés ou extraits, non vérifiés en direct

Les déclarations de classes et les champs ci-dessous ont été revérifiés dans le DEX. Les associations entre annotations Retrofit, méthodes HTTP et noms de paramètres reprennent la décompilation antérieure du projet ; elles ne constituent pas une capture réseau. La configuration déchiffrée confirme certaines bases de production, mais pas le rattachement de chaque chemin extrait à une base ni les corps de réponse.

### Disney OneID

Source : `com.disney.id.android.network.IdentityProviderService` (`classes32.dex`). Ses méthodes `authorize`, `getTokenWithAuthCode`, `refreshToken`, `exchangeToken`, `finishAuthorize`, `migrateToken` et `revokeToken` sont déclarées dans le DEX. La décompilation antérieure relève :

| Flux | Méthode et données indiquées par la décompilation |
| --- | --- |
| Autorisation | `GET authorize` : `transactionId`, `conversationId`, `reportingBase64`, `clientId`, `responseType`, `redirectUri`, `scope`, `state`, `nonce`, `codeChallenge`, `codeChallengeMethod`, `authOptions`, `uiLocales`. |
| Code + PKCE | `POST token` : `clientId`, `codeVerifier`, `grantType`, `redirectUri`, `code`. |
| Renouvellement | `POST token` : `clientId`, `grantType`, `refresh_token`. |
| Échange | `POST token` : `clientId`, `grantType`, `subjectToken`, `subjectTokenType`, `scope`. |
| Fin et migration | `POST finish-authorize` : `interactionToken`, `ssoIdToken`, `consentedScopes`, `uiLocales` ; `POST migrate-token` : `idToken`, `interactionToken`, `deviceGrant`. |
| Révocation | `POST revoke` : `clientId`, `token`, `tokenTypeHint`. |

Source : `com.disney.id.android.network.DSLService` (`classes32.dex`) avec méthode `postFlow`. La décompilation antérieure indique `POST /flows/v1/{flow}` en JSON, avec `authorization`/`securityChallenge`, `clientId` et `preferredLanguage`. Aucun de ces flux n'a été exécuté.

### Profil, proches et QR

Source : `com.disney.wdpro.qr_core.display.rest.b` (`classes23.dex`), qui déclare deux méthodes de service `a` et `b`. Le même DEX contient les trois chemins :

- `/profile-service/v4/guest/{clientId}/fnf/linkedGuest/{swid}/status` (la décompilation antérieure relève `ageBand` et `primarySwid` en paramètres) ;
- `/profile-service/v4/guest/{clientId}/vault/qrcode/{swid}` ;
- `/profile-service/v4/guest/{clientId}/vault/qrcode/profile/{qrcode}`.

Le DEX seul ne permet pas d'attribuer sans ambiguïté chaque chemin aux deux méthodes de `b`. Ces ressources sont liées à un visiteur et n'ont pas été appelées.

### Modèles de réservation Lightning Lane

Source : `com.disney.wdpro.ma.orion.services.ea.models` (`classes12.dex`). Les champs DEX des classes `CreateGeniePlusBookingRequestBody` et `PlanningOrderFulfillmentRequest` sont `orderId`, `paymentClientId`, `paymentSessionToken`. Ceux de `CreateIndividualBookingRequestBody` ajoutent `basketId`. Ils sont tous déclarés `String`. Cela décrit les modèles locaux, sans confirmer leur sérialisation JSON ni une route de transaction.

### Authentification et en-têtes

`res/raw/hybrid_config_experiences_app.json` indique `requiresSSO: true` pour ses points d'entrée Web et donne un modèle de renouvellement `profile-service/v4/clients/.../guests/refresh-auth/...`. `res/raw/wallet_hybrid_config.json` indique aussi `requiresSSO: true` pour Wallet. Les chaînes DEX seules ne permettent pas de conclure quels chemins de disponibilité sont publics, ni quels en-têtes (clé d'application, jeton, version, locale) sont obligatoires. Aucun jeton, SWID ou identifiant de compte n'est inclus ici.

### Chargement de la configuration chiffrée

Les méthodes `com.disney.wdpro.android.mdx.application.di.cc.k` et `...di.f5.r` (`classes32.dex`) passent `environments.bin` à `en.f.decryptAssetFile`. REA confirme que l'implémentation `en.a` (`classes35.dex`) possède `decryptAssetFile`, `decryptFile` et les méthodes internes `b`, `e`, `f` (inventaire `ev_e7977926a94b45afe27e27baf284ed5ef5da848efe02ec9be7d9c75acbb28867`). La tentative de décompilation REA sur l'APK entier a expiré après 300 s ; l'extraction du seul `classes35.dex`, puis sa décompilation ciblée avec JADX 1.5.6, a permis de lire le code.

`en.a` utilise `AES/GCM/NoPadding`, un tag de 128 bits, une clé de 16 octets construite à partir de caractères de `Math.PI` et de lettres dans `e()`, et un nonce égal à cette clé inversée dans `b()`. Le déchiffrement authentifié de `assets/environments.bin` fournit un JSON dont la branche `production` contient notamment :

| Champ | Valeur de production extraite |
| --- | --- |
| `serviceBaseUrl` | `https://api.wdpro.disney.go.com` |
| `explorersServiceBaseUrl` | `https://api.wdpro.disney.go.com/explorer-service/public/destinations` |
| `remoteConfigurationUrl` | `lists-service/configurations/MODEL_MDX_MOBILE_SETTINGS/MDX_Mobile_Settings_V1` (chemin relatif) |
| `dineBookingBaseUrl` | `https://bookingdine.wdprapps.disney.com` |
| `fastPassServiceUrl` | `https://disneyparks.api.go.com/fastpass/web/orchestration` |
| `orionTipBoardVasBaseUrl` | `https://disneyworld.disney.go.com/tipboard-vas` |
| `virtualQueueServiceUrl` | `https://vqguest-svc-wdw.wdprapps.disney.com/application/v1/` |
| `mobileOrderOrchestrationUrl` | `https://moo.wdprapps.disney.com/mobile-ordering-orchestration-service/api/` |
| `locationServicesBaseUrl` | `https://locationsvc-wdw.wdprapps.disney.com/location-service/api/v1/` |

Le déchiffrement confirme les bases embarquées. Il ne démontre ni la méthode d'appel de chaque chemin de l'inventaire ni son accessibilité sans session. Les valeurs sensibles du JSON restent hors dépôt.

### Tip Board : rattachement du client et routes

La décompilation ciblée de `classes12.dex` relie la base au client : `OrionTipBoardEnvironmentKt.toMATipBoardServiceEnvironment()` transmet `getOrionVASTipBoardBaseUrl()` à `getMAServicesBaseUrl()`. Le modèle d'environnement (`classes32.dex`) lit ce champ depuis `orionTipBoardVasBaseUrl` ; la valeur de production est dans le tableau ci-dessus. Les contrôleurs `GetParksController`, `GetExperiencesController` et `GetDiningController` déclarent des GET, avec les chemins relatifs suivants :

| Contrôleur | Chemin et paramètres construits dans l'APK |
| --- | --- |
| `GetParksController` | `api/v1/parks` ; `userId`, `lastSelectedParkId`, `lastSelectedParkDateTime`, `date` sont ajoutés s'ils sont présents. |
| `GetExperiencesController` | `api/v1/parks/{parkId}/experiences` ; `userId`, `guestIds`, `eligibilityGuestIds`, `includeAssets`, `date`. `parkId` est encodé pour l'URL. |
| `GetDiningController` | `api/v1/parks/{parkId}/dining` ; `userId`, `guestIds`, `includeAssets`. |

Un `GET /tipboard-vas/api/v1/parks` sans `x-user-id` a répondu `400 application/json` avec `Required header 'x-user-id' is not present.` ; avec `x-user-id: anonymous`, la réponse est `401` sans corps. Cette sonde n'a fourni ni temps d'attente ni disponibilité. Les autres routes Tip Board n'ont pas été appelées.

## API publique du calendrier Web officiel

Cette route provient du **site Web WDW**, pas de l'APK. La page officielle `https://disneyworld.disney.go.com/calendars/day/` charge `advanced-finder-spa/v8.10.0-5076`. Sa configuration intégrée donne `webApiUrl: /finder/api`, `webApiDefaultVersion: v1`, `siteId: wdw`. Les fichiers JavaScript `chunk-P277ZQTU.js` et `chunk-WM3I26XZ.js` construisent le chemin `explorer-service/calendar/{siteId}/{destinationId}/{date}/{viewType}/` ; la table de destination associe WDW à `80007798;entityType=destination`.

`GET https://disneyworld.disney.go.com/finder/api/v1/explorer-service/calendar/wdw/80007798;entityType=destination/2026-11-28/day/` a répondu `200 application/json` le **2026-11-28 04:29 UTC**, sans compte. Le corps avait les clés `labels`, `links`, `datePicker`, `icons`, `viewType`, `switchButton`, `showFilters`, `filters`, `locations`, `expandClosedFacilities`, `locales`. Les `locations` étaient un tableau de huit lieux, dont les quatre parcs à thème. Chaque lieu a notamment `id`, `title` et `schedules` ; un groupe d'horaires a `group`, `name` et `schedules` indexé par date. Les heures sont des chaînes localisées telles que `9:00 AM to 9:00 PM`, et certains lieux ont un tableau d'horaires vide. Ce contrat est représenté dans `openapi.yaml` et contrôlé par `tools/verify_endpoints.py`.

La vue `five-day` du même chemin a aussi répondu `200 application/json` le 2026-11-28 UTC, avec `viewType: five-day` et huit lieux. Le vérificateur accepte `--date YYYY-MM-DD` et contrôle la présence des quatre identifiants de parcs observés.

Le même bundle construit aussi `explorer-service/dining-availability-list`, mais l'appel anonyme essayé pour WDW le 2026-11-28 a expiré après 12 s pendant la lecture ; aucun schéma ni disponibilité n'est revendiqué.

## Vérifications en production

| Requête anonyme | Résultat observé | Interprétation |
| --- | --- | --- |
| `GET https://api.wdpro.disney.go.com/v1/parks` | `503 text/html`, Akamai `Service Unavailable - DNS failure` | Hôte/route inutilisable depuis cet environnement ; aucun schéma JSON vérifié. |
| `GET https://api.wdpro.disney.go.com/v1/businesshours` | `503 text/html` | Aucun horaire vérifié. |
| `GET https://api.wdpro.disney.go.com/v1/availability/experiences` | `503 text/html` | Aucun temps d'attente vérifié. |
| `GET https://api.wdpro.disney.go.com/v2/finder/dining-availability/` | `503 text/html` | Aucune disponibilité restaurant vérifiée. |
| `GET https://api.wdpro.disney.go.com/explorer-service/public/destinations` | `401 application/json`, sans identifiants | URL exacte de la configuration déchiffrée ; accès anonyme refusé. |
| `GET https://api.wdpro.disney.go.com/lists-service/configurations/MODEL_MDX_MOBILE_SETTINGS/MDX_Mobile_Settings_V1` | `401 application/json`, sans identifiants | Chemin relatif configuré sur `serviceBaseUrl` ; accès anonyme refusé. |
| `GET https://disneyworld.disney.go.com/tipboard-vas/api/v1/parks` | `400 application/json` sans `x-user-id` ; `401` avec valeur fictive `anonymous` | Route et base confirmées par le code ; données protégées. |
| `GET https://wallet.wdprapps.disney.com/consentModal` | `200 text/html`, 1 846 octets | Coquille HTML publique uniquement ; la configuration exige SSO. |
| `GET https://disneyworld.disney.go.com/finder/api/v1/explorer-service/calendar/wdw/80007798;entityType=destination/2026-11-28/day/` | `200 application/json`, huit lieux | Horaires de parcs confirmés ; provenance site Web, pas APK. |
| `GET https://cdn1.parksmedia.wdprapps.disney.com/dam/wdpro-assets/avatars/avatar-mobile-square/RetAvatar_125x125_Anna.png?1623779601738` | `200 image/jpeg`, 5 888 octets | Média statique public. L'extension `.png` ne correspond pas au type MIME effectif. |

`requests/public.http` et `tools/verify_endpoints.py` reproduisent les deux ressources publiques confirmées. `openapi.yaml` décrit leurs contrats observés. Les chemins de service propres à l'APK restent dans l'inventaire jusqu'à confirmation du rattachement à une base, des en-têtes requis et du contrat par une réponse réelle.
