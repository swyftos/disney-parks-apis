package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
public final class C1361i1 {
    private static final Object h = new Object();
    private final String a;
    private final InterfaceC1351g1 b;
    private final Object c;
    private final Object d;
    private final Object e = new Object();
    private volatile Object f = null;
    private volatile Object g = null;

    /* synthetic */ C1361i1(String str, Object obj, Object obj2, InterfaceC1351g1 interfaceC1351g1, T4.d dVar) {
        this.a = str;
        this.c = obj;
        this.d = obj2;
        this.b = interfaceC1351g1;
    }

    public final Object a(Object obj) {
        synchronized (this.e) {
        }
        if (obj != null) {
            return obj;
        }
        if (C1356h1.a == null) {
            return this.c;
        }
        synchronized (h) {
            try {
                if (C1325c.a()) {
                    return this.g == null ? this.c : this.g;
                }
                try {
                    for (C1361i1 c1361i1 : C1366j1.a) {
                        if (C1325c.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            InterfaceC1351g1 interfaceC1351g1 = c1361i1.b;
                            if (interfaceC1351g1 != null) {
                                objZza = interfaceC1351g1.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (h) {
                            c1361i1.g = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC1351g1 interfaceC1351g2 = this.b;
                if (interfaceC1351g2 == null) {
                    return this.c;
                }
                try {
                    return interfaceC1351g2.zza();
                } catch (IllegalStateException unused3) {
                    return this.c;
                } catch (SecurityException unused4) {
                    return this.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String b() {
        return this.a;
    }
}
