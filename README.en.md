[🇫🇷 Français](README.md) | [🇬🇧 English](README.en.md) | [🇪🇸 Español](README.es.md)

# 🏰 Disney Parks APIs — Reverse Engineering multi-parks

> **Reverse engineering, full decompilation and “DLP-level” documentation of the official mobile apps of Disney parks worldwide — no gateway, no third-party scraper, no published secret.**

[![Parks](https://img.shields.io/badge/destinations-8-blue.svg)](#-project-status)
[![Auth](https://img.shields.io/badge/auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Decompiled](https://img.shields.io/badge/decompiled_Java_files-280k-purple.svg)](./REVERSE_ENGINEERING_STATUS.md)
[![Method](https://img.shields.io/badge/method-static_·_code--backed-green.svg)](#-method--provenance)
[![Tracking](https://img.shields.io/badge/version_tracking-automatic-orange.svg)](./CHANGELOG.md)
[![APKs](https://img.shields.io/badge/APKs-GitHub_Releases-black.svg)](../../releases)

This repository gathers, for each Disney park application: the **decompiled Java source** (treated as data), a code-backed **API specification**, a **“DLP-level” internals** document (internal architecture, flows, interceptors, storage, business rules, DTO schemas) and an observed **OpenAPI contract**. Everything is derived **statically** from the shipped artifact, and new app versions are **tracked automatically** with a diff at each update.

---

## 📊 Project status

| Destination | Application · version | Stack / packer | Artifacts |
| :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` · **7.17.2** | React Native + Expo (Hermes) | Spec · internals · OpenAPI · source · **Python CLI clients** (OneID, DRS) — *verified live* |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` · **3.12.6** | Native (Oriental Land) | Spec · internals · OpenAPI · source · *bootstrap verified live* |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` · **8.27** | Native WDPR + Flutter/DPEP | Spec · internals · OpenAPI · source |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` · **8.27** | Native WDPR | Spec · internals · OpenAPI · source |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` · 8.26 | WDPR + Commerce SDK + Unity AR | Spec · internals · OpenAPI · source · *public commerce verified* |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` · 14.1 | Native WDPR · **packed SecNeo/Bangcle** | Spec · internals · OpenAPI · reference client · source |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` · 2.4.0 | **Flutter** (Dart AOT) + native | Spec · internals · OpenAPI · source · *10 public GETs verified* |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` · 5.51.0 | **Multi-runtime** (Kotlin + Flutter + Unity) | Spec · internals · OpenAPI · source |

> 📋 Figures, publication rules and limits of each export: [`REVERSE_ENGINEERING_STATUS.md`](./REVERSE_ENGINEERING_STATUS.md).
> 🔄 Update history and differences between versions: [`CHANGELOG.md`](./CHANGELOG.md).
> 📦 Analyzed APKs (`.apk`/`.xapk`) in [**Releases**](../../releases), tag `<parc>-v<version>`.

The **3D “Atlas” portal** explores all of this visually: [`portal/`](./portal) → **https://swyftos.github.io/disney-parks-apis/**.

---

## 🔄 Version tracking & diffs

The apps evolve; the repository follows them without manual intervention.

- **Google Play watch** — [`tools/store_watch.py`](tools/store_watch.py), run every day by [`.github/workflows/store-watch.yml`](.github/workflows/store-watch.yml), compares the store version with the repository's version ([`tools/store_watch.json`](tools/store_watch.json)) and **opens an issue** when a newer version is released.
- **Diff between versions** — [`tools/apk_diff.py`](tools/apk_diff.py) compares two decompiled exports and produces a report (`parks/<parc>/diffs/<ancienne>_to_<nouvelle>.md`): Java classes per package, **Retrofit routes**, **hosts**, permissions and resources. R8-obfuscated classes (renamed at each build) are counted separately so as not to inflate the diff.
- **Readable log** — [`CHANGELOG.md`](./CHANGELOG.md) summarizes each update in plain language.

```bash
python tools/store_watch.py                              # store versions vs repository
python tools/apk_diff.py --park tdr --from 3.12.3 --to 3.12.6 \
    --old parks/tdr/app-3.12.3 --new parks/tdr/app --out parks/tdr/diffs
```

**Latest updates:** TDR `3.12.3 → 3.12.6` (API config v8→v9), WDW and DLR `8.26.1 → 8.27` (internal WDPR refactoring). Details in the [CHANGELOG](./CHANGELOG.md).

---

## 🧬 Shared foundation

```mermaid
graph LR
    APP[Park app] --> OID[Disney OneID<br/>JGC v8 · Bearer + device-id]
    APP --> WDPR[WDPR platform<br/>com.disney.wdpro.*<br/>OAuthApiClient · aligator · Hawkeye]
    APP --> GW[Regional gateways<br/>*.wdprapps.disney.com · api.wdpro.disney.go.com]
    OID --> GW
    WDPR --> GW
```

Most Western apps (DLP, WDW, DLR, Aulani, DCL, HKDL) share **Disney OneID** (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`, Bearer + device headers) and the **WDPR platform** (`com.disney.wdpro.*`: `OAuthApiClient` network, `aligator` navigation, MagicBand `Hawkeye`). SHDR layers on top a **Chinese stack** (in-house signature, TigerTally, JPush, Baidu, FacialPass). TDR is alone on an independent **Oriental Land / AWS stack**.

---

## 🔬 Technical depth

Each `*_APP_INTERNALS.md` documents, **backed by code**, what a simple endpoint spec does not cover:

- **SHDR** — **SecNeo/Bangcle packer unpacked statically**; in-house request signature `SHDR_R`/`SHDR_V` (sha256), `x-disney-ctoken`, anti-bot **TigerTally**, server UI **Tangram/Glimmer**, **FacialPass** entry (刷脸), JPush/Huawei push, Baidu maps.
- **WDW / DLR** — **Lightning Lane** (`ma.orion`: Multi/Single/Premier), **Virtual Queue** (`vqguest-svc`), **Mobile Order**, **MagicBand+** (BLE `Hawkeye`), persistence **Room + Couchbase Lite**, **WorkManager**, push **FCM/Braze/Salesforce**.
- **TDR** — **Disney Premier Access**, **Priority Pass**, **Standby Pass**, park entry request (lottery), Mobile Order, photos; three-level auth (device → `cid` → `ctoken`), **VeriTrans 4G** payment, BLE “radio node” beacon, **encrypted Realm** storage.
- **HKDL** — proprietary **Commerce SDK** (`hkdlcommercelib`, annotated Retrofit, `x-disney-hkdl-a2sAccessToken`), **AR Unity/Vuforia/ARCore**, public UDS catalog verified.
- **Aulani** — **Flutter** app (business logic in Dart AOT `libapp.so`), **BLE room key Assa Abloy/Seos**, **MagicBand NFC self-encode**, ORE API `ore-m.wdprapps.disney.com`.
- **DCL** — **multi-runtime** (Kotlin + Flutter + Unity “Quest Engine”); runtime host resolution via **Vendomatic**, onboard gateway **Megalodon**, chat **Room + XMPP/Openfire**, **15 encrypted Room databases SQLCipher**, onboard network short-circuit (HTTP 499).
- **DLP** — **React Native / Expo** app (logic in the Hermes bundle), **GraphQL** `api.disneylandparis.com`, DRS Dining, **Allegion BLE** room key, geolocated **Airship** push.

Each doc includes: an **exhaustive table of interceptors** and dynamic headers, **DTO schemas** of protected APIs, **negative responses** (401/403/429/503…), **end-to-end flows** and **business rules**.

---

## 🗂️ Structure of a park

```
parks/<parc>/
├── <PARC>_API_SPEC.md        # endpoints, hosts, auth, models (code-backed)
├── <PARC>_APP_INTERNALS.md   # DLP level: architecture, flows, interceptors, DTOs, business rules
├── openapi.yaml              # observed contract (representative subset)
├── diffs/                    # differences between successive versions
└── app/src/main/java/        # decompiled Java source (data)
```

---

## 🚀 Quick start — Disneyland Paris

```bash
cd parks/dlp
cp ../../.env.example .env        # set DLP_DRS_API_KEY in it (embedded key, not published)
python dining_scanner.py 2026-11-27 --popular          # public restaurant hours (no account)
python auth_manager.py login                            # OneID (Device Trust / refresh 180 days)
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2   # live DRS time slots
```

Details: [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md).

---

## 🧭 Method & provenance

- **Static & code-backed**: every claim is backed by a decompiled class/file. Markers: 🧵 code · 📦 config · 🧾 resources · 🔍 inferred.
- **No protected calls**: only **public** endpoints (or the Web calendar, or the DLP API with our own account) were observed live; everything else is inferred statically.
- **Zero secrets**: third-party keys (Google, NewRelic, WeChat, Baidu, `x-api-key` TDR/DLP, Allegion JWT…) systematically `REDACTED_*` or read from `.env`; `resources.arsc`, `strings.xml` and the Hermes bundle are not published.
- **Decompilation**: `jadx` (per-DEX reconstruction, per-DEX to avoid OOM). Obfuscated methods that could not be reconstructed are kept as-is; the original DEX files remain in local exports (not versioned) and are regenerated from the APKs in Releases.

---

## ⚖️ Disclaimer

Technical project for **educational and interoperability purposes**, unofficial and **not affiliated** with Disney. All trademarks belong to **The Walt Disney Company**, **Euro Disney Associés S.C.A.** and **Oriental Land Co., Ltd.** No identifier, secret or personal data is distributed. To report a takedown: open an *issue*.
