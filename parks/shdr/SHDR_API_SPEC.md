# 🇨🇳 Shanghai Disney Resort — Complete API Specification (`v14.1`)

> **Package ID:** `com.disney.shanghaidisneyland_goo`  *(⚠️ not `…shanghaidisneyresort_goo` — corrected via the manifest)*
> **Analyzed version:** `14.1` (`versionCode 140100044`, `minSdkVersion 29` / Android 10+, `targetSdkVersion 36`)
> **Architecture:** Native Android built on the **Disney WDPR platform (`com.disney.wdpro.*`)** heavily **localized for China**, protected by the **SecNeo / Bangcle packer** — **unpacked statically** (actual code recovered, cf. §8). **No Flutter** (verified via REA `identify-flutter-build`).
> **REA tooling:** `jadx-headless-mcp 0.7.1` + `apktool 3.0.3` + `JDK 21` (wired in `rea-tools/`). jadx engine `sha256 6e5eacf5…`.
> **See also:** [`SHDR_APP_INTERNALS.md`](./SHDR_APP_INTERNALS.md) (internal architecture, screens/ViewModels/navigation, end-to-end flows, storage/background tasks/notifications, DTO schemas, headers/interceptors, business rules, negative responses) · [`openapi.yaml`](./openapi.yaml) (observed contracts) · [`tools/shdr_reference_client.py`](./tools/shdr_reference_client.py) (reference client, signature).

---

## 0. Method, Scope & Confidence Level

> ⚠️ **Read before any use.** **No endpoint was called in production** (no live network capture). On the other hand the **actual code was fully recovered**: SecNeo masks only the first 128 KB of each DEX, the rest is in the clear → the 6 real DEX (~39,500 classes) were **rebuilt statically** and decompiled (cf. §8, tool `tools/secneo_dex_unpack.py`). The production config lives in an **unpacked asset** (`assets/raw/environments.json`). The *live* JSON request/response bodies remain the only uncaptured data.

**Legend — Value provenance:**

| Mark | Meaning |
| :---: | :--- |
| 📦 | **`assets/raw/environments.json`** — **official** runtime config map, unpacked. Very reliable. |
| 🧵 | **String pool of `classes.dex`** — string confirmed verbatim (packed code, pool intact). Reliable. |
| 🧾 | **Resources / manifest** (`strings.xml`, `AndroidManifest.xml` via apktool). Reliable. |
| 🔍 | **Inferred** — interpretation. |

**Verification status:** 🔭 *inferred from decompilation, never called live* — applies to **all** the endpoints below. To move to `✅` tested, see §8 (DEX dump decrypted via BlueStacks + traffic capture).

**Overall reliability:** **very high** — the actual code having been recovered (§8), the endpoints, signature scheme, request bodies and response models are documented **from the decompiled source** (see **§9 — Code-Backed API Reference**, cross-referenced with `environments.json`). Only the **live-observed JSON payloads** are missing (no live network capture).

---

## 1. Internal Architecture of the Mobile Application

SHDR **is not an ad-hoc Chinese stack**: it is the **Disney WDPR platform** (the same as WDW/DLR/HKDL/DCL — `com.disney.wdpro.httpclient.OAuthApiClient`, `facility`, `park`, `support/acp`…) re-skinned for China (Baidu maps, Alipay/WeChat/UnionPay payments, JPush push, carrier login, Sensors analytics, TigerTally anti-fraud, facial-recognition entry).

```mermaid
graph TD
    subgraph Shell [SecNeo / Bangcle wrapper]
        AW[com.secneo.apkwrapper.AW/AP/CP<br/>libDexHelper.so · libdexjni.so<br/>decrypts the DEX in memory at runtime]
    end
    subgraph WDPR [Disney WDPR platform base com.disney.wdpro.*]
        Http[httpclient<br/>OAuthApiClient · AuthenticationManager · TokenResponse]
        Fac[facility / facilityui<br/>wait-times · POI · Baidu map]
        Park[park<br/>Splash · Home · Settings]
        Support[support/acp<br/>App Config Platform remote config]
    end
    subgraph CN [China-localized modules]
        Facial[facialpass<br/>facial-recognition entry 刷脸]
        MyPlan[myplanrevamp<br/>itinerary]
        Zoo[zootopia_ui_lib<br/>tickets / commerce / AR]
        Hybrid[hybrid_framework<br/>WebView H5]
        Baidu[baidu<br/>Baidu Maps]
    end
    subgraph Cloud [China infrastructure]
        GW[API Gateway<br/>app.apigw.shanghaidisneyresort.com]
        Auth[OAuth CuroAuth<br/>authorization.shanghaidisneyresort.com/curoauth/v1]
        Central[central.shanghaidisneyresort.com<br/>commerce / cart / hotel H5]
        WDPRG[api.wdpro.disney.go.com<br/>global WDPR destinations]
    end

    AW --> Http
    Http --> Auth
    Http --> GW
    Fac --> GW
    Zoo --> GW
    Hybrid --> Central
    Fac -.-> WDPRG
```

### 1.1 Map of the WDPR modules (`com.disney.wdpro.*`) — 41 roots

**Standard base (shared with WDW/DLR)**: `httpclient` (OAuth/token broker), `commons`, `facility` + `facilityui` (the largest module — finder/map/wait-times/favorites), `park` (shell), `support` (UI + **ACP** remote config), `analytics` (wired to **SensorsData**, not Adobe), `service`/`profile_ui`, `payment`/`payment_ui_lib`/`base_payment_lib`, `fastpassui`, **`dlr/fastpass_lib`** (SHDR reuses the Disneyland Resort FastPass lib!), `guestphotolib` (PhotoPass), `database`, `aligator` (navigation), `midichlorian` (annotations).

**China-localized (SHDR-only)**: **`facialpass`** (facial entry — flagship feature), **`myplanrevamp`** (reworked itinerary), **`zootopia_ui_lib`** (tickets/commerce/Zootopia land), `glimmer`, `tangram`+`tangram_ui` (Alibaba Tangram dynamic layout engine, server-driven screens), `mstemplate`, `hybrid_framework` (WebView/JS-bridge), `smed_ui`, `media_player_lib` (Meishe video), `share_lib` (WeChat/Weibo/QQ), **`baidu`** (Baidu Maps wrapper), `shdr_binding_lib` (ticket/account binding), `message_center`, `popup`, `scanner` (ZXing). Plus `com.disney.shdr.geo_location`.

**Absent US WDPR modules** (grep = 0): `ticketsandpasses`, `virtualqueue`, `dine/dining`, `premieraccess`, `commerce`, `friendsservices` — replaced by the China modules above.

### 1.2 Native stack (`lib/arm64-v8a/`, 26 libs)

SecNeo (`libDexHelper`, `libdexjni`) · Baidu Maps+Location (`libBaiduMapSDK_*`, `liblocSDK8b`) · JPush (`libjcore357`) · Ali number-auth (`libalicomphonenumberauthsdk_core`, `libpns-*_alijtca_plus`, `libuptsmaddon`) · **TingYun APM** (`libtingyun-*`, `libnbscrash/_dumper`, `libnbslog`) · **TigerTally** anti-fraud (`libtiger_tally`) · **Meishe** video (`libNvStreamingSdkCore` + `assets/meishesdk.lic`) · Cocos2d (`libcocos`) · Pdfium · RTMP.

---

## 2. Production Domains & Environments

> 📦 Almost all of it comes from `assets/raw/environments.json` (the **`production` block only** — no stage/sl/latest block in the JSON; those tiers exist via host prefixes, cf. §2.2).

### 2.1 Main hosts

| Role | Host / Base URL | Provenance |
| :--- | :--- | :---: |
| **API Gateway (prod)** | `https://app.apigw.shanghaidisneyresort.com` (`serviceBaseUrl`/`appApiGwUrl`) | 📦🧵 |
| **CuroAuth OAuth** | `https://authorization.shanghaidisneyresort.com/curoauth/v1` (`authzServiceUrl`) | 📦 |
| **ACP (App Config Platform)** | `https://app.apigw.shanghaidisneyresort.com/shdr-acp-java/` · `…/shdr-acp-java/api/` | 📦 |
| **Commerce / Cart / Hotels (H5)** | `https://central.shanghaidisneyresort.com` (`/cart`, `/hotel`, `/commerce/*`) | 📦🧵🧾 |
| **Guest portal (H5)** | `https://www.shanghaidisneyresort.com` (`/guestapp`, `/dprofile/%s/login`) | 📦🧵🧾 |
| **Destinations (global WDPR)** | `https://api.wdpro.disney.go.com/mobile-service/public/destinations` (`explorersBaseUrl`) | 📦 |
| **Static / CDN** | `https://static.shanghaidisneyresort.com` · `https://zstatic.shanghaidisneyresort.com` · `https://oia.zstatic…` | 📦🧵 |
| **Map tiles** | `https://wdpromedia.shanghaidisneyresort.com/media/maps/prod/` | 🧵 |
| **Zootopia AR** | `https://prod.api.zootopia-ar.shanghaidisneyresort.com` (`arServiceBaseUrl`) | 📦 |
| **Sensors (神策) Analytics** | `https://data.sensors.shanghaidisneyresort.com/sa?project=production` · popup `https://sfo.sensors.shanghaidisneyresort.com/api/v2` | 📦🧵 |
| **TingYun (听云) APM** | `app.tingyun.shanghaidisneyresort.com:10100` (+ `wkrt.tingyun.com`) | 🧾🧵 |
| **Deep link / short link** | scheme `wdpr-shdr://` · App Links `https://www.shanghaidisneyresort.com/guestapp` & `https://shdr.cn/g` | 🧾🧵 |
| **Disney global / misc** | `shanghaiportal.disney.com`, `help.disney.com`, `www.disneyphotopass.com.cn` | 🧵🧾 |

### 2.2 Environment matrix (host prefixes — 🧵)

| Tier | apigw | central | www |
| :--- | :--- | :--- | :--- |
| **prod** | `app.apigw…` | `central…` / `d1.central…` | `www…` |
| latest | `latest-app.apigw…` | `latest.central…` | `latest.www…` |
| sl (soft-launch) | `sl-app.apigw…` | `sl.central…` | `sl.www…` *(used for the hybrid H5)* |
| stage | `stage-app.apigw…` | `stage.central…` | `stage.www…` |
| ddp | `ddp.apigw…` | — | — |

---

## 3. Authentication

SHDR replaces the global Disney OAuth with the Chinese **CuroAuth** stack, while reusing the WDPR broker `OAuthApiClient`.

### 3.1 CuroAuth OAuth

* **`authzServiceUrl`** 📦: `https://authorization.shanghaidisneyresort.com/curoauth/v1`
* **`authzClientid`** 📦: **`DPRD-SHDR.MOBILE.ANDROID-PROD`**
* WDPR broker 🧵: `com.disney.wdpro.httpclient.OAuthApiClient` + `authentication/AuthenticationManager`, `AuthEnvironment`, `Authenticator`, `AuthenticationInterceptor`; models `TokenResponse`, `RefreshTokenResponse`, `ValidateTokenResponse`, `LoginResponse`, `LogoutReminderResponse`.

### 3.2 `ctoken-service` (Disney "ctoken" token) 🧵

| Method | Path | Role |
| :--- | :--- | :--- |
| `POST` | `ctoken-service/api/v1/ext/token/refresh` | Refresh the ctoken |
| `POST` | `ctoken-service/api/v1/ext/token/validate` | Validate the ctoken |

Associated header: **`x-disney-ctoken`** 🧵.

### 3.3 Guest & carrier login (`api/v1/ext/*`) 🧵

* `POST api/v1/ext/guest/login-sim-auth` — SIM-card login / **carrier one-tap** (via the Ali number-auth SDK + China Mobile `cmpassport`, WDPR body `OneKeyLoginBody`).
* `GET api/v1/ext/guest/query-logout-reminder`
* `POST api/v1/ext/account-operation/change-preference` · `GET api/v1/ext/account-query/`
* `GET api/v1/ext/validation/gid` · `…/gid/dict`
* `POST api/v1/ext/third-party-authorization/alipay-auth-code-get/gene-signature` — **Alipay** linking.

### 3.4 Remote config

* `GET lists-service/configurations/MODEL_SHDR_MOBILE_SETTINGS/SHDR_Mobile_Settings_V1` 📦 (`remoteConfigurationUrl`).
* **ACP** (`shdr-acp-java/api/`) 📦: application configuration platform, injected everywhere via `support/acp/ACPUtils`.

---

## 4. Endpoint Index

> Base `%s` = `https://app.apigw.shanghaidisneyresort.com` (prod). All rows are 🔭 (inferred, never called). `host/` = template resolved to an H5 host (`central`/`www`).

| Domain | Base path | Count | Section |
| :--- | :--- | :---: | :--- |
| Facility / Finder / Wait-times | `resource-assembler-platform`, `finder-view-assembler-service`, `explorer-service`, `mobile-service` | 9 | [5.1](#51-facility-finder--wait-times) |
| Ticketing | `lexicon-view-assembler-service`, `ticket-order-service/v2`, `ticket-management-service/v2`, `ticket-utility-service` | 7 | [5.2](#52-ticketing-tickets--passes) |
| FastPass / GXP | `shdr-gxp-service/services` | — | [5.3](#53-fastpass--gxp) |
| Entitlements & Early Access | `entitlement-view-assembly-service`, `earlyaccess-core/qrcode/redemption-service` | 7 | [5.4](#54-entitlements--early-park-entry) |
| Facial recognition | `facial-recognition-view-assembler-service/v1,v2` | 4 | [5.5](#55-facial-recognition-facialpass-刷脸) |
| Cart / Orders / MyPlan | `shdr-cart-core/order-service`, `shdr-myplan-service`, `myplan-service`, `cart-recommendation-service` | 15 | [5.6](#56-cart-orders--myplan) |
| Messaging & Sharing | `unified-messaging-platform`, `unified-share-service` | 9 | [5.7](#57-messaging--sharing) |
| Search | `search-orchestration-service` | 2 | [5.8](#58-search) |
| Zootopia AR | `z-assembler-service/api` | 5 | [5.9](#59-zootopia-ar) |
| App admin / QR / Media | `app-admin-service`, `uniqr-core-service`, `shdr-guestimage-service`, `photo` | 6 | [5.10](#510-app-admin-qr--media) |
| Auth (CuroAuth / ctoken / ext) | `curoauth/v1`, `ctoken-service`, `api/v1/ext/*` | 11 | [3](#3-authentication) |
| Analytics / APM | `sensors` (SFO), `tingyun` | 15 | [6](#6-analytics--apm) |
| Commerce / Hybrid (H5) | `central…/commerce/*`, `www…/guestapp` | — | [5.11](#511-commerce--hybrid-h5) |

---

## 5. Endpoints by Service

> Implicit prefix `%s/` = prod gateway unless marked `host/` (H5). Sources: 📦 `environments.json`, 🧵 string pool.

### 5.1 Facility, Finder & Wait Times

| Method | Path | Note |
| :--- | :--- | :--- |
| `GET` | `resource-assembler-platform/public/wait-times/%s` 🧵 | **wait times** per park |
| `GET` | `resource-assembler-platform/v2/facility/detail` 🧵 | POI detail |
| `GET` | `resource-assembler-platform/public/ancestor-activities-schedules` 🧵 | activity schedules |
| `GET` | `resource-assembler-platform/v1/version/compare` 🧵 | data versioning |
| `GET` | `resource-assembler-platform/api/v1/assemble/group/list` 🧵 | groups |
| `*` | `resource-assembler-platform/favorite/myfavorite` · `…/finderFavoriteCategory` 🧵 | favorites |
| `GET` | `finder-view-assembler-service/version/compare` 🧵 | — |
| `GET` | `explorer-service/public/destinations` 🧵 · `mobile-service/public/finder/calendar` 🧵 | destinations / calendar (WDPR) |

> The offline layer embeds a database `assets/.../en_cn/facilities.db` (`environment_db_path` 🧾).

### 5.2 Ticketing (Tickets & Passes)

| Path | Provenance | Note |
| :--- | :---: | :--- |
| `lexicon-view-assembler-service` (`lexVasServiceUrl`, `ticketSalesDatedTicketProductsServiceUrl`) | 📦 | dated product catalog |
| `POST ticket-order-service/v2/inventory/freeze` | 📦 | inventory freeze |
| `POST/GET ticket-order-service/v2/orders` | 📦 | order creation / read |
| `ticket-management-service/v2/tickets/` · `…/v2/entitlements/%s/nickname` | 📦🧵 | ticket management |
| `ticket-utility-service/dcs/qrcode` (`dcsQrcodeUrl`) | 📦 | DCS QR code |

### 5.3 FastPass / GXP

* `shdr-gxp-service/services` 📦 (`fastPassServiceUrl`) + `ticket-management-service/v2` (`fastPassTicketServiceUrl`).
* Implementation: WDPR module **`dlr/fastpass_lib`** (reused from Disneyland Resort) → `DLRFastPassApiClient` 🧵. Standby Pass: `SHDRStandByPassLandingActivity` 🧾.

### 5.4 Entitlements & Early Park Entry

| Path | Provenance |
| :--- | :---: |
| `entitlement-view-assembly-service` (`entitlementViewAssemblyServiceUrl`) | 📦 |
| `entitlement-view-assembly-service/entitlements` · `…/entitlements/v2/B2C` (`earlyEntryEntitlementUrl`) | 📦 |
| `earlyaccess-core-service/` (`earlyAccessCoreServiceUrl`) | 📦 |
| `earlyaccess-qrcode-service/generate` (`earlyAccessQrcodeUrl`) | 📦 |
| `earlyaccess-redemption-service/order` (`earlyAccessRedemptionUrl`) | 📦 |

### 5.5 Facial Recognition (FacialPass 刷脸)

SHDR flagship feature (park entry by facial recognition). Module `com.disney.wdpro.facialpass` (539 occurrences) 🧵.

| Path | Provenance |
| :--- | :---: |
| `facial-recognition-view-assembler-service/v1` (`facialPassServiceBaseUrl`) | 📦 |
| `facial-recognition-view-assembler-service/v2` (`facialPassServiceBaseUrlV2`) | 📦 |
| `facial-recognition-view-assembler-service/v1/acs` (`facialAcsUrl`) | 📦 |
| HTML: `https://static.shanghaidisneyresort.com/facial-recognition-view-assembler-service` (`facialHtmlBaseUrl`) | 📦 |

### 5.6 Cart, Orders & MyPlan

| Service | Paths | Provenance |
| :--- | :--- | :---: |
| Cart | `shdr-cart-core-service` (`shoppingCartBaseUrl`) · `shdr-cart-order-service` (`orderHistoryBaseUrl`) | 📦 |
| MyPlan (assembler) | `shdr-myplan-service` (`myPlanBaseUrl`) · `cart-recommendation-service` (`myplanRecommendedUrl`) | 📦 |
| MyPlan (ops) 🧵 | `myplan-service/plan-{create,edit,delete,rename,share,check-in,change-date,copy-template,adding-list}` · `…/history-plan-delete` · `…/upsell-close` | 🧵 |
| Payment | `payment-middleware-service/session/%s/transactions` · `payment-middleware-service/` | 📦 |

### 5.7 Messaging & Sharing

| Path | Note |
| :--- | :--- |
| `unified-messaging-platform` (`notificationServiceBaseUrl` 📦) | notifications base |
| `unified-messaging-platform/tag/device` 🧵 | device registration |
| `unified-messaging-platform/api/jpush/{create,delete}` 🧵 | JPush binding |
| `unified-messaging-platform/v2/guest/messages` 🧵 | guest inbox |
| `unified-messaging-platform/api/v2/guest/zootopia/messages` · `…/markAsRead` 🧵 | Zootopia messages |
| `unified-share-service/api/client/{route,page/v1,configs/v1}` 🧵 | social sharing |

### 5.8 Search

* `search-orchestration-service/es/engine/search` 🧵 (Elasticsearch) · `…/es/config/words/client` 🧵.

### 5.9 Zootopia AR

* `z-assembler-service/api/v1` (`zBaseV1Service` 📦); `z-assembler-service/api/{data/acp, account/active, account/tickets, v1/event/consume}` 🧵.
* AR backend: `https://prod.api.zootopia-ar.shanghaidisneyresort.com` 📦. Account manager `ZootopiaZidInfoManager` 🧵.

### 5.10 App admin, QR & Media

| Path | Note |
| :--- | :--- |
| `app-admin-service/api/v4/index` (`appRevampIndexUrl` 📦) · `api/v1/deeplink` · `api/collect/data` · `api/myplan/v1/{template-list,template-detail}` 🧵 | app config / deeplink / templates |
| `uniqr-core-service/uniqr-code/batch/generation` 🧵 | unified QR codes |
| `shdr-guestimage-service` (`ticketManagementServiceImageUrl` 📦) · `photo/` (`mediaServiceUrl` 📦) | guest images / PhotoPass |
| `kuang-service/buckets` (`kuangServiceUrl` 📦) | object storage |

### 5.11 Commerce & Hybrid (H5)

WebView pages (`hybrid_framework` module) on `central`/`www`/`sl.www` 📦:

* Tickets: `central…/commerce/ticketing-v2/tickets/`; pass upgrade/renew: `…/products/shdr-theme-park-{upgrade,renewal}?categoryId=AnnualPass`.
* DPA: `central…/commerce/dpa/dsp-schedules`; linking: `…/commerce/epep/shdr-early-park-entry-pass/linkTicket`.
* Cart/hotel: `host/cart`, `host/hotel/`; e-coupon: `…/commerce/ecoupon/products/redemption`.
* Ticket linking/scan: `…/commerce/binding?action=%s&vid=%s`; unlink → callback `wdpr-shdr://myplan/%s`.
* Profile: `host/%s/shprofile/{login,profile}`; portal login: `www…/dprofile/%s/login`.

---

## 6. Analytics & APM

### 6.1 Sensors Analytics (神策 — host `sfo.sensors.shanghaidisneyresort.com`) 🧵

Collection: `data.sensors.shanghaidisneyresort.com/sa?project=production` 📦. Popups/diagnostics:
`sfo/user_diagnose_logs` · `sfo/user_popup_configs` · `sfo/popup_windows/%s` · `sfo/popup_displays` · `sfo/popup/{fetch_popup_configs,fetch_popup_displays,test_popup_window,report_user_diagnose_logs}`.

### 6.2 TingYun APM (听云 — host `app.tingyun.shanghaidisneyresort.com:10100`) 🧵

`/reportAnr` · `/reportCrash` · `/reportBatchData` · `/reportSpanData` · `/reportTaskData` · `/reportLogTaskData` · `/reportUser`. Keys per env (`app_key_prod/stage/latest`) 🧾.

---

## 7. Security & Anti-Tamper

* **SecNeo / Bangcle packer**: `application=com.secneo.apkwrapper.AW`, `appComponentFactory=…AP`, provider `…CP`. Libs `libDexHelper.so`+`libdexjni.so`, artifacts `assets/meta-data/{manifest.mf, rsa.pub (RSA-1024), rsa.sig}`. ⚠️ **Weak protection**: only the first 128 KB of each DEX is masked → **statically unpackable** without a device or root (cf. §8).
* **Network Security Config** (`res/xml/certificate.xml`) 🧾: `cleartextTrafficPermitted=false`, trust-anchors = **system CA only** (no user CA, including in debug) ⇒ blocks a MITM via a user CA. **No `<pin-set>` declared** in the config.
* **Code-level SSL pinning**: `okhttp3.CertificatePinner` present 🧵 (+ `org.cocos2dx.okhttp3` variant) ⇒ pinning probably done in code, to be neutralized with frida (cf. §8).
* **TigerTally (阿里云牛盾)**: `libtiger_tally.so` + key embedded natively (not in the resources) ⇒ device fingerprint / anti-fraud, detects emulators.
* **Root/tamper detection** 🧾🧵: `<queries>` on `me.weishu.kernelsu`, `me.bmax.apatch`, `com.topjohnwu.magisk`, Xposed; paths `su`, `eu.chainfire.supersu`; fake-GPS detection (`com.lerist.fakeloction`) and automation tools (Appium).
* **Secure input**: Tencent **WBSafeEdit** (`assets/libwbsafeedit*`) for the payment/credential fields. `assets/keychain.p12` present (not opened).

---

## 8. Unpacking the Real Code

### 8.1 ✅ Static SecNeo unpacking (chosen method — no device, no root)

**The code is not actually encrypted.** The shipped `classes.dex` = `[16 KB dummy loader][~41 MB payload]`, the payload being the **real multidex concatenated**. SecNeo only overwrites the **first `0x20000` (128 KB) of each DEX** (= DEX header + start of `string_ids`). Everything else is **in the clear**: end of `string_ids`, tables `type/proto/field/method/class_defs`, sections `*_data`, `code_item`, and the `map_list`.

Reconstruction purely by parsing (tool: [`tools/secneo_dex_unpack.py`](./tools/secneo_dex_unpack.py)):
1. **Locate each real DEX** via its intact `map_list` (1st map_item = `{header, size=1, off=0}`, last = `{0x1000}`) ⇒ `dex_base = abs(map counter) − off(item 0x1000)`.
2. **Rebuild the 0x70 header** from the sizes/offsets of the `map_list`.
3. **Rebuild `string_ids`** by parsing the `string_data` (in the clear) and sorting according to DEX order (UTF‑16 code units) — **validated bit by bit** against the unencrypted portion of `string_ids` (38,891/38,891 ✓).
4. Recompute `adler32` + `SHA‑1` ⇒ valid DEX ⇒ `jadx`.

```bash
python tools/secneo_dex_unpack.py classes.dex out/        # extracts classes2..classes7.dex
jadx --no-res --no-debug-info -d src out/classes*.dex      # ~39,500 real classes
```

> **Verified result (v14.1)**: 6 real DEX recovered → complete `com.disney.wdpro.*` (method bodies, Dagger DI, DTOs) + `com.disney.shdr`. The **large DEX** (string_ids > 128 KB) rebuild fully; the **small ones** (`classes6/7`) have more encrypted prefix (type_ids…class_defs), so they are partial — the key application code is in the large DEX. Endpoints confirmed from the real code: e.g. `WaitTimesApiClientImpl.java` → `"resource-assembler-platform/public/wait-times/%s"`; additional services found: `guest-service`, `harmony-service`, `disability-access-service`, `product-service/orchestration/menus/`, `smed-service`, `api/v1/shdrmw/splash-animation`.

### 8.2 Runtime option (only for the live JSON request/response bodies)

Static unpacking gives the code but not the live network captures. For those, on a **rooted ARM Android 10+ device** (an x86 emulator such as BlueStacks fails: houdini conflict — the x86_64 gadget breaks the init of the arm64 SecNeo lib, and BlueStacks 5.22 refuses root): `frida-dexdump`/attach then mitmproxy + system CA + unpin `okhttp3.CertificatePinner` on `*.apigw.shanghaidisneyresort.com`. **TigerTally** may sign the requests (anti-replay) and flag the emulator.

---

## 9. Code-Backed API Reference (from the decompiled code)

> Everything that follows is **extracted from the real Java code** (unpacked §8), classes `com.disney.wdpro.*`. The platform does **not** use annotated Retrofit but `OAuthApiClient` + a programmatic `RequestBuilder`. Per-call auth: `withGuestAuthentication()` (guest token) or `withPublicAuthentication()` (app/public token).

### 9.1 🔐 Request signature (crucial — no `Authorization: Bearer`)

`AuthenticationInterceptor` signs **every authenticated request** (no Bearer/APIKEY header):

```
timestamp      = System.currentTimeMillis()
SHDR_R         = random [43..128] chars of  A-Za-z0-9-._~        (code verifier)
SHDR_V         = sha256hex( "path=" + <url.path> + "&codeVerifier=" + SHDR_R + "&timestamp=" + timestamp )
x-disney-ctoken= base64( <guestAccessToken> + "&SHDR_APP_Android&API_GW" )   // if guest logged in
```
Headers set: **`timestamp`**, **`SHDR_R`**, **`SHDR_V`**, and for a guest **`x-disney-ctoken`**. Response: `401` → `refreshGuestToken`; `403` → `logout`; up to 2 retries.
> ⚠️ Any client replaying an SHDR request **must** recompute `SHDR_V` this way, otherwise the gateway rejects it.

### 9.2 Authentication & tokens (`httpclient/authentication/`)

Base `getServiceBaseUrl()` = `https://app.apigw.shanghaidisneyresort.com`, `getProfileServiceBaseUrl()` = `…/profile-service`. `channelCode="SHDR_APP_Android"`, `businessCode="API_GW"`, client id `DPRD-SHDR.MOBILE.ANDROID-PROD`.

| VERB | Path | Base | Body → Response | Auth |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `ctoken-service/api/v1/ext/token/validate` | service | `{encodedAccessToken, channelCode, businessCode, accessToken}` → `ValidateTokenResponse` | raw |
| `POST` | `ctoken-service/api/v1/ext/token/refresh` | service | `{refreshToken, channelCode, businessCode, signature, timestamp, nonce}` → `RefreshTokenResponse` | raw |
| `POST` | `api/v1/ext/guest/query-logout-reminder` | profile | `{channelCode, businessCode, accessTokenValue}` → `LogoutReminderResponse` | raw |
| `POST` | `/api/v1/ext/guest/login-sim-auth` | profile | `OneKeyLoginBody` (Aliyun SIM one-tap) → `LoginSIMAuthResponse` | public |
| `POST` | `api/v1/ext/third-party-authorization/alipay-auth-code-get/gene-signature` | profile | `AliAuthInfoModel` → `AliAuthInfoResponse` | guest |

* `encodedAccessToken` = `base64(token + "&SHDR_APP_Android&API_GW")`. `refresh.signature` = `sha256hex("businessCode=API_GW&channelCode=SHDR_APP_Android&nonce=…&refreshToken=…&timestamp=…&<clientId>")`.
* **Password login = hybrid WebView**: `host/%s/shprofile/login?channelCode=SHDR_APP_Android&businessCode=API_GW` (host = `www.shanghaidisneyresort.com`) → tokens returned in `LoginResponse` (`data.token.{accessToken,refreshToken}`, `data.profile.{swid,verifyStatus}`). `curoauth/v1` is reached **only** by these WebView modules, not by a native client.
* Tokens stored in `AccountManager`: `com.disney.wdpro.android.mdx.guest` (access), `.guest.refresh`, `.public`.

### 9.3 URL resolution (`commons/environment/BaseEnvironment`)

* `getUrlByFormat(s)`: if `s` does not start with `http`, `String.format(s, serviceBaseUrl)` (fills the `%s`). E.g. `%s/profile-service` → `https://app.apigw…/profile-service`.
* `getUrlByRegExpression(s, repl)`: replaces the literal token **`host`** with `repl` (domain/central). E.g. `host/cart` → `https://central…/cart`.
* Config loaded from `res/raw/environments.json` (key `production`); `serviceTimeout=30s`, `sslRequiredEnable=true`.

### 9.4 Interceptor stack (`RequestBuilder`)

Global: `AcceptLanguageInterceptor` (`Accept-Language`), `SHDRSoftLaunchInterceptor` (if soft-launch → `X-Disney-Internal-PoolOverride-WDPROAPI`). Per request: `AuthenticationInterceptor` (§9.1), `SHDRDDPInterceptor` (`x-ddp-version`), `SHDRTokenDirectionInterceptor` (`X-Disney-Internal-SHDR-APIM: true`), `ConversationIdInterceptor` (`X-Conversation-Id`, payment), `SHDRDataAbusePreventionInterceptor` (`x-encrypted-key`/`x-signature`, hard-coded RSA keys, **only `/myplan-vas/ticket-list`**), `SHDRAliyunTigerTallyRequestInterceptor` (`wToken`/`ali_sign_whash`, Aliyun anti-bot, toggled by ACP).

### 9.5 Endpoint inventory per service (code-backed)

> Base `app.apigw.shanghaidisneyresort.com` unless noted. `pub`=public · `gst`=guest.

**Facility / Finder** (`facility/business/*`, `getServiceBaseUrl()`, `region=locale`):
| VERB | Path | → Response | Auth |
| :--- | :--- | :--- | :---: |
| GET | `resource-assembler-platform/public/wait-times/{dest}` (`region`) | `WaitTimeResponseDTO` | pub |
| GET | `mobile-service/public/finder/calendar/{parkId}` (`date,mode,region`) | `ParkCalendar` | pub |
| GET | `resource-assembler-platform/public/ancestor-activities-schedules/{facilityId}` (`filters,startDate,endDate,region`) | `ScheduleDTO[]` (stream) | pub |
| POST | `finder-view-assembler-service/version/compare` **or** `resource-assembler-platform/v1/version/compare` | `FvasRequestBody`→DB | pub |
| POST | `explorer-service/public/destinations/{dest}/facilities` | `id=…&id=…`→DB | pub |
| GET | `explorer-service/public/destinations/{dest}/search` (`q,region`) | `FacilitySearchResponseDTO` | pub |
| GET | `product-service/orchestration/menus/{facilityId}` (`meal-period-*`) | `Menus` | pub |

**FastPass / DSP** (`dlr/fastpass_lib`, `getFastPassServiceUrl()` = `%s/shdr-gxp-service/services`, `X-Guest-ID`, timeout 15s):
| VERB | Path (matrix params `;k=v`) | Auth |
| :--- | :--- | :---: |
| GET | `orchestration/park/shdr/dsp/operation-schedules` | pub |
| GET | `orchestration/eligible-dates;guest-xids={csv}` | gst |
| GET | `orchestration/guest/{swid}/party` (`category-code,show-order-vids`) | gst |
| POST | `orchestration/park/{parkId}/{date}/offers;guest-xids={csv}[;start-time;end-time]` | gst |
| POST | `orchestration/inventory/{offerId}` (lock) · `orchestration/offer/{offer}` (book) | gst |
| DELETE | `orchestration/offer;request-id={id}` · `orchestration/entitlement;entitlement-ids={csv}` | gst |

**Ticket / Concierge (DCS)**: `GET lexicon-view-assembler-service/product-types/{id}?affiliations=STD_GST&destinationId=shdr&storeId=shdr_mobile` (pub) · `GET lexicon-view-assembler-service/v2/product-finder/?type=&value=` (pub) · `GET unified-list-service/dpa/dcs-detail/{sku}?date=` (gst) · `GET ticket-management-service/v2/tickets/{conf}?showVID=true&…` (gst).

**FacialPass 刷脸** (`facialpass/*`, bases `facialPassServiceBaseUrl`/`…V2`/`facialAcsUrl`/`profileServiceBaseUrl`, guest, body = `HashMap`) — 19 endpoints, including:
`POST check/quality` · `POST check/blacklist-and-quality` · `POST one-one-check` · `POST ocr/guest-profile` · `POST ocr/identification_photo` · `POST upload/basePhoto` · `POST update/pass` · `POST guest-profile/check` · `POST configs` · `POST checkVid` · `POST verifyAP` · `POST resendAPActivationCode/{vid}` · `POST tickets/change-apholder-name` · `POST tickets/optout-with-auth` · `POST idCardNumberNamePhoto/verify` (ACS) · `POST api/v1/ext/validation/gid[/dict]` · `GET pass/backgrounds/{type}` · `GET ticket-management-service/v2/tickets/{conf}`. PassTypes: `shdr-{sunday-weekday,sunday,anyday,crystal,sapphire}-*` (Gold/Silver/Diamond/Crystal/Sapphire).

**MyPlan** (`myplanrevamp`, `getServiceBaseUrl()+path`, guest unless noted) — ~23 endpoints: reads `GET /myplan-vas/{upcoming-plan,plan-query,calendar,ticket-list,plan-detail,plan-upsell,all-plan-list,history-plan-detail}`; writes `POST /myplan-service/{plan-create,plan-change-date,plan-check-in,plan-edit,plan-adding-list,plan-rename,plan-delete,upsell-close,plan-copy-template,history-plan-delete}`; `POST /resource-assembler-platform/api/v1/assemble/group/list` (pub, headers `client:APP`,`businessType:MYPLAN`); `POST /uniqr-core-service/uniqr-code/batch/generation`; `DELETE …/orchestration/entitlement;entitlement-ids={csv}` (DSP cancellation). `/myplan-vas/ticket-list` is signed (RSA anti-abuse).

**Messaging** (`unified-messaging-platform`, `CommonsEnvironment`): `POST tag/device` (pub) · `GET v2/guest/messages/{type}/{n}` · `GET v2/guest/messages/unreadStatus/{bts}/{pts}` · `PUT v2/guest/messages/markAsRead/{id}` · `DELETE v2/guest/messages/{id}`.

**Sharing** (`unified-share-service`, pub): `GET api/client/configs/v1` · `GET/POST api/client/route` · `GET api/client/page/v1/{cat}` (Tangram) · `POST /myplan-service/plan-share` (gst).

**SMED/Harmony (lottery)** (`smed-service`|`harmony-service` depending on ACP, guest): `POST /guest/draw` (`{swid,vids}`) · `GET /guest/magic_surprise/result?requestPartyId={id}` · `GET /guest/magic_surprise/{swid}/history`.

**GuestPhoto** (guest): `GET {ticketMgmtImg}/guestImageExternal?visualId=` · `POST ticket-management-service/v2/entitlements/{vid}/nickname` · `GET {profile}/v4/clients/{clientId}/dirty-words/default/check?text=`.

**Zootopia AR** (`z-assembler-service`/`z-profile`, guest, header `app_id:app`): `GET z-profile/api/config/species?speciesId=` · `GET z-assembler-service/api/account/tickets/{swid}` · `POST z-profile/api/zootizen/zootizen-info` · `POST z-assembler-service/api/account/active` · `POST z-assembler-service/api/v1/event/consume` · mailbox `unified-messaging-platform/api/v2/guest/zootopia/messages[...]`.

**ACP (remote config, pub, at startup)**: `GET shdr-acp-java/?language={lang}` → `ACPData[]` · `GET z-assembler-service/api/data/acp` · `GET z-assembler-service/api/v1/glimmer/data/acp`. ACP = feature-flags / hidden-facilities / content, migrated into `Vendomatic`.

### 9.6 Notable hard-coded constants (from the code)

| Key | Value |
| :--- | :--- |
| Baidu Maps AK (routematrix) | *(value removed from the public repo)* |
| `x-newrelic-id` (FVAS) | `Uw4BWVZSGwICU1RWBAME` |
| `storeId` | `shdr_mobile` · DCS `affiliations=STD_GST&destinationId=shdr` |
| FVAS facility version | `10.3` |
| `channelCode` / `businessCode` | `SHDR_APP_Android` / `API_GW` |
| `Environment.getSite()` | `"dlr"` (shared WDPR code residue) |
| Anti-abuse signature | RSA keys `PUBLIC_KEY_DDP_LATEST_STAGE_LT`, `PUBLIC_KEY_PROD_SL` (in `SHDRDataAbusePreventionInterceptor`) |

---

## 10. Identifier Reference

| Key | Value | Provenance |
| :--- | :--- | :---: |
| `applicationId` | `com.disney.shanghaidisneyland_goo` | 🧾 manifest |
| `versionName` / `versionCode` | `14.1` / `140100044` | 🧾 |
| `minSdk` / `targetSdk` | `29` / `36` | 🧾 |
| OAuth client id (prod) | `DPRD-SHDR.MOBILE.ANDROID-PROD` | 📦 |
| CuroAuth OAuth | `authorization.shanghaidisneyresort.com/curoauth/v1` | 📦 |
| Remote config | `lists-service/configurations/MODEL_SHDR_MOBILE_SETTINGS/SHDR_Mobile_Settings_V1` | 📦 |
| Deep-link scheme | `wdpr-shdr://` · App Link `shdr.cn/g` | 🧾 |
| Baidu Maps key | `fAsp8EV8UD3w05oaz2RGna63` | 🧾 |
| JPush appKey | `b959efb19b6e37fd4745660b` | 🧾 |
| WeChat appId | *(value removed from the public repo)* | 🧾 |
| Ali number-auth appId | `2021006136654809` (PID `2088121850549630`) | 🧾 |
| SecNeo RSA pub | `assets/meta-data/rsa.pub` (RSA-1024, E=0x10001) | 🧾 |

> ℹ️ The keys above are **public application identifiers** (embedded in the distributed APK), not user secrets.

---

## 11. Engineering Rules for Agents ("Break Nothing")

1. **Everything is 🔭 inferred** — no endpoint tested. Never present a route as verified until a DEX dump + live capture has confirmed it (§8).
2. **The correct package is `com.disney.shanghaidisneyland_goo`** (correct any reference to `…resort_goo`).
3. **Prod base = `app.apigw.shanghaidisneyresort.com`**; change tier via the prefix `latest-app/sl-app/stage-app/ddp` (§2.2).
4. **DTOs available**: the model classes are now decompiled (cf. [`SHDR_APP_INTERNALS.md`](./SHDR_APP_INTERNALS.md) §7 + [`openapi.yaml`](./openapi.yaml)). Invent nothing beyond what the class exposes; only the **untyped** bodies (FacialPass = `HashMap`) still require a runtime capture.
5. **TigerTally + SecNeo anti-fraud**: plan for request signing and emulator detection before any replay.
6. **Cite the provenance** (📦/🧵/🧾) for each statement, as above.

---
