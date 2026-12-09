# 🇭🇰 Hong Kong Disneyland — API Specification and Evidence (`v8.26`)

> **Package ID:** `com.disney.hongkongdisneyland_goo`  
> **Analyzed version:** `8.26` (`versionCode 82603`, `minSdkVersion 29` / Android 10+)  
> **Architecture:** Native Android (18 DEX, 38,451 classes loaded by REA/JADX, Retrofit + Kotlin + Unity AR) — Disney Parks base `8.26` + HKDL Commerce SDK (`hkdlcommercelib`).

> See also [`HKDL_APP_INTERNALS.md`](./HKDL_APP_INTERNALS.md) for the internal architecture from the decompiled code ([`app/`](./app/)).

**Evidence scope.** Base APK `hkdl.apk`, SHA-256 `d0c958f8f45bc13c3d5999aad49dfe1adff489739bdc1634648ca3d186f86621`. REA/JADX headless `0.7.1` loaded 38,451 classes and 5,264 resources, without running the application (evidence `ev_44e4e8747855f6a0fc314fd81a0803b67c4d4ad35c3d89000e38b01169f5de61`). The previous count of 26,088 classes was incomplete; the 18 DEX files are confirmed directly in the archive. This document distinguishes **extracted from the APK**, **verified by HTTP request**, and **unconfirmed**.

---

## 1. Domains & infrastructure

Their strings appear in the APK or in its decrypted environments; this presence does not prove that each domain serves an anonymous HKDL API. The commerce host is the only HKDL API host confirmed by a public business response in the section 3 tests.

| Role | Domain / Base URL |
| :--- | :--- |
| **Disney OneID (JGC v8 & OAuth2)** | `https://registerdisney.go.com/jgc/v8/client/` · `https://login.disney.com` |
| **OneID GraphQL / Edge** | `https://disney.api.edge.bamgrid.com` (`/api/graphql/`) |
| **Wallet & Consent** | `https://wallet.wdprapps.disney.com/consentModal` (`?ays=1`) |
| **HKDL portal, AR & DPA** | `https://www.hongkongdisneyland.com/ar-assets` · `https://www.hongkongdisneyland.com/dpa-tnc/` |
| **DPA media & guides** | `https://cdn1.parksmedia.wdprapps.disney.com/media/hkdl/one-platform/dpa/` |
| **HKDL UDS Commerce (verified)** | `https://www.hongkongdisneyland.com/uds/svc/` |
| **General base of the main environment** | `https://api.wdpro.disney.go.com` (`serviceBaseUrl`) |
| **HKDL base of the core environment** | `https://www.hongkongdisneyland.com` (`hkdlBaseUrl`) |

---

## 2. Decompiled Retrofit Interfaces (`com.disney.*`)

### A. HKDL Commerce & Profile (`commerce/hkdlcommercelib` & `hkdlprofile`)
* **`ProductService.java`:**
  * `GET /uds/svc/v2/products/?productChannel=MOBILE_APP`
  * `GET /uds/svc/products/{productId}/inventory/?skipDetails=true`
* **`BasketService.java`:**
  * `POST /uds/svc/basket/`
* **`MyPurchaseService.java`:**
  * `GET /uds/svc/my-purchase/`
* **`ProfileApiService.java`:**
  * `GET uds/svc/collectables/`

### B. OneID GraphQL & OAuth2 (`com.disney.id.android.network`)
* **`OrchestrationGraphService.java`:** `POST /api/graphql/` · `GET /api/graphql/` (`Content-Type: application/json`)
* **`DSLService.java`:** `POST /flows/v1/{flow}`
* **`IdentityProviderService.java`:** `GET authorize`, `POST token`, `POST finish-authorize`, `POST migrate-token`, `POST revoke`
* **`GCService.java`:** `POST guest-flow`, `POST guest/login`, `POST guest/register`, `GET/POST guest/{swid}`, `POST guest/{swid}/logout`, `POST guest/refresh-auth`, `POST notification/otp/recovery`, `POST otp/redeem`
* **`FEETService.java`:** `POST v5/log`

### C. Identified Headers & Interceptors
* `AuthorizationInterceptor`: `BEARER` + `X_DISNEY_DEVICE_ID_HEADER`
* `HKDLARConstants`: `API_KEY_NAME`

### D. Configuration chain and header scope (REA)

- `HKDLCoreEnvironmentModel` separately exposes `hkdlBaseUrl`, `serviceBaseUrl`, `profileServiceBaseUrl`, `searchServiceUrl`, `bookingServiceUrl`, `fastPassServiceUrl` and several other service URLs (evidence `ev_1d73628eb69ff49ec1b39b984d8fc7fef1c48bc71e11b2bf69a2026b6beb67f6`). The `production` values of the environment files were then decrypted; `hkdlBaseUrl` is `https://www.hongkongdisneyland.com`.
- `HKDLRetrofitManager.uds()` builds Retrofit with `env.getHKDLBaseUrl() + "/"` (evidence `ev_a1ac874b1103fc1fb573a356be6e93e1844e0a0a04a364f3154abe91249d8123`); `commonResource()` uses the same base (evidence `ev_34e36c70ea26ddbec893b38ea8b7e43b3fff058faa1e7391f4e325a8527224cc`). The `ProductService` class declares `list` and `inventory` (evidence `ev_9368a0f512d7020fa41e6c8ad483743e1a874163ee008ae6f10435d56c7c20d9`), matching the section 3 routes.
- `NetworkClient.createRequest()` adds a random conversation identifier, a cache-control header with the value `no-cache` and a User-Agent interceptor. It can enable Akamai handling and add custom headers; an A2S token, **if provided**, becomes `Bearer <token>` in the configured header (evidence `ev_4b35b5cf10fb1946af2924f11cbe0522e916f7716fa800be99688e3006f9cbcc`). This behavior does not mean that every public route asks for a token.

---

## 3. Public endpoints verified in production

Checked on **2026-11-28 at 04:17 UTC** with `GET` requests without an account, cookie or token. The responses below describe the observed schema, not a stability guarantee. The reproducible requests are in [`requests/public.http`](requests/public.http) and the verifier in [`tools/verify_endpoints.py`](tools/verify_endpoints.py).

The verifier also returned `ok: true` on **2026-11-28 at 04:21:35 UTC**: HTTP `200` for the catalog (476 elements) and the inventory. It caps each response at 8 MB and each call at 15 seconds; two requests per run.

New run on **2026-11-28 at 05:16 UTC**: catalog and inventory still at `200 application/json`, with 476 products in the catalog.

### 3.1 Mobile product catalog

```http
GET https://www.hongkongdisneyland.com/uds/svc/v2/products/?productChannel=MOBILE_APP
Accept: application/json
```

- **Source:** `ProductService` route extracted from the APK and host confirmed by a real call.
- **Result:** HTTP `200`, `application/json` at 04:17:13 UTC, about **3.0 MB**; `data` contained **476** products at check time.
- **Root schema:** `conversationId` (string), `data` (array), `paging` (object with `page`, `size`, `total`, `productChannel`, `lang`, `isFullRetrieval`).
- **Fields of a product:** `productId` (UUID), `productCode`, `productName`, `productType`, `productSubType`, `productChannel`, `unitPrice`, `items`, `poiLocationsForSales`, images, details and conditions. The catalog notably includes `FOOD_AND_BEVERAGE` products; it is not a restaurant hours or reservations feed.

### 3.2 Product inventory

```http
GET https://www.hongkongdisneyland.com/uds/svc/products/{productId}/inventory/?skipDetails=true
Accept: application/json
```

- **Source:** `ProductService` route extracted from the APK and host confirmed by a real call. `productId` comes from `data[].productId` of the catalog.
- **Result:** HTTP `200`, `application/json` at 04:17:44 UTC for a catalog product.
- **Observed schema:** `data.productId` (string), `data.available` (boolean), `data.salesProgram` (integer), `data.resourceId` (integer), `data.poiList` (array); `conversationId` at the root.
- A product's availability says nothing about attraction wait times.

### 3.3 Negative public calls

These checks avoid confusing strings embedded in the APK with usable public endpoints:

| URL or path on `www.hongkongdisneyland.com` | 2026-11-28 UTC time | Result | Interpretation |
| :--- | :--- | :--- | :--- |
| `/uds/svc/products/` without an ID | 04:17:14 | HTTP `404`, JSON `RESOURCE_NOT_FOUND` | The collection without an ID is not the v2 catalog. |
| `/ar-assets` | 04:17:14 | HTTP `403`, XML `AccessDenied` | The URL is an AR asset base, not a root JSON endpoint. |
| `/hkdl-mobile/core/config.json` | 04:18:23 | HTTP `404`, `text/html` | Path present in the DEX, but this host is not confirmed for it. |
| `/hkdl-mobile/feature-config` | 04:18:24 | HTTP `404`, `text/html` | Same limit. |
| `/hkdl-mobile/facility` | 04:18:24 | HTTP `404`, `text/html` | Same limit. |
| `/configs/mobile/feature-config` | 04:18:25 | HTTP `200`, body `{"code":404,"message":"error.404.default.message"}` | The HTTP status alone would be misleading; this is not a usable configuration. |

## 4. Embedded configuration and extraction limits

- `res/raw/default_config.json` selects `production` and sets `serviceTimeout` to `30` seconds.
- `res/raw/environments.json` literally contains `"This file is EMPTY by design, DO NOT DELETE !!"`. The `assets/environments.bin` and `assets/core_environments.bin` files were decrypted with the `en.a` algorithm isolated in the WDW DEX of the same platform (`AES/GCM/NoPadding`, 128-bit tag, key built with letters and `Math.PI`, nonce equal to the reversed key). The full JSON stays out of the repository because it also contains sensitive values. The `production` branch of the main file gives `serviceBaseUrl = https://api.wdpro.disney.go.com`, `remoteConfigurationUrl = lists-service/configurations/MODEL_HKDL_MOBILE_SETTINGS/HKDL_Mobile_Settings_V1` and `locationServicesBaseUrl = https://locationsvc-hkdl.wdprapps.disney.com/location-service/api/v1/`. The `production` branch of the core file gives `hkdlBaseUrl = https://www.hongkongdisneyland.com` and `serviceBaseUrl = https://api.wdprapps.disney.com`; these fields belong to two distinct models. An anonymous GET of the exact configuration path on `api.wdpro.disney.go.com` responds `401 application/json` on 2026-11-28 UTC. The commerce client uses the core base per `HKDLRetrofitManager.uds()`, in agreement with the two public responses of section 3.
- `assets/ar_environments.json` gives `https://www.hongkongdisneyland.com/ar-assets` for `arApiBaseUrl` and `arCdnBaseUrl` in production, with distinct `stage` and `latest` hosts. These bases concern AR.
- `res/raw/_configs_mobile_feature_config.json` and `res/raw/_webc_store_hkdl_mobile_feature_config.json` enable `ENABLE_DPA` and `ENABLE_DSP`, indicate `PRODUCT_ORDER_API_VERSION: "v2"`, and set `HTTP_REQUEST_TIMEOUT_IN_SEC: 30`. This is packaged data, not a fresh network response.
- `res/raw/_webc_store_hkdl_mobile_facility.json` maps **40** location identifiers (`facilityId`, with `entityType` and `destination=hkdl`) to `productId`s: 23 attractions, 15 entertainment and 2 points of interest. Its embedded `lastUpdated` is `2026-09-18T07:13:08.207Z`. This is a product mapping table, not a real-time status feed.
- The authentication, basket, purchases and profile paths of section 2 are **extracted from the code but untested**. They may require a session, an identified device or other prerequisites; no real token or account identifier is published here.
- No **wait time, park hours, restaurant hours or reservation** endpoint is confirmed by the public tests above. The Disney Paris routes must not be transposed to HKDL without evidence specific to the application.
