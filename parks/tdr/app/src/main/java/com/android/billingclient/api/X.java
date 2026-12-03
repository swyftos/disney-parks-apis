package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.X3;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.Z3;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.g3;
import com.google.android.gms.internal.play_billing.zzau;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class X extends C1077c {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Context f14005K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private volatile int f14006L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private volatile zzau f14007M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private volatile V f14008N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private volatile ScheduledExecutorService f14009O;

    X(String str, Context context, a0 a0Var, ExecutorService executorService, AbstractC1076b.a aVar) {
        super(null, context, null, null, aVar);
        this.f14006L = 0;
        this.f14005K = context;
    }

    private final synchronized void F0() {
        L0(27);
        try {
            try {
                W w4 = null;
                if (this.f14008N != null && this.f14007M != null) {
                    com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Unbinding from Billing Override Service.");
                    this.f14005K.unbindService(this.f14008N);
                    this.f14008N = new V(this, w4);
                }
                this.f14007M = null;
                if (this.f14009O != null) {
                    this.f14009O.shutdownNow();
                    this.f14009O = null;
                }
            } catch (RuntimeException e5) {
                com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e5);
            }
            this.f14006L = 3;
        } catch (Throwable th) {
            this.f14006L = 3;
            throw th;
        }
    }

    private final synchronized void G0() {
        if (U0()) {
            com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
            L0(26);
            return;
        }
        if (this.f14006L == 1) {
            com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            return;
        }
        if (this.f14006L == 3) {
            com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
            K0(Z2.X, 26, c0.a(-1, "Billing Override Service connection is disconnected."));
            return;
        }
        this.f14006L = 1;
        com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Starting Billing Override Service setup.");
        this.f14008N = new V(this, null);
        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
        Context context = this.f14005K;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        Z2 z4 = Z2.b;
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            z4 = Z2.i0;
        } else {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            if (serviceInfo != null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                    z4 = Z2.Y;
                    com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                } else {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    if (context.bindService(intent2, this.f14008N, 1)) {
                        com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Billing Override Service was bonded successfully.");
                        return;
                    } else {
                        z4 = Z2.Y;
                        com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                    }
                }
            }
        }
        this.f14006L = 0;
        com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Billing Override Service unavailable on device.");
        K0(z4, 26, c0.a(2, "Billing Override Service unavailable on device."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H0(int i5) {
        return i5 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1081g I0(int i5, int i6) {
        C1081g c1081gA = c0.a(i6, "Billing override value was set by a license tester.");
        K0(Z2.i1, i5, c1081gA);
        return c1081gA;
    }

    private final com.google.android.gms.internal.play_billing.s0 J0(final int i5) {
        if (U0()) {
            return c4.a(new Z3() { // from class: com.android.billingclient.api.Q
                public final Object a(X3 x4) {
                    return X.W0(this.f13992a, i5, x4);
                }
            });
        }
        com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Billing Override Service is not ready.");
        K0(Z2.j1, 28, c0.a(-1, "Billing Override Service connection is disconnected."));
        return com.google.android.gms.internal.play_billing.n0.a(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(Z2 z4, int i5, C1081g c1081g) {
        int i6 = Z.f14010a;
        R2 r2B = Z.b(z4, i5, c1081g, null, g3.b);
        Objects.requireNonNull(r2B, "ApiFailure should not be null");
        s0().b(r2B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(int i5) {
        int i6 = Z.f14010a;
        W2 w2C = Z.c(i5, g3.b);
        Objects.requireNonNull(w2C, "ApiSuccess should not be null");
        s0().i(w2C);
    }

    private final void M0(int i5, p062m0.a aVar, Runnable runnable) {
        com.google.android.gms.internal.play_billing.n0.c(com.google.android.gms.internal.play_billing.n0.b(J0(i5), 28500L, TimeUnit.MILLISECONDS, a1()), new U(this, i5, aVar, runnable), i());
    }

    public static /* synthetic */ Object W0(X x4, int i5, X3 x5) {
        String str;
        try {
            if (x4.f14007M == null) {
                throw null;
            }
            zzau zzauVar = x4.f14007M;
            String packageName = x4.f14005K.getPackageName();
            if (i5 == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i5 == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i5 == 4) {
                str = "CONSUME_ASYNC";
            } else if (i5 != 5) {
                str = i5 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            zzauVar.a2(packageName, str, new zzcb(x5));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e5) {
            x4.K0(Z2.k1, 28, c0.f14060F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "An error occurred while retrieving billing override.", e5);
            x5.b(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    private final int Z0(com.google.android.gms.internal.play_billing.s0 s0Var) {
        try {
            return ((Integer) s0Var.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e5) {
            K0(Z2.r1, 28, c0.f14060F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e5);
            return 0;
        } catch (Exception e6) {
            if (e6 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            K0(Z2.k1, 28, c0.f14060F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "An error occurred while retrieving billing override.", e6);
            return 0;
        }
    }

    private final synchronized ScheduledExecutorService a1() {
        try {
            if (this.f14009O == null) {
                this.f14009O = Executors.newSingleThreadScheduledExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f14009O;
    }

    public final synchronized boolean U0() {
        return (this.f14006L != 2 || this.f14007M == null || this.f14008N == null) ? false : true;
    }

    @Override // com.android.billingclient.api.C1077c, com.android.billingclient.api.AbstractC1076b
    public final void a(final C1082h c1082h, final InterfaceC1083i interfaceC1083i) {
        M0(4, new p062m0.a() { // from class: com.android.billingclient.api.O
            @Override // p062m0.a
            public final void accept(Object obj) {
                interfaceC1083i.a((C1081g) obj, c1082h.a());
            }
        }, new Runnable() { // from class: com.android.billingclient.api.P
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.c*/.a(c1082h, interfaceC1083i);
            }
        });
    }

    @Override // com.android.billingclient.api.C1077c, com.android.billingclient.api.AbstractC1076b
    public final void b() {
        F0();
        super.b();
    }

    @Override // com.android.billingclient.api.C1077c, com.android.billingclient.api.AbstractC1076b
    public final C1081g c(final Activity activity, final C1080f c1080f) {
        p062m0.a aVar = new p062m0.a() { // from class: com.android.billingclient.api.S
            @Override // p062m0.a
            public final void accept(Object obj) {
                super/*com.android.billingclient.api.c*/.v0((C1081g) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.android.billingclient.api.T
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.c*/.c(activity, c1080f);
            }
        };
        int iZ0 = Z0(J0(2));
        if (H0(iZ0)) {
            C1081g c1081gI0 = I0(2, iZ0);
            aVar.accept(c1081gI0);
            return c1081gI0;
        }
        try {
            return (C1081g) callable.call();
        } catch (Exception e5) {
            Z2 z4 = Z2.s1;
            C1081g c1081g = c0.f14068h;
            K0(z4, 2, c1081g);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "An internal error occurred.", e5);
            return c1081g;
        }
    }

    @Override // com.android.billingclient.api.C1077c, com.android.billingclient.api.AbstractC1076b
    public final void e(final C1090p c1090p, final InterfaceC1087m interfaceC1087m) {
        M0(7, new p062m0.a() { // from class: com.android.billingclient.api.M
            @Override // p062m0.a
            public final void accept(Object obj) {
                C1091q c1091q = new C1091q(new ArrayList(), new ArrayList());
                interfaceC1087m.a((C1081g) obj, c1091q);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.N
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.c*/.e(c1090p, interfaceC1087m);
            }
        });
    }

    @Override // com.android.billingclient.api.C1077c, com.android.billingclient.api.AbstractC1076b
    public final void g(InterfaceC1078d interfaceC1078d) {
        G0();
        super.g(interfaceC1078d);
    }

    X(String str, C1085k c1085k, Context context, h0 h0Var, a0 a0Var, ExecutorService executorService, AbstractC1076b.a aVar) {
        super(null, c1085k, context, null, null, null, aVar);
        this.f14006L = 0;
        this.f14005K = context;
    }

    X(String str, C1085k c1085k, Context context, InterfaceC1089o interfaceC1089o, D d5, a0 a0Var, ExecutorService executorService, AbstractC1076b.a aVar) {
        super(null, c1085k, context, interfaceC1089o, null, null, null, aVar);
        this.f14006L = 0;
        this.f14005K = context;
    }
}
