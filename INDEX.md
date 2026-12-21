# Technical index — cross-cutting view

A quantitative summary of the eight documented apps: tracked version, decompiled base, volume of processed code and **verification level**. This is the overview; the detail lives in each park's README and documents.

## Coverage per app

| Destination | Package | Tracked version | Analyzed base | Tech stack | Decompiled code | Verif. | Diff |
| :--- | :--- | :---: | :---: | :--- | :--- | :---: | :---: |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` | `7.18` | `7.18` | React Native + Expo (Hermes) | 30,305 `.java` files (20 APKs from the XAPK) | ✅ | [7.17.2→7.18](parks/dlp/diffs/7.17.2_to_7.18.md) |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` | `3.12.7` | `3.12.7` | Native (Oriental Land) | ≈ 9,100 classes · 13,312 `.java` files · 58 services | ✅ | [3.12.6→3.12.7](parks/tdr/diffs/3.12.6_to_3.12.7.md) |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` | `8.27` | `8.26.1` | Native WDPR + Flutter/DPEP | 66,311 classes · 6,257 resources | ◑ | [8.26.1→8.27](parks/wdw/diffs/8.26.1_to_8.27.md) |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` | `8.27` | `8.26.1` | Native WDPR | 64,740 classes · 5,935 resources | ◑ | [8.26.1→8.27](parks/dlr/diffs/8.26.1_to_8.27.md) |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` | `8.26` | `8.26` | WDPR + Commerce SDK + Unity AR | full export (18 DEX) | ◑ | — |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` | `14.1` | `14.1` | Native WDPR (SecNeo packer) | ~39,500 classes (6 DEX) · 4,485 `com.disney.*` | 📄 | — |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` | `2.4.0` | `2.4.0` | Flutter AOT + native | DEX + assets (Flutter AOT logic not decompilable) | ◑ | — |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` | `5.53.0` | `5.53.0` | Kotlin + Flutter + Unity | 28,643 `.java` files · 25 Retrofit interfaces · ~91 endpoints | 📄 | [5.51.0→5.53.0](parks/dcl/diffs/5.51.0_to_5.53.0.md) |

### Verification-level legend

- **✅ Live-verified** — endpoints were called in production successfully (observed responses). Scope and detail in the park's document.
- **◑ Public-verified** — only **public** endpoints (web calendar, commerce catalog, hours) are verified live; the rest is **extracted from code**, not called.
- **📄 Static** — **no live calls**: everything is inferred from the decompiled artifact (Retrofit interfaces, constants, assets). Request/response bodies are types/DTOs, not network captures.

> **"Tracked version" vs "analyzed base"** — the *tracked version* is the latest version published on the store, watched by [`tools/store_watch.py`](tools/store_watch.py). The *analyzed base* is the version actually decompiled; when they differ, the gap is documented by a **diff** report (right-hand column), which confirms no route or host changed between the two.

> **Reading the numbers** — "classes" (DEX level) and "`.java` files" (jadx output) are **two distinct measures** and are not comparable across parks. A large file total does not indicate a large change: classes renamed by the obfuscator (R8) are counted separately in the diffs. The reliable signals are **Retrofit routes** and **named classes**.

## Shared foundation

Most Western apps (DLP, WDW, DLR, Aulani, DCL, HKDL) share **Disney OneID** (`registerdisney.go.com/jgc/v8/…`, Bearer + device headers) and the **WDPR platform** (`com.disney.wdpro.*`). Shanghai adds a Chinese stack (in-house signing, TigerTally, JPush, Baidu, FacialPass); Tokyo stands alone on an independent Oriental Land / AWS stack. Diagram and details: [README — Shared foundation](README.md#shared-foundation).

## Going further

- **Per park**: `parks/<park>/README.md`, `<PARK>_API_SPEC.md`, `<PARK>_APP_INTERNALS.md`, `openapi.yaml`.
- **Version tracking**: [`CHANGELOG.md`](CHANGELOG.md) · analyzed APKs in the [Releases](../../releases) (tag `<park>-v<version>`).
- **Atlas 3D portal**: <https://swyftos.github.io/disney-parks-apis/>
- **Scope & limits**: [`NOTICE.md`](NOTICE.md).
