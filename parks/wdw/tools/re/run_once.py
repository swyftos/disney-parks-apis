#!/usr/bin/env python3
# Attach to the running gadget (no resume), load a script, print its send() messages
# until {t:'done'} or timeout. Usage: python -I run_once.py <script.js> [host:port] [timeout_s]
import sys, time, json, threading
import frida

script_path = sys.argv[1]
endpoint    = sys.argv[2] if len(sys.argv) > 2 else "127.0.0.1:27042"
timeout_s   = int(sys.argv[3]) if len(sys.argv) > 3 else 180

BRIDGE_PATH = r"C:\Users\elia\AppData\Local\Python\pythoncore-3.14-64\Lib\site-packages\frida_tools\bridges\java.js"
BRIDGE = open(BRIDGE_PATH, "r", encoding="utf-8").read() + \
    "\nif (typeof globalThis !== 'undefined') { globalThis.Java = bridge; } else { this.Java = bridge; }\n"
code = BRIDGE + open(script_path, "r", encoding="utf-8").read()

dev = frida.get_device_manager().add_remote_device(endpoint)
g = None
for _ in range(60):
    try:
        for p in dev.enumerate_processes():
            if p.name == "Gadget": g = p; break
    except Exception: pass
    if g: break
    time.sleep(0.5)
if not g:
    print("FATAL no Gadget", flush=True); sys.exit(1)
print("attached pid=%s" % g.pid, flush=True)

done = threading.Event()
session = dev.attach(g.pid)
def on_message(m, data):
    if m.get("type") == "send":
        p = m["payload"]
        print(json.dumps(p, ensure_ascii=False), flush=True)
        if p.get("t") == "done": done.set()
    elif m.get("type") == "error":
        print("ERR " + str(m.get("stack")), flush=True)
s = session.create_script(code)
s.on("message", on_message)
s.load()
done.wait(timeout=timeout_s)
print("[exit]", flush=True)
