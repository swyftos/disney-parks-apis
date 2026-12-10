#!/usr/bin/env python3
# Summarize capture.jsonl into a redacted, per-endpoint reference for external-call docs.
# KEEP client-embedded, APK-extractable values (LD key, OneTrust/SF ids, version headers).
# REDACT session secrets & PII (OAuth tokens, SWID, cookies, password, email, device ids).
import json, sys, re, base64, collections

cap = sys.argv[1]; out = sys.argv[2]

SENS_HDR = re.compile(r'^(authorization|x-authorization|cookie|set-cookie|proxy-authorization|x-api-token|x-auth-token|x-access-token|x-id-token|access-token)\s*:', re.I)
JWT = re.compile(r'eyJ[A-Za-z0-9_\-]{6,}\.[A-Za-z0-9_\-]{6,}\.[A-Za-z0-9_\-]{6,}')
SWID = re.compile(r'\{?[0-9A-Fa-f]{8}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{12}\}?')
BEARER = re.compile(r'(?i)bearer\s+[A-Za-z0-9._\-]+')
EMAIL = re.compile(r'[A-Za-z0-9._%+\-]+@[A-Za-z0-9.\-]+\.[A-Za-z]{2,}')
SENS_KEYS = re.compile(r'(?i)(pass(word)?|token|secret|swid|assertion|refresh|id_token|access_token|client_secret|otp|code|credential|session|cookie|signature|device.?id|advertising)')

def scrub_str(s):
    if not isinstance(s, str): return s
    s = JWT.sub('<JWT>', s)
    s = BEARER.sub('Bearer <REDACTED>', s)
    s = EMAIL.sub('<EMAIL>', s)
    s = SWID.sub('<UUID>', s)
    return s

def scrub_json(o, parent_key=''):
    if isinstance(o, dict):
        d = {}
        for k, v in o.items():
            if SENS_KEYS.search(k):
                d[k] = '<REDACTED>'
            else:
                d[k] = scrub_json(v, k)
        return d
    if isinstance(o, list):
        return [scrub_json(x, parent_key) for x in o[:8]] + (['...(%d)'%len(o)] if len(o) > 8 else [])
    if isinstance(o, str):
        return scrub_str(o)
    return o

def scrub_headers(h):
    out = []
    for line in (h or '').split('\n'):
        if not line.strip(): continue
        if SENS_HDR.match(line):
            name = line.split(':', 1)[0]
            out.append(name + ': <REDACTED>')
        else:
            out.append(scrub_str(line))
    return '\n'.join(out)

def scrub_body(b):
    if not b: return None
    try:
        o = json.loads(b)
        return json.dumps(scrub_json(o), ensure_ascii=False, indent=1)[:1200]
    except Exception:
        return scrub_str(b)[:600]

def host_path(url):
    m = re.match(r'https?://([^/]+)(/[^?]*)(\?.*)?', url)
    if not m: return (url, '', '')
    return (m.group(1), m.group(2), m.group(3) or '')

# group by (method, host, normalized-path)
groups = collections.OrderedDict()
counts = collections.Counter()
for l in open(cap, encoding='utf-8'):
    l = l.strip()
    if not l: continue
    try: o = json.loads(l)
    except: continue
    if o.get('t') != 'http': continue
    host, path, q = host_path(o['url'])
    # collapse noisy hosts
    norm = path
    key = (o.get('method'), host, norm)
    counts[(o.get('method'), host)] += 1
    if key not in groups:
        groups[key] = o  # first sample

with open(out, 'w', encoding='utf-8') as f:
    f.write('# WDW network capture — redacted per-endpoint reference\n\n')
    f.write('Sample = first observed call of each (method, host, path). Session secrets masked.\n\n')
    # host summary
    f.write('## Volume per host\n\n')
    for (m, h), c in counts.most_common():
        f.write(f'- `{m} {h}` × {c}\n')
    f.write('\n')
    seen_cdn = False; seen_log = False
    for (method, host, path), o in groups.items():
        # collapse CDN resize + analytics to one sample each
        if 'parksmedia' in host or 'wdpromedia' in host:
            if seen_cdn: continue
            seen_cdn = True
        if 'log.go.com' in host:
            if seen_log: continue
            seen_log = True
        _, _, q = host_path(o['url'])
        f.write(f'## {method} {host}{path}\n\n')
        if q:
            f.write('**Query:** `' + scrub_str(q)[:400] + '`\n\n')
        f.write(f'**Status:** {o.get("code")}\n\n')
        f.write('**Request headers:**\n```\n' + scrub_headers(o.get('reqHeaders'))[:900] + '\n```\n\n')
        rb = scrub_body(o.get('reqBody'))
        if rb:
            f.write('**Request body:**\n```\n' + rb + '\n```\n\n')
        sb = scrub_body(o.get('respBody'))
        if sb:
            f.write('**Response body (extrait):**\n```\n' + sb[:1200] + '\n```\n\n')
        f.write('---\n\n')

print('written', out)
print('groups:', len(groups))
