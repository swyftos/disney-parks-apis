package com.adobe.marketing.mobile.target;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class p {
    private final String a;
    private final o b;

    public p(String str, o oVar) {
        this.a = str;
        this.b = oVar;
    }

    static p a(Map<String, Object> map) {
        if (z.d(map)) {
            ed.t.a("Target", "TargetPrefetch", "Cannot create TargetPrefetch object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            return new p(td.b.e(map, "name"), o.a(td.b.j(Object.class, map, "targetparams")));
        } catch (td.c unused) {
            ed.t.f("Target", "TargetPrefetch", "Cannot create TargetPrefetch object, provided data contains invalid fields.", new Object[0]);
            return null;
        }
    }

    String b() {
        return this.a;
    }

    o c() {
        return this.b;
    }
}
