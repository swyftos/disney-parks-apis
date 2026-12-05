import type { ViewId } from "./data";

export type Lang = "fr" | "en" | "es";
export const LANGS: Lang[] = ["fr", "en", "es"];

export type ViewDef = { id: ViewId; label: string; eyebrow: string; blurb: string };

export type Dict = {
  tagline: string;
  destinations: string;
  classesWord: string;
  apkHistory: string;
  versions: string;
  hintOrbit: string;
  hintGlobe: string;
  menu: string;
  liveVerified: string;
  indexedVersion: string;
  linkedResources: string;
  howCalled: string;
  responds: string;
  usage: string;
  externalApi: string;
  keyRequired: string;
  step: string;
  classes: string;
  nativeModule: string;
  openGithub: string;
  statusVerified: string;
  statusProtected: string;
  statusExtracted: string;
  runCallsTitle: string;
  startCalls: string;
  callsIntroPublic: string; // uses {n}
  callsIntroNone: string;
  callsNote: string;
  overview: string;
  clickNode: string;
  sourceUnpublished: string;
  sourceUnpublishedSub: string; // uses {short}
  implementation: string;
  implCoreSub: string; // uses {s} and {e}
  chooseView: string; // uses {name}
  rotateGlobe: string;
  copy: string;
  copied: string;
  apk1: string;
  apk2: string;
  dropNext: string;
  loadDiff: string;
  compareNote: string;
  versionChanges: string;
  diffReport: string;
  ariaHome: string;
  ariaVersions: string;
  ariaViews: string;
  close: string;
  cmdReplay: string;
  views: ViewDef[];
};

export const UI: Record<Lang, Dict> = {
  fr: {
    tagline: "Disney Parks · reverse engineering 3D",
    destinations: "destinations",
    classesWord: "classes",
    apkHistory: "Historique APK",
    versions: "Versions",
    hintOrbit: "Glissez pour orbiter · molette pour zoomer · cliquez un nœud",
    hintGlobe: "Faites tourner le globe · cliquez une destination",
    menu: "↶ Menu",
    liveVerified: "Vérifié en direct",
    indexedVersion: "Version indexée",
    linkedResources: "Ressources liées",
    howCalled: "Comment c'est appelé",
    responds: "Répond",
    usage: "Utilisation",
    externalApi: "API externe",
    keyRequired: "clé requise",
    step: "Étape",
    classes: "classes",
    nativeModule: "module natif",
    openGithub: "Ouvrir sur GitHub ↗",
    statusVerified: "Vérifié",
    statusProtected: "Protégé",
    statusExtracted: "Extrait",
    runCallsTitle: "Faire les appels soi-même",
    startCalls: "Appels de démarrage",
    callsIntroPublic: "{n} endpoint(s) répondent <strong>sans compte</strong>. Exemples d'appels à rejouer tels quels :",
    callsIntroNone: "Pas d'endpoint anonyme ici — ces appels exigent une session ou une signature du parc. Forme des requêtes :",
    callsNote: "Les routes « protégées » exigent votre propre jeton OneID (ou la signature du parc) — aucun secret n'est fourni ici. Les étapes autour détaillent la marche à suivre.",
    overview: "Vue d'ensemble",
    clickNode: "Cliquez un nœud pour le détail de chaque service.",
    sourceUnpublished: "Source non publiée",
    sourceUnpublishedSub: "{short} est vérifié en direct — voir la spec et les clients",
    implementation: "Implémentation",
    implCoreSub: "{s} étapes · {e} API externes",
    chooseView: "Choisissez une vue · 4 mondes 3D pour {name}",
    rotateGlobe: "Faites tourner le globe · cliquez une destination",
    copy: "Copier",
    copied: "Copié ✓",
    apk1: "APK 1 · INDEXÉE",
    apk2: "APK 2 · À IMPORTER",
    dropNext: "Déposez la prochaine version",
    loadDiff: "Charger le diff (classes · routes · contrats)",
    compareNote: "Une seule version est indexée pour l'instant. Dès qu'une nouvelle sera ajoutée, ce panneau affichera les différences de classes, d'endpoints et d'assets entre les deux APK.",
    versionChanges: "Changements entre versions",
    diffReport: "Voir le rapport de diff",
    ariaHome: "Revenir au globe",
    ariaVersions: "Historique et comparaison des versions",
    ariaViews: "Vues du parc",
    close: "Fermer",
    cmdReplay: "Commande à rejouer dans le dépôt.",
    views: [
      { id: "architecture", label: "Fonctionnement", eyebrow: "01", blurb: "La carte vivante de l'app : chaque service relié aux autres." },
      { id: "apis", label: "API internes", eyebrow: "02", blurb: "Comment les endpoints communiquent et ce qu'ils répondent." },
      { id: "source", label: "Code source", eyebrow: "03", blurb: "Le code décompilé exploré par packages, à l'échelle réelle." },
      { id: "implementation", label: "Implémentation", eyebrow: "04", blurb: "Rejouer les preuves chez soi : scripts et clients." },
    ],
  },
  en: {
    tagline: "Disney Parks · 3D reverse engineering",
    destinations: "destinations",
    classesWord: "classes",
    apkHistory: "APK history",
    versions: "Versions",
    hintOrbit: "Drag to orbit · scroll to zoom · click a node",
    hintGlobe: "Spin the globe · click a destination",
    menu: "↶ Menu",
    liveVerified: "Live-verified",
    indexedVersion: "Indexed version",
    linkedResources: "Linked resources",
    howCalled: "How it's called",
    responds: "Responds",
    usage: "Usage",
    externalApi: "External API",
    keyRequired: "key required",
    step: "Step",
    classes: "classes",
    nativeModule: "native module",
    openGithub: "Open on GitHub ↗",
    statusVerified: "Verified",
    statusProtected: "Protected",
    statusExtracted: "Extracted",
    runCallsTitle: "Make the calls yourself",
    startCalls: "Starter calls",
    callsIntroPublic: "{n} endpoint(s) respond <strong>without an account</strong>. Example calls to replay as-is:",
    callsIntroNone: "No anonymous endpoint here — these calls need a session or the park's signature. Form requests:",
    callsNote: "The « protected » routes need your own OneID token (or the park's signature) — no secret is provided here. The surrounding steps spell out how to proceed.",
    overview: "Overview",
    clickNode: "Click a node for each service's detail.",
    sourceUnpublished: "Source not published",
    sourceUnpublishedSub: "{short} is live-verified — see the spec and the clients",
    implementation: "Implementation",
    implCoreSub: "{s} steps · {e} external APIs",
    chooseView: "Choose a view · 4 3D worlds for {name}",
    rotateGlobe: "Spin the globe · click a destination",
    copy: "Copy",
    copied: "Copied ✓",
    apk1: "APK 1 · INDEXED",
    apk2: "APK 2 · TO IMPORT",
    dropNext: "Drop the next version",
    loadDiff: "Load the diff (classes · routes · contracts)",
    compareNote: "Only one version is indexed for now. As soon as a new one is added, this panel will show the differences in classes, endpoints and assets between the two APKs.",
    versionChanges: "Changes between versions",
    diffReport: "View the diff report",
    ariaHome: "Back to the globe",
    ariaVersions: "Version history and comparison",
    ariaViews: "Park views",
    close: "Close",
    cmdReplay: "Command to replay in the repository.",
    views: [
      { id: "architecture", label: "How it works", eyebrow: "01", blurb: "The app's living map: every service wired to the others." },
      { id: "apis", label: "Internal APIs", eyebrow: "02", blurb: "How the endpoints talk and what they respond." },
      { id: "source", label: "Source code", eyebrow: "03", blurb: "The decompiled code explored by package, at real scale." },
      { id: "implementation", label: "Implementation", eyebrow: "04", blurb: "Replay the evidence at home: scripts and clients." },
    ],
  },
  es: {
    tagline: "Disney Parks · ingeniería inversa 3D",
    destinations: "destinos",
    classesWord: "clases",
    apkHistory: "Historial APK",
    versions: "Versiones",
    hintOrbit: "Arrastra para orbitar · rueda para zoom · haz clic en un nodo",
    hintGlobe: "Gira el globo · haz clic en un destino",
    menu: "↶ Menú",
    liveVerified: "Verificado en directo",
    indexedVersion: "Versión indexada",
    linkedResources: "Recursos vinculados",
    howCalled: "Cómo se llama",
    responds: "Responde",
    usage: "Uso",
    externalApi: "API externa",
    keyRequired: "clave requerida",
    step: "Paso",
    classes: "clases",
    nativeModule: "módulo nativo",
    openGithub: "Abrir en GitHub ↗",
    statusVerified: "Verificado",
    statusProtected: "Protegido",
    statusExtracted: "Extraído",
    runCallsTitle: "Haz las llamadas tú mismo",
    startCalls: "Llamadas de inicio",
    callsIntroPublic: "{n} endpoint(s) responden <strong>sin cuenta</strong>. Ejemplos de llamadas para reproducir tal cual:",
    callsIntroNone: "Aquí no hay endpoint anónimo — estas llamadas requieren una sesión o la firma del parque. Forma peticiones:",
    callsNote: "Las rutas « protegidas » requieren tu propio token OneID (o la firma del parque) — aquí no se proporciona ningún secreto. Los pasos de alrededor detallan cómo proceder.",
    overview: "Visión general",
    clickNode: "Haz clic en un nodo para el detalle de cada servicio.",
    sourceUnpublished: "Fuente no publicada",
    sourceUnpublishedSub: "{short} está verificado en directo — ver la spec y los clientes",
    implementation: "Implementación",
    implCoreSub: "{s} pasos · {e} API externas",
    chooseView: "Elige una vista · 4 mundos 3D para {name}",
    rotateGlobe: "Gira el globo · haz clic en un destino",
    copy: "Copiar",
    copied: "Copiado ✓",
    apk1: "APK 1 · INDEXADA",
    apk2: "APK 2 · POR IMPORTAR",
    dropNext: "Suelta la próxima versión",
    loadDiff: "Cargar el diff (clases · rutas · contratos)",
    compareNote: "Por ahora solo hay una versión indexada. En cuanto se añada una nueva, este panel mostrará las diferencias de clases, endpoints y assets entre los dos APK.",
    versionChanges: "Cambios entre versiones",
    diffReport: "Ver el informe de diff",
    ariaHome: "Volver al globo",
    ariaVersions: "Historial y comparación de versiones",
    ariaViews: "Vistas del parque",
    close: "Cerrar",
    cmdReplay: "Comando para reproducir en el repositorio.",
    views: [
      { id: "architecture", label: "Funcionamiento", eyebrow: "01", blurb: "El mapa vivo de la app: cada servicio conectado a los demás." },
      { id: "apis", label: "API internas", eyebrow: "02", blurb: "Cómo se comunican los endpoints y qué responden." },
      { id: "source", label: "Código fuente", eyebrow: "03", blurb: "El código decompilado explorado por paquetes, a escala real." },
      { id: "implementation", label: "Implementación", eyebrow: "04", blurb: "Reproduce las pruebas en casa: scripts y clientes." },
    ],
  },
};

export function getLang(): Lang {
  const stored = (typeof localStorage !== "undefined" && localStorage.getItem("atlas-lang")) as Lang | null;
  if (stored && LANGS.includes(stored)) return stored;
  const nav = (typeof navigator !== "undefined" ? navigator.language : "fr").slice(0, 2);
  return (LANGS as string[]).includes(nav) ? (nav as Lang) : "fr";
}
