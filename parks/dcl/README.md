# 🚢 Disney Cruise Line Navigator (`com.disney.cruise.sept_goo`)

- **Package ID** : `com.disney.cruise.sept_goo`
- **Version analysée** : `5.51.0` (`versionCode 141000`, `minSdkVersion 30`, `targetSdkVersion 35`)
- **Architecture** : multi-runtime — Android natif (Kotlin + Retrofit2/OkHttp3) + **Flutter** (`dcl_commons`) + **Unity** (AR *Quest Engine*) + **Couchbase Lite** (synchro chat)
- **Google Play** : https://play.google.com/store/search?q=Disney%20Cruise%20Line%20Navigator&c=apps
- **APKPure** : https://apkpure.com/search?q=Disney+Cruise+Line+Navigator
- **Statut** : 📄 **Spec API extraite (statique)** — `26` interfaces Retrofit / `~91` endpoints documentés par décompilation. ⚠️ Aucun appel live : voir [`DCL_API_SPEC.md`](./DCL_API_SPEC.md) §0 et §9.

## Domaines & Endpoints (par provenance)

> 🔩 en dur dans le code · 🧩 asset Flutter/contenu · ☁️ livré à runtime via Vendomatic (absent du package).

- **🔩 Authentification** : `https://registerdisney.go.com/jgc/v8/client/`, `https://cdn.registerdisney.go.com`, `https://log.go.com/` (OneID) · `https://authorization.go.com` (Vendomatic OAuth)
- **🔩 Portail & Check-in** : `https://disneycruise.disney.go.com`, `https://onlinecheckin.disneycruise.disney.go.com`
- **🔩 À bord / médias** : `https://latest.guestdclm.dcl.wdpr.disney.com/dclm-product-spa/…`, `https://mxms.dcl.disney.go.com/html/mobile`, `https://cdn1.parksmedia.wdprapps.disney.com`
- **🔩 Chatbot (Cloud Run)** : `https://dclchat-wh-316068959745.us-east1.run.app/ccai/jwt`
- **🧩 WebView hybride** : `https://api.dcl.disney.go.com/products/port-adventures` (excursions, deeplink Flutter — pas un endpoint REST natif)
- **☁️ Config runtime** : `GET /lists-service/configurations/MODEL_DCL_NAVIGATOR_Settings_V1/MODEL_DCL_NAVIGATOR_Settings_Latest_V1` (fournit `assemblyServiceUrl`, `baseDCLMReservationServiceV2Url`, `baseOlciUrl`, etc.)

## client_ids (en dur)

- `TPR-DCL-NAVIGATOR-LBSDK.AND-PROD` (Vendomatic, prod)
- `TPR-DCL-NAVIGATOR-LBSDK.AND-STAGE` / `TPR-DCLMNAVIGATOR.IOS-STAGE` (stage)
- `client_id` OneID : ☁️ fourni à runtime (non présent dans le binaire)

## Services « Megalodon » à bord

`dclm-navigator-assembly-svc` (folio/facturation, files virtuelles, muster/check-in, MagicBand) · `dclm-megalodon-guest-svc` (guest, PIN, chat *sea-chat*) · `dclm-reservation-svc` (my-plans, réservations) · `dclm-magicband-assembly-svc` · `dcl-shipboard-guest-messaging-svc`.
