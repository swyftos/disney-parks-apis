[🇬🇧 English](README.md) | [🇫🇷 Français](README.fr.md) | [🇪🇸 Español](README.es.md)

# Disney Parks APIs

Technical documentation of the APIs behind the official Disney park mobile apps. For each app, the repository gathers the endpoints and their data models, how the app works internally (architecture, authentication, flows, storage, business rules), an OpenAPI contract, and the Java source treated as data. New app versions are tracked and compared against the previous one.

Unofficial project, for educational and interoperability purposes.

[![Destinations](https://img.shields.io/badge/destinations-8-blue.svg)](#project-status)
[![Auth](https://img.shields.io/badge/auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Tracking](https://img.shields.io/badge/version_tracking-automatic-orange.svg)](./CHANGELOG.md)
[![OpenAPI](https://img.shields.io/badge/contracts-OpenAPI_3.1-green.svg)](#structure-of-a-park)

---

## Project status

| Destination | App · version | Stack | Documentation |
| :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` · **7.18** | React Native + Expo (Hermes) | Spec · internals · OpenAPI · source · Python clients (OneID, DRS) |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` · **3.12.7** | Native (Oriental Land) | Spec · internals · OpenAPI · source |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` · **8.27** | Native WDPR + Flutter/DPEP | Spec · internals · OpenAPI · source |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` · **8.27** | Native WDPR | Spec · internals · OpenAPI · source |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` · 8.26 | WDPR + Commerce SDK + Unity AR | Spec · internals · OpenAPI · source |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` · 14.1 | Native WDPR (SecNeo packer) | Spec · internals · OpenAPI · source |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` · 2.4.0 | Flutter (Dart AOT) + native | Spec · internals · OpenAPI · source |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` · **5.53.0** | Kotlin + Flutter + Unity | Spec · internals · OpenAPI · source |

- **Quantitative overview** (versions, code volumes, verification level): [`INDEX.md`](./INDEX.md)
- Version history and differences: [`CHANGELOG.md`](./CHANGELOG.md)
- Analyzed APKs, in [**Releases**](../../releases), tag `<park>-v<version>`

The **Atlas** 3D portal lets you explore all of it visually: [`portal/`](./portal) → **https://swyftos.github.io/disney-parks-apis/**

---

## Version tracking & diffs

The apps change; the repository keeps up.

- **Store watch** — [`tools/store_watch.py`](tools/store_watch.py), run daily by [`.github/workflows/store-watch.yml`](.github/workflows/store-watch.yml), compares the published store version with the one in the repo ([`tools/store_watch.json`](tools/store_watch.json)) and opens an issue when a newer version ships.
- **Version diff** — [`tools/apk_diff.py`](tools/apk_diff.py) compares two versions and writes a report in `parks/<park>/diffs/`: Java classes per package, Retrofit routes, hosts. Classes renamed by the obfuscator (R8) are counted separately, so a large file total isn't mistaken for a large change.
- **Changelog** — [`CHANGELOG.md`](./CHANGELOG.md) summarizes each update in plain language.

Latest updates: DLP `7.17.2 → 7.18` (hotel room keys NFC → BLE, Amplitude/Segment analytics, +1 route), DCL `5.52.0 → 5.53.0` (PhotoPass downloads, onboard ship DPI host), TDR `3.12.6 → 3.12.7` (internal only, no route or host changed). Details in the [CHANGELOG](./CHANGELOG.md).

---

## Shared foundation

```mermaid
graph LR
    APP[Park app] --> OID[Disney OneID<br/>JGC v8 · Bearer + device-id]
    APP --> WDPR[WDPR platform<br/>com.disney.wdpro.*<br/>OAuthApiClient · aligator · Hawkeye]
    APP --> GW[Regional gateways<br/>*.wdprapps.disney.com · api.wdpro.disney.go.com]
    OID --> GW
    WDPR --> GW
```

Most Western apps (DLP, WDW, DLR, Aulani, DCL, HKDL) share **Disney OneID** (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`, Bearer + device headers) and the **WDPR platform** (`com.disney.wdpro.*`: `OAuthApiClient` networking, `aligator` navigation, `Hawkeye` MagicBand). Shanghai adds a Chinese stack (in-house signing, TigerTally, JPush, Baidu, FacialPass). Tokyo stands alone on an independent Oriental Land / AWS stack.

---

## Technical depth

Each `*_APP_INTERNALS.md` documents what a plain endpoint list does not cover:

- **Shanghai** — in-house request signing `SHDR_R`/`SHDR_V` (sha256), `x-disney-ctoken`, TigerTally anti-bot, Tangram/Glimmer server-driven UI, FacialPass entry, JPush/Huawei push, Baidu maps.
- **WDW / DLR** — Lightning Lane (`ma.orion`: Multi/Single/Premier), Virtual Queue (`vqguest-svc`), Mobile Order, MagicBand+ (BLE `Hawkeye`), Room + Couchbase Lite persistence, WorkManager, FCM/Braze/Salesforce push.
- **Tokyo** — Disney Premier Access, Priority Pass, Standby Pass, entry lottery, Mobile Order, photos; three-tier auth (device → `cid` → `ctoken`), VeriTrans 4G payment, BLE beacon, encrypted Realm storage.
- **Hong Kong** — proprietary Commerce SDK (`hkdlcommercelib`, annotated Retrofit, `x-disney-hkdl-a2sAccessToken`), Unity/Vuforia/ARCore AR, public UDS catalog.
- **Aulani** — Flutter app (business logic in Dart AOT), Assa Abloy/Seos BLE room key, NFC MagicBand, ORE API `ore-m.wdprapps.disney.com`.
- **Disney Cruise Line** — multi-runtime (Kotlin + Flutter + Unity); runtime host resolution via Vendomatic, onboard gateway Megalodon, Room + XMPP/Openfire chat, SQLCipher-encrypted Room databases, onboard network short-circuit (HTTP 499).
- **Disneyland Paris** — React Native / Expo app (logic in the Hermes bundle), GraphQL `api.disneylandparis.com`, DRS Dining, Allegion BLE room key, geo-targeted Airship push.

Each document includes the table of interceptors and dynamic headers, the data-model schemas, the error responses (401/403/429/503…), the end-to-end flows and the business rules.

---

## Structure of a park

```
parks/<park>/
├── <PARK>_API_SPEC.md        # endpoints, hosts, auth, models
├── <PARK>_APP_INTERNALS.md   # architecture, flows, interceptors, models, business rules
├── openapi.yaml              # OpenAPI contract
├── diffs/                    # differences between successive versions
└── app/src/main/java/        # Java source (data)
```

---

## Quick start — Disneyland Paris

```bash
cd parks/dlp
cp ../../.env.example .env        # set DLP_DRS_API_KEY (unpublished key)
python dining_scanner.py 2026-11-27 --popular          # public restaurant hours (no account)
python auth_manager.py login                            # OneID
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2   # DRS slots
```

Details: [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md).

---

## Principles

- **Backed by code**: every claim points to a class or file. Markers: 🧵 code · 📦 config · 🧾 resources · 🔍 inferred.
- **Public endpoints only** observed live (web calendar, DLP API with one's own account); everything else is inferred from the code, with no calls to protected endpoints.
- **No secrets**: third-party keys (Google, NewRelic, WeChat, Baidu, `x-api-key`, JWT…) are always replaced with `REDACTED_*` or read from `.env`. Binary resources are not published.

---

## Disclaimer

A technical project **for educational and interoperability purposes**, unofficial and **not affiliated** with Disney. All trademarks belong to **The Walt Disney Company**, **Euro Disney Associés S.C.A.** and **Oriental Land Co., Ltd.** No credentials, secrets or personal data are distributed. For takedown: open an *issue*.

Full scope, trademarks, licensing and limits: [`NOTICE.md`](./NOTICE.md).
