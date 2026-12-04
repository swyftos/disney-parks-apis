"""Compare deux exports décompilés d'une même app (ancienne et nouvelle version).

Entrées : deux dossiers d'export au format du dépôt (`<export>/src/main/java`, et si
présent `<export>/src/main/resources/raw_apk`).
Sorties :
  - un rapport Markdown  parks/<parc>/diffs/<ancienne>_to_<nouvelle>.md
  - un résumé JSON       parks/<parc>/diffs/<ancienne>_to_<nouvelle>.json
  - (option --portal) l'entrée correspondante dans portal/src/diffs.ts

Ce qui est comparé : fichiers Java (par paquet, contenu normalisé), routes Retrofit,
hôtes cités dans le code, permissions et composants Android (manifeste), ressources.
Le rapport ne cite jamais de valeur de chaîne littérale : seulement des chemins, des
routes, des noms d'hôtes, de permissions et de classes.

Exemple :
    python tools/apk_diff.py --park dlp --from 7.16 --to 7.17.2 \
        --old parks/dlp/app-7.16 --new parks/dlp/app --out parks/dlp/diffs --portal portal/src/diffs.ts
"""

from __future__ import annotations

import argparse
import hashlib
import json
import os
import re
import sys
from collections import Counter, defaultdict
from datetime import datetime, timezone
from pathlib import Path

ROUTE_RE = re.compile(r'@(GET|POST|PUT|DELETE|PATCH|HEAD|OPTIONS)\(\s*(?:value\s*=\s*)?"([^"]*)"')
HTTP_RE = re.compile(r'@HTTP\([^)]*method\s*=\s*"([A-Z]+)"[^)]*path\s*=\s*"([^"]*)"')
HOST_RE = re.compile(r'"https?://([A-Za-z0-9-]+(?:\.[A-Za-z0-9-]+)+)(?::\d+)?(?:[/"?])')
PERM_RE = re.compile(r"(?:android|com\.[a-z0-9_.]+)\.permission\.[A-Z0-9_]+")
COMP_RE = re.compile(r"\b[a-z][a-z0-9_]*(?:\.[A-Za-z0-9_$]+){1,12}(?:Activity|Service|Receiver|Provider)\b")
JADX_PREFIX = re.compile(r"^p\d{3}(?=.)")
COMMENT_LINE = re.compile(r"^\s*(/\*.*?\*/|//.*)\s*$")
SKIP_RES = {"resources.arsc", "index.android.bundle"}
LIST_MAX = 60


def norm_rel(rel: str) -> str:
    return "/".join(JADX_PREFIX.sub("", seg) for seg in rel.replace("\\", "/").split("/"))


def norm_content(text: str) -> str:
    out = []
    for line in text.replace("\r\n", "\n").split("\n"):
        if COMMENT_LINE.match(line):
            continue
        line = re.sub(r"\bp\d{3}(?=[A-Za-z_])", "", line)
        line = " ".join(line.split())
        if line:
            out.append(line)
    return "\n".join(out)


def is_obfuscated(rel: str) -> bool:
    segs = rel.split("/")[:-1]
    if not segs or segs[0] == "defpackage":
        return True
    return len(segs[0]) <= 2 or any(len(s) <= 2 and not s.isalpha() for s in segs[:2])


def pkg_key(rel: str) -> str:
    segs = rel.split("/")[:-1]
    depth = 3 if segs and segs[0] in ("com", "org", "jp", "fr", "io", "net", "expo", "androidx") else 2
    return "/".join(segs[:depth]) or "(racine)"


def scan_java(root: Path) -> dict:
    files, routes, hosts = {}, set(), set()
    if not root.is_dir():
        sys.exit(f"Dossier Java introuvable : {root}")
    for dp, _, fn in os.walk(root):
        for f in fn:
            if not f.endswith(".java"):
                continue
            p = Path(dp, f)
            text = p.read_text(encoding="utf-8", errors="ignore")
            rel = norm_rel(str(p.relative_to(root)))
            files[rel] = hashlib.sha1(norm_content(text).encode("utf-8", "ignore")).hexdigest()
            for m in ROUTE_RE.finditer(text):
                routes.add((m.group(1), m.group(2)))
            for m in HTTP_RE.finditer(text):
                routes.add((m.group(1), m.group(2)))
            for m in HOST_RE.finditer(text):
                hosts.add(m.group(1).lower())
    return {"files": files, "routes": routes, "hosts": hosts}


def scan_resources(root: Path) -> dict | None:
    if not root.is_dir():
        return None
    files, perms, comps = {}, set(), set()
    for dp, _, fn in os.walk(root):
        for f in fn:
            if f in SKIP_RES:
                continue
            p = Path(dp, f)
            rel = str(p.relative_to(root)).replace("\\", "/")
            data = p.read_bytes()
            files[rel] = hashlib.sha1(data).hexdigest()
            if f == "AndroidManifest.xml":
                for enc in ("utf-16-le", "latin-1"):
                    txt = data.decode(enc, "ignore")
                    perms.update(PERM_RE.findall(txt))
                    comps.update(COMP_RE.findall(txt))
    return {"files": files, "perms": perms, "comps": comps}


def set_diff(old: set, new: set) -> tuple[list, list]:
    return sorted(new - old), sorted(old - new)


def main() -> int:
    ap = argparse.ArgumentParser(description="Diff entre deux exports décompilés d'une app.")
    ap.add_argument("--park", required=True)
    ap.add_argument("--from", dest="v_from", required=True, help="ancienne version, ex. 7.16")
    ap.add_argument("--to", dest="v_to", required=True, help="nouvelle version, ex. 7.17.2")
    ap.add_argument("--old", required=True, type=Path, help="export de l'ancienne version")
    ap.add_argument("--new", required=True, type=Path, help="export de la nouvelle version")
    ap.add_argument("--out", required=True, type=Path, help="dossier de sortie (parks/<parc>/diffs)")
    ap.add_argument("--portal", type=Path, help="portal/src/diffs.ts à mettre à jour")
    ap.add_argument("--note", default="", help="remarque ajoutée en tête du rapport")
    args = ap.parse_args()
    if hasattr(sys.stdout, "reconfigure"):
        sys.stdout.reconfigure(encoding="utf-8", errors="replace")

    old_j, new_j = scan_java(args.old / "src/main/java"), scan_java(args.new / "src/main/java")
    old_r, new_r = scan_resources(args.old / "src/main/resources/raw_apk"), scan_resources(args.new / "src/main/resources/raw_apk")

    of, nf = old_j["files"], new_j["files"]
    added = sorted(set(nf) - set(of))
    removed = sorted(set(of) - set(nf))
    modified = sorted(k for k in set(nf) & set(of) if nf[k] != of[k])
    unchanged = len(set(nf) & set(of)) - len(modified)

    pk = defaultdict(Counter)
    obf = Counter()
    for kind, lst in (("added", added), ("removed", removed), ("modified", modified)):
        for rel in lst:
            if is_obfuscated(rel):
                obf[kind] += 1
            else:
                pk[pkg_key(rel)][kind] += 1
    packages = sorted(({"pkg": k, **{x: c[x] for x in ("added", "removed", "modified")}} for k, c in pk.items()),
                      key=lambda d: -(d["added"] + d["removed"] + d["modified"]))

    r_add, r_rem = set_diff(old_j["routes"], new_j["routes"])
    h_add, h_rem = set_diff(old_j["hosts"], new_j["hosts"])
    res = None
    if old_r and new_r:
        ofr, nfr = old_r["files"], new_r["files"]
        res_add = sorted(set(nfr) - set(ofr)); res_rem = sorted(set(ofr) - set(nfr))
        res_mod = sorted(k for k in set(nfr) & set(ofr) if nfr[k] != ofr[k])
        p_add, p_rem = set_diff(old_r["perms"], new_r["perms"])
        c_add, c_rem = set_diff(old_r["comps"], new_r["comps"])
        res = {"added": len(res_add), "removed": len(res_rem), "modified": len(res_mod),
               "assets": {"added": [f for f in res_add if "/assets/" in f][:LIST_MAX],
                          "removed": [f for f in res_rem if "/assets/" in f][:LIST_MAX],
                          "modified": [f for f in res_mod if "/assets/" in f][:LIST_MAX]},
               "permissions": {"added": p_add, "removed": p_rem},
               "components": {"added": c_add[:LIST_MAX], "removed": c_rem[:LIST_MAX], "addedTotal": len(c_add), "removedTotal": len(c_rem)}}

    summary = {
        "park": args.park, "from": args.v_from, "to": args.v_to,
        "generated": datetime.now(timezone.utc).strftime("%Y-%m-%d"),
        "report": f"parks/{args.park}/diffs/{args.v_from}_to_{args.v_to}.md",
        "note": args.note,
        "java": {"added": len(added), "removed": len(removed), "modified": len(modified), "unchanged": unchanged,
                 "oldTotal": len(of), "newTotal": len(nf), "obfuscated": dict(obf)},
        "packages": packages[:25],
        "routes": {"added": [{"method": m, "path": p} for m, p in r_add], "removed": [{"method": m, "path": p} for m, p in r_rem],
                   "oldTotal": len(old_j["routes"]), "newTotal": len(new_j["routes"])},
        "hosts": {"added": h_add, "removed": h_rem},
        "resources": res,
    }

    args.out.mkdir(parents=True, exist_ok=True)
    stem = f"{args.v_from}_to_{args.v_to}"  # noms explicites : with_suffix casserait une version comme 3.12.6
    (args.out / (stem + ".json")).write_text(json.dumps(summary, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    (args.out / (stem + ".md")).write_text(render_md(summary, added, removed), encoding="utf-8")
    print(f"Rapport : {args.out / (stem + '.md')}")
    print(f"Java : +{len(added)} −{len(removed)} ~{len(modified)} | routes : +{len(r_add)} −{len(r_rem)} | hôtes : +{len(h_add)} −{len(h_rem)}")

    if args.portal:
        update_portal(args.portal, summary)
        print(f"Portail : {args.portal}")
    return 0


def render_md(s: dict, added: list, removed: list) -> str:
    j, r, h, res = s["java"], s["routes"], s["hosts"], s["resources"]
    L = [f"# Diff {s['park'].upper()} : {s['from']} → {s['to']}", "",
         f"> Généré le {s['generated']} par [`tools/apk_diff.py`](../../../tools/apk_diff.py) à partir des deux exports décompilés.",
         "> Les fichiers Java sont comparés après normalisation (commentaires JADX et préfixes `pNNN` retirés, espaces ignorés).",
         "> Les classes obfusquées par R8 changent de nom d'une version à l'autre : elles sont comptées à part et ne sont pas détaillées.",
         "> Aucune valeur de chaîne littérale n'est reproduite.", ""]
    if s["note"]:
        L += [f"> ⚠️ {s['note']}", ""]
    L += ["## Résumé", "", "| | Ajoutés | Supprimés | Modifiés |", "| --- | ---: | ---: | ---: |",
          f"| Fichiers Java ({j['oldTotal']} → {j['newTotal']}) | {j['added']} | {j['removed']} | {j['modified']} |",
          f"| dont obfusqués | {j['obfuscated'].get('added', 0)} | {j['obfuscated'].get('removed', 0)} | {j['obfuscated'].get('modified', 0)} |",
          f"| Routes Retrofit ({r['oldTotal']} → {r['newTotal']}) | {len(r['added'])} | {len(r['removed'])} | — |",
          f"| Hôtes cités dans le code | {len(h['added'])} | {len(h['removed'])} | — |"]
    if res:
        L += [f"| Ressources (hors `resources.arsc` et bundle) | {res['added']} | {res['removed']} | {res['modified']} |",
              f"| Permissions | {len(res['permissions']['added'])} | {len(res['permissions']['removed'])} | — |",
              f"| Composants Android (activités, services…) | {res['components']['addedTotal']} | {res['components']['removedTotal']} | — |"]
    else:
        L += ["| Ressources, permissions, composants | non comparés : une des deux versions n'a pas de `raw_apk` | | |"]
    L.append("")

    def section(title, add, rem, fmt=lambda x: f"`{x}`"):
        out = [f"## {title}", ""]
        if not add and not rem:
            return out + ["Aucun changement.", ""]
        if add:
            out += [f"**Ajouté(s) ({len(add)})**", ""] + [f"- {fmt(x)}" for x in add] + [""]
        if rem:
            out += [f"**Supprimé(s) ({len(rem)})**", ""] + [f"- {fmt(x)}" for x in rem] + [""]
        return out

    L += section("Routes Retrofit", r["added"], r["removed"], lambda x: f"`{x['method']} {x['path']}`")
    L += section("Hôtes", h["added"], h["removed"])
    if res:
        L += section("Permissions", res["permissions"]["added"], res["permissions"]["removed"])
        L += section("Composants Android", res["components"]["added"], res["components"]["removed"])
        L += section("Assets modifiés", res["assets"]["added"], res["assets"]["removed"])
    L += ["## Paquets les plus touchés (hors obfusqués)", "", "| Paquet | Ajoutés | Supprimés | Modifiés |", "| --- | ---: | ---: | ---: |"]
    L += [f"| `{p['pkg']}` | {p['added']} | {p['removed']} | {p['modified']} |" for p in s["packages"]] or ["| — | | | |"]
    L.append("")
    stable_add = [f for f in added if not is_obfuscated(f)]
    stable_rem = [f for f in removed if not is_obfuscated(f)]
    L += [f"## Classes nommées ajoutées ({len(stable_add)})", ""] + [f"- `{f}`" for f in stable_add[:200]]
    if len(stable_add) > 200:
        L.append(f"- … et {len(stable_add) - 200} autres")
    L += ["", f"## Classes nommées supprimées ({len(stable_rem)})", ""] + [f"- `{f}`" for f in stable_rem[:200]]
    if len(stable_rem) > 200:
        L.append(f"- … et {len(stable_rem) - 200} autres")
    return "\n".join(L) + "\n"


PORTAL_HEAD = """// Généré par tools/apk_diff.py — ne pas modifier à la main.
// Diffs entre versions successives d'une app, affichés dans le tiroir « APK 1 ⇄ APK 2 ».

export type ApkDiff = {
  park: string; from: string; to: string; generated: string; report: string; note: string;
  java: { added: number; removed: number; modified: number; unchanged: number; oldTotal: number; newTotal: number; obfuscated: Record<string, number> };
  packages: { pkg: string; added: number; removed: number; modified: number }[];
  routes: { added: { method: string; path: string }[]; removed: { method: string; path: string }[]; oldTotal: number; newTotal: number };
  hosts: { added: string[]; removed: string[] };
  resources: null | {
    added: number; removed: number; modified: number;
    assets: { added: string[]; removed: string[]; modified: string[] };
    permissions: { added: string[]; removed: string[] };
    components: { added: string[]; removed: string[]; addedTotal: number; removedTotal: number };
  };
};

export const DIFFS: Record<string, ApkDiff[]> = """


def update_portal(path: Path, summary: dict) -> None:
    data: dict = {}
    if path.exists():
        txt = path.read_text(encoding="utf-8")
        i = txt.find("export const DIFFS")
        if i != -1:
            body = txt[txt.index("=", i) + 1:].strip().rstrip(";")
            data = json.loads(body)
    lst = [d for d in data.get(summary["park"], []) if not (d["from"] == summary["from"] and d["to"] == summary["to"])]
    slim = {**summary, "packages": summary["packages"][:12]}
    data[summary["park"]] = lst + [slim]
    path.write_text(PORTAL_HEAD + json.dumps(data, ensure_ascii=False, indent=2) + ";\n", encoding="utf-8")


if __name__ == "__main__":
    sys.exit(main())
