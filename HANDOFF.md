# 🤖 Agent Handoff & Continuation Guide (`disney-parks-apis`)

> **Last updated:** 2026-11-27  
> **Purpose:** Complete state dump so any next AI agent (or developer) can immediately resume reverse-engineering, documenting, and building API clients for all Disney Parks & Resorts apps without repeating prior work.

---

## 1. Repositories & Git State

| Repo | Role | Remote / Branch | Status |
| :--- | :--- | :--- | :--- |
| **`swyftos/disney-parks-apis`** | **Primary multi-park monorepo** (`c:\Users\elia\Documents\disney-parks-apis`) | `origin/main` | Active, clean, pushed |
| **`swyftos/disneyland-paris-app`** | Legacy DLP-only repo (`c:\Users\elia\Documents\disneyland-paris-app`) | `upstream/update-app-v7.17.2` -> **PR #3** (`MERGEABLE`), `archive/v7.16` + `V7.16-archive` | Ready to merge PR #3 & publish `v7.17.2` Release |

*(Note: `0x3fx22/disneyland-paris-app` is an unused fork; always target `swyftos/*`.)*

---

## 2. Local APK/XAPK Inventory (Ready on Disk)

All binaries are already downloaded locally and **do not need to be re-downloaded**:

| Code | Park / App | Version | Package ID | Local Path |
| :--- | :--- | :--- | :--- | :--- |
| **`dlp`** | Disneyland Paris (prev) | `7.16` | `fr.disneylandparis.android` | `c:\Users\elia\Desktop\dlp extract\Disneyland.apk` |
| **`dlp`** | Disneyland Paris (latest) | `7.17.2` (`minSDK 29`) | `fr.disneylandparis.android` | `c:\Users\elia\Downloads\Disneyland®+Paris_7.17.2_APKPure.xapk` |
| **`wdw`** | My Disney Experience | `8.26.1` (`minSDK 29`) | `com.disney.wdw.android` | `c:\Users\elia\Downloads\My+Disney+Experience_8.26.1_APKPure.xapk` |
| **`dlr`** | Disneyland Resort (CA) | `8.26.1` (`minSDK 29`) | `com.disney.wdpro.dlr` | `c:\Users\elia\Downloads\Disneyland®_8.26.1_APKPure.xapk` |
| **`hkdl`** | Hong Kong Disneyland | `8.26` (`minSDK 29`) | `com.disney.hongkongdisneyland_goo` | `c:\Users\elia\Downloads\Hong+Kong+Disneyland_8.26_APKPure.xapk` |
| **`aulani`** | Aulani Resort | `2.4.0` (`minSDK 31`) | `com.disney.myaulanimobile_goo` | `c:\Users\elia\Downloads\Aulani+Resort_2.4.0_APKPure.xapk` |
| **`dcl`** | Disney Cruise Line Navigator | `5.51.0` (`minSDK 30`) | `com.disney.cruise.sept_goo` | `c:\Users\elia\Downloads\Disney+Cruise+Line+Navigator_5.51.0_APKPure.xapk` |
| **`shdr`** | Shanghai Disney Resort | `14.1` | `com.disney.shanghaidisneyresort_goo` | `c:\Users\elia\Downloads\Shanghai+Disney+Resort_14.1_APKPure.apk` |
| **`tdr`** | Tokyo Disney Resort | `3.12.3` (`minSDK 30`) | `jp.tokyodisneyresort.portalapp` | `c:\Users\elia\Downloads\Tokyo_Disney_Resort_3.12.3.xapk` |

---

## 3. What Has Already Been Completed

1. **Disneyland Paris (`parks/dlp/`) — 100% Complete & Verified**:
   - Diffed `v7.16` vs `v7.17.2` using Hermes Bytecode (HBC v96) string-table parser (`hbc_diff.py` in scratch).
   - Verified `v7.17.2` official signing certificate (`APK Sig Block 42` -> `Pure Agency for Disneyland Paris`).
   - Documented all endpoints in `parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`:
     - WaitTimes (`dlp-wt.wdprapps.disney.com/prod/v1/waitTimes`)
     - GraphQL (`api.disneylandparis.com/query`, including `v7.17.2` additions `activities.medias` and `page.keyReasons.borderColor`)
     - DRS Dining (`dlp-is-sales-drs-book-dine.wdprapps.disney.com/prod/v4/book-dine/*`)
     - OneID JGC v8 (`registerdisney.go.com/jgc/v8/client/TPR-DLP.WEB-PROD/*` + Device Trust 2FA bypass)
   - Working CLI tools: `parks/dlp/auth_manager.py` and `parks/dlp/dining_scanner.py`.

2. **Initial Reconnaissance of All 6 New Apps (`wdw`, `dlr`, `hkdl`, `aulani`, `dcl`, `shdr`)**:
   - **Key finding**: `wdw` (8.26.1), `dlr` (8.26.1), and `hkdl` (8.26) are **Native Android (DEX)** apps built on the **same Disney Parks Platform** (`registerdisney.go.com`, `wallet.wdprapps.disney.com`, `disney.api.edge.bamgrid.com`, `env2.nge.api.go.com`).
   - `aulani` (2.4.0) and `dcl` (5.51.0) are **Native Android (DEX)** using `api.wdpro.disney.go.com` + `*.wdprapps.disney.com` + `registerdisney.go.com` (`dcl` also uses `api.dcl.disney.go.com` and `dcl-ressvc.wdprapps.disney.com`).
   - `shdr` (14.1) uses a **custom China stack** (`app.apigw.shanghaidisneyresort.com`, `authorization.shanghaidisneyresort.com/curoauth/v1`, `central.shanghaidisneyresort.com`) plus `api.wdpro.disney.go.com/mobile-service/public/destinations`.
   - Each park folder (`parks/*/README.md`) is already populated with the extracted domains, version, and package ID.

---

## 4. Exact Next Steps for the Next Agent

1. **Deep-Dive Reverse Engineering of `wdw`, `dlr`, `hkdl` (Shared 8.26 Platform)**:
   - Install/use `jadx` (Java is installed at `C:\Program Files (x86)\Common Files\Oracle\Java\java8path\java.exe`) OR inspect `res/values/strings.xml`, `assets/` JSON configs, and `classes*.dex` of `My+Disney+Experience_8.26.1_APKPure.xapk`.
   - Extract exact OneID `client_id`s (e.g. `TPR-WDW-LB.WEB-PROD` / `WDW-MDX-ANDROID-PROD`), `x-api-key` / `authorization.go.com` OAuth client credentials, Tip Board / Wait Times endpoints (`tipboard-vas`, `facility-service`, `wait-times`), Lightning Lane / Virtual Queue endpoints, and Dining (`dining-service`).
   - Because `wdw`, `dlr`, and `hkdl` share the `8.26` platform, reversing `wdw` will unlock `dlr` and `hkdl` simultaneously (just different destination/facility IDs and base domains).
2. **Deep-Dive `dcl`, `aulani`, and `shdr`**:
   - Extract `dcl` endpoints (`api.dcl.disney.go.com/cove`, `dcl-ressvc.wdprapps.disney.com`, `api.wdpro.disney.go.com/lists-service`).
   - Extract `shdr` endpoints (`app.apigw.shanghaidisneyresort.com/shdr-acp-java/api/`, `central.shanghaidisneyresort.com/commerce/*`, `authorization.shanghaidisneyresort.com/curoauth/v1`).
3. **Build Python CLI Scanners & `*_API_SPEC.md` per Park**:
   - Reuse `shared/oneid_auth.py` where OneID JGC v8 applies.
   - Add live-tested wait-time / schedule / dining scanners under `parks/<code >/`.
4. **Update `README.md`, `README.en.md`, `README.es.md`** as each park moves from `⏳` to `✅`.
5. **Never commit secrets**: `.env`, `authenticated_session.json`, `.disney_browser_profile/`, and `code.txt` are gitignored.

---

## 5. Full application exports (2026-11-28)

WDW, DLR, HKDL and Aulani now follow the DLP repository layout under `parks/<code>/app/src/main/`:

- `java/`: complete JADX 1.5.6 output, produced DEX by DEX because loading each full APK exceeded the available heap;
- `dex/`: every original DEX from the base APK, retained for classes or methods JADX could not reconstruct cleanly;
- `resources/raw_apk/`: every non-DEX file from every APK split in the XAPK, plus external XAPK metadata. This includes assets, compiled Android resources, manifests and native libraries;
- `app/jadx-logs/` or `app/classes*.jadx.log`: per-DEX completion and decompilation errors;
- `app/run_export.ps1`: resumable export command.

Final counts: WDW 65,431 Java / 37 DEX / 6,914 resources; DLR 63,884 / 35 / 6,538; HKDL 37,730 / 18 / 5,703; Aulani 37,580 / 8 / 2,140. All 98 DEX have a completed JADX log. Aulani's main DEX required `-m simple` after the normal pass slowed at 99%; its Flutter business code remains compiled in the included ARM64 `libapp.so`. Across the four exports there are 226,151 files (about 3.42 GB), with no individual file over 100 MiB. SHDR and DCL were not included in this export work.
