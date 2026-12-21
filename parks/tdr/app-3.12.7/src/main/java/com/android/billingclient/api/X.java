package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.google.android.gms.internal.play_billing.C3033n0;
import com.google.android.gms.internal.play_billing.EnumC3001g3;
import com.google.android.gms.internal.play_billing.InterfaceFutureC3057s0;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.X3;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.Z3;
import com.google.android.gms.internal.play_billing.c4;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class X extends C2493c {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Context f23483K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private volatile int f23484L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private volatile zzau f23485M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private volatile V f23486N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private volatile ScheduledExecutorService f23487O;

    X(String str, Context context, a0 a0Var, ExecutorService executorService, AbstractC2492b.a aVar) {
        super(null, context, null, null, aVar);
        this.f23484L = 0;
        this.f23483K = context;
    }

    private final synchronized void F0() {
        L0(27);
        try {
            try {
                W w10 = null;
                if (this.f23486N != null && this.f23485M != null) {
                    com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Unbinding from Billing Override Service.");
                    this.f23483K.unbindService(this.f23486N);
                    this.f23486N = new V(this, w10);
                }
                this.f23485M = null;
                if (this.f23487O != null) {
                    this.f23487O.shutdownNow();
                    this.f23487O = null;
                }
            } catch (RuntimeException e10) {
                com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e10);
            }
            this.f23484L = 3;
        } catch (Throwable th) {
            this.f23484L = 3;
            throw th;
        }
    }

    private final synchronized void G0() {
        if (U0()) {
            com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
            L0(26);
            return;
        }
        if (this.f23484L == 1) {
            com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            return;
        }
        if (this.f23484L == 3) {
            com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
            K0(Z2.BILLING_CLIENT_CLOSED, 26, c0.a(-1, "Billing Override Service connection is disconnected."));
            return;
        }
        this.f23484L = 1;
        com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Starting Billing Override Service setup.");
        this.f23486N = new V(this, null);
        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
        Context context = this.f23483K;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        Z2 z10 = Z2.REASON_UNSPECIFIED;
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            z10 = Z2.INTENT_SERVICE_NOT_FOUND;
        } else {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            if (serviceInfo != null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                    z10 = Z2.BILLING_SERVICE_BLOCKED;
                    com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                } else {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    if (context.bindService(intent2, this.f23486N, 1)) {
                        com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Billing Override Service was bonded successfully.");
                        return;
                    } else {
                        z10 = Z2.BILLING_SERVICE_BLOCKED;
                        com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                    }
                }
            }
        }
        this.f23484L = 0;
        com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Billing Override Service unavailable on device.");
        K0(z10, 26, c0.a(2, "Billing Override Service unavailable on device."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H0(int i10) {
        return i10 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2497g I0(int i10, int i11) {
        C2497g c2497gA = c0.a(i11, "Billing override value was set by a license tester.");
        K0(Z2.LICENSE_TESTER_BILLING_OVERRIDE, i10, c2497gA);
        return c2497gA;
    }

    private final InterfaceFutureC3057s0 J0(final int i10) {
        if (U0()) {
            return c4.a(new Z3() { // from class: com.android.billingclient.api.Q
                @Override // com.google.android.gms.internal.play_billing.Z3
                public final Object a(X3 x10) {
                    return X.W0(this.f23470a, i10, x10);
                }
            });
        }
        com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Billing Override Service is not ready.");
        K0(Z2.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY, 28, c0.a(-1, "Billing Override Service connection is disconnected."));
        return C3033n0.a(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(Z2 z10, int i10, C2497g c2497g) {
        int i11 = Z.f23488a;
        R2 r2B = Z.b(z10, i10, c2497g, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(r2B, "ApiFailure should not be null");
        s0().b(r2B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(int i10) {
        int i11 = Z.f23488a;
        W2 w2C = Z.c(i10, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(w2C, "ApiSuccess should not be null");
        s0().i(w2C);
    }

    private final void M0(int i10, p146l0.a aVar, Runnable runnable) {
        C3033n0.c(C3033n0.b(J0(i10), 28500L, TimeUnit.MILLISECONDS, a1()), new U(this, i10, aVar, runnable), i());
    }

    public static /* synthetic */ Object W0(X x10, int i10, X3 x11) {
        String str;
        try {
            if (x10.f23485M == null) {
                throw null;
            }
            zzau zzauVar = x10.f23485M;
            String packageName = x10.f23483K.getPackageName();
            if (i10 == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i10 == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i10 == 4) {
                str = "CONSUME_ASYNC";
            } else if (i10 != 5) {
                str = i10 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            zzauVar.a2(packageName, str, new zzcb(x11));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e10) {
            x10.K0(Z2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, c0.f23538F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "An error occurred while retrieving billing override.", e10);
            x11.b(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int Z0(InterfaceFutureC3057s0 interfaceFutureC3057s0) {
        try {
            return ((Integer) interfaceFutureC3057s0.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e10) {
            K0(Z2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, c0.f23538F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e10);
            return 0;
        } catch (Exception e11) {
            if (e11 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            K0(Z2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, c0.f23538F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "An error occurred while retrieving billing override.", e11);
            return 0;
        }
    }

    private final synchronized ScheduledExecutorService a1() {
        try {
            if (this.f23487O == null) {
                this.f23487O = Executors.newSingleThreadScheduledExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f23487O;
    }

    public final synchronized boolean U0() {
        return (this.f23484L != 2 || this.f23485M == null || this.f23486N == null) ? false : true;
    }

    @Override // com.android.billingclient.api.C2493c, com.android.billingclient.api.AbstractC2492b
    public final void a(final C2498h c2498h, final InterfaceC2499i interfaceC2499i) {
        M0(4, new p146l0.a() { // from class: com.android.billingclient.api.O
            @Override // p146l0.a
            public final void accept(Object obj) {
                interfaceC2499i.a((C2497g) obj, c2498h.a());
            }
        }, new Runnable() { // from class: com.android.billingclient.api.P
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.c*/.a(c2498h, interfaceC2499i);
            }
        });
    }

    @Override // com.android.billingclient.api.C2493c, com.android.billingclient.api.AbstractC2492b
    public final void b() {
        F0();
        super.b();
    }

    @Override // com.android.billingclient.api.C2493c, com.android.billingclient.api.AbstractC2492b
    public final C2497g c(final Activity activity, final C2496f c2496f) {
        p146l0.a aVar = new p146l0.a() { // from class: com.android.billingclient.api.S
            @Override // p146l0.a
            public final void accept(Object obj) {
                super/*com.android.billingclient.api.c*/.v0((C2497g) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.android.billingclient.api.T
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.c*/.c(activity, c2496f);
            }
        };
        int iZ0 = Z0(J0(2));
        if (H0(iZ0)) {
            C2497g c2497gI0 = I0(2, iZ0);
            aVar.accept(c2497gI0);
            return c2497gI0;
        }
        try {
            return (C2497g) callable.call();
        } catch (Exception e10) {
            Z2 z10 = Z2.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            C2497g c2497g = c0.f23546h;
            K0(z10, 2, c2497g);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "An internal error occurred.", e10);
            return c2497g;
        }
    }

    @Override // com.android.billingclient.api.C2493c, com.android.billingclient.api.AbstractC2492b
    public final void e(final C2506p c2506p, final InterfaceC2503m interfaceC2503m) {
        M0(7, new p146l0.a() { // from class: com.android.billingclient.api.M
            @Override // p146l0.a
            public final void accept(Object obj) {
                C2507q c2507q = new C2507q(new ArrayList(), new ArrayList());
                interfaceC2503m.a((C2497g) obj, c2507q);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.N
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.c*/.e(c2506p, interfaceC2503m);
            }
        });
    }

    @Override // com.android.billingclient.api.C2493c, com.android.billingclient.api.AbstractC2492b
    public final void g(InterfaceC2494d interfaceC2494d) {
        G0();
        super.g(interfaceC2494d);
    }

    X(String str, C2501k c2501k, Context context, h0 h0Var, a0 a0Var, ExecutorService executorService, AbstractC2492b.a aVar) {
        super(null, c2501k, context, null, null, null, aVar);
        this.f23484L = 0;
        this.f23483K = context;
    }

    X(String str, C2501k c2501k, Context context, InterfaceC2505o interfaceC2505o, D d10, a0 a0Var, ExecutorService executorService, AbstractC2492b.a aVar) {
        super(null, c2501k, context, interfaceC2505o, null, null, null, aVar);
        this.f23484L = 0;
        this.f23483K = context;
    }
}
