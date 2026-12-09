# 🌐 Atlas — Disney Parks 3D portal

An **interactive 3D** explorer of the Disney Parks apps reverse engineering.
A planet you spin to pick a destination, then four 3D "worlds" per app:
architecture, internal APIs, decompiled source code and implementation.
Sky-blue tone, all in WebGL (Three.js).

## Experience

1. **Globe** — spin the Earth; each destination is a per-country marker.
   Day and night are computed in real time from the clock (subsolar point): satellite imagery on the day side,
   city lights on the night side, and each marker shows ☀ day or ☾ night.
2. **Park hub** — the app sphere at the center, linked to 4 worlds to explore.
   The analyzed APK version and its state (live-verified / indexed) are always shown.
3. **The 4 3D worlds:**
   - **How it works** — architecture graph: each service linked to the others
     (client → platform → services → storage / SDK / native). Click a node for its detail.
   - **Internal APIs** — the client at the center, endpoints in a star, **animated packets**
     traveling along the links; each endpoint shows method, host, status and what it returns.
   - **Source code** — a cloud of packages sized to **real scale** (number of decompiled
     classes); a click opens the package on GitHub.
   - **Implementation** — cards of commands/scripts to copy and replay the evidence.
4. **APK history** — version button: APK 1 (indexed) ⇄ APK 2 (to import) + diff loading
   as soon as a new version is added.

## Stack

Vite · TypeScript · Three.js · three-globe · CSS2DRenderer (clickable 3D labels).
No dynamic data: everything is derived statically from the repository artifacts
(specs, DLP internals, decompiled source). No secrets, no endpoint called live.

## Run locally

```bash
cd portal
npm install
npm run dev      # http://localhost:5173
npm run build    # production bundle → dist/
npm run preview  # serves dist/
```

## Deployment

GitHub Pages via `.github/workflows/portal-pages.yml` (build + deploy on every push
to `main` touching `portal/`). Enable once: **Settings → Pages → Source =
GitHub Actions**. Relative `base`, the site works at the root as well as under
`/<repo>/`.

## Languages

UI and content in **French, English and Spanish**. The FR/EN/ES button in the HUD switches
the language; the choice is kept in `localStorage` (`atlas-lang`).

- UI strings: `src/i18n.ts` (one dictionary per language, same keys).
- Park content: `src/data.ts` (French, reference), `src/data.en.ts` and `src/data.es.ts`
  (prose translations only: ids, paths, hosts, methods and numbers identical).
  Any change to `data.ts` must be mirrored in both translations.

## Data

Model in `src/data.ts`: 8 destinations (DLP, TDR, WDW, DLR, HKDL, SHDR, Aulani, DCL),
their architecture graphs, endpoints, package distribution (real counts) and commands.
