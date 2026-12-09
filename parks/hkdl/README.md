# 🇭🇰 Hong Kong Disneyland (`com.disney.hongkongdisneyland_goo`)

- **Package ID**: `com.disney.hongkongdisneyland_goo`
- **Analyzed version**: `8.26` (`versionCode 82603`, `minSdkVersion 29`)
- **Architecture**: Native Android (`18` DEX files, shared Disney Parks base `8.26`)
- **Google Play**: https://play.google.com/store/apps/details?id=com.disney.hongkongdisneyland_goo
- **APKPure**: https://apkpure.com/search?q=com.disney.hongkongdisneyland_goo
- **Status**: full decompiled export available in [`app/`](./app/) and analyzed in [`HKDL_APP_INTERNALS.md`](./HKDL_APP_INTERNALS.md) (static analysis); only the public commerce catalog and inventory are verified in production (2026-11-28 UTC); environment base URLs decrypted; other interfaces extracted but unverified.

## Files

- [`app/README.md`](app/README.md): full export of the classes, DEX files and assets of all splits.
- [`decompiled/README.md`](decompiled/README.md): decompiled Java sources and provenance.
- [`HKDL_API_SPEC.md`](HKDL_API_SPEC.md): extracted interfaces, network evidence and limits.
- [`HKDL_APP_INTERNALS.md`](HKDL_APP_INTERNALS.md): internal architecture, screens, flows, storage, DTO schemas and business rules from the decompiled code (static, no network call).
- [`openapi.yaml`](openapi.yaml): contract of the two verified public commerce routes.
- [`requests/public.http`](requests/public.http): requests ready for REST Client or the JetBrains HTTP Client.
- [`tools/verify_endpoints.py`](tools/verify_endpoints.py): read-only schema check, no external dependency; run `py -3 parks/hkdl/tools/verify_endpoints.py --json` from the repository root, at most once a day.

## Confirmed access

`GET https://www.hongkongdisneyland.com/uds/svc/v2/products/?productChannel=MOBILE_APP` returns the mobile commerce catalog; a product's inventory is accessible via `GET /uds/svc/products/{productId}/inventory/?skipDetails=true`. The OneID, Edge, Wallet and AR URLs are present in the APK, but their HKDL flows are not validated here. No public wait-time or park/restaurant-hours endpoint is confirmed.
