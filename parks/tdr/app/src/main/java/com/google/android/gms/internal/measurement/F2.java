package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class F2 {
    private static volatile C2 h;
    public static final /* synthetic */ int l = 0;
    final B2 a;
    final String b;
    private final Object c;
    private volatile int d = -1;
    private volatile Object e;
    private final boolean f;
    private static final Object g = new Object();
    private static final AtomicReference i = new AtomicReference();
    private static final H2 j = new H2(C1024w2.a, null);
    private static final AtomicInteger k = new AtomicInteger();

    /* synthetic */ F2(B2 b2, String str, Object obj, boolean z, D2 d2) {
        if (b2.b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.a = b2;
        this.b = str;
        this.c = obj;
        this.f = true;
    }

    public static void d() {
        k.incrementAndGet();
    }

    public static void e(final Context context) {
        if (h == null) {
            Object obj = g;
            synchronized (obj) {
                try {
                    if (h == null) {
                        synchronized (obj) {
                            try {
                                C2 c2 = h;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                if (c2 == null || c2.a() != context) {
                                    C0923i2.e();
                                    G2.c();
                                    C0983q2.e();
                                    h = new C0899f2(context, Q2.a(new M2() { // from class: com.google.android.gms.internal.measurement.v2
                                        @Override // com.google.android.gms.internal.measurement.M2
                                        public final Object zza() {
                                            Context context2 = context;
                                            int i2 = F2.l;
                                            return C0989r2.a(context2);
                                        }
                                    }));
                                    k.incrementAndGet();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    abstract Object a(Object obj);

    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    public final Object b() {
        InterfaceC0962n2 interfaceC0962n2B;
        Object objA;
        if (!this.f && this.b == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i2 = k.get();
        if (this.d < i2) {
            synchronized (this) {
                try {
                    if (this.d < i2) {
                        C2 c2 = h;
                        if (c2 == null) {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                        B2 b2 = this.a;
                        boolean z = b2.f;
                        if (b2.b == null) {
                            Context contextA = c2.a();
                            String str = this.a.a;
                            interfaceC0962n2B = G2.b(contextA, null, new Runnable() { // from class: com.google.android.gms.internal.measurement.u2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    F2.d();
                                }
                            });
                        } else if (C0996s2.a(c2.a(), this.a.b)) {
                            boolean z2 = this.a.h;
                            interfaceC0962n2B = C0923i2.b(c2.a().getContentResolver(), this.a.b, new Runnable() { // from class: com.google.android.gms.internal.measurement.u2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    F2.d();
                                }
                            });
                        } else {
                            interfaceC0962n2B = null;
                        }
                        Object objA2 = (interfaceC0962n2B == null || (objA = interfaceC0962n2B.a(c())) == null) ? null : a(objA);
                        if (objA2 == null) {
                            if (this.a.e) {
                                objA2 = null;
                            } else {
                                String strC = C0983q2.b(c2.a()).a(this.a.e ? null : this.b);
                                if (strC != null) {
                                    objA2 = a(strC);
                                } else {
                                    objA2 = null;
                                }
                            }
                            if (objA2 == null) {
                                objA2 = this.c;
                            }
                        }
                        K2 k2 = (K2) c2.b().zza();
                        if (k2.b()) {
                            C0939k2 c0939k2 = (C0939k2) k2.a();
                            B2 b3 = this.a;
                            String strA = c0939k2.a(b3.b, null, b3.d, this.b);
                            objA2 = strA == null ? this.c : a(strA);
                        }
                        this.e = objA2;
                        this.d = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }

    public final String c() {
        String str = this.a.d;
        return this.b;
    }
}
