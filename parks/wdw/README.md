# Walt Disney World — My Disney Experience

Unofficial analysis of the `com.disney.wdw.android` **8.26.1** Android app.

- [Specification and evidence](WDW_API_SPEC.md): DEX inventory of paths, authentication, hosts and live-call results.
- [OpenAPI](openapi.yaml): contract of the public web calendar and the verified media resource.
- [Public requests](requests/public.http) and [verifier](tools/verify_endpoints.py): two views of the web calendar and one media asset, no account.

The wait-time, hours, dining and Lightning Lane paths are present in the APK. The decrypted production environment confirms their candidate service bases, including `api.wdpro.disney.go.com`, but the mapping of each path and its contract remain to be established. The exact destinations route returns `401` without credentials; other path combinations returned `503`.

The JSON calendar is confirmed in production, but its source is the **WDW website**, with no evidence that the Android app uses the same endpoint.

The [relevant decompiled Java classes](decompiled/README.md) are included in the repository with their original DEX and scope.

The [complete export of the reconstructed code, the 37 DEX and the assets of all splits](app/README.md) is also available.
