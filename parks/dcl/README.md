# 🚢 Disney Cruise Line Navigator (`com.disney.cruise.sept_goo`)

Analyse non officielle de l'application Android **DCL Navigator**.

- **Package ID** : `com.disney.cruise.sept_goo`
- **Version analysée** : `5.51.0` (`versionCode 141000`, `minSdkVersion 30`, `targetSdkVersion 35`)
- **Dernière version suivie** : `5.52.0` (`versionCode 142000`) — montée à **Android 14** (`minSdk 34`, `targetSdk 36`) ; aucune route ni hôte modifié. Voir le [diff 5.51.0 → 5.52.0](diffs/5.51.0_to_5.52.0.md).
- **Architecture** : multi-runtime — natif Kotlin (Retrofit2/OkHttp3) + Flutter (`dcl_commons`) + Unity AR (« Quest Engine ») ; chat Room + XMPP/Openfire (la lib Couchbase Lite est embarquée mais inerte, cf. [`DCL_APP_INTERNALS.md`](./DCL_APP_INTERNALS.md) §1.4).
- **Google Play** : https://play.google.com/store/search?q=Disney%20Cruise%20Line%20Navigator&c=apps
- **APKPure** : https://apkpure.com/search?q=Disney+Cruise+Line+Navigator
- **Statut** : 📄 **Analyse statique complète** — export décompilé intégral dans [`app/`](./app/), internals de niveau DLP dans [`DCL_APP_INTERNALS.md`](./DCL_APP_INTERNALS.md), spec API (`26` interfaces Retrofit / `~91` endpoints) dans [`DCL_API_SPEC.md`](./DCL_API_SPEC.md) et contrats dans [`openapi.yaml`](./openapi.yaml). ⚠️ **Aucun appel live** : rien n'a été vérifié contre les serveurs Disney (voir [`DCL_API_SPEC.md`](./DCL_API_SPEC.md) §0 et §9).

## Documents

- [Spécification et modèles](DCL_API_SPEC.md) : interfaces Retrofit, hôtes, authentification OneID / Vendomatic, modèles observés statiquement.
- [Internals de l'application](DCL_APP_INTERNALS.md) — **niveau DLP** : architecture multi-runtime, écrans / ViewModels / navigation, flux de bout en bout (Vendomatic, folio, itinéraire, chat XMPP), stockage (15 bases Room SQLCipher), tâches de fond, pile d'intercepteurs & headers, schémas DTO, règles métier (compte de bord, files virtuelles de débarquement, muster drill, PIN mineurs COPPA), réponses négatives `401/403/429/499/500/503`.
- [OpenAPI](openapi.yaml) : contrats **observés statiquement** (sous-ensemble représentatif).
- [Source Java décompilée](app/src/main/java) : 27 158 classes reconstruites par jadx, traitées comme **données**.

## Domaines observés (dans l'APK)

> 🔩 en dur dans le code · 🧩 asset Flutter/contenu · ☁️ livré à runtime via Vendomatic (absent du package).

- **🔩 Authentification** : `https://registerdisney.go.com/jgc/v8/client/`, `https://cdn.registerdisney.go.com`, `https://log.go.com/` (OneID JGC v8) · `https://authorization.go.com` (Vendomatic/LightBox `/token`)
- **🔩 Portail & Check-in** : `https://disneycruise.disney.go.com`, `https://onlinecheckin.disneycruise.disney.go.com` (OLCI, hybride)
- **🔩 À bord / médias** : `https://latest.guestdclm.dcl.wdpr.disney.com/dclm-product-spa/…`, `https://mxms.dcl.disney.go.com/html/mobile`, `https://cdn1.parksmedia.wdprapps.disney.com`
- **🔩 Chatbot (Cloud Run)** : `https://dclchat-wh-316068959745.us-east1.run.app/ccai/jwt`
- **🧩 WebView hybride** : `https://api.dcl.disney.go.com/products/port-adventures` (excursions, deeplink Flutter — pas un endpoint REST natif ; `https://api.dcl.disney.go.com/cove` relevé en reconnaissance initiale n'est **pas** un client REST natif dans le code, cf. spec §7.3 et §7.11)
- **Réservations & profil** (reconnaissance initiale, non retrouvés en dur dans les interfaces Retrofit) : `https://dcl-ressvc.wdprapps.disney.com/`, `https://dclmreservation.wdprapps.disney.com/dclm-reservation-svc/...`, `https://api.wdpro.disney.go.com/profile-service`
- **☁️ Config runtime** : `GET /lists-service/configurations/MODEL_DCL_NAVIGATOR_Settings_V1/MODEL_DCL_NAVIGATOR_Settings_Latest_V1` (fournit `assemblyServiceUrl`, `baseDCLMReservationServiceV2Url`, `baseOlciUrl`, etc.)

## client_ids (en dur)

- `TPR-DCL-NAVIGATOR-LBSDK.AND-PROD` (Vendomatic, prod)
- `TPR-DCL-NAVIGATOR-LBSDK.AND-STAGE` / `TPR-DCLMNAVIGATOR.IOS-STAGE` (stage)
- `client_id` OneID : ☁️ fourni à runtime (non présent dans le binaire)

## Services « Megalodon » à bord

`dclm-navigator-assembly-svc` (folio/facturation, files virtuelles, muster/check-in, MagicBand) · `dclm-megalodon-guest-svc` (guest, PIN, chat *sea-chat*) · `dclm-reservation-svc` (my-plans, réservations) · `dclm-magicband-assembly-svc` · `dcl-shipboard-guest-messaging-svc`.

> ⚠️ **Statique uniquement** — aucun endpoint DCL n'a été appelé en production. La plupart des hôtes de microservices « à bord » (`dclm-*`) sont résolus **à l'exécution** via Vendomatic (`/lists-service`) et ne figurent pas dans le binaire ; beaucoup de services ne répondent d'ailleurs que **sur le réseau du navire**. Aucun secret n'est publié (clés éventuelles → `REDACTED_*`).
