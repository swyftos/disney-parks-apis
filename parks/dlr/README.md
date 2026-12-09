# Disneyland Resort California (DLR)

Unofficial analysis of the `com.disney.wdpro.dlr` **8.26.1** Android APK and a separate verification of the public Disneyland web calendar API.

- [Specification and evidence](DLR_API_SPEC.md): APK provenance, extracted paths, limits and dated HTTP results.
- [OpenAPI](openapi.yaml): **observed** contract of the web calendar JSON API.
- [Public requests](requests/public.http) and [verifier](tools/verify_endpoints.py): two views of the calendar, no account.

The APK contains availability, dining and Lightning Lane paths. Its production environment was decrypted: it confirms several service bases, but the mapping of each path, its parameters and its anonymous access remain to be established. The verified JSON calendar comes from the **website** bundle, not from a demonstrated mobile call.

The [relevant decompiled Java classes](decompiled/README.md) are included in the repository with their original DEX and scope.

The [complete export of the APK, DEX and assets of all splits](app/README.md) is under `app/src/main/`.

```powershell
python parks/dlr/tools/verify_endpoints.py --json
```
