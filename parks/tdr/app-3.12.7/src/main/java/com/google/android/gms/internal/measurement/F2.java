package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class F2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile C2 f27102h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f27106l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final B2 f27107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f27108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f27109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f27110d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f27111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f27112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f27101g = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicReference f27103i = new AtomicReference();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final H2 f27104j = new H2(C2813w2.f27696a, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicInteger f27105k = new AtomicInteger();

    /* synthetic */ F2(B2 b10, String str, Object obj, boolean z10, D2 d10) {
        if (b10.f26998b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f27107a = b10;
        this.f27108b = str;
        this.f27109c = obj;
        this.f27112f = true;
    }

    public static void d() {
        f27105k.incrementAndGet();
    }

    public static void e(final Context context) {
        if (f27102h == null) {
            Object obj = f27101g;
            synchronized (obj) {
                try {
                    if (f27102h == null) {
                        synchronized (obj) {
                            try {
                                C2 c10 = f27102h;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                if (c10 == null || c10.a() != context) {
                                    C2712i2.e();
                                    G2.c();
                                    C2772q2.e();
                                    f27102h = new C2688f2(context, Q2.a(new M2() { // from class: com.google.android.gms.internal.measurement.v2
                                        @Override // com.google.android.gms.internal.measurement.M2
                                        public final Object zza() {
                                            Context context2 = context;
                                            int i10 = F2.f27106l;
                                            return C2778r2.a(context2);
                                        }
                                    }));
                                    f27105k.incrementAndGet();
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
        InterfaceC2751n2 interfaceC2751n2B;
        Object objA;
        if (!this.f27112f && this.f27108b == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i10 = f27105k.get();
        if (this.f27110d < i10) {
            synchronized (this) {
                try {
                    if (this.f27110d < i10) {
                        C2 c10 = f27102h;
                        if (c10 == null) {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                        B2 b10 = this.f27107a;
                        boolean z10 = b10.f27002f;
                        if (b10.f26998b == null) {
                            Context contextA = c10.a();
                            String str = this.f27107a.f26997a;
                            interfaceC2751n2B = G2.b(contextA, null, new Runnable() { // from class: com.google.android.gms.internal.measurement.u2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    F2.d();
                                }
                            });
                        } else if (C2785s2.a(c10.a(), this.f27107a.f26998b)) {
                            boolean z11 = this.f27107a.f27004h;
                            interfaceC2751n2B = C2712i2.b(c10.a().getContentResolver(), this.f27107a.f26998b, new Runnable() { // from class: com.google.android.gms.internal.measurement.u2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    F2.d();
                                }
                            });
                        } else {
                            interfaceC2751n2B = null;
                        }
                        Object objA2 = (interfaceC2751n2B == null || (objA = interfaceC2751n2B.a(c())) == null) ? null : a(objA);
                        if (objA2 == null) {
                            if (this.f27107a.f27001e) {
                                objA2 = null;
                            } else {
                                String strC = C2772q2.b(c10.a()).a(this.f27107a.f27001e ? null : this.f27108b);
                                if (strC != null) {
                                    objA2 = a(strC);
                                } else {
                                    objA2 = null;
                                }
                            }
                            if (objA2 == null) {
                                objA2 = this.f27109c;
                            }
                        }
                        K2 k10 = (K2) c10.b().zza();
                        if (k10.b()) {
                            C2728k2 c2728k2 = (C2728k2) k10.a();
                            B2 b11 = this.f27107a;
                            String strA = c2728k2.a(b11.f26998b, null, b11.f27000d, this.f27108b);
                            objA2 = strA == null ? this.f27109c : a(strA);
                        }
                        this.f27111e = objA2;
                        this.f27110d = i10;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f27111e;
    }

    public final String c() {
        String str = this.f27107a.f27000d;
        return this.f27108b;
    }
}
