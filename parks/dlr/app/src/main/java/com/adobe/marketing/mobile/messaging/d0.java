package com.adobe.marketing.mobile.messaging;

import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class d0 implements Serializable {
    private final String a;
    private final String b;
    private final Map<String, Object> c;
    private final List<j0> d;

    public d0(String str, String str2, Map<String, Object> map, List<j0> list) throws p {
        ArrayList<j0> arrayList = new ArrayList();
        this.d = arrayList;
        if (ae.m.a(str) || ae.m.a(str2) || ae.h.a(map) || list == null) {
            throw new p("Id, scope or scope details is missing");
        }
        this.a = str;
        this.b = str2;
        this.c = map;
        arrayList.addAll(list);
        for (j0 j0Var : arrayList) {
            if (j0Var.d == null) {
                j0Var.d = new SoftReference<>(this);
            }
        }
    }

    public static d0 a(Map<String, Object> map) {
        try {
            String strE = ae.b.e(map, "id");
            String strE2 = ae.b.e(map, "scope");
            Map mapJ = ae.b.j(Object.class, map, "scopeDetails");
            List listU = ae.b.u(Object.class, map, "items", new ArrayList());
            ArrayList arrayList = new ArrayList();
            Iterator it = listU.iterator();
            while (it.hasNext()) {
                j0 j0VarC = j0.c((Map) it.next());
                if (j0VarC != null) {
                    arrayList.add(j0VarC);
                }
            }
            return new d0(strE, strE2, mapJ, arrayList);
        } catch (ae.c | p e) {
            ld.t.f("Messaging", "Proposition", "Exception occurred creating Proposition from event data map: %s", e.getLocalizedMessage());
            return null;
        }
    }

    private Map<String, Object> b() {
        if (ae.h.a(this.c)) {
            return null;
        }
        return ae.b.v(Object.class, this.c, "activity", null);
    }

    String c() {
        Map<String, Object> mapB = b();
        return ae.h.a(mapB) ? "" : ae.b.q(mapB, "id", "");
    }

    public List<j0> d() {
        return this.d;
    }

    int e() {
        if (ae.h.a(this.c)) {
            return -1;
        }
        return ae.b.o(this.c, "rank", -1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof d0) {
            return ((d0) obj).c().equals(c());
        }
        return false;
    }

    public String f() {
        return this.b;
    }

    Map<String, Object> g() {
        return this.c;
    }

    public String h() {
        return this.a;
    }

    public Map<String, Object> i() {
        HashMap map = new HashMap();
        map.put("id", this.a);
        map.put("scope", this.b);
        map.put("scopeDetails", this.c);
        ArrayList arrayList = new ArrayList();
        Iterator<j0> it = this.d.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().l());
        }
        map.put("items", arrayList);
        return map;
    }
}
