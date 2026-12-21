package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.AbstractC3091z;
import com.google.android.gms.internal.play_billing.C2967a;
import com.google.android.gms.internal.play_billing.C2987e;
import com.google.android.gms.internal.play_billing.C3026l3;
import com.google.android.gms.internal.play_billing.C3033n0;
import com.google.android.gms.internal.play_billing.C3036n3;
import com.google.android.gms.internal.play_billing.C3037o;
import com.google.android.gms.internal.play_billing.D0;
import com.google.android.gms.internal.play_billing.E0;
import com.google.android.gms.internal.play_billing.EnumC3001g3;
import com.google.android.gms.internal.play_billing.InterfaceFutureC3057s0;
import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.P3;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.R3;
import com.google.android.gms.internal.play_billing.T2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.X3;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.Z3;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.zzam;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C2493c extends AbstractC2492b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f23497A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f23498B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f23499C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private C2501k f23500D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f23501E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f23502F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private volatile InterfaceC2494d f23503G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private ExecutorService f23504H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Long f23505I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.r f23506J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f23507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f23508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f23510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f23511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile r0 f23512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f23513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a0 f23514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile zzam f23515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile J f23516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f23517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f23518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f23519m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f23520n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f23521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f23522p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f23523q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f23524r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f23525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f23526t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f23527u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f23528v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f23529w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f23530x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f23531y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f23532z;

    C2493c(String str, Context context, a0 a0Var, ExecutorService executorService, AbstractC2492b.a aVar) {
        this.f23507a = new Object();
        this.f23508b = 0;
        this.f23511e = new Handler(Looper.getMainLooper());
        this.f23519m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f23505I = lValueOf;
        this.f23506J = C2987e.a();
        this.f23509c = "8.0.0";
        String strB0 = b0();
        this.f23510d = strB0;
        this.f23513g = context.getApplicationContext();
        C3026l3 c3026l3O = C3036n3.O();
        c3026l3O.y("8.0.0");
        if (strB0 != null) {
            c3026l3O.z(strB0);
        }
        c3026l3O.w(this.f23513g.getPackageName());
        c3026l3O.t(lValueOf.longValue());
        c3026l3O.x(aVar.f23496f);
        c3026l3O.q(Build.VERSION.SDK_INT);
        c3026l3O.v(772604006L);
        try {
            c3026l3O.r(this.f23513g.getPackageManager().getPackageInfo(this.f23513g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error getting app version code.", th);
        }
        this.f23514h = new e0(this.f23513g, (C3036n3) c3026l3O.m());
        this.f23513g.getPackageName();
        this.f23501E = aVar.f23496f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(int i10) {
        synchronized (this.f23507a) {
            try {
                if (this.f23508b == 3) {
                    return;
                }
                com.google.android.gms.internal.play_billing.G.k("BillingClient", "Setting clientState from " + H(this.f23508b) + " to " + H(i10));
                this.f23508b = i10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Object A0(C2493c c2493c, InterfaceC2499i interfaceC2499i, C2498h c2498h) throws Throwable {
        if (c2493c.F(30000L)) {
            c2493c.u(c2498h, interfaceC2499i);
            return null;
        }
        Z2 z10 = Z2.SERVICE_CONNECTION_NOT_READY;
        C2497g c2497g = c0.f23548j;
        c2493c.f0(z10, 4, c2497g);
        interfaceC2499i.a(c2497g, c2498h.a());
        return null;
    }

    private final synchronized void B() {
        ExecutorService executorService = this.f23504H;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f23504H = null;
        }
    }

    public static /* synthetic */ Object B0(C2493c c2493c, InterfaceC2503m interfaceC2503m, C2506p c2506p) throws JSONException {
        if (!c2493c.F(30000L)) {
            Z2 z10 = Z2.SERVICE_CONNECTION_NOT_READY;
            C2497g c2497g = c0.f23548j;
            c2493c.f0(z10, 7, c2497g);
            interfaceC2503m.a(c2497g, new C2507q(AbstractC3091z.t(), AbstractC3091z.t()));
            return null;
        }
        if (c2493c.f23527u) {
            K kP0 = c2493c.p0(c2506p);
            interfaceC2503m.a(c0.a(kP0.a(), kP0.b()), new C2507q(kP0.c(), kP0.d()));
            return null;
        }
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Querying product details is not supported.");
        Z2 z11 = Z2.PRODUCT_DETAILS_NOT_SUPPORTED;
        C2497g c2497g2 = c0.f23556r;
        c2493c.f0(z11, 7, c2497g2);
        interfaceC2503m.a(c2497g2, new C2507q(AbstractC3091z.t(), AbstractC3091z.t()));
        return null;
    }

    private final void C(InterfaceC2494d interfaceC2494d, int i10) {
        Z2 z10;
        C2497g c2497gX;
        C2497g c2497g;
        synchronized (this.f23507a) {
            try {
                if (G()) {
                    c2497gX = X(i10);
                } else {
                    if (this.f23508b == 1) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Client is already in the process of connecting to billing service.");
                        Z2 z11 = Z2.BILLING_CLIENT_CONNECTING;
                        c2497g = c0.f23542d;
                        z(z11, c2497g, i10);
                    } else if (this.f23508b == 3) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        Z2 z12 = Z2.BILLING_CLIENT_CLOSED;
                        c2497g = c0.f23548j;
                        z(z12, c2497g, i10);
                    } else {
                        A(1);
                        if (i10 == 0) {
                            this.f23503G = interfaceC2494d;
                            i10 = 0;
                        }
                        D();
                        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Starting in-app billing setup.");
                        this.f23516j = new J(this, interfaceC2494d, i10, null);
                        this.f23516j.c();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f23513g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            z10 = Z2.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    z10 = Z2.INVALID_PHONESKY_PACKAGE;
                                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f23509c);
                                    synchronized (this.f23507a) {
                                        try {
                                            if (this.f23508b == 2) {
                                                c2497gX = X(i10);
                                            } else if (this.f23508b != 1) {
                                                com.google.android.gms.internal.play_billing.G.l("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                Z2 z13 = Z2.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                c2497g = c0.f23548j;
                                                z(z13, c2497g, i10);
                                            } else {
                                                J j10 = this.f23516j;
                                                if (i10 > 0 ? this.f23513g.bindService(intent2, 1, i(), j10) : this.f23513g.bindService(intent2, j10, 1)) {
                                                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Service was bonded successfully.");
                                                    c2497gX = null;
                                                } else {
                                                    z10 = Z2.BILLING_SERVICE_BLOCKED;
                                                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                z10 = Z2.INVALID_PHONESKY_PACKAGE;
                                com.google.android.gms.internal.play_billing.G.l("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        A(0);
                        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Billing service unavailable on device.");
                        C2497g c2497g2 = c0.f23540b;
                        z(z10, c2497g2, i10);
                        c2497gX = c2497g2;
                    }
                    c2497gX = c2497g;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c2497gX != null) {
            interfaceC2494d.a(c2497gX);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        synchronized (this.f23507a) {
            if (this.f23516j != null) {
                try {
                    this.f23513g.unbindService(this.f23516j);
                    this.f23515i = null;
                    this.f23516j = null;
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "There was an exception while unbinding service!", th);
                        this.f23515i = null;
                        this.f23516j = null;
                    } catch (Throwable th2) {
                        this.f23515i = null;
                        this.f23516j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean E(long j10) {
        try {
            C2497g c2497g = (C2497g) Z(1).get(3000L, TimeUnit.MILLISECONDS);
            if (c2497g.c() == 0) {
                com.google.android.gms.internal.play_billing.G.k("BillingClient", "Reconnection succeeded with result: " + c2497g.c());
            } else {
                com.google.android.gms.internal.play_billing.G.l("BillingClient", "Reconnection failed with result: " + c2497g.c());
            }
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error during reconnection attempt: ", e10);
        }
        return G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean F(long j10) {
        C3037o c3037oB = C3037o.b(this.f23506J);
        long jA = 30000;
        for (int i10 = 1; i10 <= 3; i10++) {
            try {
                long jMax = Math.max(0L, jA);
                if (jMax <= 0) {
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "No time remaining for reconnection attempt.");
                    return G();
                }
                C2497g c2497g = (C2497g) Z(i10).get(jMax, TimeUnit.MILLISECONDS);
                if (c2497g.c() == 0) {
                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Reconnection succeeded with result: " + c2497g.c());
                    return G();
                }
                com.google.android.gms.internal.play_billing.G.l("BillingClient", "Reconnection failed with result: " + c2497g.c());
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jA = 30000 - c3037oB.a(timeUnit);
                long jPow = ((long) Math.pow(2.0d, i10 - 1)) * 1000;
                if (jA < jPow) {
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return G();
                }
                if (i10 < 3 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jA = 30000 - c3037oB.a(timeUnit);
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error sleeping during reconnection attempt: ", e10);
                    }
                }
            } catch (Exception e11) {
                if (e11 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error during reconnection attempt: ", e11);
            }
        }
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Max retries reached.");
        return G();
    }

    private final boolean G() {
        boolean z10;
        synchronized (this.f23507a) {
            try {
                z10 = false;
                if (this.f23508b == 2 && this.f23515i != null && this.f23516j != null) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    private static final String H(int i10) {
        if (i10 == 0) {
            return "DISCONNECTED";
        }
        if (i10 != 1) {
            return i10 != 2 ? "CLOSED" : "CONNECTED";
        }
        return "CONNECTING";
    }

    static /* bridge */ /* synthetic */ void K(C2493c c2493c, int i10) {
        c2493c.f23519m = i10;
        c2493c.f23499C = i10 >= 26;
        c2493c.f23498B = i10 >= 24;
        c2493c.f23497A = i10 >= 23;
        c2493c.f23532z = i10 >= 22;
        c2493c.f23531y = i10 >= 21;
        c2493c.f23530x = i10 >= 20;
        c2493c.f23529w = i10 >= 19;
        c2493c.f23528v = i10 >= 18;
        c2493c.f23527u = i10 >= 17;
        c2493c.f23526t = i10 >= 16;
        c2493c.f23525s = i10 >= 15;
        c2493c.f23524r = i10 >= 14;
        c2493c.f23523q = i10 >= 12;
        c2493c.f23522p = i10 >= 9;
        c2493c.f23521o = i10 >= 8;
        c2493c.f23520n = i10 >= 6;
    }

    static /* bridge */ /* synthetic */ void M(C2493c c2493c, int i10) {
        if (i10 != 0) {
            c2493c.A(0);
            return;
        }
        synchronized (c2493c.f23507a) {
            try {
                if (c2493c.f23508b == 3) {
                    return;
                }
                c2493c.A(2);
                r0 r0Var = c2493c.f23512f != null ? c2493c.f23512f : null;
                if (r0Var != null) {
                    r0Var.g(c2493c.f23531y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean Q(C2493c c2493c) {
        boolean z10;
        synchronized (c2493c.f23507a) {
            z10 = true;
            if (c2493c.f23508b != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle T(int i10, String str, String str2, C2496f c2496f, Bundle bundle) throws Exception {
        zzam zzamVar;
        try {
            synchronized (this.f23507a) {
                zzamVar = this.f23515i;
            }
            return zzamVar == null ? com.google.android.gms.internal.play_billing.G.d(c0.f23548j, Z2.SERVICE_RESET_TO_NULL) : zzamVar.z1(i10, this.f23513g.getPackageName(), str, str2, null, bundle);
        } catch (DeadObjectException e10) {
            return com.google.android.gms.internal.play_billing.G.e(c0.f23548j, Z2.LAUNCH_BILLING_FLOW_EXCEPTION, Z.a(e10));
        } catch (Exception e11) {
            return com.google.android.gms.internal.play_billing.G.e(c0.f23546h, Z2.LAUNCH_BILLING_FLOW_EXCEPTION, Z.a(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle U(String str, String str2) throws Exception {
        zzam zzamVar;
        try {
            synchronized (this.f23507a) {
                zzamVar = this.f23515i;
            }
            return zzamVar == null ? com.google.android.gms.internal.play_billing.G.d(c0.f23548j, Z2.SERVICE_RESET_TO_NULL) : zzamVar.y3(3, this.f23513g.getPackageName(), str, str2, null);
        } catch (DeadObjectException e10) {
            return com.google.android.gms.internal.play_billing.G.e(c0.f23548j, Z2.LAUNCH_BILLING_FLOW_EXCEPTION, Z.a(e10));
        } catch (Exception e11) {
            return com.google.android.gms.internal.play_billing.G.e(c0.f23546h, Z2.LAUNCH_BILLING_FLOW_EXCEPTION, Z.a(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler V() {
        return Looper.myLooper() == null ? this.f23511e : new Handler(Looper.myLooper());
    }

    private final K W(C2497g c2497g, Z2 z10, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.G.m("BillingClient", str, exc);
        h0(z10, 7, c2497g, Z.a(exc));
        return new K(c2497g.c(), c2497g.a(), new ArrayList(), new ArrayList());
    }

    private final C2497g X(int i10) {
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Service connection is valid. No need to re-initialize.");
        T2 t2J = W2.J();
        t2J.t(6);
        P3 p3I = R3.I();
        p3I.t(true);
        p3I.q(i10 > 0);
        p3I.r(i10);
        t2J.s(p3I);
        y((W2) t2J.m());
        return c0.f23547i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2497g Y() {
        int[] iArr = {0, 3};
        synchronized (this.f23507a) {
            for (int i10 = 0; i10 < 2; i10++) {
                if (this.f23508b == iArr[i10]) {
                    return c0.f23548j;
                }
            }
            return c0.f23546h;
        }
    }

    private final InterfaceFutureC3057s0 Z(final int i10) {
        if (this.f23501E && !G()) {
            return c4.a(new Z3() { // from class: com.android.billingclient.api.t0
                @Override // com.google.android.gms.internal.play_billing.Z3
                public final Object a(X3 x10) {
                    return C2493c.z0(this.f23687a, i10, x10);
                }
            });
        }
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Already connected or not opted into auto reconnection.");
        return C3033n0.a(c0.f23547i);
    }

    private final String a0(C2506p c2506p) {
        if (TextUtils.isEmpty(null)) {
            return this.f23513g.getPackageName();
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static String b0() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    private final n0 d0(int i10, C2497g c2497g, Z2 z10, String str, Exception exc) {
        h0(z10, 9, c2497g, Z.a(exc));
        com.google.android.gms.internal.play_billing.G.m("BillingClient", str, exc);
        return new n0(c2497g, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:67:0x018c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01df  */
    /* JADX WARN: Code duplicated, block: B:96:0x0165 A[SYNTHETIC] */
    public final n0 e0(String str, boolean z10, int i10) {
        zzam zzamVar;
        int i11;
        int i12;
        Bundle bundleV1;
        C2497g c2497gA;
        Z2 z11;
        ArrayList<String> stringArrayList;
        ArrayList<String> stringArrayList2;
        ArrayList<String> stringArrayList3;
        int i13;
        boolean z12;
        Purchase purchase;
        C2493c c2493c = this;
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z13 = c2493c.f23522p;
        boolean z14 = c2493c.f23529w;
        boolean zA = c2493c.f23500D.a();
        boolean zB = c2493c.f23500D.b();
        long jLongValue = c2493c.f23505I.longValue();
        Bundle bundle = new Bundle();
        com.google.android.gms.internal.play_billing.G.c(bundle, c2493c.f23509c, c2493c.f23510d, jLongValue);
        if (z13 && zA) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z14 && zB) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        String string = null;
        do {
            try {
                synchronized (c2493c.f23507a) {
                    zzamVar = c2493c.f23515i;
                }
                if (zzamVar == null) {
                    return c2493c.d0(9, c0.f23548j, Z2.SERVICE_RESET_TO_NULL, "Service has been reset to null", null);
                }
                if (c2493c.f23522p) {
                    if (c2493c.f23499C) {
                        i12 = 26;
                    } else if (c2493c.f23498B) {
                        i12 = 24;
                    } else {
                        if (c2493c.f23529w) {
                            i12 = 19;
                        } else {
                            i11 = 9;
                        }
                        bundleV1 = zzamVar.V1(i11, c2493c.f23513g.getPackageName(), str, string, bundle);
                    }
                    i11 = i12;
                    bundleV1 = zzamVar.V1(i11, c2493c.f23513g.getPackageName(), str, string, bundle);
                } else {
                    bundleV1 = zzamVar.e1(3, c2493c.f23513g.getPackageName(), str, string);
                }
                C2497g c2497g = c0.f23546h;
                if (bundleV1 == null) {
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("%s got null owned items list", "getPurchase()"));
                    z11 = Z2.NULL_OWNED_ITEMS_LIST;
                } else {
                    int iB = com.google.android.gms.internal.play_billing.G.b(bundleV1, "BillingClient");
                    String strH = com.google.android.gms.internal.play_billing.G.h(bundleV1, "BillingClient");
                    C2497g.a aVarD = C2497g.d();
                    aVarD.d(iB);
                    aVarD.b(strH);
                    c2497gA = aVarD.a();
                    if (iB != 0) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("%s failed. Response code: %s", "getPurchase()", Integer.valueOf(iB)));
                        z11 = Z2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                    } else if (bundleV1.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleV1.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleV1.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList4 = bundleV1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList5 = bundleV1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList6 = bundleV1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList4 == null) {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", "getPurchase()"));
                            z11 = Z2.NULL_SKUS_LIST;
                        } else if (stringArrayList5 == null) {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("Bundle returned from %s contains null purchases list.", "getPurchase()"));
                            z11 = Z2.NULL_PURCHASES_LIST;
                        } else if (stringArrayList6 == null) {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("Bundle returned from %s contains null signatures list.", "getPurchase()"));
                            z11 = Z2.NULL_SIGNATURES_LIST;
                        } else {
                            c2497gA = c0.f23547i;
                            z11 = Z2.REASON_UNSPECIFIED;
                        }
                    } else {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", "getPurchase()"));
                        z11 = Z2.MISSING_REQUIRED_PURCHASE_KEY;
                    }
                    if (c2497gA != c0.f23547i) {
                        return c2493c.d0(9, c2497gA, z11, "Purchase bundle invalid", null);
                    }
                    stringArrayList = bundleV1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    stringArrayList2 = bundleV1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    stringArrayList3 = bundleV1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    z12 = false;
                    for (i13 = 0; i13 < stringArrayList2.size(); i13++) {
                        String str2 = stringArrayList2.get(i13);
                        String str3 = stringArrayList3.get(i13);
                        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i13))));
                        try {
                            purchase = new Purchase(str2, str3);
                            if (TextUtils.isEmpty(purchase.e())) {
                                com.google.android.gms.internal.play_billing.G.l("BillingClient", "BUG: empty/null token!");
                                z12 = true;
                            }
                            arrayList.add(purchase);
                        } catch (JSONException e10) {
                            return d0(9, c0.f23546h, Z2.ERROR_DECODING_PURCHASE_DATA, "Got an exception trying to decode the purchase!", e10);
                        }
                    }
                    c2493c = this;
                    if (z12) {
                        c2493c.f0(Z2.EMPTY_PURCHASE_TOKEN, 9, c2497g);
                    }
                    string = bundleV1.getString("INAPP_CONTINUATION_TOKEN");
                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                }
                c2497gA = c2497g;
                if (c2497gA != c0.f23547i) {
                    return c2493c.d0(9, c2497gA, z11, "Purchase bundle invalid", null);
                }
                stringArrayList = bundleV1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                stringArrayList2 = bundleV1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                stringArrayList3 = bundleV1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                z12 = false;
                while (i13 < stringArrayList2.size()) {
                    String str4 = stringArrayList2.get(i13);
                    String str5 = stringArrayList3.get(i13);
                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i13))));
                    purchase = new Purchase(str4, str5);
                    if (TextUtils.isEmpty(purchase.e())) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", "BUG: empty/null token!");
                        z12 = true;
                    }
                    arrayList.add(purchase);
                }
                c2493c = this;
                if (z12) {
                    c2493c.f0(Z2.EMPTY_PURCHASE_TOKEN, 9, c2497g);
                }
                string = bundleV1.getString("INAPP_CONTINUATION_TOKEN");
                com.google.android.gms.internal.play_billing.G.k("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
            } catch (DeadObjectException e11) {
                return d0(9, c0.f23548j, Z2.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e11);
            } catch (Exception e12) {
                return c2493c.d0(9, c0.f23546h, Z2.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e12);
            }
        } while (!TextUtils.isEmpty(string));
        return new n0(c0.f23547i, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(Z2 z10, int i10, C2497g c2497g) {
        try {
            int i11 = Z.f23488a;
            w(Z.b(z10, i10, c2497g, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    private final void g0(Z2 z10, int i10, C2497g c2497g, long j10) {
        try {
            int i11 = Z.f23488a;
            try {
                this.f23514h.d(Z.b(z10, 2, c2497g, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23519m, j10);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th2);
        }
    }

    private void h(Context context, InterfaceC2505o interfaceC2505o, C2501k c2501k, D d10, String str, a0 a0Var, AbstractC2492b.a aVar) {
        this.f23513g = context.getApplicationContext();
        C3026l3 c3026l3O = C3036n3.O();
        c3026l3O.y(str);
        String str2 = this.f23510d;
        if (str2 != null) {
            c3026l3O.z(str2);
        }
        c3026l3O.w(this.f23513g.getPackageName());
        c3026l3O.t(this.f23505I.longValue());
        c3026l3O.x(aVar.f23496f);
        c3026l3O.q(Build.VERSION.SDK_INT);
        c3026l3O.v(772604006L);
        try {
            c3026l3O.r(this.f23513g.getPackageManager().getPackageInfo(this.f23513g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error getting app version code.", th);
        }
        if (a0Var != null) {
            this.f23514h = a0Var;
        } else {
            this.f23514h = new e0(this.f23513g, (C3036n3) c3026l3O.m());
        }
        if (interfaceC2505o == null) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f23512f = new r0(this.f23513g, interfaceC2505o, null, d10, null, this.f23514h);
        this.f23500D = c2501k;
        this.f23502F = d10 != null;
        this.f23513g.getPackageName();
        this.f23501E = aVar.f23496f;
    }

    private final void h0(Z2 z10, int i10, C2497g c2497g, String str) {
        try {
            int i11 = Z.f23488a;
            w(Z.b(z10, i10, c2497g, str, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    private final void i0(Z2 z10, int i10, C2497g c2497g, long j10, boolean z11) {
        try {
            int i11 = Z.f23488a;
            x(Z.b(z10, 2, c2497g, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), j10, z11);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    static Future j(Callable callable, long j10, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.v
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j10 * 0.95d));
            return futureSubmit;
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    private final void j0(Z2 z10, int i10, C2497g c2497g, String str, long j10, boolean z11) {
        try {
            int i11 = Z.f23488a;
            x(Z.b(z10, 2, c2497g, str, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), j10, z11);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ void k(C2493c c2493c, InterfaceC2499i interfaceC2499i, C2498h c2498h) {
        Z2 z10 = Z2.EXECUTE_ASYNC_TIMEOUT;
        C2497g c2497g = c0.f23549k;
        c2493c.f0(z10, 4, c2497g);
        interfaceC2499i.a(c2497g, c2498h.a());
    }

    private void k0(int i10) {
        try {
            int i11 = Z.f23488a;
            y(Z.c(i10, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ void l(C2493c c2493c, InterfaceC2504n interfaceC2504n) {
        Z2 z10 = Z2.EXECUTE_ASYNC_TIMEOUT;
        C2497g c2497g = c0.f23549k;
        c2493c.f0(z10, 9, c2497g);
        interfaceC2504n.a(c2497g, AbstractC3091z.t());
    }

    public static /* synthetic */ void m(C2493c c2493c, InterfaceC2503m interfaceC2503m) {
        Z2 z10 = Z2.EXECUTE_ASYNC_TIMEOUT;
        C2497g c2497g = c0.f23549k;
        c2493c.f0(z10, 7, c2497g);
        interfaceC2503m.a(c2497g, new C2507q(AbstractC3091z.t(), AbstractC3091z.t()));
    }

    public static /* synthetic */ void n(C2493c c2493c, C2497g c2497g) {
        if (c2493c.f23512f.d() != null) {
            c2493c.f23512f.d().a(c2497g, null);
        } else {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00b2 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.billingclient.api.c] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.billingclient.api.c] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void u(C2498h c2498h, InterfaceC2499i interfaceC2499i) throws Throwable {
        ?? r10;
        zzam zzamVar;
        int iJ0;
        String strH;
        String strA = c2498h.a();
        try {
            StringBuilder sb2 = new StringBuilder();
            r10 = "Consuming purchase with token: ";
            sb2.append("Consuming purchase with token: ");
            sb2.append(strA);
            com.google.android.gms.internal.play_billing.G.k("BillingClient", sb2.toString());
            synchronized (this.f23507a) {
                try {
                    try {
                        zzamVar = this.f23515i;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            throw th;
                        }
                    }
                } catch (DeadObjectException e10) {
                    e = e10;
                } catch (Exception e11) {
                    e = e11;
                    r10.v(interfaceC2499i, strA, c0.f23546h, Z2.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                }
            }
            if (zzamVar == null) {
                v(interfaceC2499i, strA, c0.f23548j, Z2.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                return;
            }
            if (this.f23522p) {
                String packageName = this.f23513g.getPackageName();
                boolean z10 = this.f23522p;
                String str = this.f23509c;
                String str2 = this.f23510d;
                long jLongValue = this.f23505I.longValue();
                Bundle bundle = new Bundle();
                if (z10) {
                    com.google.android.gms.internal.play_billing.G.c(bundle, str, str2, jLongValue);
                }
                Bundle bundleK2 = zzamVar.K2(9, packageName, strA, bundle);
                iJ0 = bundleK2.getInt("RESPONSE_CODE");
                strH = com.google.android.gms.internal.play_billing.G.h(bundleK2, "BillingClient");
            } else {
                iJ0 = zzamVar.j0(3, this.f23513g.getPackageName(), strA);
                strH = "";
            }
            C2497g c2497gA = c0.a(iJ0, strH);
            if (iJ0 == 0) {
                com.google.android.gms.internal.play_billing.G.k("BillingClient", "Successfully consumed purchase.");
                interfaceC2499i.a(c2497gA, strA);
                return;
            }
            v(interfaceC2499i, strA, c2497gA, Z2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "Error consuming purchase with token. Response code: " + iJ0, null);
            return;
        } catch (DeadObjectException e12) {
            e = e12;
            r10 = this;
        } catch (Exception e13) {
            e = e13;
            r10 = this;
        }
        r10.v(interfaceC2499i, strA, c0.f23548j, Z2.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
    }

    static /* bridge */ /* synthetic */ C2497g u0(Exception exc) {
        return exc instanceof DeadObjectException ? c0.f23548j : c0.f23546h;
    }

    private final void v(InterfaceC2499i interfaceC2499i, String str, C2497g c2497g, Z2 z10, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.G.m("BillingClient", str2, exc);
        h0(z10, 4, c2497g, Z.a(exc));
        interfaceC2499i.a(c2497g, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(R2 r10) {
        try {
            this.f23514h.k(r10, this.f23519m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    private final void x(R2 r10, long j10, boolean z10) {
        try {
            this.f23514h.a(r10, this.f23519m, j10, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(W2 w10) {
        try {
            this.f23514h.f(w10, this.f23519m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(Z2 z10, C2497g c2497g, int i10) {
        try {
            int i11 = Z.f23488a;
            P2 p10 = (P2) Z.b(z10, 6, c2497g, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED).q();
            P3 p3I = R3.I();
            p3I.q(i10 > 0);
            p3I.r(i10);
            p10.t(p3I);
            w((R2) p10.m());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ Object z0(C2493c c2493c, int i10, X3 x10) {
        c2493c.C(new G(c2493c, x10), i10);
        return "reconnectIfNeeded";
    }

    public final void O(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f23511e.post(runnable);
        }
    }

    @Override // com.android.billingclient.api.AbstractC2492b
    public void a(final C2498h c2498h, final InterfaceC2499i interfaceC2499i) {
        if (j(new Callable() { // from class: com.android.billingclient.api.w
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                C2493c.A0(this.f23702a, interfaceC2499i, c2498h);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.y
            @Override // java.lang.Runnable
            public final void run() {
                C2493c.k(this.f23708a, interfaceC2499i, c2498h);
            }
        }, V(), i()) == null) {
            C2497g c2497gY = Y();
            f0(Z2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 4, c2497gY);
            interfaceC2499i.a(c2497gY, c2498h.a());
        }
    }

    @Override // com.android.billingclient.api.AbstractC2492b
    public void b() {
        k0(12);
        synchronized (this.f23507a) {
            try {
                if (this.f23512f != null) {
                    this.f23512f.f();
                    try {
                        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Unbinding from service.");
                        D();
                    } catch (Throwable th) {
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "There was an exception while unbinding from the service while ending connection!", th);
                    }
                    try {
                        B();
                        A(3);
                    } catch (Throwable th2) {
                        try {
                            com.google.android.gms.internal.play_billing.G.m("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th2);
                            A(3);
                        } catch (Throwable th3) {
                            A(3);
                            this.f23503G = null;
                            throw th3;
                        }
                    }
                    this.f23503G = null;
                } else {
                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Unbinding from service.");
                    D();
                    B();
                    A(3);
                    this.f23503G = null;
                }
            } catch (Throwable th4) {
                com.google.android.gms.internal.play_billing.G.m("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th4);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:188:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:191:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:192:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:194:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:204:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:206:0x04ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:208:0x0504  */
    /* JADX WARN: Code duplicated, block: B:210:0x0508  */
    /* JADX WARN: Code duplicated, block: B:211:0x050b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.android.billingclient.api.c] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v0, types: [long] */
    /* JADX WARN: Type inference failed for: r6v1, types: [long] */
    @Override // com.android.billingclient.api.AbstractC2492b
    public C2497g c(Activity activity, C2496f c2496f) {
        boolean zD;
        String strC;
        String strD;
        long j10;
        Future futureJ;
        ?? r10;
        ?? r11;
        ?? r12;
        Z2 z2A;
        Object obj;
        String str;
        boolean z10;
        C2496f.b bVar;
        boolean z11;
        long j11;
        boolean z12;
        Intent intent;
        int i10;
        long jNextLong = new Random().nextLong();
        if (this.f23512f == null || this.f23512f.d() == null) {
            Z2 z13 = Z2.MISSING_LISTENER;
            C2497g c2497g = c0.f23537E;
            g0(z13, 2, c2497g, jNextLong);
            return c2497g;
        }
        if (!E(3000L)) {
            Z2 z14 = Z2.SERVICE_CONNECTION_NOT_READY;
            C2497g c2497g2 = c0.f23548j;
            g0(z14, 2, c2497g2, jNextLong);
            v0(c2497g2);
            return c2497g2;
        }
        synchronized (this.f23507a) {
            try {
                zD = this.f23516j != null ? this.f23516j.d() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList<SkuDetails> arrayListK = c2496f.k();
        List listL = c2496f.l();
        String string = null;
        SkuDetails skuDetails = (SkuDetails) com.google.android.gms.internal.play_billing.E.a(arrayListK, null);
        C2496f.b bVar2 = (C2496f.b) com.google.android.gms.internal.play_billing.E.a(listL, null);
        if (skuDetails != null) {
            strC = skuDetails.a();
            strD = skuDetails.b();
        } else {
            strC = bVar2.b().c();
            strD = bVar2.b().d();
        }
        if (strD.equals("subs") && !this.f23517k) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Current client doesn't support subscriptions.");
            Z2 z15 = Z2.SUBSCRIPTIONS_NOT_SUPPORTED;
            C2497g c2497g3 = c0.f23550l;
            i0(z15, 2, c2497g3, jNextLong, zD);
            v0(c2497g3);
            return c2497g3;
        }
        if (c2496f.u() && !this.f23520n) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Current client doesn't support extra params for buy intent.");
            Z2 z16 = Z2.EXTRA_PARAMS_NOT_SUPPORTED;
            C2497g c2497g4 = c0.f23544f;
            i0(z16, 2, c2497g4, jNextLong, zD);
            v0(c2497g4);
            return c2497g4;
        }
        if (arrayListK.size() > 1 && !this.f23526t) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Current client doesn't support multi-item purchases.");
            Z2 z17 = Z2.MULTI_ITEM_NOT_SUPPORTED;
            C2497g c2497g5 = c0.f23554p;
            i0(z17, 2, c2497g5, jNextLong, zD);
            v0(c2497g5);
            return c2497g5;
        }
        if (!listL.isEmpty() && !this.f23527u) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            Z2 z18 = Z2.PRODUCT_DETAILS_NOT_SUPPORTED;
            C2497g c2497g6 = c0.f23556r;
            i0(z18, 2, c2497g6, jNextLong, zD);
            v0(c2497g6);
            return c2497g6;
        }
        C2497g c2497gE = c2496f.e();
        if (c2497gE != c0.f23547i) {
            i0(Z2.INVALID_BILLING_FLOW_PARAMS, 2, c2497gE, jNextLong, zD);
            v0(c2497gE);
            return c2497gE;
        }
        if (this.f23520n) {
            boolean z19 = this.f23522p;
            boolean z20 = this.f23529w;
            boolean zA = this.f23500D.a();
            boolean zB = this.f23500D.b();
            boolean z21 = this.f23502F;
            String str2 = this.f23509c;
            String str3 = this.f23510d;
            boolean z22 = zD;
            long jLongValue = this.f23505I.longValue();
            this.f23513g.getPackageName();
            int i11 = com.google.android.gms.internal.play_billing.G.f28781a;
            final Bundle bundle = new Bundle();
            com.google.android.gms.internal.play_billing.G.c(bundle, str2, str3, jLongValue);
            bundle.putLong("billingClientTransactionId", jNextLong);
            if (c2496f.c() != 0) {
                bundle.putInt("prorationMode", c2496f.c());
            }
            if (!TextUtils.isEmpty(c2496f.f())) {
                bundle.putString("accountId", c2496f.f());
            }
            if (!TextUtils.isEmpty(c2496f.g())) {
                bundle.putString("obfuscatedProfileId", c2496f.g());
            }
            if (c2496f.t()) {
                bundle.putBoolean("isOfferPersonalizedByDeveloper", true);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(null)));
            }
            if (!TextUtils.isEmpty(c2496f.i())) {
                bundle.putString("oldSkuPurchaseToken", c2496f.i());
            }
            c2496f.h();
            if (TextUtils.isEmpty(null)) {
                str = null;
            } else {
                c2496f.h();
                str = null;
                bundle.putString("oldSkuPurchaseId", null);
            }
            if (!TextUtils.isEmpty(c2496f.j())) {
                bundle.putString("originalExternalTransactionId", c2496f.j());
            }
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("paymentsPurchaseParams", str);
            }
            if (z19 && zA) {
                z10 = true;
                bundle.putBoolean("enablePendingPurchases", true);
            } else {
                z10 = true;
            }
            if (z20 && zB) {
                bundle.putBoolean("enablePendingPurchaseForSubscriptions", z10);
            }
            if (z21) {
                bundle.putBoolean("enableAlternativeBilling", z10);
            }
            c2496f.d();
            c2496f.b();
            ArrayList arrayList = new ArrayList();
            for (C2496f.b bVar3 : c2496f.l()) {
            }
            if (!arrayList.isEmpty()) {
                D0 d0E = E0.E();
                d0E.q(arrayList);
                bundle.putByteArray("subscriptionProductReplacementParamsList", ((E0) d0E.m()).a());
            }
            if (arrayListK.isEmpty()) {
                long j12 = jNextLong;
                bVar = bVar2;
                ArrayList<String> arrayList2 = new ArrayList<>(listL.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>(listL.size() - 1);
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<String> arrayList6 = new ArrayList<>();
                ArrayList<Integer> arrayList7 = new ArrayList<>();
                for (int i12 = 0; i12 < listL.size(); i12++) {
                    C2496f.b bVar4 = (C2496f.b) listL.get(i12);
                    C2502l c2502lB = bVar4.b();
                    if (!c2502lB.g().isEmpty()) {
                        arrayList4.add(c2502lB.g());
                    }
                    arrayList5.add(bVar4.c());
                    String strH = c2502lB.h();
                    if (c2502lB.i() != null && !c2502lB.i().isEmpty()) {
                        for (C2502l.b bVar5 : c2502lB.i()) {
                            if (!TextUtils.isEmpty(bVar5.c())) {
                                strH = bVar5.c();
                                break;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strH)) {
                        arrayList6.add(strH);
                    }
                    if (i12 > 0) {
                        arrayList2.add(((C2496f.b) listL.get(i12)).b().c());
                        arrayList3.add(((C2496f.b) listL.get(i12)).b().d());
                    }
                }
                z11 = true;
                bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                if (!arrayList7.isEmpty()) {
                    bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                }
                if (!arrayList4.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList4);
                }
                if (!arrayList6.isEmpty()) {
                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                }
                j11 = j12;
                if (!arrayList2.isEmpty()) {
                    bundle.putStringArrayList("additionalSkus", arrayList2);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList3);
                    j11 = j12;
                }
            } else {
                ArrayList<String> arrayList8 = new ArrayList<>();
                ArrayList<String> arrayList9 = new ArrayList<>();
                ArrayList<String> arrayList10 = new ArrayList<>();
                ArrayList<Integer> arrayList11 = new ArrayList<>();
                ArrayList<String> arrayList12 = new ArrayList<>();
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                boolean z26 = false;
                long j13 = jNextLong;
                for (SkuDetails skuDetails2 : arrayListK) {
                    if (!skuDetails2.h().isEmpty()) {
                        arrayList8.add(skuDetails2.h());
                    }
                    String strE = skuDetails2.e();
                    String strD2 = skuDetails2.d();
                    int iC = skuDetails2.c();
                    C2496f.b bVar6 = bVar2;
                    String strG = skuDetails2.g();
                    arrayList9.add(strE);
                    z23 |= !TextUtils.isEmpty(strE);
                    arrayList10.add(strD2);
                    z24 |= !TextUtils.isEmpty(strD2);
                    arrayList11.add(Integer.valueOf(iC));
                    z25 |= iC != 0;
                    z26 |= !TextUtils.isEmpty(strG);
                    arrayList12.add(strG);
                    j13 = j13;
                    bVar2 = bVar6;
                }
                long j14 = j13;
                bVar = bVar2;
                if (!arrayList8.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList8);
                }
                if (z23) {
                    bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList9);
                }
                if (z24) {
                    bundle.putStringArrayList("SKU_OFFER_ID_LIST", arrayList10);
                }
                if (z25) {
                    bundle.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList11);
                }
                if (z26) {
                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList12);
                }
                if (arrayListK.size() > 1) {
                    ArrayList<String> arrayList13 = new ArrayList<>(arrayListK.size() - 1);
                    ArrayList<String> arrayList14 = new ArrayList<>(arrayListK.size() - 1);
                    for (int i13 = 1; i13 < arrayListK.size(); i13++) {
                        arrayList13.add(((SkuDetails) arrayListK.get(i13)).a());
                        arrayList14.add(((SkuDetails) arrayListK.get(i13)).b());
                    }
                    bundle.putStringArrayList("additionalSkus", arrayList13);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList14);
                    z11 = true;
                    j11 = j14;
                } else {
                    z11 = true;
                    j11 = j14;
                }
            }
            if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f23524r) {
                Z2 z27 = Z2.OFFER_ID_TOKEN_NOT_SUPPORTED;
                C2497g c2497g7 = c0.f23555q;
                i0(z27, 2, c2497g7, j11, z22);
                v0(c2497g7);
                return c2497g7;
            }
            zD = z22;
            if (skuDetails == null || TextUtils.isEmpty(skuDetails.f())) {
                if (bVar == null || TextUtils.isEmpty(bVar.b().f())) {
                    z12 = false;
                } else {
                    bundle.putString("skuPackageName", bVar.b().f());
                }
                string = null;
                if (!TextUtils.isEmpty(null)) {
                    bundle.putString("accountName", null);
                }
                intent = activity.getIntent();
                if (intent == null) {
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "Activity's intent is null.");
                } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                    String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                    bundle.putString("proxyPackage", stringExtra);
                    try {
                        bundle.putString("proxyPackageVersion", this.f23513g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                    } catch (PackageManager.NameNotFoundException unused) {
                        bundle.putString("proxyPackageVersion", "package not found");
                    }
                }
                if (!this.f23527u && !listL.isEmpty()) {
                    i10 = 17;
                } else if (!this.f23525s && z12) {
                    i10 = 15;
                } else if (this.f23522p) {
                    i10 = 9;
                } else {
                    i10 = 6;
                }
                final int i14 = i10;
                final C2496f c2496f2 = c2496f;
                final String str4 = strC;
                final String str5 = strD;
                futureJ = j(new Callable() { // from class: com.android.billingclient.api.u0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.f23691a.T(i14, str4, str5, c2496f2, bundle);
                    }
                }, 5000L, null, this.f23511e, i());
                r10 = c2496f2;
                j10 = j11;
            } else {
                bundle.putString("skuPackageName", skuDetails.f());
            }
            z12 = z11;
            string = null;
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("accountName", null);
            }
            intent = activity.getIntent();
            if (intent == null) {
                com.google.android.gms.internal.play_billing.G.l("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra2 = intent.getStringExtra("PROXY_PACKAGE");
                bundle.putString("proxyPackage", stringExtra2);
                bundle.putString("proxyPackageVersion", this.f23513g.getPackageManager().getPackageInfo(stringExtra2, 0).versionName);
            }
            if (!this.f23527u) {
                if (!this.f23525s) {
                    if (this.f23522p) {
                        i10 = 9;
                    } else {
                        i10 = 6;
                    }
                } else if (this.f23522p) {
                    i10 = 9;
                } else {
                    i10 = 6;
                }
            } else if (!this.f23525s) {
                if (this.f23522p) {
                    i10 = 9;
                } else {
                    i10 = 6;
                }
            } else if (this.f23522p) {
                i10 = 9;
            } else {
                i10 = 6;
            }
            final int i15 = i10;
            final C2496f c2496f3 = c2496f;
            final String str6 = strC;
            final String str7 = strD;
            futureJ = j(new Callable() { // from class: com.android.billingclient.api.u0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f23691a.T(i15, str6, str7, c2496f3, bundle);
                }
            }, 5000L, null, this.f23511e, i());
            r10 = c2496f3;
            j10 = j11;
        } else {
            j10 = jNextLong;
            final String str8 = strC;
            final String str9 = strD;
            futureJ = j(new Callable() { // from class: com.android.billingclient.api.v0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f23699a.U(str8, str9);
                }
            }, 5000L, null, this.f23511e, i());
            r10 = jNextLong;
        }
        try {
            try {
                if (futureJ != null) {
                    long j15 = j10;
                    Bundle bundle2 = (Bundle) futureJ.get(5000L, TimeUnit.MILLISECONDS);
                    int iB = com.google.android.gms.internal.play_billing.G.b(bundle2, "BillingClient");
                    String strH2 = com.google.android.gms.internal.play_billing.G.h(bundle2, "BillingClient");
                    if (iB == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j15);
                        intent2.putExtra("wasServiceAutoReconnected", zD);
                        activity.startActivity(intent2);
                        return c0.f23547i;
                    }
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "Unable to buy item, Error response code: " + iB);
                    C2497g c2497gA = c0.a(iB, strH2);
                    try {
                        if (bundle2 == null || (obj = bundle2.get("LOG_REASON")) == null) {
                            z2A = Z2.REASON_UNSPECIFIED;
                        } else if (obj instanceof Integer) {
                            z2A = Z2.a(((Integer) obj).intValue());
                        } else {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                            z2A = Z2.REASON_UNSPECIFIED;
                        }
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                        z2A = Z2.REASON_UNSPECIFIED;
                    }
                    if (z2A == Z2.REASON_UNSPECIFIED) {
                        z2A = Z2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                    }
                    Z2 z28 = z2A;
                    if (bundle2 != null) {
                        try {
                            string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                        } catch (Throwable th3) {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                        }
                    }
                    try {
                        j0(z28, 2, c2497gA, string, j15, zD);
                        v0(c2497gA);
                        return c2497gA;
                    } catch (CancellationException | TimeoutException e10) {
                        e = e10;
                        r12 = j15;
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        Z2 z29 = Z2.LAUNCH_BILLING_FLOW_TIMEOUT;
                        C2497g c2497g8 = c0.f23549k;
                        j0(z29, 2, c2497g8, Z.a(e), r12, zD);
                        v0(c2497g8);
                        return c2497g8;
                    } catch (Exception e11) {
                        e = e11;
                        r11 = j15;
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        Z2 z30 = Z2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        C2497g c2497g9 = c0.f23548j;
                        j0(z30, 2, c2497g9, Z.a(e), r11, zD);
                        v0(c2497g9);
                        return c2497g9;
                    }
                }
                try {
                    Z2 z31 = Z2.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                    C2497g c2497g10 = c0.f23541c;
                    boolean z32 = zD;
                    long j16 = j10;
                    try {
                        i0(z31, 2, c2497g10, j16, z32);
                        v0(c2497g10);
                        return c2497g10;
                    } catch (CancellationException | TimeoutException e12) {
                        e = e12;
                        zD = z32;
                        r12 = j16;
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        Z2 z210 = Z2.LAUNCH_BILLING_FLOW_TIMEOUT;
                        C2497g c2497g11 = c0.f23549k;
                        j0(z210, 2, c2497g11, Z.a(e), r12, zD);
                        v0(c2497g11);
                        return c2497g11;
                    } catch (Exception e13) {
                        e = e13;
                        zD = z32;
                        r11 = j16;
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        Z2 z33 = Z2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        C2497g c2497g12 = c0.f23548j;
                        j0(z33, 2, c2497g12, Z.a(e), r11, zD);
                        v0(c2497g12);
                        return c2497g12;
                    }
                } catch (CancellationException | TimeoutException e14) {
                    e = e14;
                    r12 = j10;
                } catch (Exception e15) {
                    e = e15;
                    r11 = j10;
                }
            } catch (Exception e16) {
                e = e16;
                r11 = r10;
            }
        } catch (CancellationException | TimeoutException e17) {
            e = e17;
            r12 = r10;
        }
    }

    @Override // com.android.billingclient.api.AbstractC2492b
    public void e(final C2506p c2506p, final InterfaceC2503m interfaceC2503m) {
        if (j(new Callable() { // from class: com.android.billingclient.api.x
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                C2493c.B0(this.f23705a, interfaceC2503m, c2506p);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.z
            @Override // java.lang.Runnable
            public final void run() {
                C2493c.m(this.f23711a, interfaceC2503m);
            }
        }, V(), i()) == null) {
            C2497g c2497gY = Y();
            f0(Z2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, c2497gY);
            interfaceC2503m.a(c2497gY, new C2507q(AbstractC3091z.t(), AbstractC3091z.t()));
        }
    }

    @Override // com.android.billingclient.api.AbstractC2492b
    public final void f(r rVar, final InterfaceC2504n interfaceC2504n) {
        if (j(new C(this, interfaceC2504n, rVar.b(), false), 30000L, new Runnable() { // from class: com.android.billingclient.api.A
            @Override // java.lang.Runnable
            public final void run() {
                C2493c.l(this.f23423a, interfaceC2504n);
            }
        }, V(), i()) == null) {
            C2497g c2497gY = Y();
            f0(Z2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, c2497gY);
            interfaceC2504n.a(c2497gY, AbstractC3091z.t());
        }
    }

    @Override // com.android.billingclient.api.AbstractC2492b
    public void g(InterfaceC2494d interfaceC2494d) {
        C(interfaceC2494d, 0);
    }

    final synchronized ExecutorService i() {
        try {
            if (this.f23504H == null) {
                this.f23504H = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.G.f28781a, new B(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f23504H;
    }

    final K p0(C2506p c2506p) throws JSONException {
        zzam zzamVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strC = c2506p.c();
        AbstractC3091z abstractC3091zB = c2506p.b();
        int size = abstractC3091zB.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 20;
            ArrayList<C2506p.b> arrayList3 = new ArrayList(abstractC3091zB.subList(i10, i11 > size ? size : i11));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList4.add(((C2506p.b) arrayList3.get(i12)).b());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.f23509c;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.f23507a) {
                    zzamVar = this.f23515i;
                }
                if (zzamVar == null) {
                    return W(c0.f23548j, Z2.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                }
                boolean z10 = this.f23529w && this.f23500D.b();
                a0(c2506p);
                a0(c2506p);
                a0(c2506p);
                a0(c2506p);
                Bundle bundleH4 = zzamVar.h4(true != this.f23530x ? 17 : 20, this.f23513g.getPackageName(), strC, bundle, com.google.android.gms.internal.play_billing.G.f(str, this.f23510d, arrayList3, null, null, C2967a.a(z10, true, false, true, false, true), this.f23505I.longValue()));
                if (bundleH4 == null) {
                    return W(c0.f23534B, Z2.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!bundleH4.containsKey("DETAILS_LIST")) {
                    int iB = com.google.android.gms.internal.play_billing.G.b(bundleH4, "BillingClient");
                    String strH = com.google.android.gms.internal.play_billing.G.h(bundleH4, "BillingClient");
                    if (iB == 0) {
                        return W(c0.a(6, strH), Z2.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                    return W(c0.a(iB, strH), Z2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + iB, null);
                }
                ArrayList<String> stringArrayList = bundleH4.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return W(c0.f23534B, Z2.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    try {
                        C2502l c2502l = new C2502l(stringArrayList.get(i13));
                        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Got product details: ".concat(c2502l.toString()));
                        arrayList5.add(c2502l);
                    } catch (JSONException e10) {
                        return W(c0.a(6, "Error trying to decode SkuDetails."), Z2.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e10);
                    }
                }
                ArrayList<String> stringArrayList2 = bundleH4.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 == null) {
                        for (C2506p.b bVar : arrayList3) {
                            Iterator it = arrayList5.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    arrayList6.add(new C2508s(new JSONObject().put("productId", bVar.b()).put("type", bVar.c()).put("statusCode", 0).toString()));
                                    break;
                                }
                                C2502l c2502l2 = (C2502l) it.next();
                                if (bVar.b().equals(c2502l2.c()) && bVar.c().equals(c2502l2.d())) {
                                    break;
                                }
                            }
                        }
                    } else {
                        Iterator<String> it2 = stringArrayList2.iterator();
                        while (it2.hasNext()) {
                            C2508s c2508s = new C2508s(it2.next());
                            com.google.android.gms.internal.play_billing.G.k("BillingClient", "Got unfetchedProduct: ".concat(c2508s.toString()));
                            arrayList6.add(c2508s);
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i10 = i11;
                } catch (JSONException e11) {
                    return W(c0.a(6, "Error trying to decode SkuDetails."), Z2.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e11);
                }
            } catch (DeadObjectException e12) {
                return W(c0.f23548j, Z2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e12);
            } catch (Exception e13) {
                return W(c0.f23546h, Z2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e13);
            }
        }
        return new K(0, "", arrayList, arrayList2);
    }

    final a0 s0() {
        return this.f23514h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final C2497g v0(final C2497g c2497g) {
        if (Thread.interrupted()) {
            return c2497g;
        }
        this.f23511e.post(new Runnable() { // from class: com.android.billingclient.api.u
            @Override // java.lang.Runnable
            public final void run() {
                C2493c.n(this.f23689a, c2497g);
            }
        });
        return c2497g;
    }

    C2493c(String str, C2501k c2501k, Context context, h0 h0Var, a0 a0Var, ExecutorService executorService, AbstractC2492b.a aVar) {
        this.f23507a = new Object();
        this.f23508b = 0;
        this.f23511e = new Handler(Looper.getMainLooper());
        this.f23519m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f23505I = lValueOf;
        this.f23506J = C2987e.a();
        this.f23509c = "8.0.0";
        String strB0 = b0();
        this.f23510d = strB0;
        this.f23513g = context.getApplicationContext();
        C3026l3 c3026l3O = C3036n3.O();
        c3026l3O.y("8.0.0");
        if (strB0 != null) {
            c3026l3O.z(strB0);
        }
        c3026l3O.w(this.f23513g.getPackageName());
        c3026l3O.t(lValueOf.longValue());
        c3026l3O.x(aVar.f23496f);
        c3026l3O.q(Build.VERSION.SDK_INT);
        c3026l3O.v(772604006L);
        try {
            c3026l3O.r(this.f23513g.getPackageManager().getPackageInfo(this.f23513g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error getting app version code.", th);
        }
        this.f23514h = new e0(this.f23513g, (C3036n3) c3026l3O.m());
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f23512f = new r0(this.f23513g, null, null, null, null, this.f23514h);
        this.f23500D = c2501k;
        this.f23513g.getPackageName();
        this.f23501E = aVar.f23496f;
    }

    C2493c(String str, C2501k c2501k, Context context, InterfaceC2505o interfaceC2505o, D d10, a0 a0Var, ExecutorService executorService, AbstractC2492b.a aVar) {
        this.f23507a = new Object();
        this.f23508b = 0;
        this.f23511e = new Handler(Looper.getMainLooper());
        this.f23519m = 0;
        this.f23505I = Long.valueOf(new Random().nextLong());
        this.f23506J = C2987e.a();
        this.f23509c = "8.0.0";
        this.f23510d = b0();
        h(context, interfaceC2505o, c2501k, null, "8.0.0", null, aVar);
    }
}
