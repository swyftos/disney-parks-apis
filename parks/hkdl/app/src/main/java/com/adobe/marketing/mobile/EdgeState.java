package com.adobe.marketing.mobile;

import ed.n;
import ed.t;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class EdgeState {
    private final String a = "EdgeState";
    private final Object b = new Object();
    private ConsentStatus c;
    private final n d;
    private boolean e;
    private Map<String, Object> f;
    private final EdgeSharedStateCallback g;
    private final EdgeProperties h;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.EdgeState$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConsentStatus.values().length];
            a = iArr;
            try {
                iArr[ConsentStatus.YES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConsentStatus.NO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConsentStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    EdgeState(n nVar, EdgeProperties edgeProperties, EdgeSharedStateCallback edgeSharedStateCallback) {
        ConsentStatus consentStatus = EdgeConstants.Defaults.b;
        this.c = consentStatus;
        this.h = edgeProperties;
        this.g = edgeSharedStateCallback;
        this.d = nVar;
        e(consentStatus);
    }

    private void e(ConsentStatus consentStatus) {
        if (this.d == null) {
            t.a("Edge", "EdgeState", "Unable to update hit queue with consent status. HitQueuing instance is null.", new Object[0]);
            return;
        }
        int i = AnonymousClass1.a[consentStatus.ordinal()];
        if (i == 1) {
            this.d.a();
            t.a("Edge", "EdgeState", "Collect consent set to (y), resuming the Edge queue.", new Object[0]);
        } else if (i == 2) {
            this.d.b();
            this.d.a();
            t.a("Edge", "EdgeState", "Collect consent set to (n), clearing the Edge queue.", new Object[0]);
        } else {
            if (i != 3) {
                return;
            }
            this.d.f();
            t.a("Edge", "EdgeState", "Collect consent is pending, suspending the Edge queue until (y/n).", new Object[0]);
        }
    }

    private void g(Map<String, Object> map) {
        Map mapV;
        Map mapV2 = null;
        if (map != null && (mapV = td.b.v(Object.class, map, "extensions", null)) != null) {
            mapV2 = td.b.v(Object.class, mapV, "com.adobe.edge.consent", null);
        }
        if (td.h.a(mapV2)) {
            t.f("Edge", "EdgeState", "Consent extension is not registered yet, using default collect status (yes)", new Object[0]);
            h(EdgeConstants.Defaults.a);
        }
    }

    boolean a() {
        if (this.e) {
            return true;
        }
        SharedStateResult sharedStateResultA = this.g.a("com.adobe.module.eventhub", null);
        if (sharedStateResultA == null || sharedStateResultA.a() != SharedStateStatus.SET) {
            return false;
        }
        synchronized (this.b) {
            this.h.b();
            this.f = ImplementationDetails.a(sharedStateResultA.b());
            g(sharedStateResultA.b());
            this.g.b(this.h.e(), null);
        }
        this.e = true;
        t.a("Edge", "EdgeState", "Edge has successfully booted up", new Object[0]);
        return this.e;
    }

    ConsentStatus b() {
        ConsentStatus consentStatus;
        synchronized (this.b) {
            consentStatus = this.c;
        }
        return consentStatus;
    }

    Map<String, Object> c() {
        Map<String, Object> map;
        synchronized (this.b) {
            map = this.f;
        }
        return map;
    }

    String d() {
        String strA;
        synchronized (this.b) {
            strA = this.h.a();
        }
        return strA;
    }

    void f(String str, int i) {
        synchronized (this.b) {
            try {
                if (this.h.d(str, i).booleanValue()) {
                    this.g.b(this.h.e(), null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void h(ConsentStatus consentStatus) {
        synchronized (this.b) {
            this.c = consentStatus;
            e(consentStatus);
        }
    }
}
