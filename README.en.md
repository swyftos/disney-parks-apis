[🇫🇷 Français](README.md) | [🇬🇧 English](README.en.md) | [🇪🇸 Español](README.es.md)

# 🏰 Disney Parks APIs — Multi-park Reverse Engineering

> **Reverse engineering, complete decompilation and « DLP-level » documentation of the official mobile apps of Disney parks worldwide — without gateway, without third-party scraper, without published secret.**

[![Parks](https://img.shields.io/badge/destinations-8-blue.svg)](#-project-status)
[![Auth](https://img.shields.io/badge/auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Decompiled](https://img.shields.io/badge/decompiled_Java_files-280k-purple.svg)](./REVERSE_ENGINEERING_STATUS.md)
[![Method](https://img.shields.io/badge/method-static_·_code--backed-green.svg)](#-method--provenance)
[![APKs](https://img.shields.io/badge/APKs-GitHub_Releases-black.svg)](../../releases)

This repository brings together, for each Disney park application: the **decompiled Java source** (treated as data), a code-backed **API specification**, a **« DLP-level » internals document** (internal architecture, flows, interceptors, storage, business rules, DTO schemas) and an observed **OpenAPI contract**. Everything is derived **statically** from the shipped artifact

---

## 📊 Project status

| Destination | Application · version | Stack / packer | Artifacts | Status |
| :--- | :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` · 7.17.2 | React Native + Expo (Hermes) | Spec + **Python CLI clients** (OneID, DRS) · source 7.17.2 · internals · OpenAPI ([PR #10](../../pull/10)) | ✅ **Verified live** |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` · 3.12.3 | Native | Spec · internals · OpenAPI · source + live bootstrap ([PR #9](../../pull/9)) | ✅ Verified |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` · 8.26.1 | Native WDPR + Flutter/DPEP | Spec · **DLP Internals** · OpenAPI · source | 🧩 [PR #4](../../pull/4) |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` · 8.26.1 | Native WDPR | Spec · **DLP Internals** · OpenAPI · source | 🧩 [PR #3](../../pull/3) |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` · 8.26 | WDPR + Commerce SDK + Unity AR | Spec · **DLP Internals** · OpenAPI · source · *public commerce verified* | 🧩 [PR #1](../../pull/1) |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` · 14.1 | Native WDPR · **packed with SecNeo/Bangcle** | Spec · **DLP Internals** · OpenAPI · reference client · source | 🧩 [PR #5](../../pull/5) |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` · 2.4.0 | **Flutter** (Dart AOT) + native | Spec · **DLP Internals** · OpenAPI · source · *10 public GETs verified* | 🧩 [PR #2](../../pull/2) |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` · 5.51.0 | **Multi-runtime** (Kotlin + Flutter + Unity) | Spec · **DLP Internals** · OpenAPI · source | 🧩 [PR #6](../../pull/6) |

> 🧩 = full export (decompiled source + DLP internals + OpenAPI), merged via the indicated PR.
> 📋 Figures, publication rules and limits of each export: [`REVERSE_ENGINEERING_STATUS.md`](./REVERSE_ENGINEERING_STATUS.md).
> 📦 Analyzed APKs (`.apk`/`.xapk`) in [**Releases**](../../releases), tag `<parc>-v<version>`.

---

## 🧬 Shared foundation

```mermaid
graph LR
    APP[App parc] --> OID[Disney OneID<br/>JGC v8 · Bearer + device-id]
    APP --> WDPR[Plateforme WDPR<br/>com.disney.wdpro.*<br/>OAuthApiClient · aligator · Hawkeye]
    APP --> GW[Gateways régionaux<br/>*.wdprapps.disney.com · api.wdpro.disney.go.com]
    OID --> GW
    WDPR --> GW
```

Most Western apps (DLP, WDW, DLR, Aulani, DCL, HKDL) share **Disney OneID** (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`, Bearer + device headers) and the **WDPR platform** (`com.disney.wdpro.*`: `OAuthApiClient` network, `aligator` navigation, `Hawkeye` MagicBand). SHDR layers a **Chinese stack** on top (in-house signing, TigerTally, JPush, Baidu, FacialPass).

---

## 🔬 Technical depth

Each `*_APP_INTERNALS.md` documents, **backed by code**, what a simple endpoint spec does not cover:

- **SHDR** — **SecNeo/Bangcle packer statically unpacked**; in-house request signature `SHDR_R`/`SHDR_V` (sha256), `x-disney-ctoken`, anti-bot **TigerTally**, server-driven UI **Tangram/Glimmer**, **FacialPass** face-scan entry (刷脸), JPush/Huawei push, Baidu maps.
- **WDW / DLR** — **Lightning Lane** (`ma.orion`: Multi/Single/Premier), **Virtual Queue** (`vqguest-svc`), **Mobile Order**, **MagicBand+** (BLE `Hawkeye`), persistence with **Room + Couchbase Lite**, **WorkManager**, **FCM/Braze/Salesforce** push.
- **HKDL** — proprietary **Commerce SDK** (`hkdlcommercelib`, annotated Retrofit, `x-disney-hkdl-a2sAccessToken`), **AR Unity/Vuforia/ARCore**, verified public UDS catalog.
- **Aulani** — **Flutter** app (business logic in Dart AOT `libapp.so`), **BLE Assa Abloy/Seos room key**, **NFC MagicBand self-encode**, ORE API `ore-m.wdprapps.disney.com`.
- **DCL** — **multi-runtime** (Kotlin + Flutter + Unity « Quest Engine »); runtime host resolution via **Vendomatic**, onboard gateway **Megalodon**, chat **Room + XMPP/Openfire**, **15 SQLCipher-encrypted Room databases**, ship-network short-circuit (HTTP 499).

Each doc includes: an **exhaustive table of interceptors** and dynamic headers, **DTO schemas** for protected APIs, **negative responses** (401/403/429/503…), **end-to-end flows** and **business rules**.

---

## 🗂️ Structure of a park

```
parks/<parc>/
├── <PARC>_API_SPEC.md        # endpoints, hosts, auth, models (code-backed)
├── <PARC>_APP_INTERNALS.md   # DLP level: architecture, flows, interceptors, DTOs, business rules
├── openapi.yaml              # observed contract (representative subset)
└── app/src/main/java/        # decompiled Java source (data)
```

---

## 🚀 Quick start — Disneyland Paris

```bash
cd parks/dlp
python dining_scanner.py 2026-11-27 --popular          # public restaurant hours (no account)
python auth_manager.py login                            # OneID (Device Trust / 180-day refresh)
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2   # live DRS time slots
```

Details: [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md).

---

## 🧭 Method & provenance

- **Static & code-backed**: every claim is backed by a decompiled class/file. Markers: 🧵 code · 📦 config · 🧾 resources · 🔍 inferred.
- **No protected calls**: only **public** endpoints (or the Web calendar, or the DLP API with our own account) were observed live; everything else is inferred statically.
- **Zero secrets**: third-party keys (Google, NewRelic, WeChat, Baidu…) are systematically `REDACTED_*`; `resources.arsc`/`strings.xml` are not published.
- **Decompilation**: `jadx` (per-DEX reconstruction, large `-Xss` against stack overflows, per-DEX to avoid OOM). Obfuscated methods that could not be reconstructed are kept as-is; the original DEX files remain in the local exports (not versioned) and can be regenerated from the APKs in Releases.

---

## ⚖️ Disclaimer

Technical project **for educational and interoperability purposes**, unofficial and **not affiliated** with Disney. All trademarks belong to **The Walt Disney Company**, **Euro Disney Associés S.C.A.** and **Oriental Land Co., Ltd.** No identifiers, secrets or personal data are distributed. To request a takedown: open an *issue*.
