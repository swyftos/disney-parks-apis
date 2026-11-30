package com.adobe.marketing.mobile.edge.identity;

import ed.t;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class m {
    private static final List<String> b = Arrays.asList("ECID", "GAID", "IDFA");
    private final l a;

    m() {
        this.a = new l();
    }

    private void e(l lVar) {
        for (String str : b) {
            if (lVar.e(str)) {
                if (str.equalsIgnoreCase("GAID") || str.equalsIgnoreCase("IDFA")) {
                    t.a("EdgeIdentity", "IdentityProperties", String.format("Operation not allowed for namespace %s; use MobileCore.setAdvertisingIdentifier instead.", str), new Object[0]);
                } else {
                    t.a("EdgeIdentity", "IdentityProperties", String.format("Updating/Removing identifiers in namespace %s is not allowed.", str), new Object[0]);
                }
            }
        }
    }

    String a() {
        List<k> listG = this.a.g("GAID");
        if (r.a(listG) || listG.get(0) == null) {
            return null;
        }
        return listG.get(0).b();
    }

    b b() {
        List<k> listG = this.a.g("ECID");
        if (listG == null || listG.isEmpty() || listG.get(0) == null || td.m.a(listG.get(0).b())) {
            return null;
        }
        return new b(listG.get(0).b());
    }

    b c() {
        List<k> listG = this.a.g("ECID");
        if (listG == null || listG.size() <= 1 || listG.get(1) == null || td.m.a(listG.get(1).b())) {
            return null;
        }
        return new b(listG.get(1).b());
    }

    void d(l lVar) {
        e(lVar);
        this.a.j(lVar);
    }

    void f(String str) {
        String strA = a();
        if (strA != null && !strA.equalsIgnoreCase(str)) {
            this.a.k(new k(strA), "GAID");
        }
        if (td.m.a(str)) {
            return;
        }
        this.a.a(new k(str, a.AMBIGUOUS, false), "GAID");
    }

    void g(b bVar) {
        b bVarB = b();
        if (bVarB != null) {
            this.a.k(new k(bVarB.toString()), "ECID");
        }
        if (bVar == null) {
            h(null);
            this.a.e("ECID");
        } else {
            this.a.b(new k(bVar.toString(), a.AMBIGUOUS, false), "ECID", true);
        }
    }

    void h(b bVar) {
        b bVarC = c();
        if (bVarC != null) {
            this.a.k(new k(bVarC.toString()), "ECID");
        }
        if (b() == null) {
            t.a("EdgeIdentity", "IdentityProperties", "Cannot set secondary ECID value as no primary ECID exists.", new Object[0]);
        } else if (bVar != null) {
            this.a.a(new k(bVar.toString(), a.AMBIGUOUS, false), "ECID");
        }
    }

    Map<String, Object> i() {
        return j(false);
    }

    Map<String, Object> j(boolean z) {
        return this.a.d(z);
    }

    void k(l lVar) {
        e(lVar);
        this.a.i(lVar);
    }

    m(Map<String, Object> map) {
        l lVarF = l.f(map);
        this.a = lVarF == null ? new l() : lVarF;
    }
}
