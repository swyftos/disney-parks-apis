# 🇯🇵 Tokyo Disney Resort (`jp.tokyodisneyresort.portalapp`)

- **Package ID**: `jp.tokyodisneyresort.portalapp` *(replaces the deprecated legacy ID `jp.co.olc.tokyodisneyresort.android_googleplay`)*
- **Analyzed version**: `3.12.3` (`versionCode 184`, `minSdk 30`, `targetSdk 36` — minimum live API version accepted: `3.12.6`)
- **Latest tracked version**: `3.12.7` (`versionCode 189`) — decompiled export in [`app-3.12.7/`](./app-3.12.7/) (pulled from BlueStacks). **No Retrofit route or host changed** vs 3.12.6; internal churn only (Braze SDK trimmed, `kotlin/reflect` reduced, AndroidX/Google library bumps). See the [3.12.6 → 3.12.7 diff](diffs/3.12.6_to_3.12.7.md).
- **Signing certificate**: `APK Sig Block 42` (`Oriental Land`, Chiba, JP)
- **Google Play**: https://play.google.com/store/apps/details?id=jp.tokyodisneyresort.portalapp
- **API bases**: `https://api-portal.tokyodisneyresort.jp/` · `https://contents-portal.tokyodisneyresort.jp/` · `https://api3.veritrans.co.jp/`
- **Full specification**: [`TDR_API_SPEC.md`](./TDR_API_SPEC.md)
- **Internals**: [`TDR_APP_INTERNALS.md`](./TDR_APP_INTERNALS.md) — architecture (Dagger 2, 18 Retrofit clients, Flux), screens, 13 end-to-end flows, encrypted Realm storage, BLE, push, `cid`/`ctoken` authentication, 13 interceptors, errors, protected DTOs, 43 business rules.
- **OpenAPI**: [`openapi.yaml`](./openapi.yaml) — 154 operations (public and protected), 10 verified live, 144 inferred from the code.
- **Decompiled code**: [`app/`](./app/) — complete export of 3.12.3: **13,910 `.java` files** and 2,563 resources (excluding `resources.arsc`); see [`app/README.md`](./app/README.md). Latest build decompiled in [`app-3.12.7/`](./app-3.12.7/) (13,312 `.java`, BlueStacks 4-split pull; `base.apk` carries all DEX).
- **Status**: ✅ *Decompiled — ≈ 9,100 classes (two distinct measures: DEX-level classes, `.java` files above), 58 documented Retrofit services, `deviceId` + `cid` bootstrap + live endpoints verified (`200 OK`).*
