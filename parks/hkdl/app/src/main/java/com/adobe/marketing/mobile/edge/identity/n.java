package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import ed.k0;
import ed.t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class n {
    private final o a;
    private m b;
    private boolean c;

    n() {
        this(new o(k0.f().d()));
    }

    private Map<String, Object> b(String str) {
        HashMap map = new HashMap();
        map.put("val", str);
        map.put("idType", "GAID");
        HashMap map2 = new HashMap();
        map2.put("adID", map);
        HashMap map3 = new HashMap();
        map3.put("consents", map2);
        return map3;
    }

    private void c(String str) {
        MobileCore.d(new Event.Builder("Consent Update Request for Ad ID", "com.adobe.eventType.edgeConsent", "com.adobe.eventSource.updateConsent").d(b(str)).a());
    }

    private void e(b bVar) {
        if (bVar != null) {
            this.b.g(bVar);
            t.a("EdgeIdentity", "IdentityState", "Identity direct ECID '" + bVar + "' was migrated to Edge Identity, updating the IdentityMap", new Object[0]);
            return;
        }
        this.b.g(new b());
        t.a("EdgeIdentity", "IdentityState", "Identity direct ECID is null, generating new ECID '" + this.b.b() + "', updating the IdentityMap", new Object[0]);
    }

    private boolean f(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        return !td.h.a(td.b.v(Object.class, td.b.v(Object.class, map, "extensions", null), "com.adobe.module.identity", null));
    }

    boolean a(p pVar) {
        if (this.c) {
            return true;
        }
        if (this.b.b() == null) {
            SharedStateResult sharedStateResultA = pVar.a("com.adobe.module.eventhub", null);
            if (sharedStateResultA != null) {
                SharedStateStatus sharedStateStatusA = sharedStateResultA.a();
                SharedStateStatus sharedStateStatus = SharedStateStatus.SET;
                if (sharedStateStatusA == sharedStateStatus) {
                    b bVarA = this.a.a();
                    if (bVarA != null) {
                        this.b.g(bVarA);
                        t.a("EdgeIdentity", "IdentityState", "On bootup Loading ECID from direct Identity extension '" + bVarA + "'", new Object[0]);
                    } else if (f(sharedStateResultA.b())) {
                        SharedStateResult sharedStateResultA2 = pVar.a("com.adobe.module.identity", null);
                        if (sharedStateResultA2 == null || sharedStateResultA2.a() != sharedStateStatus) {
                            t.a("EdgeIdentity", "IdentityState", "On bootup direct Identity extension is registered, waiting for its state change.", new Object[0]);
                            return false;
                        }
                        e(c.b(sharedStateResultA2.b()));
                    } else {
                        this.b.g(new b());
                        t.a("EdgeIdentity", "IdentityState", "Generating new ECID on bootup '" + this.b.b().toString() + "'", new Object[0]);
                    }
                    this.a.c(this.b);
                }
            }
            return false;
        }
        this.c = true;
        t.a("EdgeIdentity", "IdentityState", "Edge Identity has successfully booted up", new Object[0]);
        pVar.b(this.b.i(), null);
        return this.c;
    }

    m d() {
        return this.b;
    }

    void g(l lVar) {
        this.b.d(lVar);
        this.a.c(this.b);
    }

    void h() {
        m mVar = new m();
        this.b = mVar;
        mVar.g(new b());
        this.b.h(null);
        this.a.c(this.b);
    }

    void i(Event event, p pVar) {
        String strA = c.a(event);
        if (this.b == null) {
            this.b = new m();
        }
        String strA2 = this.b.a();
        if (strA2 == null) {
            strA2 = "";
        }
        if (strA2.equals(strA)) {
            return;
        }
        this.b.f(strA);
        if (strA.isEmpty() || strA2.isEmpty()) {
            c(strA.isEmpty() ? "n" : "y");
        }
        this.a.c(this.b);
        pVar.b(this.b.i(), event);
    }

    void j(l lVar) {
        this.b.k(lVar);
        this.a.c(this.b);
    }

    boolean k(b bVar) {
        b bVarB = this.b.b();
        b bVarC = this.b.c();
        if (bVar != null && (bVar.equals(bVarB) || bVar.equals(bVarC))) {
            return false;
        }
        if (bVar == null && bVarC == null) {
            return false;
        }
        this.b.h(bVar);
        this.a.c(this.b);
        t.a("EdgeIdentity", "IdentityState", "Identity direct ECID updated to '" + bVar + "', updating the IdentityMap", new Object[0]);
        return true;
    }

    n(o oVar) {
        this.a = oVar;
        m mVarB = oVar.b();
        this.b = mVarB == null ? new m() : mVarB;
    }
}
