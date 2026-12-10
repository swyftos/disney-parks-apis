#!/usr/bin/env python3
"""Minimal Fleece decoder (Couchbase Lite body blobs) -> Python objects.
Supports: short int, int, float/double, null/bool, string, data, array, dict, pointers.
Not supported: shared-keys integer dict keys (emitted as '#<n>').
"""
import struct

def _varint(data, pos):
    shift = 0; result = 0
    while True:
        b = data[pos]; pos += 1
        result |= (b & 0x7f) << shift
        if not (b & 0x80): break
        shift += 7
    return result, pos

class Fleece:
    def __init__(self, data):
        self.d = data

    def root(self):
        if len(self.d) < 2: return None
        return self.value_at(len(self.d) - 2, False)

    # parse a *slot* (2 or 4 bytes) at pos: may be inline value or pointer
    def value_at(self, pos, wide):
        d = self.d
        b0 = d[pos]
        if b0 & 0x80:  # pointer
            if wide:
                val = ((b0 & 0x7f) << 24) | (d[pos+1] << 16) | (d[pos+2] << 8) | d[pos+3]
            else:
                val = ((b0 & 0x7f) << 8) | d[pos+1]
            off = val << 1
            return self.deref(pos - off)
        return self.decode(pos)

    # the target of a pointer is a full self-describing value
    def deref(self, pos):
        return self.decode(pos)

    def decode(self, pos):
        d = self.d
        b0 = d[pos]; tag = b0 >> 4
        if tag == 0:  # short int, 12-bit signed
            v = ((b0 & 0x0f) << 8) | d[pos+1]
            if v & 0x800: v -= 0x1000
            return v
        if tag == 1:  # int
            cnt = (b0 & 0x07) + 1
            unsigned = bool(b0 & 0x08)
            raw = d[pos+1:pos+1+cnt]
            v = int.from_bytes(raw, 'little', signed=(not unsigned))
            return v
        if tag == 2:  # float/double
            if b0 & 0x08:
                return struct.unpack('<d', d[pos+2:pos+10])[0]
            else:
                return struct.unpack('<f', d[pos+2:pos+6])[0]
        if tag == 3:  # special
            v = b0 & 0x0f
            if v == 0x00: return None
            if v == 0x04: return False
            if v == 0x08: return True
            return None
        if tag == 4 or tag == 5:  # string / data
            ln = b0 & 0x0f
            p = pos + 1
            if ln == 0x0f:
                ln, p = _varint(d, p)
            raw = d[p:p+ln]
            if tag == 4:
                try: return raw.decode('utf-8')
                except Exception: return raw.decode('utf-8', 'replace')
            return raw  # binary
        if tag == 6:  # array
            wide = bool(b0 & 0x08)
            cnt = ((b0 & 0x07) << 8) | d[pos+1]
            p = pos + 2
            if cnt == 0x0fff:
                cnt, p = _varint(d, p)
            w = 4 if wide else 2
            out = []
            for i in range(cnt):
                out.append(self.value_at(p + i*w, wide))
            return out
        if tag == 7:  # dict
            wide = bool(b0 & 0x08)
            cnt = ((b0 & 0x07) << 8) | d[pos+1]
            p = pos + 2
            if cnt == 0x0fff:
                cnt, p = _varint(d, p)
            w = 4 if wide else 2
            out = {}
            for i in range(cnt):
                kp = p + (2*i) * w
                vp = kp + w
                k = self.value_at(kp, wide)
                v = self.value_at(vp, wide)
                if isinstance(k, int): k = '#%d' % k
                if not isinstance(k, str): k = str(k)
                out[k] = v
            return out
        # pointer handled in value_at; lone pointer here:
        if b0 & 0x80:
            return self.value_at(pos, False)
        return None

def decode_body(blob):
    return Fleece(bytes(blob)).root()

if __name__ == '__main__':
    import sqlite3, sys, json
    db = sys.argv[1]; key = sys.argv[2] if len(sys.argv) > 2 else None
    c = sqlite3.connect(db)
    if key:
        row = c.execute('select body from kv_default where key=?', (key,)).fetchone()
        print(json.dumps(decode_body(row[0]), ensure_ascii=False, indent=2, default=str))
    else:
        for (k, body) in c.execute('select key, body from kv_default limit 2'):
            print('===', k, '===')
            print(json.dumps(decode_body(body), ensure_ascii=False, indent=2, default=str)[:1500])
