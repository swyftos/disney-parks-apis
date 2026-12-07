import * as THREE from "three";
import ThreeGlobe from "three-globe";
import { OrbitControls } from "three/examples/jsm/controls/OrbitControls.js";
import { CSS2DRenderer, CSS2DObject } from "three/examples/jsm/renderers/CSS2DRenderer.js";
import { parks as parksFr, REPO, type Park, type ViewId, type GraphNode, type NodeKind } from "./data";
import { parksEn } from "./data.en";
import { parksEs } from "./data.es";
import { UI, getLang, LANGS, type Lang } from "./i18n";
import earthNight from "./assets/earth-night.webp";
import earthDay from "./assets/earth-day.webp";
import "./styles.css";

/* ───────────────────────── language ───────────────────────── */
const lang: Lang = getLang();
const T = UI[lang];
const parks: Park[] = lang === "en" ? parksEn : lang === "es" ? parksEs : parksFr;
const views = T.views;
function setLang(l: Lang) { localStorage.setItem("atlas-lang", l); location.reload(); }

/* ───────────────────────── palette ───────────────────────── */
const KIND_COLORS: Record<NodeKind, string> = {
  client: "#1b6fa8",
  platform: "#2f86b8",
  service: "#36a6cf",
  sdk: "#7cc4e0",
  store: "#145f86",
  native: "#4ec4bd",
};
const STATUS_COLOR = { verified: "#0a8f6f", protected: "#b5761f", extracted: "#5b74a8" };
const STATUS_LABEL = { verified: T.statusVerified, protected: T.statusProtected, extracted: T.statusExtracted };

/* ───────────────────────── shell (HUD) ───────────────────────── */
const app = document.querySelector<HTMLDivElement>("#app")!;
app.innerHTML = `
  <div id="stage"></div>

  <header class="hud-top">
    <button class="brand" id="home" aria-label="${T.ariaHome}">
      <span class="brand-mark" aria-hidden="true"></span>
      <span><strong>ATLAS</strong><small>${T.tagline}</small></span>
    </button>
    <div class="hud-top-right">
      <span class="idx"><i></i> 8 ${T.destinations} · ~280 k ${T.classesWord}</span>
      <div class="langsw" id="langsw" role="group" aria-label="Language">
        ${LANGS.map((l) => `<button type="button" data-l="${l}"${l === lang ? ' aria-current="true"' : ""}>${l.toUpperCase()}</button>`).join("")}
      </div>
      <a class="ghost" id="repo-link" href="https://github.com/swyftos/disney-parks-apis" target="_blank" rel="noopener">GitHub ↗</a>
    </div>
  </header>

  <section class="hud-context" id="context" aria-hidden="true">
    <div class="ctx-id">
      <p class="ctx-country" id="ctx-country"></p>
      <h1 id="ctx-name"></h1>
      <code id="ctx-pkg"></code>
    </div>
    <div class="ctx-version">
      <button class="apk-badge" id="apk-badge" type="button" aria-label="${T.ariaVersions}">
        <span class="apk-line"><i id="apk-dot"></i><em id="apk-status"></em></span>
        <strong id="apk-ver"></strong>
        <small id="apk-note"></small>
      </button>
    </div>
    <nav class="ctx-tabs" id="tabs" aria-label="${T.ariaViews}"></nav>
    <button class="ctx-back" id="to-hub" type="button" aria-hidden="true">${T.menu}</button>
  </section>

  <aside class="hud-detail" id="detail" aria-hidden="true">
    <button class="detail-close" id="detail-close" aria-label="${T.close}">×</button>
    <div id="detail-body"></div>
  </aside>

  <p class="hud-hint" id="hint"><span aria-hidden="true">↔</span> ${T.hintOrbit}</p>

  <aside class="compare" id="compare" aria-hidden="true">
    <div class="compare-head">
      <div><p class="ctx-country">${T.apkHistory}</p><h2 id="compare-title">${T.versions}</h2></div>
      <button class="detail-close" id="compare-close" aria-label="${T.close}">×</button>
    </div>
    <div id="compare-body"></div>
  </aside>
`;

const stage = document.querySelector<HTMLDivElement>("#stage")!;
const ctx = document.querySelector<HTMLElement>("#context")!;
const detail = document.querySelector<HTMLElement>("#detail")!;
const detailBody = document.querySelector<HTMLDivElement>("#detail-body")!;
const tabsRoot = document.querySelector<HTMLElement>("#tabs")!;
const hint = document.querySelector<HTMLParagraphElement>("#hint")!;
const compare = document.querySelector<HTMLElement>("#compare")!;

/* ───────────────────────── renderers ───────────────────────── */
const scene = new THREE.Scene();
const camera = new THREE.PerspectiveCamera(42, 1, 0.1, 5000);
camera.position.set(0, 24, 300);

const renderer = new THREE.WebGLRenderer({ antialias: true, alpha: true, powerPreference: "high-performance" });
renderer.setPixelRatio(Math.min(window.devicePixelRatio, 1.5)); // cap DPR: big fps win on hi-dpi screens
renderer.outputColorSpace = THREE.SRGBColorSpace;
stage.appendChild(renderer.domElement);

const labelRenderer = new CSS2DRenderer();
labelRenderer.domElement.className = "label-layer";
stage.appendChild(labelRenderer.domElement);

const controls = new OrbitControls(camera, renderer.domElement);
controls.enableDamping = true;
controls.enablePan = false;
controls.minDistance = 150; // stay clear of the atmosphere shell so no band appears when zooming in
controls.maxDistance = 440;
controls.rotateSpeed = 0.6;
controls.autoRotateSpeed = 0.35;

// Night-Earth: fairly even light so city lights glow all around, plus a cool
// directional for gentle relief. Section nodes (emissive) read well under this too.
scene.add(new THREE.AmbientLight(0x9ec6ea, 1.5));
const key = new THREE.DirectionalLight(0xdcefff, 1.4);
key.position.set(-150, 120, 240);
scene.add(key);
const fill = new THREE.DirectionalLight(0x6fb8ea, 0.7);
fill.position.set(170, -50, -130);
scene.add(fill);

/* ───────────────────────── globe ───────────────────────── */
// animated arcs weaving the destinations together (sorted around the globe)
type Arc = { startLat: number; startLng: number; endLat: number; endLng: number };
const arcs: Arc[] = (() => {
  const byLng = [...parks].sort((a, b) => a.lng - b.lng);
  return byLng.map((p, i) => {
    const q = byLng[(i + 1) % byLng.length];
    return { startLat: p.lat, startLng: p.lng, endLat: q.lat, endLng: q.lng };
  });
})();

const globe = new ThreeGlobe({ animateIn: false });
// `as any` for three-globe's fluent config: its generics fight strict TS otherwise.
(globe as any)
  .showAtmosphere(true)
  .atmosphereColor("#7ec8ff")
  .atmosphereAltitude(0.16)
  // ripple rings pulsing under each destination
  .ringsData(parks)
  .ringLat((d: any) => d.lat)
  .ringLng((d: any) => d.lng)
  .ringColor((d: any) => {
    const c = new THREE.Color(d.accent);
    const r = (c.r * 255) | 0, g = (c.g * 255) | 0, b = (c.b * 255) | 0;
    return (t: number) => `rgba(${r},${g},${b},${1 - t})`;
  })
  .ringMaxRadius(3.6)
  .ringPropagationSpeed(1.3)
  .ringRepeatPeriod(1500)
  // glowing animated arcs between the parks
  .arcsData(arcs)
  .arcStartLat((d: any) => d.startLat)
  .arcStartLng((d: any) => d.startLng)
  .arcEndLat((d: any) => d.endLat)
  .arcEndLng((d: any) => d.endLng)
  .arcColor(() => ["rgba(150,220,255,0)", "rgba(150,220,255,0.6)", "rgba(150,220,255,0)"])
  .arcStroke(0.35)
  .arcDashLength(0.5)
  .arcDashGap(1.4)
  .arcDashAnimateTime(3400);
// Apple Maps-style day/night: realistic daytime Earth, glowing city lights at night,
// a soft warm terminator, all tracking the real sun position (time of day).
const texLoader = new THREE.TextureLoader();
const dayTex = texLoader.load(earthDay);
const nightTex = texLoader.load(earthNight);
dayTex.colorSpace = THREE.SRGBColorSpace;
nightTex.colorSpace = THREE.SRGBColorSpace;
// day/night driven by lat/lng vs the subsolar point, so the globe and the pins agree exactly.
let sunLat = 0, sunLng = 0; // subsolar point (radians), refreshed each frame
const uSunLat = { value: 0 };
const uSunLng = { value: 0 };
const globeMat = new THREE.ShaderMaterial({
  uniforms: { dayMap: { value: dayTex }, nightMap: { value: nightTex }, uSunLat, uSunLng },
  vertexShader: `
    varying vec2 vUv;
    void main() {
      vUv = uv;
      gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0);
    }`,
  fragmentShader: `
    uniform sampler2D dayMap;
    uniform sampler2D nightMap;
    uniform float uSunLat;
    uniform float uSunLng;
    varying vec2 vUv;
    void main() {
      float lng = radians(vUv.x * 360.0 - 180.0);
      float lat = radians(90.0 - vUv.y * 180.0);
      float cosZ = sin(lat) * sin(uSunLat) + cos(lat) * cos(uSunLat) * cos(lng - uSunLng);
      float day = smoothstep(-0.10, 0.12, cosZ);         // clear but soft terminator
      // bright, vivid daytime so it clearly contrasts the dark night side
      vec3 dayC = pow(texture2D(dayMap, vUv).rgb, vec3(0.8)) * 2.1;
      vec3 cities = texture2D(nightMap, vUv).rgb;
      // glowing warm city lights on a dark night side (kept dark so day/night read differently)
      vec3 nightC = cities * vec3(3.8, 3.2, 2.5) + vec3(0.015, 0.03, 0.07);
      vec3 col = mix(nightC, dayC, day);
      gl_FragColor = vec4(col, 1.0);
    }`,
});
(globe as any).globeMaterial(globeMat);
globe.rotation.y = -0.6;
const globeGroup = new THREE.Group();
globeGroup.add(globe);
scene.add(globeGroup);

// ── deep-space starfield background ──
const stars = (() => {
  const n = 1100;
  const pos = new Float32Array(n * 3);
  for (let i = 0; i < n; i++) {
    const r = 950 + Math.random() * 1500;
    const th = Math.random() * Math.PI * 2;
    const ph = Math.acos(2 * Math.random() - 1);
    pos[i * 3] = r * Math.sin(ph) * Math.cos(th);
    pos[i * 3 + 1] = r * Math.sin(ph) * Math.sin(th);
    pos[i * 3 + 2] = r * Math.cos(ph);
  }
  const g = new THREE.BufferGeometry();
  g.setAttribute("position", new THREE.BufferAttribute(pos, 3));
  const m = new THREE.PointsMaterial({ color: 0xbfe0ff, size: 2.1, sizeAttenuation: true, transparent: true, opacity: 0.85, depthWrite: false });
  const p = new THREE.Points(g, m);
  scene.add(p);
  return p;
})();

// Use three-globe's own projection so markers sit exactly on the map. alt is a fraction of the radius.
const geo = globe as unknown as { getCoords(lat: number, lng: number, alt?: number): { x: number; y: number; z: number } };
function latLng(lat: number, lng: number, alt = 0.01): THREE.Vector3 {
  const c = geo.getCoords(lat, lng, alt);
  return new THREE.Vector3(c.x, c.y, c.z);
}

// Subsolar point (declination + hour angle) → sunLat/sunLng, used identically by the
// globe shader and the pins so day/night always agrees.
function computeSun(d = new Date()): void {
  const rad = Math.PI / 180;
  const jd = d.getTime() / 86400000 + 2440587.5;
  const n = jd - 2451545.0;
  const Ldeg = (280.46 + 0.9856474 * n) % 360;
  const g = ((357.528 + 0.9856003 * n) % 360) * rad;
  const lambda = (Ldeg + 1.915 * Math.sin(g) + 0.02 * Math.sin(2 * g)) * rad;
  const eps = 23.439 * rad;
  const declDeg = Math.asin(Math.sin(eps) * Math.sin(lambda)) / rad;
  const utcH = d.getUTCHours() + d.getUTCMinutes() / 60 + d.getUTCSeconds() / 3600;
  sunLat = declDeg * rad;
  sunLng = -15 * (utcH - 12) * rad; // equation of time ignored (≤ ~4° drift)
}

const markerObjs: Array<{ label: CSS2DObject; park: Park; dir: THREE.Vector3 }> = [];
function buildMarkers() {
  parks.forEach((park) => {
    const el = document.createElement("button");
    // DCL shares Florida with WDW — push its chip below so the two don't collide.
    el.className = "marker" + (park.id === "dcl" ? " marker-below" : "");
    el.style.setProperty("--accent", park.accent);
    el.innerHTML = `<span class="marker-dot"></span><span class="marker-txt"><strong>${park.shortName}</strong><small>${park.country}</small><i class="marker-dn"></i></span>`;
    el.addEventListener("click", (e) => { e.stopPropagation(); focusMarker(park); });
    const label = new CSS2DObject(el);
    label.position.copy(latLng(park.lat, park.lng, 0.006)); // flush to the surface
    globe.add(label);
    markerObjs.push({ label, park, dir: latLng(park.lat, park.lng).normalize() });
  });
}

const _wp = new THREE.Vector3();
const DEG = Math.PI / 180;
const _camDir = new THREE.Vector3();
function updateMarkerOcclusion() {
  _camDir.copy(camera.position).normalize();
  for (const m of markerObjs) {
    m.label.getWorldPosition(_wp);
    m.label.visible = _wp.normalize().dot(_camDir) > 0.12;
    const pLat = m.park.lat * DEG, pLng = m.park.lng * DEG;
    const cosZ = Math.sin(pLat) * Math.sin(sunLat) + Math.cos(pLat) * Math.cos(sunLat) * Math.cos(pLng - sunLng);
    (m.label.element as HTMLElement).classList.toggle("is-night", cosZ < -0.04);
  }
}

/* ───────────────────────── world (hub + sections) ───────────────────────── */
const world = new THREE.Group();
scene.add(world);

type BuiltNode = { mesh: THREE.Mesh; node: GraphNode | null; pos: THREE.Vector3; base: number };
type BuiltEdge = { line: THREE.Line; from: string; to: string; curve: THREE.Curve<THREE.Vector3> };
let nodesById = new Map<string, BuiltNode>();
let edges: BuiltEdge[] = [];
let packets: Array<{ mesh: THREE.Mesh; curve: THREE.Curve<THREE.Vector3>; t: number; speed: number }> = [];
let pickables: THREE.Mesh[] = [];
let selectedId: string | null = null;
let hoverId: string | null = null;

function clearWorld() {
  world.traverse((o) => {
    if (o instanceof CSS2DObject) o.element.remove();
    const m = o as THREE.Mesh;
    if (m.geometry) m.geometry.dispose();
    const mat = (m as THREE.Mesh).material as THREE.Material | THREE.Material[] | undefined;
    if (Array.isArray(mat)) mat.forEach((x) => x.dispose());
    else if (mat) mat.dispose();
  });
  world.clear();
  nodesById = new Map();
  edges = [];
  packets = [];
  pickables = [];
  selectedId = null;
  hoverId = null;
}

function nodeMesh(color: string, r: number): THREE.Mesh {
  return new THREE.Mesh(
    new THREE.SphereGeometry(r, 28, 28),
    new THREE.MeshStandardMaterial({ color, emissive: color, emissiveIntensity: 0.4, roughness: 0.32, metalness: 0.12 })
  );
}

function labelObj(html: string, cls: string, onClick?: () => void, y = 0): CSS2DObject {
  const div = document.createElement("div");
  div.className = cls;
  div.innerHTML = html;
  if (onClick) {
    div.classList.add("clickable");
    div.addEventListener("click", (e) => { e.stopPropagation(); onClick(); });
  }
  const obj = new CSS2DObject(div);
  obj.position.y = y;
  return obj;
}

function edgeCurve(a: THREE.Vector3, b: THREE.Vector3): THREE.QuadraticBezierCurve3 {
  const mid = a.clone().add(b).multiplyScalar(0.5);
  const lift = b.clone().sub(a).length() * 0.16;
  mid.add(new THREE.Vector3(0, lift, lift * 0.4));
  return new THREE.QuadraticBezierCurve3(a, mid, b);
}

function addEdge(from: string, to: string, color: string, opacity: number): BuiltEdge | null {
  const a = nodesById.get(from), b = nodesById.get(to);
  if (!a || !b) return null;
  const curve = edgeCurve(a.pos, b.pos);
  const geo = new THREE.BufferGeometry().setFromPoints(curve.getPoints(26));
  const line = new THREE.Line(geo, new THREE.LineBasicMaterial({ color, transparent: true, opacity }));
  world.add(line);
  const e = { line, from, to, curve };
  edges.push(e);
  return e;
}

function placeNode(id: string, node: GraphNode | null, pos: THREE.Vector3, color: string, r: number, labelHtml: string, onClick?: () => void, labelClass = "node-lbl") {
  const mesh = nodeMesh(color, r);
  mesh.position.copy(pos);
  mesh.userData.id = id;
  world.add(mesh);
  pickables.push(mesh);
  mesh.add(labelObj(labelHtml, labelClass, onClick, r + 4));
  nodesById.set(id, { mesh, node, pos, base: 0.4 });
}

/* ───────────────────────── highlighting ───────────────────────── */
function applyHighlight() {
  const focus = selectedId ?? hoverId;
  nodesById.forEach((n, id) => {
    const mat = n.mesh.material as THREE.MeshStandardMaterial;
    const on = !focus || id === focus;
    mat.emissiveIntensity = id === focus ? 1.1 : on ? n.base : 0.12;
    const s = id === focus ? 1.35 : 1;
    n.mesh.scale.setScalar(THREE.MathUtils.lerp(n.mesh.scale.x, s, 1));
    const el = (n.mesh.children[0] as CSS2DObject | undefined)?.element as HTMLElement | undefined;
    if (el) el.classList.toggle("dim", !on);
  });
  edges.forEach((e) => {
    const mat = e.line.material as THREE.LineBasicMaterial;
    const linked = focus ? e.from === focus || e.to === focus : true;
    mat.opacity = focus ? (linked ? 0.9 : 0.06) : 0.34;
  });
}

/* ───────────────────────── detail panel ───────────────────────── */
const esc = (s: string) => s.replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;").replace(/"/g, "&quot;");
function openDetail(html: string) {
  detailBody.innerHTML = html;
  detail.setAttribute("aria-hidden", "false");
}
// delegated copy for command snippets rendered inside the detail panel
detailBody.addEventListener("click", async (e) => {
  const b = (e.target as HTMLElement).closest(".copy-btn") as HTMLElement | null;
  if (!b) return;
  e.stopPropagation();
  try { await navigator.clipboard.writeText(b.dataset.cmd ?? ""); } catch { /* clipboard blocked */ }
  const old = b.textContent; b.textContent = T.copied;
  setTimeout(() => { b.textContent = old; }, 1200);
});
function closeDetail() {
  detail.setAttribute("aria-hidden", "true");
  selectedId = null;
  applyHighlight();
}

function selectNode(id: string) {
  if (!currentPark) return;
  selectedId = id;
  applyHighlight();
  if (currentView === "architecture") {
    const n = currentPark.arch.nodes.find((x) => x.id === id);
    if (n) openDetail(`
      <p class="d-kind" style="--k:${KIND_COLORS[n.kind]}">${n.kind}</p>
      <h3>${n.label}</h3>
      <p class="d-text">${n.purpose ?? n.detail}</p>
      ${n.purpose ? `<p class="d-sub">${n.detail}</p>` : ""}
      ${n.resources?.length ? `<div class="d-res"><span class="d-res-h">${T.linkedResources}</span><ul>${n.resources.map((r) => `<li>${r}</li>`).join("")}</ul></div>` : ""}`);
  } else if (currentView === "apis") {
    const e = currentPark.endpoints[Number(id.split(":")[1])];
    if (e) openDetail(`
      <p class="d-kind" style="--k:${STATUS_COLOR[e.status]}">${e.group} · ${STATUS_LABEL[e.status]}</p>
      <h3><code>${e.method}</code> ${e.path}</h3>
      <p class="d-host">${e.host}</p>
      ${e.purpose ? `<p class="d-text">${e.purpose}</p>` : ""}
      ${e.how ? `<p class="d-field"><span class="d-field-h">${T.howCalled}</span>${e.how}</p>` : ""}
      <p class="d-field"><span class="d-field-h">${T.responds}</span>${e.responds}</p>`);
  } else if (currentView === "source") {
    const p = currentPark.source[Number(id.split(":")[1])];
    if (p) openDetail(`
      <p class="d-kind" style="--k:${currentPark.accent}">${p.count ? p.count.toLocaleString(lang === "en" ? "en-US" : lang === "es" ? "es-ES" : "fr-FR") + " " + T.classes : T.nativeModule}</p>
      <h3><code>${p.path}</code></h3>
      <p class="d-text">${p.detail ?? p.role}</p>
      ${p.detail ? `<p class="d-sub">${p.role}</p>` : ""}
      <a class="d-link" href="${currentPark.docs.find((d) => d.href.includes("/app/src/main/java"))?.href ?? `${REPO}/tree/main/parks/${currentPark.id}/app/src/main/java`}" target="_blank" rel="noopener">${T.openGithub}</a>`);
  } else if (currentView === "implementation") {
    if (id === "impl-core") { openImplCalls(currentPark); return; }
    if (id.startsWith("step:")) {
      const steps = currentPark.implementation ?? currentPark.commands.map((c) => ({ title: c.label, body: T.cmdReplay, command: c.command }));
      const s = steps[Number(id.split(":")[1])];
      if (s) openDetail(`
        <p class="d-kind" style="--k:${currentPark.accent}">${T.step} ${Number(id.split(":")[1]) + 1}</p>
        <h3>${s.title}</h3>
        <p class="d-text">${s.body}</p>
        ${s.command ? `<div class="d-cmd"><code>${esc(s.command)}</code><button type="button" class="copy-btn" data-cmd="${esc(s.command)}">${T.copy}</button></div>` : ""}`);
    } else if (id.startsWith("ext:") && currentPark.externalApis) {
      const x = currentPark.externalApis[Number(id.split(":")[1])];
      if (x) openDetail(`
        <p class="d-kind" style="--k:${KIND_COLORS.sdk}">${T.externalApi}${x.keyless === false ? " · " + T.keyRequired : ""}</p>
        <h3>${x.name}</h3>
        <p class="d-text">${x.purpose}</p>
        <p class="d-field"><span class="d-field-h">${T.usage}</span>${x.usage}</p>`);
    }
  }
}

/* ── "run the calls yourself" quickstart (Implémentation centre) ── */
function exampleCall(e: { method: string; host: string; path: string }): string {
  const host = e.host.replace(/\s*\(.*?\)\s*/g, "").trim();
  const url = /^https?:\/\//.test(e.path) ? e.path : `https://${host}${e.path.startsWith("/") ? "" : "/"}${e.path}`;
  const verb = e.method.split("/")[0].trim().toUpperCase();
  return verb === "GET"
    ? `curl -H 'Accept: application/json' \\\n  '${url}'`
    : `curl -X ${verb} -H 'Accept: application/json' \\\n  '${url}'`;
}
function openImplCalls(park: Park) {
  const pub = park.endpoints.filter((e) => e.status === "verified");
  const list = (pub.length ? pub : park.endpoints).slice(0, 4);
  const intro = pub.length
    ? T.callsIntroPublic.replace("{n}", String(pub.length))
    : T.callsIntroNone;
  const body = list.map((e) => `
    <div class="d-cmd"><span class="d-field-h">${e.method} · ${e.group}</span><code>${esc(exampleCall(e))}</code><button type="button" class="copy-btn" data-cmd="${esc(exampleCall(e))}">${T.copy}</button></div>`).join("");
  openDetail(`
    <p class="d-kind" style="--k:${park.accent}">${T.runCallsTitle}</p>
    <h3>${T.startCalls}</h3>
    <p class="d-text">${intro}</p>
    ${body}
    <p class="d-sub">${T.callsNote}</p>`);
}

/* ───────────────────────── builders ───────────────────────── */
function buildHub(park: Park) {
  clearWorld();
  const core = nodeMesh(park.accent, 13);
  core.userData.id = "core";
  world.add(core);
  pickables.push(core);
  core.add(labelObj(`<strong>${park.shortName}</strong><small>${park.version}</small>`, "hub-core-lbl", undefined, 20));
  nodesById.set("core", { mesh: core, node: null, pos: new THREE.Vector3(), base: 0.55 });

  const n = views.length;
  views.forEach((v, i) => {
    const k = i - (n - 1) / 2;
    const pos = new THREE.Vector3(78, -k * 36 - 15, k * 12);
    placeNode(
      "v:" + v.id, null, pos, KIND_COLORS.service, 7,
      `<span class="opt-no">${v.eyebrow}</span><strong>${v.label}</strong><small>${v.blurb}</small>`,
      () => enterSection(v.id), "opt-lbl"
    );
    addEdge("core", "v:" + v.id, park.accent, 0.5);
  });
  applyHighlight();
}

function buildArch(park: Park) {
  clearWorld();
  const layerOf: Record<NodeKind, number> = { client: 0, platform: 1, service: 2, store: 3, sdk: 3, native: 3 };
  const layerZ = [120, 25, -85, -195];
  const layerR = [0, 72, 128, 182];
  const groups: Record<number, GraphNode[]> = {};
  park.arch.nodes.forEach((n) => { (groups[layerOf[n.kind]] ??= []).push(n); });

  Object.entries(groups).forEach(([lk, list]) => {
    const l = Number(lk);
    list.forEach((n, i) => {
      const count = list.length;
      const ang = count === 1 ? -Math.PI / 2 : (i / count) * Math.PI * 2;
      const r = count === 1 ? 0 : layerR[l];
      const pos = new THREE.Vector3(Math.cos(ang) * r, Math.sin(ang) * r * 0.62, layerZ[l]);
      placeNode(n.id, n, pos, n.kind === "client" ? park.accent : KIND_COLORS[n.kind], n.kind === "client" ? 9 : 5.5,
        `<strong>${n.label}</strong>`, () => selectNode(n.id));
    });
  });
  park.arch.links.forEach((lk) => addEdge(lk.from, lk.to, "#5aa6cf", 0.34));
  applyHighlight();
}

function buildApis(park: Park) {
  clearWorld();
  const client = nodeMesh(park.accent, 10);
  client.userData.id = "client";
  world.add(client);
  pickables.push(client);
  client.add(labelObj(`<strong>${park.shortName}</strong><small>client</small>`, "node-lbl", undefined, 15));
  nodesById.set("client", { mesh: client, node: null, pos: new THREE.Vector3(), base: 0.5 });

  const n = park.endpoints.length;
  const spread = Math.min(1 + n / 16, 1.9); // widen the cloud when there are many endpoints
  park.endpoints.forEach((e, i) => {
    const ang = (i / n) * Math.PI * 2 + 0.45;
    const ring = i % 2 === 0 ? 1 : 0.68;      // two concentric shells so nodes don't pile up
    const R = 140 * ring * spread;
    const pos = new THREE.Vector3(
      Math.cos(ang) * R + 26,
      Math.sin(ang) * R * 0.56,
      Math.sin(ang * 2.3) * 56 * spread + (ring < 1 ? -24 : 24)
    );
    placeNode("ep:" + i, null, pos, STATUS_COLOR[e.status], 5,
      `<span class="ep-m">${e.method}</span><strong>${e.group}</strong><small>${e.path.length > 26 ? e.path.slice(0, 25) + "…" : e.path}</small>`,
      () => selectNode("ep:" + i));
    const edge = addEdge("client", "ep:" + i, STATUS_COLOR[e.status], 0.4);
    if (edge) {
      for (let k = 0; k < 2; k++) {
        const pk = new THREE.Mesh(
          new THREE.SphereGeometry(1.7, 10, 10),
          new THREE.MeshBasicMaterial({ color: STATUS_COLOR[e.status], transparent: true, opacity: 0.8, depthWrite: false })
        );
        world.add(pk);
        packets.push({ mesh: pk, curve: edge.curve, t: Math.random() * 0.5 + k * 0.5, speed: 0.0045 + Math.random() * 0.004 });
      }
    }
  });
  applyHighlight();
}

function buildSource(park: Park) {
  clearWorld();
  if (!park.source.length) {
    world.add(labelObj(`<strong>${T.sourceUnpublished}</strong><small>${T.sourceUnpublishedSub.replace("{short}", park.shortName)}</small>`, "empty-lbl"));
    return;
  }
  const core = nodeMesh(park.accent, 8);
  core.userData.id = "root";
  core.position.set(35, 0, 0);
  world.add(core);
  pickables.push(core);
  core.add(labelObj(`<strong>${views.find((v) => v.id === "source")?.label ?? "Code source"}</strong><small>${park.shortName}</small>`, "node-lbl", undefined, 12));
  nodesById.set("root", { mesh: core, node: null, pos: new THREE.Vector3(35, 0, 0), base: 0.5 });

  const max = Math.max(...park.source.map((s) => s.count));
  const n = park.source.length;
  park.source.forEach((p, i) => {
    // fibonacci-ish sphere distribution
    const y = 1 - (i / Math.max(n - 1, 1)) * 2;
    const rad = Math.sqrt(Math.max(0, 1 - y * y));
    const phi = i * 2.3999632;
    const dir = new THREE.Vector3(Math.cos(phi) * rad, y, Math.sin(phi) * rad);
    const pos = new THREE.Vector3(dir.x * 120 + 35, dir.y * 86, dir.z * 120);
    const size = 3 + (Math.log10(p.count + 1) / Math.log10(max + 1)) * 12;
    placeNode("pk:" + i, null, pos, KIND_COLORS.sdk, size,
      `<strong>${p.path.split("/").slice(-2).join("/")}</strong><small>${p.count ? p.count.toLocaleString("fr-FR") : "natif"}</small>`,
      () => selectNode("pk:" + i));
    addEdge("root", "pk:" + i, park.accent, 0.22);
  });
  applyHighlight();
}

function buildImpl(park: Park) {
  clearWorld();
  // Fall back to the old command list if a park has no rich guide yet.
  const steps: Array<{ title: string; body: string; command?: string }> =
    park.implementation ?? park.commands.map((c) => ({ title: c.label, body: T.cmdReplay, command: c.command }));
  const exts = park.externalApis ?? [];

  const core = nodeMesh(park.accent, 9);
  core.userData.id = "impl-core";
  world.add(core); pickables.push(core);
  core.add(labelObj(`<strong>${T.implementation}</strong><small>${T.implCoreSub.replace("{s}", String(steps.length)).replace("{e}", String(exts.length))}</small>`, "node-lbl", undefined, 14));
  nodesById.set("impl-core", { mesh: core, node: null, pos: new THREE.Vector3(), base: 0.5 });

  type Item = { id: string; color: string; html: string };
  const items: Item[] = [
    ...steps.map((s, i) => ({ id: "step:" + i, color: KIND_COLORS.service, html: `<span class="ep-m">${String(i + 1).padStart(2, "0")}</span><strong>${s.title}</strong>` })),
    ...exts.map((x, i) => ({ id: "ext:" + i, color: KIND_COLORS.sdk, html: `<strong>${x.name}</strong><small>${T.externalApi}</small>` })),
  ];
  const n = items.length;
  items.forEach((it, i) => {
    const ang = (i / Math.max(n, 1)) * Math.PI * 2 + 0.3;
    const pos = new THREE.Vector3(Math.cos(ang) * 135 + 24, Math.sin(ang) * 82, Math.sin(ang * 1.6) * 44);
    placeNode(it.id, null, pos, it.color, 5, it.html, () => selectNode(it.id));
    addEdge("impl-core", it.id, it.color, 0.32);
  });
  applyHighlight();
}

/* ───────────────────────── camera fly ───────────────────────── */
let tween: { fromP: THREE.Vector3; toP: THREE.Vector3; fromT: THREE.Vector3; toT: THREE.Vector3; t0: number; dur: number; done?: () => void } | null = null;
const ease = (x: number) => (x < 0.5 ? 4 * x * x * x : 1 - Math.pow(-2 * x + 2, 3) / 2);
function flyTo(p: THREE.Vector3, t: THREE.Vector3, dur = 1100, done?: () => void) {
  tween = { fromP: camera.position.clone(), toP: p, fromT: controls.target.clone(), toT: t, t0: performance.now(), dur, done };
  controls.enabled = false;
}

/* ── click a destination: spin it to the front, zoom in, pulse, then open the hub ── */
let spinTween: { from: number; to: number; t0: number; dur: number } | null = null;
const pulses: Array<{ mesh: THREE.Mesh; t0: number; dur: number }> = [];
function nearestAngle(from: number, to: number): number {
  let d = (to - from) % (Math.PI * 2);
  if (d > Math.PI) d -= Math.PI * 2;
  if (d < -Math.PI) d += Math.PI * 2;
  return from + d;
}
function pulseAt(pos: THREE.Vector3, color: string) {
  const ring = new THREE.Mesh(
    new THREE.SphereGeometry(2.4, 24, 24),
    new THREE.MeshBasicMaterial({ color, transparent: true, opacity: 0.6, depthWrite: false })
  );
  ring.position.copy(pos);
  globe.add(ring);
  pulses.push({ mesh: ring, t0: performance.now(), dur: 950 });
}
function focusMarker(park: Park) {
  if (state !== "globe") { selectPark(park); return; }
  controls.autoRotate = false;
  const pos = latLng(park.lat, park.lng);
  // rotate the globe so this point faces the camera (+Z), taking the shortest path
  spinTween = { from: globe.rotation.y, to: nearestAngle(globe.rotation.y, -Math.atan2(pos.x, pos.z)), t0: performance.now(), dur: 950 };
  pulseAt(pos, park.accent);
  const y = THREE.MathUtils.clamp(pos.y * 0.45, -42, 60);
  flyTo(new THREE.Vector3(0, y, 188), new THREE.Vector3(0, y * 0.5, 0), 950);
  window.setTimeout(() => selectPark(park), 990);
}

/* ───────────────────────── state machine ───────────────────────── */
let currentPark: Park | null = null;
let currentView: ViewId = "architecture";
type State = "globe" | "hub" | "section";
let state: State = "globe";

function renderTabs() {
  tabsRoot.innerHTML = views.map((v) =>
    `<button type="button" data-v="${v.id}" aria-selected="${v.id === currentView}"><span>${v.eyebrow}</span>${v.label}</button>`
  ).join("");
  tabsRoot.querySelectorAll<HTMLButtonElement>("button").forEach((b) =>
    b.addEventListener("click", () => enterSection(b.dataset.v as ViewId)));
}

function updateContext() {
  if (!currentPark) { ctx.setAttribute("aria-hidden", "true"); return; }
  const p = currentPark;
  ctx.setAttribute("aria-hidden", "false");
  (document.querySelector("#ctx-country") as HTMLElement).textContent = `${p.country} · ${p.stack}`;
  (document.querySelector("#ctx-name") as HTMLElement).textContent = p.name;
  (document.querySelector("#ctx-pkg") as HTMLElement).textContent = p.packageId;
  (document.querySelector("#apk-ver") as HTMLElement).textContent = "v" + p.version;
  (document.querySelector("#apk-status") as HTMLElement).textContent = p.status === "live" ? T.liveVerified : T.indexedVersion;
  (document.querySelector("#apk-note") as HTMLElement).textContent = p.apks[0]?.note ?? "";
  (document.querySelector("#apk-dot") as HTMLElement).style.background = p.status === "live" ? "#0a8f6f" : p.accent;
  ctx.style.setProperty("--accent", p.accent);
  (document.querySelector("#to-hub") as HTMLElement).setAttribute("aria-hidden", String(state !== "section"));
  tabsRoot.querySelectorAll<HTMLButtonElement>("button").forEach((b) =>
    b.setAttribute("aria-selected", String(b.dataset.v === currentView && state === "section")));
}

function selectPark(park: Park) {
  currentPark = park;
  state = "hub";
  globeGroup.visible = false;
  controls.autoRotate = true;
  buildHub(park);
  renderTabs();
  updateContext();
  closeDetail();
  hint.innerHTML = T.chooseView.replace("{name}", `<strong>${park.name}</strong>`);
  flyTo(new THREE.Vector3(0, 0, 215), new THREE.Vector3(0, 0, 0));
  history.replaceState(null, "", `#${park.id}`);
}

function enterSection(view: ViewId) {
  if (!currentPark) return;
  currentView = view;
  state = "section";
  controls.autoRotate = false;
  const p = currentPark;
  if (view === "architecture") { buildArch(p); flyTo(new THREE.Vector3(0, 25, 330), new THREE.Vector3(0, 0, -45)); }
  else if (view === "apis") { buildApis(p); const d = Math.min(300 + Math.max(0, p.endpoints.length - 12) * 7, 440); flyTo(new THREE.Vector3(0, 0, d), new THREE.Vector3(0, 0, 0)); }
  else if (view === "source") { buildSource(p); flyTo(new THREE.Vector3(0, 0, 340), new THREE.Vector3(0, 0, 0)); }
  else { buildImpl(p); flyTo(new THREE.Vector3(0, 0, 300), new THREE.Vector3(0, 0, 0)); }
  closeDetail();
  // Always leave documentation on screen when entering a world.
  if (view === "architecture" && p.howItWorks) {
    openDetail(`<p class="d-kind" style="--k:${p.accent}">${T.overview}</p><h3>${p.name}</h3><p class="d-text">${p.howItWorks}</p><p class="d-sub">${T.clickNode}</p>`);
  }
  if (view === "implementation") openImplCalls(p);
  updateContext();
  const v = views.find((x) => x.id === view)!;
  hint.innerHTML = `<strong>${v.label}</strong> — ${v.blurb}`;
  history.replaceState(null, "", `#${p.id}/${view}`);
}

function backToHub() {
  if (!currentPark) return;
  state = "hub";
  controls.autoRotate = true;
  buildHub(currentPark);
  updateContext();
  closeDetail();
  hint.innerHTML = T.chooseView.replace("{name}", `<strong>${currentPark.name}</strong>`);
  flyTo(new THREE.Vector3(0, 0, 215), new THREE.Vector3(0, 0, 0));
}

function backToGlobe() {
  state = "globe";
  currentPark = null;
  clearWorld();
  globeGroup.visible = true;
  controls.autoRotate = false;
  updateContext();
  detail.setAttribute("aria-hidden", "true");
  compare.setAttribute("aria-hidden", "true");
  hint.innerHTML = `<span aria-hidden="true">↔</span> ${T.rotateGlobe}`;
  flyTo(new THREE.Vector3(0, 24, 300), new THREE.Vector3(0, 0, 0));
  history.replaceState(null, "", location.pathname);
}

/* ───────────────────────── compare drawer ───────────────────────── */
function openCompare() {
  if (!currentPark) return;
  const p = currentPark;
  (document.querySelector("#compare-title") as HTMLElement).textContent = p.name;
  const diffs = p.diffs ?? [];
  const diffHtml = diffs
    .map(
      (d) => `
    <div class="ver-track">
      <div class="ver indexed" style="--accent:${p.accent}"><span>${T.apk1}</span><strong>v${esc(d.from)}</strong></div>
      <span class="ver-arrow">→</span>
      <div class="ver indexed" style="--accent:${p.accent}"><span>${T.apk2}</span><strong>v${esc(d.to)}</strong></div>
    </div>
    <p class="compare-summary">${esc(d.summary)}</p>
    <ul class="diff-highlights">${d.highlights.map((h) => `<li>${esc(h)}</li>`).join("")}</ul>
    <a class="diff-btn" href="${REPO}/blob/main/${d.report}" target="_blank" rel="noopener">${T.diffReport}</a>`,
    )
    .join("");
  (document.querySelector("#compare-body") as HTMLElement).innerHTML = diffs.length
    ? `<p class="compare-eyebrow">${T.versionChanges}</p>${diffHtml}`
    : `
    <div class="ver-track">
      <div class="ver indexed" style="--accent:${p.accent}">
        <span>${T.apk1}</span><strong>v${p.version}</strong><small>${p.apks[0]?.note ?? ""}</small>
      </div>
      <span class="ver-arrow">⇄</span>
      <div class="ver future"><span>${T.apk2}</span><strong>—</strong><small>${T.dropNext}</small></div>
    </div>
    <button class="diff-btn" disabled>${T.loadDiff}</button>
    <p class="compare-note">${T.compareNote}</p>`;
  compare.setAttribute("aria-hidden", "false");
}

/* ───────────────────────── interactions ───────────────────────── */
const ray = new THREE.Raycaster();
const ptr = new THREE.Vector2();
let pointerDown = false;
let dragged = false;
let lastPointerTs = 0; // pause the idle globe spin while the user is interacting

renderer.domElement.addEventListener("pointerdown", () => { pointerDown = true; dragged = false; });
renderer.domElement.addEventListener("pointermove", (e) => {
  lastPointerTs = performance.now();
  if (pointerDown) dragged = true;
  const r = stage.getBoundingClientRect();
  ptr.set(((e.clientX - r.left) / r.width) * 2 - 1, -((e.clientY - r.top) / r.height) * 2 + 1);
  if (state === "globe") return;
  ray.setFromCamera(ptr, camera);
  const hit = ray.intersectObjects(pickables, false)[0];
  const id = hit ? (hit.object.userData.id as string) : null;
  if (id !== hoverId) { hoverId = id; applyHighlight(); stage.style.cursor = id ? "pointer" : "grab"; }
});
window.addEventListener("pointerup", () => { pointerDown = false; });
renderer.domElement.addEventListener("click", () => {
  if (dragged || state === "globe") return;
  ray.setFromCamera(ptr, camera);
  const hit = ray.intersectObjects(pickables, false)[0];
  if (!hit) return;
  const id = hit.object.userData.id as string;
  if (state === "hub" && id.startsWith("v:")) enterSection(id.slice(2) as ViewId);
  else if (state === "section") selectNode(id);
});

document.querySelectorAll<HTMLButtonElement>("#langsw button").forEach((b) =>
  b.addEventListener("click", () => setLang(b.dataset.l as Lang)));
document.querySelector("#home")!.addEventListener("click", backToGlobe);
document.querySelector("#to-hub")!.addEventListener("click", backToHub);
document.querySelector("#detail-close")!.addEventListener("click", closeDetail);
document.querySelector("#apk-badge")!.addEventListener("click", openCompare);
document.querySelector("#compare-close")!.addEventListener("click", () => compare.setAttribute("aria-hidden", "true"));
window.addEventListener("keydown", (e) => {
  if (e.key !== "Escape") return;
  if (compare.getAttribute("aria-hidden") === "false") compare.setAttribute("aria-hidden", "true");
  else if (detail.getAttribute("aria-hidden") === "false") closeDetail();
  else if (state === "section") backToHub();
  else if (state === "hub") backToGlobe();
});

/* ───────────────────────── loop ───────────────────────── */
function resize() {
  const w = stage.clientWidth, h = stage.clientHeight;
  camera.aspect = w / Math.max(h, 1);
  camera.updateProjectionMatrix();
  renderer.setSize(w, h);
  labelRenderer.setSize(w, h);
}
window.addEventListener("resize", resize);

let sunTick = 0;
function animate() {
  requestAnimationFrame(animate);
  const now = performance.now();
  stars.rotation.y += 0.00015;
  // refresh the solar terminator ~twice a second (it moves slowly)
  if (now - sunTick > 500) { computeSun(); uSunLat.value = sunLat; uSunLng.value = sunLng; sunTick = now; }
  if (tween) {
    const k = Math.min((performance.now() - tween.t0) / tween.dur, 1);
    const e = ease(k);
    camera.position.lerpVectors(tween.fromP, tween.toP, e);
    controls.target.lerpVectors(tween.fromT, tween.toT, e);
    camera.lookAt(controls.target);
    if (k >= 1) { tween = null; controls.enabled = true; }
  } else {
    // idle drift only; pauses the moment the pointer moves so markers are easy to click
    if (state === "globe" && !pointerDown && !spinTween && performance.now() - lastPointerTs > 1600) globe.rotation.y += 0.0006;
    controls.update();
  }
  if (spinTween) {
    const k = Math.min((performance.now() - spinTween.t0) / spinTween.dur, 1);
    globe.rotation.y = THREE.MathUtils.lerp(spinTween.from, spinTween.to, ease(k));
    if (k >= 1) spinTween = null;
  }
  for (let i = pulses.length - 1; i >= 0; i--) {
    const pz = pulses[i];
    const k = Math.min((performance.now() - pz.t0) / pz.dur, 1);
    pz.mesh.scale.setScalar(THREE.MathUtils.lerp(1, 7, ease(k)));
    (pz.mesh.material as THREE.MeshBasicMaterial).opacity = 0.6 * (1 - k);
    if (k >= 1) {
      globe.remove(pz.mesh);
      pz.mesh.geometry.dispose();
      (pz.mesh.material as THREE.Material).dispose();
      pulses.splice(i, 1);
    }
  }
  if (globeGroup.visible) updateMarkerOcclusion();
  // gentle idle life on hub/section nodes (breathing bob)
  if (state !== "globe") {
    nodesById.forEach((nd) => {
      nd.mesh.position.y = nd.pos.y + Math.sin(now * 0.0016 + nd.pos.x * 0.06 + nd.pos.z * 0.05) * 2.2;
    });
  }
  for (const p of packets) {
    p.t = (p.t + p.speed) % 1;
    p.mesh.position.copy(p.curve.getPoint(p.t));
    (p.mesh.material as THREE.MeshBasicMaterial).opacity = 0.3 + 0.7 * Math.sin(p.t * Math.PI);
  }
  renderer.render(scene, camera);
  labelRenderer.render(scene, camera);
}

/* ───────────────────────── init ───────────────────────── */
computeSun(); uSunLat.value = sunLat; uSunLng.value = sunLng;
// Orient the globe so the daylit side (and the terminator) face the viewer on load,
// instead of landing on whatever hemisphere is currently in night.
{
  const sp = latLng(sunLat / DEG, sunLng / DEG);
  // put the subsolar point at a limb so the terminator runs down the middle:
  // one half clearly day, the other clearly night, in a single view.
  globe.rotation.y = -Math.atan2(sp.x, sp.z) - Math.PI / 2;
}
buildMarkers();
resize();
animate();

function routeFromHash() {
  const parts = location.hash.replace(/^#/, "").split("/");
  const hp = parks.find((p) => p.id === parts[0]);
  if (!hp) { if (state !== "globe") backToGlobe(); return; }
  if (!currentPark || currentPark.id !== hp.id) selectPark(hp);
  const hv = views.find((v) => v.id === parts[1]);
  if (hv) enterSection(hv.id);
  else if (state === "section") backToHub();
}
// Deep links + browser back/forward (internal moves use replaceState, which doesn't fire this).
window.addEventListener("hashchange", routeFromHash);
routeFromHash();
