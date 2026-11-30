#!/usr/bin/env python3
"""
SecNeo / Bangcle static DEX un-packer (header + string_ids reconstruction)
==========================================================================
Recovers the real multidex of a SecNeo-protected APK **statically** — no device,
no root, no runtime, no reversing of libDexHelper.so.

Why it works (SHDR, com.disney.shanghaidisneyland_goo v14.1)
-----------------------------------------------------------
The shipped `classes.dex` is `[16 KB fake loader DEX][~41 MB appended payload]`.
The payload is the concatenation of the real multidex. SecNeo does NOT encrypt
the whole thing: it only overwrites the **first 0x20000 (128 KiB) of every real
DEX** (that region covers the DEX header + the start of `string_ids`). Everything
else — the tail of `string_ids`, and the entire `type_ids / proto_ids / field_ids
/ method_ids / class_defs` tables, all `*_data` sections, all code_items, and the
`map_list` — is left in clear.

So each real DEX can be rebuilt with pure parsing:
  1. Find every real DEX by scanning for its intact `map_list`
     (first map_item = {type=0x0000 header, size=1, off=0}; last = {0x1000}).
     dex_base = (abs offset of the map count u32) - map_off(0x1000 item).
  2. Rebuild the 0x70 header from the map_list section sizes/offsets.
  3. Rebuild `string_ids` by parsing the (clear) `string_data` section and
     sorting entries in DEX order (UTF-16 code-unit order). Validated bit-exact
     against the un-encrypted tail of the original `string_ids`.
  4. Recompute adler32 checksum + SHA-1 signature -> a valid, jadx-loadable DEX.

NOTE: for *small* DEX files (< ~128 KiB of index tables) the 0x20000 encrypted
prefix also covers type_ids..class_defs, which this tool does NOT reconstruct, so
those come out partially. The large DEX files (where string_ids alone exceeds
128 KiB) reconstruct cleanly and hold the app's real code.

Usage:
    python secneo_dex_unpack.py <packed classes.dex> <output_dir>
Then:
    jadx -d out <output_dir>/classes*.dex
"""
import sys, os, struct, re, zlib, hashlib


def uleb(d, o):
    r = s = 0
    while True:
        b = d[o]; o += 1
        r |= (b & 0x7f) << s; s += 7
        if not (b & 0x80):
            break
    return r, o


def dex_sort_key(raw):
    # DEX requires string_ids sorted by UTF-16 code units. MUTF-8 (\xc0\x80 == U+0000).
    try:
        return [ord(c) for c in raw.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')]
    except Exception:
        return list(raw)


def find_real_maps(d):
    """Locate every real DEX's map_list in the payload."""
    N = len(d)
    sig = b'\x00\x00\x00\x00\x01\x00\x00\x00\x00\x00\x00\x00'   # first map_item: header,1,0
    maps = []
    for m in re.finditer(re.escape(sig), d):
        c = m.start(); co = c - 4
        if co < 0:
            continue
        cnt = struct.unpack_from('<I', d, co)[0]
        if not (10 <= cnt <= 30):
            continue
        items, ok = [], True
        for i in range(cnt):
            io = c + i * 12
            if io + 12 > N:
                ok = False; break
            t, _pad, sz, off = struct.unpack_from('<HHII', d, io)
            items.append((t, sz, off))
        if not ok:
            continue
        ty = [t for t, _, _ in items]
        if ty[0] == 0 and ty[-1] == 0x1000 and 0x0006 in ty:
            mp = {t: (sz, off) for t, sz, off in items}
            if mp[0x0006][0] > 100:        # > 100 class_defs => a real app DEX
                maps.append((co, cnt, mp))
    maps.sort(key=lambda x: x[0])
    return maps


def rebuild(d, co, cnt, mp):
    map_off = mp[0x1000][1]
    base = co - map_off
    fsz = (map_off + 4 + cnt * 12 + 3) & ~3
    blob = bytearray(d[base:base + fsz])
    s_sz, s_off = mp[0x0001]; t_sz, t_off = mp[0x0002]; p_sz, p_off = mp[0x0003]
    f_sz, f_off = mp[0x0004]; me_sz, me_off = mp[0x0005]; c_sz, c_off = mp[0x0006]
    _sd_sz, sd_off = mp[0x2002]
    # parse clear string_data, keep offset of each string_data_item (the uleb length)
    entries, o = [], base + sd_off
    for _ in range(s_sz):
        pre = o
        _n, o = uleb(d, o)
        st = o
        while d[o] != 0:
            o += 1
        entries.append((pre - base, d[st:o])); o += 1
    srt = sorted(entries, key=lambda e: dex_sort_key(e[1]))
    for idx, (off, _) in enumerate(srt):
        struct.pack_into('<I', blob, s_off + idx * 4, off)
    data_off = c_off + c_sz * 32
    struct.pack_into('<8s', blob, 0, b'dex\n035\x00')
    struct.pack_into('<I', blob, 32, fsz)
    struct.pack_into('<I', blob, 36, 0x70)
    struct.pack_into('<I', blob, 40, 0x12345678)
    struct.pack_into('<II', blob, 44, 0, 0)
    struct.pack_into('<I', blob, 52, map_off)
    struct.pack_into('<II', blob, 56, s_sz, s_off)
    struct.pack_into('<II', blob, 64, t_sz, t_off)
    struct.pack_into('<II', blob, 72, p_sz, p_off)
    struct.pack_into('<II', blob, 80, f_sz, f_off)
    struct.pack_into('<II', blob, 88, me_sz, me_off)
    struct.pack_into('<II', blob, 96, c_sz, c_off)
    struct.pack_into('<II', blob, 104, fsz - data_off, data_off)
    blob[12:32] = hashlib.sha1(bytes(blob[32:])).digest()
    struct.pack_into('<I', blob, 8, zlib.adler32(bytes(blob[12:])) & 0xffffffff)
    return base, fsz, c_sz, s_sz, blob


def main():
    if len(sys.argv) != 3:
        print(__doc__); sys.exit(1)
    d = open(sys.argv[1], 'rb').read()
    out = sys.argv[2]; os.makedirs(out, exist_ok=True)
    maps = find_real_maps(d)
    print(f"found {len(maps)} real DEX map_lists")
    for i, (co, cnt, mp) in enumerate(maps):
        base, fsz, classes, strings, blob = rebuild(d, co, cnt, mp)
        fn = os.path.join(out, f"classes{i + 2}.dex")
        open(fn, 'wb').write(blob)
        print(f"  classes{i + 2}.dex  base={base} size={fsz} classes={classes} strings={strings}")


if __name__ == '__main__':
    main()
