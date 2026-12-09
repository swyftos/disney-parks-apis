# 🌺 Aulani, A Disney Resort & Spa (`com.disney.myaulanimobile_goo`)

- **Package ID**: `com.disney.myaulanimobile_goo` (Google Play: `com.disney.disneysaulani_goo`)
- **Analyzed version**: `2.4.0` (`minSdkVersion 31`)
- **Architecture**: Native Android (DEX) + Flutter (`libapp.so`, AOT Dart business logic)
- **Google Play**: https://play.google.com/store/apps/details?id=com.disney.disneysaulani_goo
- **APKPure**: https://apkpure.com/search?q=com.disney.disneysaulani_goo
- **Status**: 📄 *Full export of the Java DEX files and assets in [`app/`](./app/README.md) and internals documented in [`AULANI_APP_INTERNALS.md`](./AULANI_APP_INTERNALS.md); 10 public GETs verified live on 2026-11-28 UTC. The business logic is Flutter AOT (`libapp.so`), not decompilable to reliable source: only the snapshot strings are used. Private flows unverified, to be validated by a runtime capture.*

## Extracted Production Domains & Endpoints
- **OneID authentication**: `https://registerdisney.go.com`, `https://cdn.registerdisney.go.com`, `https://login.disney.com`
- **Disney / Aulani microservices**: `https://api.wdpro.disney.go.com`, `https://gem-svc.wdprapps.disney.com`, `https://ore-m.wdprapps.disney.com`
- **Portal**: `https://www.disneyaulani.com`

## Usage and evidence

- [Decompiled Android sources and Flutter AOT catalog](./decompiled/README.md)
- [Full export of the Java DEX files and assets of all splits](./app/README.md)
- [App internals (architecture, flows, storage, interceptors, DTOs)](./AULANI_APP_INTERNALS.md)
- [Specification with provenance and evidence levels](./AULANI_API_SPEC.md)
- [Public HTTP requests](./requests/public.http)
- [OpenAPI contract of the observed GETs](./openapi.yaml)
- [Public-response verifier](./tools/verify_endpoints.py): `python tools/verify_endpoints.py --json`

The verifier uses no account and does not record response bodies. Run it sparingly.
