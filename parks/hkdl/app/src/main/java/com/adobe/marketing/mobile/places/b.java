package com.adobe.marketing.mobile.places;

import ed.t;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class b {
    private List<g> a;
    private String b;
    private long c;
    private boolean d;

    b(Map<String, Object> map) {
        this();
        if (map == null) {
            this.d = false;
            t.f("Places", "PlacesConfiguration", "Constructor - Places Configuration : Configuration eventData is null", new Object[0]);
            return;
        }
        this.a = new ArrayList();
        List<Map> listT = td.b.t(Map.class, map, "places.libraries", null);
        if (listT == null) {
            this.d = false;
            t.f("Places", "PlacesConfiguration", "Constructor - No places libraries found in configuration", new Object[0]);
            return;
        }
        for (Map map2 : listT) {
            if (map2 != null && !map2.isEmpty()) {
                String strQ = td.b.q(map2, "id", "");
                if (td.m.a(strQ)) {
                    t.f("Places", "PlacesConfiguration", "Constructor - Invalid places library Id.", new Object[0]);
                } else {
                    this.a.add(new g(strQ));
                }
            }
        }
        if (this.a.isEmpty()) {
            this.d = false;
            t.f("Places", "PlacesConfiguration", "Constructor - Places Configuration : No valid libraries found in configuration", new Object[0]);
            return;
        }
        String strQ2 = td.b.q(map, "places.endpoint", "");
        this.b = strQ2;
        if (td.m.a(strQ2)) {
            this.d = false;
            t.f("Places", "PlacesConfiguration", "Constructor - Places Configuration : No valid endpoint found in configuration", new Object[0]);
        } else {
            this.c = td.b.p(map, "places.membershipttl", 3600L);
            this.d = true;
        }
    }

    String a() {
        return this.b;
    }

    String b() {
        StringBuilder sb2 = new StringBuilder();
        for (g gVar : this.a) {
            sb2.append("&library=");
            sb2.append(gVar.a());
        }
        return sb2.toString();
    }

    long c() {
        return this.c;
    }

    boolean d() {
        return this.d;
    }

    private b() {
    }
}
