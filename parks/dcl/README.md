# 🚢 Disney Cruise Line Navigator (`com.disney.cruise.sept_goo`)

Analyse non officielle de l'application Android **DCL Navigator**.

- **Package ID** : `com.disney.cruise.sept_goo`
- **Version analysée** : `5.51.0` (`versionCode 141000`, `minSdkVersion 30`, `targetSdkVersion 35`)
- **Architecture** : multi-runtime — natif Kotlin (Retrofit2/OkHttp3) + Flutter (`dcl_commons`) + Unity AR (« Quest Engine ») ; chat Room + XMPP/Openfire.

## Documents

- [Spécification et modèles](DCL_API_SPEC.md) : interfaces Retrofit, hôtes, authentification OneID / Vendomatic, modèles observés statiquement.
- [Internals de l'application](DCL_APP_INTERNALS.md) — **niveau DLP** : architecture multi-runtime, écrans / ViewModels / navigation, flux de bout en bout (Vendomatic, folio, itinéraire, chat XMPP), stockage (15 bases Room SQLCipher), tâches de fond, pile d'intercepteurs & headers, schémas DTO, règles métier (compte de bord, files virtuelles de débarquement, muster drill, PIN mineurs COPPA), réponses négatives `401/403/429/499/500/503`.
- [OpenAPI](openapi.yaml) : contrats **observés statiquement** (sous-ensemble représentatif).
- [Source Java décompilée](app/src/main/java) : 27 158 classes reconstruites par jadx, traitées comme **données**.

## Domaines observés (dans l'APK)

- **Authentification** : `https://registerdisney.go.com` (OneID JGC v8), `https://authorization.go.com` (Vendomatic/LightBox `/token`)
- **APIs Cruise Line** : `https://api.dcl.disney.go.com/cove`, `.../products/port-adventures`, `https://mxms.dcl.disney.go.com` (WebViews hybrides)
- **Réservations & profil** : `https://dcl-ressvc.wdprapps.disney.com/`, `https://dclmreservation.wdprapps.disney.com/dclm-reservation-svc/...`, `https://api.wdpro.disney.go.com/profile-service`
- **Check-in** : `https://onlinecheckin.disneycruise.disney.go.com` (OLCI, hybride)
- **Configuration** : `https://api.wdpro.disney.go.com/.../lists-service/configurations/MODEL_DCL_NAVIGATOR_Settings_V1/...`

> ⚠️ **Statique uniquement** — aucun endpoint DCL n'a été appelé en production. La plupart des hôtes de microservices « à bord » (`dclm-*`) sont résolus **à l'exécution** via Vendomatic (`/lists-service`) et ne figurent pas dans le binaire ; beaucoup de services ne répondent d'ailleurs que **sur le réseau du navire**. Aucun secret n'est publié (clés éventuelles → `REDACTED_*`).
