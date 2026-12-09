# 🌺 Aulani, A Disney Resort & Spa — API Report (`v2.4.0`)

> **Package ID:** `com.disney.myaulanimobile_goo` (Google Play: `com.disney.disneysaulani_goo`)  
> **Analyzed version:** `2.4.0` (`minSdkVersion 31` / Android 12+)  
> **Architecture:** Native Android (37,648 classes loaded by REA/JADX, OneID + Assa Abloy BLE Mobile Key) + Flutter (`libapp.so`)

> **See also:** [`AULANI_APP_INTERNALS.md`](./AULANI_APP_INTERNALS.md) (architecture, flows, interceptors, DTOs) and the full export in [`app/`](./app/README.md). The business logic is Flutter AOT (`libapp.so`): not decompilable to reliable source, only the snapshot strings are used.

---

## 1. Production Domains & Infrastructure

| Role | Domain / Base URL |
| :--- | :--- |
| **Main API of the Flutter app** | `https://ore-m.wdprapps.disney.com` (`baseUrl` value from `assets/flutter_assets/assets/app_config.json`) |
| **Complementary WDPRO platform** | `https://api.wdpro.disney.go.com` |
| **Mobile Room Key (GEM)** | `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/mobile-key` |
| **Itinerary Web API** | `https://itinerary.apis.disney.com/itinerary-web-api/api/v1` |
| **OneID Orchestration (Next-Gen)** | `https://login.disney.com/orchestration-adapter/v1/client/` |
| **OneID JGC v8 (Legacy/Standard)** | `https://registerdisney.go.com/jgc/v8/client/` · `https://cdn.registerdisney.go.com` |
| **ORE / QR** | `https://ore-m.wdprapps.disney.com` · `https://qr.disneyaulani.com` |

---

## 2. Decompiled Retrofit Interfaces (`com.disney.id.android`)

### A. OneID Next-Gen (`OrchestrationService.java` & `MigrationService.java`)
Base URL: `https://login.disney.com/orchestration-adapter/v1/client/`
* `GET {clientId}/configuration/site`
* `GET {clientId}/one-trust-token/swid/{swid}`
* `GET {clientId}/user/swid/{swid}` · `POST {clientId}/user/swid/{swid}`
* `POST {clientId}/device` · `POST {clientId}/device/swid/{swid}`
* `POST {clientId}/user/marketing-assertions`
* `POST {clientId}/exchange-legacy-token/swid/{swid}`

### B. OneID JGC v8 (`GCService.java`)
Base URL: `https://registerdisney.go.com/jgc/v8/client/`
* `POST guest-flow` · `POST guest/login` · `POST guest/login/recoveryToken` · `POST guest/register`
* `GET guest/{swid}` · `POST guest/{swid}` · `POST guest/{swid}/logout`
* `POST guest/refresh-auth`
* `POST notification/otp/recovery` · `POST otp/redeem` · `POST clickback-token/change-password`

---

## 3. Flutter Modules (`libapp.so`) & BLE Mobile Key
* **GraphQL & Flutter APIs:** `/api/graphql`, `activities_remote_source`, `browse_spa_remote_source`, `cast_compliments_remote_source`, `facilities_remote_source`, `favorites_remote_source`, `fnf_pin_reset_remote_source`, `checkout_remote_source`, `make_plans_remote_source`.
* **Bluetooth (BLE) room key:** native **Assa Abloy** SDK (`com.assaabloy.*`) fed by `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/mobile-key`.

---

## 4. Provenance and evidence levels (new report 2026-11-28 UTC)

| Artifact | SHA-256 | Observation |
| --- | --- | --- |
| XAPK `Aulani+Resort_2.4.0_APKPure.xapk` | `bd8a074da680de90b7dc090249a38731a7f72d9097e8028d71565261e6e90df2` | REA `inspect-artifact` inventory |
| Base APK `com.disney.myaulanimobile_goo.apk` | `360788c53933df17dcb3b5dfbc03260c0327618400b0dce84c7f193f533e6689` | Contains `assets/flutter_assets/assets/app_config.json` |
| Split `config.arm64_v8a.apk` | `c5b940dbb3630c86a5ddb48b91b0d7e888451461e20d2f5a69aac69f6ab510a5` | Contains `libapp.so`, analyzed by `rea inspect-dart-aot` (evidence `ev_e9e1de0ac318c88d916f349f80014f5fac371fff952ae5a521f45196f6251459`) |

The embedded configuration gives `baseUrl=https://ore-m.wdprapps.disney.com`, `oneIdClientId=TPR-ORE-MOBILE` and `oneIdEnvironment=prod`. REA reads the Dart snapshot `78da37fed6bf1489361a312568249f3f`. The section 6 paths are strings from the Flutter binary; their presence proves neither the HTTP method, nor the current schema, nor the absence of authentication. The section 5 paths were actually called without a token.

REA/JADX inspected the base APK: package `com.disney.myaulanimobile_goo`, versionCode `2217`, minSdk `31`, targetSdk `36`, 37,648 classes and 1,851 resources (evidence `ev_18d600aa6813c35e2e7630751e7aeeec30ef6da028497d98e71b37d08792997e`). The native class `com.disney.id.android.services.GCService` is present (inventory `ev_23d7629d6e0a1634b7799783ef7578a40bd55414f3d924ffcfebb170ffb42535`, summary `ev_ba787445665ccb820dc526daa661a8f8cc4453dfb884e184a10a602470f97b32`); two `refreshAuth` overloads exist, one of them inspected with REA (`ev_73059c35483a0f8b499a15ae8cc0422fd727b62a7e2af6628ea6149c84618ba9`). These are static observations, not proof that Flutter calls this flow in production.

The strings `X-ORE-AppInstance-ID`, `X-Disney-Content-Lang`, `x-disney-conversation-id`, `proxy-authorization` and the Dart modules `activities_remote_source.dart`, `facilities_remote_source.dart`, `browse_spa_remote_source.dart` appear in the snapshot. Their exact use per endpoint remains to be established. The native OneID interfaces listed above do not prove that all of these flows are used by the Aulani app.

## 5. Public GETs tested live

Base: `https://ore-m.wdprapps.disney.com`. Each call returned `HTTP 200` and `Content-Type: application/json` on 2026-11-28 UTC with `Accept: application/json` and `User-Agent: AulaniApp/2.4.0`, with no account. Sizes may vary.

| Path | Observed shape and keys | Observed size |
| --- | --- | ---: |
| `/api/v1/appconfig` | Object: `ConfigSettings` | at least 1 KB |
| `/api/v1/resort/aulani/activities` | Array: `id`, `originalActivityId`, `categoryId` on the first element | at least 1 KB |
| `/api/v1/resort/aulani/facilities` | Array: `id`, `categoryId`, `title` on the first element | at least 1 KB |
| `/api/v1/resort/aulani/categories` | Object: `resortCategories` | at least 1 KB |
| `/api/v1/resort/aulani/dashboard` | Object: `dashboardWidgets` | 12,859 bytes |
| `/api/v1/resort/aulani/feature-gate/app-permissions` | Array of 5 elements | 7,317 bytes |
| `/api/v1/resort/aulani/prefs-disclosures` | Object: `tiles`, `listItemSections` | 5,455 bytes |
| `/api/v1/resort/aulani/bookables/spa/landing` | Object: `title`, `subtitle`, `locationId`, `serviceType`, `heroMedia`, `widgets` | 8,829 bytes |
| `/api/v1/mobileorder/config/aul` | Object: `mobileOrderEnabled`, `configOverrides` | 11,663 bytes |
| `/api/v1/mobileorder/locations/aul` | Object: `siteCode`, `entry`, `skipVenues`, `locations` | 120,406 bytes |

Reproduction: [`requests/public.http`](./requests/public.http) or `python tools/verify_endpoints.py --json`. The verifier checks the status and a few fields without recording the full responses.

Three probes delimit the anonymous contracts: `GET /api/v1/resort/aulani` returned `404 NotFoundError`, `GET /api/v1/resort/aulani/cast-compliments` returned `400` without parameters and `GET /api/v1/resort/aulani/dining/reservation/status` returned `401` without a session. These paths are not validated public GETs.

## 6. Complementary catalog extracted from the Flutter snapshot

Methods, parameters, headers and schemas **unverified**, except for the paths in the previous table. The markers `%resourceType`, `%resourceId`, `%activityId` and `%reservationNumber` are present as-is in the binary.

| Family | Extracted paths |
| --- | --- |
| Activities and content | `/api/v1/resort/aulani/activities/daterange`, `/api/v1/resort/aulani/activity/%activityId/schedule`, `/api/v1/resort/aulani/%resourceType/details/%resourceId`, `/api/v1/resort/aulani/generic/%genericId` |
| Dining | `/api/v1/resort/aulani/dining/reservation/{availability,next-availability,book,special-request,status}` |
| Spa | `/api/v1/resort/aulani/bookables/spa/{browse,book,summary,fnfcontent}` |
| Plans and favorites | `/api/v1/resort/aulani/myplans/{browse,get,next-plan,make-plans,save,update,delete,custom-plan-images}`, `/api/v1/resort/aulani/favorites/{get,save,delete}` |
| Mobile order | `/api/v1/mobileorder/{arrivalwindows/,orders,order/,order/create,order/total,guest/pin/validate}` |
| Stay | `/api/v1/resort/aulani/{guest/validate,reservation/claim,reservations/olco,itinerary/room-details,fnf,fnf/bookables,fnf/spa,fnf/magicbands}` |
| MagicBand and key | `/api/v1/resort/aulani/{magicband/claim,magicband/validate,magicband/retrieve-bands,magicband/pre-selfencode,magicband/post-selfencode,magicband/unassigned-selfencode,check-dk-eligibility/}` |
| Profile | `/api/v1/resort/aulani/{barcode,profile/pronunciation,profile/pronunciation/ui,preferences-toggles/get,preferences-toggles/update,charge-account/pin/content,charge-account/pin/fnf,charge-account/pin/update}` |
| Others | `/api/graphql`, `/api/v1/resort/aulani/appointment/save`, `/api/v1/resort/aulani/cast-compliments/save`, `/api/v1/resort/aulani/send-welcome-message/%reservationNumber/`, `/api/v1/reservations/assign-guests`, `/api/v1/guest/add-managed-guest` |

The braces in this table group distinct paths for readability; they are not copyable as-is into a URL. The embedded mocks are not proof of the production contract. No reservation, order, payment or room-key call was executed. A capture of an authorized Aulani session is still needed to properly document the private operations.
