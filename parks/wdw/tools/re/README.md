# WDW — runtime reverse-engineering toolkit

Scripts used for the dynamic capture and data extraction (see
[`../../docs/07`](../../docs/07-methodology.md)).

| Script | Role |
| --- | --- |
| `mindiff_build.py` | *Minimal-diff* repackaging: swap only the edited dex + manifest onto the pristine APK, Frida gadget as STORED. Reproducible per update. |
| `spoof_launch.py` | Frida driver: attach to the gadget, install the hooks (scoped sig-spoof, DI, okhttp/WS), `resume()`. |
| `wdw_dynamic.js` | Full Frida script (package-scoped signature spoof + key-SDK DI decoupling + okhttp and WebSocket hooks). |
| `dump_cblite.js` | Locates the `*.cblite2` databases in the process and copies them to the external files dir (pullable). |
| `fleece.py` | Fleece decoder (Couchbase binary format) → Python objects (scalars, string/data, array/dict, pointers). |
| `cb_export.py` | Couchbase → JSONL export with shared-keys translation. |
| `run_once.py` | Runs a one-shot Frida script (attach → `done` → detach). |
| `capture_analyze.py` | Reduces a JSONL network capture to a redacted per-endpoint reference. |

## Dependencies
- Python 3 + `frida` (client), a Frida gadget injected into the repackaged APK.
- `adb` to pull the dumped databases.
- An Android emulator/device (tested: Android 13 x86_64).

## Typical sequence
```bash
py -3 mindiff_build.py base.apk rebuilt.apk out.apk "classes12.dex,classes36.dex,AndroidManifest.xml"
# install out.apk (signed), launch, then:
py -3 -I run_once.py dump_cblite.js            # dump the Couchbase databases
py -3 -I cb_export.py finder.cblite2/db.sqlite3 wdw_finder.jsonl   # decode → JSONL
```
