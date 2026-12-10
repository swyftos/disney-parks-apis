#!/usr/bin/env python3
# Export a Couchbase Lite (CBL 3.x) finder DB to JSONL with shared-keys translated.
# Usage: python -I cb_export.py <db.sqlite3> <out.jsonl>
import sqlite3, sys, json, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from fleece import decode_body

db = sys.argv[1]; out = sys.argv[2]
c = sqlite3.connect(db)

# shared keys: [256, name0, name1, ...]  ->  key #n maps to names[n]
sk_doc = c.execute("select body from kv_info where key='SharedKeys'").fetchone()
sk_list = decode_body(sk_doc[0])
names = sk_list[1:] if sk_list and isinstance(sk_list[0], int) else sk_list

def tr(o):
    if isinstance(o, dict):
        nd = {}
        for k, v in o.items():
            if isinstance(k, str) and k.startswith('#'):
                try:
                    idx = int(k[1:])
                    k = names[idx] if 0 <= idx < len(names) else k
                except Exception:
                    pass
            nd[k] = tr(v)
        return nd
    if isinstance(o, list):
        return [tr(x) for x in o]
    if isinstance(o, bytes):
        try: return o.decode('utf-8')
        except Exception: return o.hex()
    return o

import collections
types = collections.Counter()
n = 0
with open(out, 'w', encoding='utf-8') as f:
    for (key, body) in c.execute('select key, body from kv_default'):
        if not body: continue
        try:
            doc = tr(decode_body(body))
        except Exception as e:
            doc = {'_decode_error': str(e)}
        # doc type from key: wdw.<type>.<ver>...
        parts = key.split('.')
        dtype = parts[1] if len(parts) > 1 else '?'
        types[dtype] += 1
        f.write(json.dumps({'id': key, 'type': dtype, 'doc': doc}, ensure_ascii=False) + '\n')
        n += 1

print('exported', n, 'docs ->', out)
print('=== par type ===')
for t, cnt in types.most_common(): print(f'  {cnt:6d}  {t}')
