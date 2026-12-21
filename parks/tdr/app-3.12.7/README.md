# Export of the Tokyo Disney Resort app 3.12.7

This tree follows the `app/src/main/` layout of the other parks. The base APK `jp.tokyodisneyresort.portalapp` 3.12.7 (`versionCode 189`, `minSdkVersion 30`, `targetSdkVersion 36`, SHA-256 `f734d71282f0ade0bc4dc4338505c514879ea8506eaf84f26261f626956ac161`) was pulled from a running **BlueStacks** instance (`adb pull`) that had the current store build installed, because no third-party mirror had published 3.12.7 yet.

> **Note on splits.** Unlike the 3.12.3 baseline in [`../app/`](../app/) (built from a 20-APK APKPure XAPK), this export comes from BlueStacks, which installs only the splits matching its configuration: `base` + `config.fr` (language) + `config.hdpi` (density) + `config.x86_64` (ABI). The **base APK carries all the DEX**, so the code analysis (classes, Retrofit routes, hosts) is complete; only the extra language/density packs and the `arm64_v8a` native libraries are absent from `raw_apk`.

- `src/main/java/`: decompilation of the **3 DEX files** (13,312 `.java`) with JADX 1.5.6 on JDK 21 (`-Xmx1400m`, `--no-res --threads-count 1 --show-bad-code`). Exit code `3` (partial errors, decompiled code kept) — see `jadx-logs/`.
- `src/main/resources/raw_apk/`: 2,118 non-DEX files from the 4 pulled APKs, separated by split, plus a `manifest.json`.

**Not published**: the DEX files (regenerable from the APKs in Releases) and the `resources.arsc` files (the base APK's `resources.arsc` holds two Google API keys), excluded as in the other parks. No JWT or `AIza…` key was found in the versioned Java or resources.

**What changed vs 3.12.6** — see [`../diffs/3.12.6_to_3.12.7.md`](../diffs/3.12.6_to_3.12.7.md). The committed baseline in [`../app/`](../app/) is still 3.12.3; the 3.12.6 side of the diff is a local decompiled reference.

The Java files are reconstructions, not the original source code nor a compilable Android project. No TDR endpoint was called — the analysis remains **static** (see `../TDR_API_SPEC.md`).
