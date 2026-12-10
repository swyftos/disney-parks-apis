# WDW — My Disney Experience: architecture & API documentation

**Unofficial** documentation of the Android app `com.disney.wdw.android`
("My Disney Experience"), built by reverse-engineering APK **8.27.1 (82705)**
and by **dynamic runtime capture** on an instrumented instance.

This folder describes **how the app actually works** and **how to call its
services from the outside** (auth, headers, protocols, observed contracts).

## How to read this doc — verification legend

Every statement carries an evidence level:

| Marker | Meaning |
| --- | --- |
| 🟢 **RUNTIME** | Observed in live network capture on the instrumented app (8.27.1), timestamped `2026-12-10`. |
| 🧩 **EXTRACTED** | Decoded from a verified on-device artifact: local Couchbase database, decrypted `environments.bin`, `res/raw` resources. |
| 🔵 **STATIC** | Inferred from decompiled sources / DEX strings. Real structure, but HTTP method / base / contract not proven live. |
| ⚪ **UNVERIFIED** | Transactional flow known but never executed (purchase, booking…). |

## Contents

| File | Content |
| --- | --- |
| [`01-architecture.md`](01-architecture.md) | Overview: the client stack, the **three planes** (identity, data replication, transactional REST), instrumentation, third-party SDKs. |
| [`02-identity-auth.md`](02-identity-auth.md) | **MyDisney / Disney OneID** (IdentitySDK): OAuth flow, GraphQL, device grant, headers — how to authenticate externally. |
| [`03-data-replication-couchbase.md`](03-data-replication-couchbase.md) | The core: **Couchbase Lite + Sync Gateway**, the **blip** protocol, the 3 channels, how to replicate the data externally. |
| [`04-transactional-rest.md`](04-transactional-rest.md) | The **WDPRO REST** surface (`api.wdpro.disney.go.com` & co.): Tip Board, Lightning Lane, Virtual Queue, Mobile Order, purchases. |
| [`05-ancillary-services.md`](05-ancillary-services.md) | Ancillary services: LaunchDarkly, OneTrust, Salesforce in-app messaging, `log.go.com` analytics, media CDN. |
| [`06-data-model.md`](06-data-model.md) | The Couchbase **data model**: document types, `entityType` taxonomy, field schema, `mdx://` deep-links, Fleece encoding + shared-keys. |
| [`07-methodology.md`](07-methodology.md) | The reproducible, scalable **RE method** (minimal-diff repackaging + DI decoupling + Frida + DB dump + Fleece decoder) and the toolkit inventory. |

## Runtime capture context

| Item | Value |
| --- | --- |
| APK | `com.disney.wdw.android` 8.27.1 (`82705`), `minSdk 29` |
| Observed client stack | IdentitySDK `5.5.7`, CouchbaseLite `3.2.4-2` (Java EE), LaunchDarkly `AndroidClient/5.11.1`, OneTrust SDK `202510.2.0`, Salesforce In-App Messaging `1.11.0`, New Relic mobile agent |
| Device (spoofed) | `samsung SM-G998B`, Android 13 (API 33), locale `fr-FR` |
| Capture date | `2026-12-10` |
| Method | Instrumented APK (Frida gadget), `okhttp` hook + local Couchbase DB dump (see `07-methodology.md`) |

## Relation to the park's other documents

- [`../WDW_API_SPEC.md`](../WDW_API_SPEC.md) — historical spec by static inference (DEX strings + `environments.bin`). This doc **complements and verifies** it at runtime.
- [`../openapi.yaml`](../openapi.yaml) — contracts for the confirmed public routes (Web calendar).
