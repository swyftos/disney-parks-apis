# 🌐 Atlas — portail 3D Disney Parks

Explorateur **3D interactif** du reverse engineering des applications Disney Parks.
Une planète que l'on fait tourner pour choisir une destination, puis quatre
« mondes » 3D par application : architecture, API internes, code source décompilé
et implémentation. Ton bleu ciel, tout en WebGL (Three.js).

## Expérience

1. **Globe** — faites tourner la Terre, chaque destination est un marqueur par pays.
   Le jour et la nuit sont calculés en temps réel à partir de l'heure (point subsolaire) : image satellite côté jour,
   lumières des villes côté nuit, et chaque marqueur indique ☀ jour ou ☾ nuit.
2. **Hub du parc** — la sphère de l'app au centre, reliée à 4 mondes à explorer.
   La version d'APK analysée et son état (vérifié en direct / indexé) sont toujours affichés.
3. **Les 4 mondes 3D :**
   - **Fonctionnement** — graphe d'architecture : chaque service relié aux autres
     (client → plateforme → services → stockage / SDK / natif). Cliquez un nœud pour son détail.
   - **API internes** — le client au centre, les endpoints en étoile, des **paquets animés**
     qui circulent sur les liens ; chaque endpoint indique méthode, hôte, statut et ce qu'il répond.
   - **Code source** — nuage de packages dimensionnés à l'**échelle réelle** (nombre de classes
     décompilées) ; un clic ouvre le package sur GitHub.
   - **Implémentation** — cartes de commandes/scripts à copier pour rejouer les preuves.
4. **Historique APK** — bouton version : APK 1 (indexée) ⇄ APK 2 (à importer) + chargement
   du diff dès qu'une nouvelle version est ajoutée.

## Stack

Vite · TypeScript · Three.js · three-globe · CSS2DRenderer (labels 3D cliquables).
Aucune donnée dynamique : tout est dérivé statiquement des artefacts du dépôt
(specs, internals DLP, source décompilée). Aucun secret, aucun endpoint appelé en direct.

## Lancer en local

```bash
cd portal
npm install
npm run dev      # http://localhost:5173
npm run build    # bundle de production → dist/
npm run preview  # sert dist/
```

## Déploiement

GitHub Pages via `.github/workflows/portal-pages.yml` (build + deploy à chaque push
sur `main` touchant `portal/`). Activer une fois : **Settings → Pages → Source =
GitHub Actions**. `base` relatif, le site fonctionne en racine comme sous
`/<repo>/`.

## Langues

Interface et contenus en **français, anglais et espagnol**. Le bouton FR/EN/ES du HUD change
la langue ; le choix est gardé dans `localStorage` (`atlas-lang`).

- Textes d'interface : `src/i18n.ts` (un dictionnaire par langue, mêmes clés).
- Contenus des parcs : `src/data.ts` (français, référence), `src/data.en.ts` et `src/data.es.ts`
  (traductions de la prose uniquement : ids, chemins, hôtes, méthodes et chiffres identiques).
  Toute modification de `data.ts` doit être reportée dans les deux traductions.

## Données

Modèle dans `src/data.ts` : 8 destinations (DLP, TDR, WDW, DLR, HKDL, SHDR, Aulani, DCL),
leurs graphes d'architecture, endpoints, distribution de packages (comptes réels) et commandes.
