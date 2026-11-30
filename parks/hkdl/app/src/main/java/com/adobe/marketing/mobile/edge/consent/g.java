package com.adobe.marketing.mobile.edge.consent;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import td.n;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class g {
    private Map<String, Object> a;

    private g() {
        this.a = new HashMap();
    }

    private Map<String, Object> b(Map<String, Object> map, Map<String, Object> map2) {
        if (map == null) {
            return map2;
        }
        if (map2 == null) {
            return map;
        }
        HashMap map3 = new HashMap(map);
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Object obj = map3.get(key);
            if ((obj instanceof Map) && (value instanceof Map)) {
                map3.put(key, b((Map) obj, (Map) value));
            } else {
                map3.put(key, value);
            }
        }
        return map3;
    }

    private void g() {
        Map mapV = td.b.v(Object.class, this.a, "metadata", null);
        if (td.h.a(mapV)) {
            return;
        }
        mapV.remove("time");
        if (mapV.isEmpty()) {
            this.a.remove("metadata");
        } else {
            this.a.put("metadata", mapV);
        }
    }

    Map<String, Object> a() {
        Map<String, Object> mapB = h.b(this.a, new HashMap());
        HashMap map = new HashMap();
        map.put("consents", mapB);
        return map;
    }

    boolean c(g gVar) {
        if (gVar == null) {
            return false;
        }
        if (this == gVar) {
            return true;
        }
        g gVar2 = new g(this);
        g gVar3 = new g(gVar);
        gVar2.g();
        gVar3.g();
        return gVar2.a.equals(gVar3.a);
    }

    String d() {
        if (e()) {
            return null;
        }
        Map mapV = td.b.v(Object.class, this.a, "metadata", null);
        if (td.h.a(mapV)) {
            return null;
        }
        return td.b.q(mapV, "time", null);
    }

    boolean e() {
        return td.h.a(this.a);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        Map<String, Object> map = this.a;
        if (map == null) {
            return gVar.a == null;
        }
        return map.equals(gVar.a);
    }

    void f(g gVar) {
        if (gVar == null || gVar.e()) {
            return;
        }
        Map<String, Object> mapB = h.b(gVar.a, new HashMap());
        if (e()) {
            this.a = mapB;
        } else {
            this.a = b(this.a, mapB);
        }
    }

    void h(long j) {
        if (e()) {
            return;
        }
        Map mapV = td.b.v(Object.class, this.a, "metadata", null);
        if (td.h.a(mapV)) {
            mapV = new HashMap();
        }
        mapV.put("time", n.e(new Date(j)));
        this.a.put("metadata", mapV);
    }

    g(g gVar) {
        this.a = new HashMap();
        if (gVar == null) {
            return;
        }
        this.a = h.b(gVar.a, new HashMap());
    }

    g(Map<String, Object> map) {
        this.a = new HashMap();
        if (map == null || map.isEmpty()) {
            return;
        }
        this.a = h.b(td.b.v(Object.class, map, "consents", new HashMap()), new HashMap());
    }
}
