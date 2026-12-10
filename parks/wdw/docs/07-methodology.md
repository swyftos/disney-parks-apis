# 07 — Reverse-engineering methodology (reproducible & scalable)

This page describes **how** the findings on the previous pages were obtained at runtime,
in a way that is **reproducible on every update** and **transposable to the other Disney
apps**.

## 0. Pipeline overview

```
Official APK
   │  (1) minimal-diff repackaging + DI decoupling  →  instrumentable APK
   ▼
Android 13 emulator (BlueStacks) + Frida gadget
   │  (2) Frida driver: scoped sig-spoof + okhttp/WS hooks
   ▼
App launched, navigable, live network capture  →  capture.jsonl  (network surface)
   │  (3) dump of the local Couchbase DB (Frida file-copy → adb pull)
   ▼
*.cblite2  →  (4) SQLite + Fleece + shared-keys decode  →  wdw_finder.jsonl  (the data)
```

The network capture gives the **API surface**; the Couchbase dump gives the **data**.

## 1. Making the APK instrumentable (anti-tamper bypass)

4 layers in WDW: (a) signature verification, (b) DEX tamper detection (MobileKeys-25),
(c) init interleaved with the **ASSA ABLOY MobileKeys** key SDK (skipping the init breaks a
divisor → division by zero), (d) an "eager" key consumer.

**Technique — *minimal-diff* repackaging (the key to scalability):**
`apktool` recompiles **all** the dex (the baksmali→smali round-trip changes the bytes) and
mishandles some resources → resource errors. Instead:

1. start from the **pristine base.apk** (resources/manifest intact);
2. recompile only the dex actually edited;
3. **replace only** those dex + the manifest inside a copy of the original APK
   (preserves the original compression);
4. add the Frida gadget lib as **STORED**;
5. re-sign (debug key), zipalign.

→ eliminates `apktool`'s resource-encoding bugs; **reproducible per update**.
Tool: `mindiff_build.py`.

**Dependency-injection (DI) decoupling:** rather than letting the key SDK's init complete
(impossible without breaking integrity), **neutralize it at the Dagger boundary** so the
app starts without that SDK:
- `provideMobileKeysApi`: drop the `initialize(...)` call;
- `provideMobileKeys`: return `null`;
- the Dagger factory: drop `checkNotNullFromProvides`;
- the consumer `OAuthKeyListener`: drop the `checkNotNullParameter` (it only *stores* the
  key at construction time, real use only at login).

This is **generic**: identify the SDK whose init is interleaved, cut it at the injection
point, let consumers accept `null`.

## 2. Dynamic instrumentation (Frida)

- **Gadget in listen mode**; Python driver (`spoof_launch.py`) that attaches, installs the
  hooks, then `resume()`s.
- **Signature spoof scoped to the package** `com.disney.wdw.android` only (hook on
  `ApplicationPackageManager.getPackageInfo`, replacing the signature only for this
  package). Scoping is **essential**: a global spoof breaks Google Play Services
  (`GoogleSignatureVerifier` → ClassCastException).
- **okhttp hook** on `BridgeInterceptor` → logs `method/url/headers/body/response`.
- **WebSocket hook** on `okhttp3.internal.ws.RealWebSocket` (finding: **0 frames** — the
  Couchbase replication is a **native** LiteCore WebSocket, outside okhttp → hence step 3).
- Frida 17 removed the global Java bridge: prefix `frida_tools/bridges/java.js` +
  `globalThis.Java = bridge`.

Tools: `spoof_launch.py`, `wdw_dynamic.js` (full driver), `wdw_oklog.js` +
`reattach_logger.py` (lightweight okhttp re-attach without resume), `run_once.py`
(one-shot script).

## 3. Dumping the local Couchbase DB

Since the data is not on the network (okhttp), it is read **from the process**:
1. `dump_cblite.js` (Frida): via the application context, walks `dataDir`, finds the
   `*.cblite2` folders, **copies** `db.sqlite3(+-wal,-shm)` to the app's *external files*
   folder (accessible to `adb`), reports paths + sizes;
2. `adb pull` of the `cbdump` folder (note: `/sdcard/...` paths — go through **PowerShell**,
   Git-Bash mangles device paths);
3. open `db.sqlite3` in SQLite (any present `-wal` is applied automatically).

Result: `finder` (public, 50 MB, **7662 docs**), `dashboard` (20 docs). The
`finder-private`/`semi-private` databases are **SQLCipher-encrypted** (random header) — the
key lives in the Android Keystore, so they are not decrypted here.

## 4. SQLite + Fleece + shared-keys decode

- Table `kv_default(key, sequence, flags, version, body, extra, expiration)`; `body` = Fleece.
- `fleece.py`: full Fleece decoder (scalar types, string/data, array/dict, **pointers**
  with backward offset) → Python objects.
- Shared-keys: `kv_info → SharedKeys` (Fleece array); `#n` → `names[n]` (§ `06.6`).
- `cb_export.py`: decode + translate all keys → `wdw_finder.jsonl` (one doc/line,
  `{id, type, doc}`), with per-type stats.
- `capture_analyze.py`: reduces `capture.jsonl` to a redacted per-endpoint reference.

## 5. Scalability — other apps & updates

| Axis | How |
| --- | --- |
| **App update** | Re-run `mindiff_build.py` on the new APK: only the edited dex are re-swapped; the offsets/methods to patch are identified by signature, not by line. |
| **Other Disney apps** (DLR, DCL, TDR, SHDR, Aulani…) | Same stack (IdentitySDK + Couchbase Lite + Retrofit). Reuse as-is: the key-SDK DI decoupling, the scoped sig-spoof (change the package), `dump_cblite.js`, `fleece.py`, `cb_export.py`. The blip channels and the shared-keys vocabulary differ, but the method is identical. |
| **Refresh the data** | A Couchbase Lite client (§ `03.4.1`) keeps the catalog up to date without re-dumping — preferable to the forensic path for continuous tracking. |

## 6. Toolkit inventory

| File | Role |
| --- | --- |
| `mindiff_build.py` | Minimal-diff repackaging (swap dex + manifest, gadget STORED) |
| `spoof_launch.py` | Frida driver: attach, hooks, resume |
| `wdw_dynamic.js` | Full Frida script: scoped sig-spoof + DI + okhttp/WS hooks |
| `sig_spoof.js` | Isolated signature spoof (package-scoped) |
| `okhttp_hook.js` | Isolated okhttp logging |
| `reattach_logger.py` / `wdw_oklog.js` | Lightweight re-attach (okhttp, no resume) |
| `run_once.py` | Runs a one-shot Frida script (attach → done → detach) |
| `dump_cblite.js` | Dumps the `*.cblite2` databases to the external files dir |
| `fleece.py` | Fleece decoder (→ Python objects) |
| `cb_export.py` | Couchbase → JSONL export with shared-keys translated |
| `capture_analyze.py` | Network capture → redacted per-endpoint reference |
| `catalog.py` / `newep.py` | Endpoint catalog / new-endpoint diff |
| `ui_nodes.py` | Parses a uiautomator dump → clickable nodes (navigation) |
| `extract_cert.py` | Extracts the signing certificate (DER b64) for the spoof |
