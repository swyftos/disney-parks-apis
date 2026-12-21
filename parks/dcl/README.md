# 🚢 Disney Cruise Line Navigator (`com.disney.cruise.sept_goo`)

Unofficial analysis of the **DCL Navigator** Android app.

- **Package ID**: `com.disney.cruise.sept_goo`
- **Analyzed version**: `5.53.0` (`versionCode 143000`, `minSdkVersion 34` / Android 14, `targetSdkVersion 36`) — decompiled export in [`app-5.53/`](./app-5.53/)
- **Baseline export**: `5.51.0` (`versionCode 141000`) in [`app/`](./app/). Diffs: [5.51.0 → 5.52.0](diffs/5.51.0_to_5.52.0.md) (Android‑14-only bump) and [5.51.0 → 5.53.0](diffs/5.51.0_to_5.53.0.md).
- **Architecture**: multi-runtime — native Kotlin (Retrofit2/OkHttp3) + Flutter (`dcl_commons`) + Unity AR ("Quest Engine"); Room + XMPP/Openfire chat (the Couchbase Lite library is bundled but inert, see [`DCL_APP_INTERNALS.md`](./DCL_APP_INTERNALS.md) §1.4).
- **Google Play**: https://play.google.com/store/search?q=Disney%20Cruise%20Line%20Navigator&c=apps
- **APKPure**: https://apkpure.com/search?q=Disney+Cruise+Line+Navigator
- **Status**: 📄 **Full static analysis** — decompiled exports in [`app-5.53/`](./app-5.53/) (latest) and [`app/`](./app/) (5.51.0 baseline), DLP-level internals in [`DCL_APP_INTERNALS.md`](./DCL_APP_INTERNALS.md), API spec in [`DCL_API_SPEC.md`](./DCL_API_SPEC.md) and contracts in [`openapi.yaml`](./openapi.yaml). ⚠️ **No live calls**: nothing was verified against Disney servers (see [`DCL_API_SPEC.md`](./DCL_API_SPEC.md) §0 and §9). **New in 5.53.0**: PhotoPass downloads (`PhotoPassDownloadsHostActivity`, `photos.disneycruise.com`), onboard ship DPI host `ship.dpi.dcl.wdpr.disney.com`, OneID login hosts cited directly, OneTrust consent data bundled — see the [5.51.0 → 5.53.0 diff](diffs/5.51.0_to_5.53.0.md).

## Documents

- [Specification and models](DCL_API_SPEC.md): Retrofit interfaces, hosts, OneID / Vendomatic authentication, statically observed models.
- [App internals](DCL_APP_INTERNALS.md) — **DLP level**: multi-runtime architecture, screens / ViewModels / navigation, end-to-end flows (Vendomatic, folio, itinerary, XMPP chat), storage (15 SQLCipher Room databases), background tasks, interceptor & header stack, DTO schemas, business rules (onboard account, disembarkation virtual queues, muster drill, COPPA minor PIN), negative responses `401/403/429/499/500/503`.
- [OpenAPI](openapi.yaml): **statically observed** contracts (representative subset).
- [Decompiled Java source](app/src/main/java): 27,158 classes reconstructed by jadx, treated as **data**.

## Observed domains (in the APK)

> 🔩 hard-coded in the code · 🧩 Flutter asset/content · ☁️ delivered at runtime via Vendomatic (absent from the package).

- **🔩 Authentication**: `https://registerdisney.go.com/jgc/v8/client/`, `https://cdn.registerdisney.go.com`, `https://log.go.com/` (OneID JGC v8) · `https://authorization.go.com` (Vendomatic/LightBox `/token`)
- **🔩 Portal & Check-in**: `https://disneycruise.disney.go.com`, `https://onlinecheckin.disneycruise.disney.go.com` (OLCI, hybrid)
- **🔩 Onboard / media**: `https://latest.guestdclm.dcl.wdpr.disney.com/dclm-product-spa/…`, `https://mxms.dcl.disney.go.com/html/mobile`, `https://cdn1.parksmedia.wdprapps.disney.com`, `https://ship.dpi.dcl.wdpr.disney.com` *(onboard DPI, new in 5.53.0)*
- **🔩 PhotoPass**: `https://photos.disneycruise.com` *(new in 5.53.0 — `PhotoPassDownloadsHostActivity`)*
- **🔩 Chatbot (Cloud Run)**: `https://dclchat-wh-316068959745.us-east1.run.app/ccai/jwt`
- **🧩 Hybrid WebView**: `https://api.dcl.disney.go.com/products/port-adventures` (excursions, Flutter deeplink — not a native REST endpoint; `https://api.dcl.disney.go.com/cove` noted during initial reconnaissance is **not** a native REST client in the code, see spec §7.3 and §7.11)
- **Reservations & profile** (initial reconnaissance, not found hard-coded in the Retrofit interfaces): `https://dcl-ressvc.wdprapps.disney.com/`, `https://dclmreservation.wdprapps.disney.com/dclm-reservation-svc/...`, `https://api.wdpro.disney.go.com/profile-service`
- **☁️ Runtime config**: `GET /lists-service/configurations/MODEL_DCL_NAVIGATOR_Settings_V1/MODEL_DCL_NAVIGATOR_Settings_Latest_V1` (provides `assemblyServiceUrl`, `baseDCLMReservationServiceV2Url`, `baseOlciUrl`, etc.)

## client_ids (hard-coded)

- `TPR-DCL-NAVIGATOR-LBSDK.AND-PROD` (Vendomatic, prod)
- `TPR-DCL-NAVIGATOR-LBSDK.AND-STAGE` / `TPR-DCLMNAVIGATOR.IOS-STAGE` (stage)
- OneID `client_id`: ☁️ provided at runtime (not present in the binary)

## Onboard "Megalodon" services

`dclm-navigator-assembly-svc` (folio/billing, virtual queues, muster/check-in, MagicBand) · `dclm-megalodon-guest-svc` (guest, PIN, *sea-chat* chat) · `dclm-reservation-svc` (my-plans, reservations) · `dclm-magicband-assembly-svc` · `dcl-shipboard-guest-messaging-svc`.

> ⚠️ **Static only** — no DCL endpoint was called in production. Most of the "onboard" microservice hosts (`dclm-*`) are resolved **at runtime** via Vendomatic (`/lists-service`) and are not present in the binary; many services only respond **on the ship's network**. No secrets are published (any keys → `REDACTED_*`).
