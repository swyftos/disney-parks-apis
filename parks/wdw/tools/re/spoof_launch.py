#!/usr/bin/env python3
# Attach to a waiting Frida gadget, load sig-spoof (+ optional okhttp), then resume.
# Usage: python -I spoof_launch.py <spoof.js> <capture.jsonl> [okhttp.js] [host:port]
import sys, time, json
from threading import Event
import frida

spoof_path = sys.argv[1]
out_path   = sys.argv[2]
okhttp_path = sys.argv[3] if len(sys.argv) > 3 and sys.argv[3] != "-" else None
endpoint   = sys.argv[4] if len(sys.argv) > 4 else "127.0.0.1:27042"

# Frida 17 removed the global Java bridge; prepend frida-tools' bundled java.js.
BRIDGE_PATH = r"C:\Users\elia\AppData\Local\Python\pythoncore-3.14-64\Lib\site-packages\frida_tools\bridges\java.js"
BRIDGE = open(BRIDGE_PATH, "r", encoding="utf-8").read() + \
    "\nif (typeof globalThis !== 'undefined') { globalThis.Java = bridge; } else { this.Java = bridge; }\n"

spoof_code = BRIDGE + open(spoof_path, "r", encoding="utf-8").read()
okhttp_code = (BRIDGE + open(okhttp_path, "r", encoding="utf-8").read()) if okhttp_path else None
out = open(out_path, "a", encoding="utf-8")

dev = frida.get_device_manager().add_remote_device(endpoint)

g = None
for _ in range(240):
    try:
        for p in dev.enumerate_processes():
            if p.name == "Gadget":
                g = p; break
    except Exception:
        pass
    if g:
        break
    time.sleep(0.5)
if not g:
    print("FATAL no Gadget process", flush=True); sys.exit(1)
print("gadget pid=%s" % g.pid, flush=True)

session = dev.attach(g.pid)

def on_message(m, data):
    if m.get("type") == "send":
        p = m["payload"]
        if p.get("t") == "http":
            out.write(json.dumps(p, ensure_ascii=False) + "\n"); out.flush()
            print("HTTP %s %s -> %s" % (p.get("method"), p.get("url"), p.get("code")), flush=True)
        elif p.get("t") == "ws":
            out.write(json.dumps(p, ensure_ascii=False) + "\n"); out.flush()
            print("WS %s %s size=%s" % (p.get("dir"), p.get("kind"), p.get("size")), flush=True)
        else:
            print("INFO %s" % p.get("msg"), flush=True)
    elif m.get("type") == "error":
        print("ERR %s" % m.get("stack"), flush=True)

s1 = session.create_script(spoof_code)
s1.on("message", on_message)
s1.load()
print("spoof loaded", flush=True)

if okhttp_code:
    s2 = session.create_script(okhttp_code)
    s2.on("message", on_message)
    s2.load()
    print("okhttp loaded", flush=True)

dev.resume(g.pid)
print("resumed", flush=True)
Event().wait()
