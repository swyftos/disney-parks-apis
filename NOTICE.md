# NOTICE — scope, usage and limits

## Nature of the project

An **unofficial** technical project, **for educational and interoperability purposes**, with **no affiliation** to The Walt Disney Company or any of its subsidiaries or partners. It documents the observable behavior of publicly distributed mobile apps, for study and interoperability.

## Trademarks

"Disney", "Walt Disney World", "Disneyland", "Disney Cruise Line", "Aulani" and the other names and logos referenced are trademarks of **The Walt Disney Company** and its subsidiaries. "Tokyo Disney Resort" is operated by **Oriental Land Co., Ltd.**; "Disneyland Paris" by **Euro Disney Associés S.C.A.** These marks are cited for identification and reference purposes; their use here implies no endorsement or partnership.

## Content and license

- **Documentation** (`*.md` files, `openapi.yaml`, diagrams, portal): written for this repository. Reuse for educational and non-commercial purposes, with attribution, within the scope stated here.
- **Decompiled source code** (`parks/*/app/`, `decompiled/`): this is **analysis data**, not reusable software. The copyright of that code belongs to its respective publishers; it is included only as evidence for the technical claims and is **not** redistributable as a library.
- **Reference clients** (e.g. `parks/dlp/*.py`, `tools/*.py`): written for this repository, provided as examples without warranty.

## What the project does not contain

- **No secrets**: third-party keys, tokens and credentials are consistently replaced with `REDACTED_*` or read from `.env` (see [`.env.example`](.env.example)). No credentials or personal data are distributed.
- **No protected binary resources** republished (`resources.arsc`, `strings.xml`, Hermes bundles, media assets). APKs are not re-hosted; Releases contain only diff reports.
- **No calls to protected endpoints**: only public endpoints were observed live; the rest is inferred from the code. The per-app verification level is given in [`INDEX.md`](INDEX.md).

## Responsible use

This documentation serves study and interoperability. It must not be used to bypass security controls, reuse embedded keys, access accounts or data that are not yours, or breach the terms of service of the relevant services. Respect rate limits and do not query protected endpoints without authorization.

## Takedown

For any takedown or correction request, open an *issue* on the repository.
