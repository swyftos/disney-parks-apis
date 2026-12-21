# 🇫🇷 Disneyland Paris (`fr.disneylandparis.android` — v7.18)

- **Package ID**: `fr.disneylandparis.android`
- **Latest analyzed version**: `7.18` (`versionCode 1017180298`, `minSdkVersion 29`, `targetSdkVersion 36`)
- **Previous analyzed version**: `7.17.2` (`versionCode 1017172292`) — see the [`7.17.2 → 7.18` diff](./diffs/7.17.2_to_7.18.md)
- **Status**: ✅ **100% Reverse-engineered & Verified**

## Included files
- [**`DISNEYLAND_PARIS_API_SPEC.md`**](./DISNEYLAND_PARIS_API_SPEC.md): Complete specification (WaitTimes, GraphQL, DRS Dining, OneID JGC v8, `v7.17.2 → v7.18` diff).
- [**`auth_manager.py`**](./auth_manager.py) *(DRS key to provide in `.env`: `DLP_DRS_API_KEY`)*: Standalone OneID manager (180-day refresh, Playwright Device Trust, IMAP OTP, Anti-Flag, `/guest/{swid}`).
- [**`dining_scanner.py`**](./dining_scanner.py): GraphQL + DRS scanner (`availableDates`, `availabilities`, `retrieve`, `restrictedHotelRestaurants`).
- [**`assets/app.config`**](./assets/app.config): Expo configuration extracted from `v7.17.2`.
- [**`app-7.18/`**](./app-7.18/): decompiled export of `v7.18` (latest; 7 DEX, excluding the Hermes bundle and `resources.arsc`); see [`app-7.18/README.md`](./app-7.18/README.md).
- [**`app/`**](./app/): decompiled export of `v7.17.2` (29,783 Java files, resources from the 20 APKs of the XAPK, excluding the Hermes bundle and `resources.arsc`); see [`app/README.md`](./app/README.md).
- [**`DLP_APP_INTERNALS.md`**](./DLP_APP_INTERNALS.md): app internals (native shell and Hermes bundle, navigation, flows, storage, interceptors, SDKs, business rules, 7.17.2 → 7.18 differences).
- [**`openapi.yaml`**](./openapi.yaml): OpenAPI 3.1 contract, 47 public and protected operations (16 verified), plus 30 named GraphQL operations.

> 📦 The official APK and the archives are published in [**GitHub Releases**](../../releases).
