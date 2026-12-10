#!/usr/bin/env python3
"""Minimal-diff repackage: start from pristine original base.apk, replace only the
dex that carry our smali edits, and add the frida gadget .so (STORED + aligned).
Resources/manifest stay byte-identical to the original -> no apktool re-encode bugs.

Usage:
  mindiff_build.py inspect <orig.apk> <rebuilt.apk>
  mindiff_build.py build <orig.apk> <rebuilt.apk> <out.apk> <dex1,dex2,...>
"""
import sys, zipfile, shutil, os

def info(z, n):
    try:
        i = z.getinfo(n)
        return (i.file_size, 'STORED' if i.compress_type == 0 else 'DEFLATE')
    except KeyError:
        return None

def inspect(orig, rebuilt):
    zo = zipfile.ZipFile(orig); zr = zipfile.ZipFile(rebuilt)
    on = set(zo.namelist()); rn = set(zr.namelist())
    print("== original dex ==")
    for n in sorted(x for x in on if x.endswith('.dex')):
        print("  ", n, info(zo, n))
    print("== rebuilt dex ==")
    for n in sorted(x for x in rn if x.endswith('.dex')):
        print("  ", n, info(zr, n))
    print("== gadget / native in rebuilt ==")
    for n in sorted(x for x in rn if x.startswith('lib/') and x.endswith('.so')):
        print("  ", n, info(zr, n))
    print("== original native libs ==")
    print("  ", [x for x in sorted(on) if x.startswith('lib/')][:20])
    # changed dex = present in both but different bytes
    print("== dex differing orig vs rebuilt ==")
    for n in sorted(x for x in (on & rn) if x.endswith('.dex')):
        a = zo.read(n); b = zr.read(n)
        print("  ", n, "DIFF" if a != b else "same", f"({len(a)} vs {len(b)})")

def build(orig, rebuilt, out, dexlist):
    swap = set(d.strip() for d in dexlist.split(',') if d.strip())
    zr = zipfile.ZipFile(rebuilt)
    gadget_libs = [n for n in zr.namelist() if n.startswith('lib/') and n.endswith('.so') and 'gadget' in n]
    print("swapping dex:", sorted(swap))
    print("adding gadget libs (STORED):", gadget_libs)
    zin = zipfile.ZipFile(orig)
    if os.path.exists(out):
        os.remove(out)
    zout = zipfile.ZipFile(out, 'w', zipfile.ZIP_DEFLATED)
    # copy original entries, replacing swapped dex
    done = set()
    for item in zin.infolist():
        n = item.filename
        if n in swap:
            data = zr.read(n)
            zout.writestr(item, data)  # keep orig compression header
            done.add(n)
            print("  replaced", n, len(data))
        else:
            zout.writestr(item, zin.read(n))
    # add gadget libs STORED
    for n in gadget_libs:
        data = zr.read(n)
        zi = zipfile.ZipInfo(n)
        zi.compress_type = zipfile.ZIP_STORED
        zi.external_attr = 0o644 << 16
        zout.writestr(zi, data)
        print("  added STORED", n, len(data))
    zout.close()
    print("wrote", out, os.path.getsize(out), "bytes")

if __name__ == '__main__':
    cmd = sys.argv[1]
    if cmd == 'inspect':
        inspect(sys.argv[2], sys.argv[3])
    elif cmd == 'build':
        build(sys.argv[2], sys.argv[3], sys.argv[4], sys.argv[5])
