package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
public final class C3150i1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f29968h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3140g1 f29970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f29971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f29972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f29973e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f29974f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile Object f29975g = null;

    /* synthetic */ C3150i1(String str, Object obj, Object obj2, InterfaceC3140g1 interfaceC3140g1, S4.d dVar) {
        this.f29969a = str;
        this.f29971c = obj;
        this.f29972d = obj2;
        this.f29970b = interfaceC3140g1;
    }

    public final Object a(Object obj) {
        synchronized (this.f29973e) {
        }
        if (obj != null) {
            return obj;
        }
        if (C3145h1.f29950a == null) {
            return this.f29971c;
        }
        synchronized (f29968h) {
            try {
                if (C3114c.a()) {
                    return this.f29975g == null ? this.f29971c : this.f29975g;
                }
                try {
                    for (C3150i1 c3150i1 : C3155j1.f30027a) {
                        if (C3114c.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            InterfaceC3140g1 interfaceC3140g1 = c3150i1.f29970b;
                            if (interfaceC3140g1 != null) {
                                objZza = interfaceC3140g1.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f29968h) {
                            c3150i1.f29975g = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC3140g1 interfaceC3140g2 = this.f29970b;
                if (interfaceC3140g2 == null) {
                    return this.f29971c;
                }
                try {
                    return interfaceC3140g2.zza();
                } catch (IllegalStateException unused3) {
                    return this.f29971c;
                } catch (SecurityException unused4) {
                    return this.f29971c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String b() {
        return this.f29969a;
    }
}
