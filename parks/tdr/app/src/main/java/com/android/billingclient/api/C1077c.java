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
import com.google.android.gms.internal.play_billing.D0;
import com.google.android.gms.internal.play_billing.E0;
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
import com.google.android.gms.internal.play_billing.g3;
import com.google.android.gms.internal.play_billing.l3;
import com.google.android.gms.internal.play_billing.n3;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1077c extends AbstractC1076b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f14019A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f14020B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f14021C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private C1085k f14022D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f14023E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f14024F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private volatile InterfaceC1078d f14025G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private ExecutorService f14026H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Long f14027I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.r f14028J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f14029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f14030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f14032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f14033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile r0 f14034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f14035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a0 f14036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile zzam f14037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile J f14038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f14040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f14041m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f14042n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f14043o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f14044p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f14045q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f14046r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f14047s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f14048t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f14049u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f14050v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14051w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14052x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f14053y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14054z;

    C1077c(String str, Context context, a0 a0Var, ExecutorService executorService, AbstractC1076b.a aVar) {
        this.f14029a = new Object();
        this.f14030b = 0;
        this.f14033e = new Handler(Looper.getMainLooper());
        this.f14041m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f14027I = lValueOf;
        this.f14028J = com.google.android.gms.internal.play_billing.e.a();
        this.f14031c = "8.0.0";
        String strB0 = b0();
        this.f14032d = strB0;
        this.f14035g = context.getApplicationContext();
        l3 l3VarO = n3.O();
        l3VarO.y("8.0.0");
        if (strB0 != null) {
            l3VarO.z(strB0);
        }
        l3VarO.w(this.f14035g.getPackageName());
        l3VarO.t(lValueOf.longValue());
        l3VarO.x(aVar.f14018f);
        l3VarO.q(Build.VERSION.SDK_INT);
        l3VarO.v(772604006L);
        try {
            l3VarO.r(this.f14035g.getPackageManager().getPackageInfo(this.f14035g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error getting app version code.", th);
        }
        this.f14036h = new e0(this.f14035g, l3VarO.m());
        this.f14035g.getPackageName();
        this.f14023E = aVar.f14018f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(int i5) {
        synchronized (this.f14029a) {
            try {
                if (this.f14030b == 3) {
                    return;
                }
                com.google.android.gms.internal.play_billing.G.k("BillingClient", "Setting clientState from " + H(this.f14030b) + " to " + H(i5));
                this.f14030b = i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Object A0(C1077c c1077c, InterfaceC1083i interfaceC1083i, C1082h c1082h) throws Throwable {
        if (c1077c.F(30000L)) {
            c1077c.u(c1082h, interfaceC1083i);
            return null;
        }
        Z2 z4 = Z2.c;
        C1081g c1081g = c0.f14070j;
        c1077c.f0(z4, 4, c1081g);
        interfaceC1083i.a(c1081g, c1082h.a());
        return null;
    }

    private final synchronized void B() {
        ExecutorService executorService = this.f14026H;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f14026H = null;
        }
    }

    public static /* synthetic */ Object B0(C1077c c1077c, InterfaceC1087m interfaceC1087m, C1090p c1090p) throws JSONException {
        if (!c1077c.F(30000L)) {
            Z2 z4 = Z2.c;
            C1081g c1081g = c0.f14070j;
            c1077c.f0(z4, 7, c1081g);
            interfaceC1087m.a(c1081g, new C1091q(com.google.android.gms.internal.play_billing.z.t(), com.google.android.gms.internal.play_billing.z.t()));
            return null;
        }
        if (c1077c.f14049u) {
            K kP0 = c1077c.p0(c1090p);
            interfaceC1087m.a(c0.a(kP0.a(), kP0.b()), new C1091q(kP0.c(), kP0.d()));
            return null;
        }
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Querying product details is not supported.");
        Z2 z5 = Z2.u;
        C1081g c1081g2 = c0.f14078r;
        c1077c.f0(z5, 7, c1081g2);
        interfaceC1087m.a(c1081g2, new C1091q(com.google.android.gms.internal.play_billing.z.t(), com.google.android.gms.internal.play_billing.z.t()));
        return null;
    }

    private final void C(InterfaceC1078d interfaceC1078d, int i5) {
        Z2 z4;
        C1081g c1081gX;
        C1081g c1081g;
        synchronized (this.f14029a) {
            try {
                if (G()) {
                    c1081gX = X(i5);
                } else {
                    if (this.f14030b == 1) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Client is already in the process of connecting to billing service.");
                        Z2 z5 = Z2.W;
                        c1081g = c0.f14064d;
                        z(z5, c1081g, i5);
                    } else if (this.f14030b == 3) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        Z2 z6 = Z2.X;
                        c1081g = c0.f14070j;
                        z(z6, c1081g, i5);
                    } else {
                        A(1);
                        if (i5 == 0) {
                            this.f14025G = interfaceC1078d;
                            i5 = 0;
                        }
                        D();
                        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Starting in-app billing setup.");
                        this.f14038j = new J(this, interfaceC1078d, i5, null);
                        this.f14038j.c();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f14035g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            z4 = Z2.i0;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    z4 = Z2.Z;
                                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f14031c);
                                    synchronized (this.f14029a) {
                                        try {
                                            if (this.f14030b == 2) {
                                                c1081gX = X(i5);
                                            } else if (this.f14030b != 1) {
                                                com.google.android.gms.internal.play_billing.G.l("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                Z2 z7 = Z2.u1;
                                                c1081g = c0.f14070j;
                                                z(z7, c1081g, i5);
                                            } else {
                                                J j5 = this.f14038j;
                                                if (i5 > 0 ? this.f14035g.bindService(intent2, 1, i(), j5) : this.f14035g.bindService(intent2, j5, 1)) {
                                                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Service was bonded successfully.");
                                                    c1081gX = null;
                                                } else {
                                                    z4 = Z2.Y;
                                                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                z4 = Z2.Z;
                                com.google.android.gms.internal.play_billing.G.l("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        A(0);
                        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Billing service unavailable on device.");
                        C1081g c1081g2 = c0.f14062b;
                        z(z4, c1081g2, i5);
                        c1081gX = c1081g2;
                    }
                    c1081gX = c1081g;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c1081gX != null) {
            interfaceC1078d.a(c1081gX);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        synchronized (this.f14029a) {
            if (this.f14038j != null) {
                try {
                    this.f14035g.unbindService(this.f14038j);
                    this.f14037i = null;
                    this.f14038j = null;
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "There was an exception while unbinding service!", th);
                        this.f14037i = null;
                        this.f14038j = null;
                    } catch (Throwable th2) {
                        this.f14037i = null;
                        this.f14038j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    private final boolean E(long j5) {
        try {
            C1081g c1081g = (C1081g) Z(1).get(3000L, TimeUnit.MILLISECONDS);
            if (c1081g.c() == 0) {
                com.google.android.gms.internal.play_billing.G.k("BillingClient", "Reconnection succeeded with result: " + c1081g.c());
            } else {
                com.google.android.gms.internal.play_billing.G.l("BillingClient", "Reconnection failed with result: " + c1081g.c());
            }
        } catch (Exception e5) {
            if (e5 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error during reconnection attempt: ", e5);
        }
        return G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean F(long j5) {
        com.google.android.gms.internal.play_billing.o oVarB = com.google.android.gms.internal.play_billing.o.b(this.f14028J);
        long jA = 30000;
        for (int i5 = 1; i5 <= 3; i5++) {
            try {
                long jMax = Math.max(0L, jA);
                if (jMax <= 0) {
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "No time remaining for reconnection attempt.");
                    return G();
                }
                C1081g c1081g = (C1081g) Z(i5).get(jMax, TimeUnit.MILLISECONDS);
                if (c1081g.c() == 0) {
                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Reconnection succeeded with result: " + c1081g.c());
                    return G();
                }
                com.google.android.gms.internal.play_billing.G.l("BillingClient", "Reconnection failed with result: " + c1081g.c());
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jA = 30000 - oVarB.a(timeUnit);
                long jPow = ((long) Math.pow(2.0d, i5 - 1)) * 1000;
                if (jA < jPow) {
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return G();
                }
                if (i5 < 3 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jA = 30000 - oVarB.a(timeUnit);
                    } catch (InterruptedException e5) {
                        Thread.currentThread().interrupt();
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error sleeping during reconnection attempt: ", e5);
                    }
                }
            } catch (Exception e6) {
                if (e6 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error during reconnection attempt: ", e6);
            }
        }
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Max retries reached.");
        return G();
    }

    private final boolean G() {
        boolean z4;
        synchronized (this.f14029a) {
            try {
                z4 = false;
                if (this.f14030b == 2 && this.f14037i != null && this.f14038j != null) {
                    z4 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    private static final String H(int i5) {
        if (i5 == 0) {
            return "DISCONNECTED";
        }
        if (i5 != 1) {
            return i5 != 2 ? "CLOSED" : "CONNECTED";
        }
        return "CONNECTING";
    }

    static /* bridge */ /* synthetic */ void K(C1077c c1077c, int i5) {
        c1077c.f14041m = i5;
        c1077c.f14021C = i5 >= 26;
        c1077c.f14020B = i5 >= 24;
        c1077c.f14019A = i5 >= 23;
        c1077c.f14054z = i5 >= 22;
        c1077c.f14053y = i5 >= 21;
        c1077c.f14052x = i5 >= 20;
        c1077c.f14051w = i5 >= 19;
        c1077c.f14050v = i5 >= 18;
        c1077c.f14049u = i5 >= 17;
        c1077c.f14048t = i5 >= 16;
        c1077c.f14047s = i5 >= 15;
        c1077c.f14046r = i5 >= 14;
        c1077c.f14045q = i5 >= 12;
        c1077c.f14044p = i5 >= 9;
        c1077c.f14043o = i5 >= 8;
        c1077c.f14042n = i5 >= 6;
    }

    static /* bridge */ /* synthetic */ void M(C1077c c1077c, int i5) {
        if (i5 != 0) {
            c1077c.A(0);
            return;
        }
        synchronized (c1077c.f14029a) {
            try {
                if (c1077c.f14030b == 3) {
                    return;
                }
                c1077c.A(2);
                r0 r0Var = c1077c.f14034f != null ? c1077c.f14034f : null;
                if (r0Var != null) {
                    r0Var.g(c1077c.f14053y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean Q(C1077c c1077c) {
        boolean z4;
        synchronized (c1077c.f14029a) {
            z4 = true;
            if (c1077c.f14030b != 1) {
                z4 = false;
            }
        }
        return z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle T(int i5, String str, String str2, C1080f c1080f, Bundle bundle) throws Exception {
        zzam zzamVar;
        try {
            synchronized (this.f14029a) {
                zzamVar = this.f14037i;
            }
            return zzamVar == null ? com.google.android.gms.internal.play_billing.G.d(c0.f14070j, Z2.w1) : zzamVar.A1(i5, this.f14035g.getPackageName(), str, str2, (String) null, bundle);
        } catch (DeadObjectException e5) {
            return com.google.android.gms.internal.play_billing.G.e(c0.f14070j, Z2.f, Z.a(e5));
        } catch (Exception e6) {
            return com.google.android.gms.internal.play_billing.G.e(c0.f14068h, Z2.f, Z.a(e6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle U(String str, String str2) throws Exception {
        zzam zzamVar;
        try {
            synchronized (this.f14029a) {
                zzamVar = this.f14037i;
            }
            return zzamVar == null ? com.google.android.gms.internal.play_billing.G.d(c0.f14070j, Z2.w1) : zzamVar.y3(3, this.f14035g.getPackageName(), str, str2, (String) null);
        } catch (DeadObjectException e5) {
            return com.google.android.gms.internal.play_billing.G.e(c0.f14070j, Z2.f, Z.a(e5));
        } catch (Exception e6) {
            return com.google.android.gms.internal.play_billing.G.e(c0.f14068h, Z2.f, Z.a(e6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler V() {
        return Looper.myLooper() == null ? this.f14033e : new Handler(Looper.myLooper());
    }

    private final K W(C1081g c1081g, Z2 z4, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.G.m("BillingClient", str, exc);
        h0(z4, 7, c1081g, Z.a(exc));
        return new K(c1081g.c(), c1081g.a(), new ArrayList(), new ArrayList());
    }

    private final C1081g X(int i5) {
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Service connection is valid. No need to re-initialize.");
        T2 t2J = W2.J();
        t2J.t(6);
        P3 p3I = R3.I();
        p3I.t(true);
        p3I.q(i5 > 0);
        p3I.r(i5);
        t2J.s(p3I);
        y((W2) t2J.m());
        return c0.f14069i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1081g Y() {
        int[] iArr = {0, 3};
        synchronized (this.f14029a) {
            for (int i5 = 0; i5 < 2; i5++) {
                if (this.f14030b == iArr[i5]) {
                    return c0.f14070j;
                }
            }
            return c0.f14068h;
        }
    }

    private final com.google.android.gms.internal.play_billing.s0 Z(final int i5) {
        if (this.f14023E && !G()) {
            return c4.a(new Z3() { // from class: com.android.billingclient.api.t0
                public final Object a(X3 x4) {
                    return C1077c.z0(this.f14209a, i5, x4);
                }
            });
        }
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Already connected or not opted into auto reconnection.");
        return com.google.android.gms.internal.play_billing.n0.a(c0.f14069i);
    }

    private final String a0(C1090p c1090p) {
        if (TextUtils.isEmpty(null)) {
            return this.f14035g.getPackageName();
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

    private final n0 d0(int i5, C1081g c1081g, Z2 z4, String str, Exception exc) {
        h0(z4, 9, c1081g, Z.a(exc));
        com.google.android.gms.internal.play_billing.G.m("BillingClient", str, exc);
        return new n0(c1081g, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:67:0x018c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01df  */
    /* JADX WARN: Code duplicated, block: B:96:0x0165 A[SYNTHETIC] */
    public final n0 e0(String str, boolean z4, int i5) {
        zzam zzamVar;
        int i6;
        int i7;
        Bundle bundleV1;
        C1081g c1081gA;
        Z2 z5;
        ArrayList<String> stringArrayList;
        ArrayList<String> stringArrayList2;
        ArrayList<String> stringArrayList3;
        int i8;
        boolean z6;
        Purchase purchase;
        C1077c c1077c = this;
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z7 = c1077c.f14044p;
        boolean z8 = c1077c.f14051w;
        boolean zA = c1077c.f14022D.a();
        boolean zB = c1077c.f14022D.b();
        long jLongValue = c1077c.f14027I.longValue();
        Bundle bundle = new Bundle();
        com.google.android.gms.internal.play_billing.G.c(bundle, c1077c.f14031c, c1077c.f14032d, jLongValue);
        if (z7 && zA) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z8 && zB) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        String string = null;
        do {
            try {
                synchronized (c1077c.f14029a) {
                    zzamVar = c1077c.f14037i;
                }
                if (zzamVar == null) {
                    return c1077c.d0(9, c0.f14070j, Z2.w1, "Service has been reset to null", null);
                }
                if (c1077c.f14044p) {
                    if (c1077c.f14021C) {
                        i7 = 26;
                    } else if (c1077c.f14020B) {
                        i7 = 24;
                    } else {
                        if (c1077c.f14051w) {
                            i7 = 19;
                        } else {
                            i6 = 9;
                        }
                        bundleV1 = zzamVar.V1(i6, c1077c.f14035g.getPackageName(), str, string, bundle);
                    }
                    i6 = i7;
                    bundleV1 = zzamVar.V1(i6, c1077c.f14035g.getPackageName(), str, string, bundle);
                } else {
                    bundleV1 = zzamVar.g1(3, c1077c.f14035g.getPackageName(), str, string);
                }
                C1081g c1081g = c0.f14068h;
                if (bundleV1 == null) {
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("%s got null owned items list", "getPurchase()"));
                    z5 = Z2.v0;
                } else {
                    int iB = com.google.android.gms.internal.play_billing.G.b(bundleV1, "BillingClient");
                    String strH = com.google.android.gms.internal.play_billing.G.h(bundleV1, "BillingClient");
                    C1081g.a aVarD = C1081g.d();
                    aVarD.d(iB);
                    aVarD.b(strH);
                    c1081gA = aVarD.a();
                    if (iB != 0) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("%s failed. Response code: %s", "getPurchase()", Integer.valueOf(iB)));
                        z5 = Z2.x;
                    } else if (bundleV1.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleV1.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleV1.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList4 = bundleV1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList5 = bundleV1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList6 = bundleV1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList4 == null) {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", "getPurchase()"));
                            z5 = Z2.x0;
                        } else if (stringArrayList5 == null) {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("Bundle returned from %s contains null purchases list.", "getPurchase()"));
                            z5 = Z2.y0;
                        } else if (stringArrayList6 == null) {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("Bundle returned from %s contains null signatures list.", "getPurchase()"));
                            z5 = Z2.z0;
                        } else {
                            c1081gA = c0.f14069i;
                            z5 = Z2.b;
                        }
                    } else {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", "getPurchase()"));
                        z5 = Z2.w0;
                    }
                    if (c1081gA != c0.f14069i) {
                        return c1077c.d0(9, c1081gA, z5, "Purchase bundle invalid", null);
                    }
                    stringArrayList = bundleV1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    stringArrayList2 = bundleV1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    stringArrayList3 = bundleV1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    z6 = false;
                    for (i8 = 0; i8 < stringArrayList2.size(); i8++) {
                        String str2 = stringArrayList2.get(i8);
                        String str3 = stringArrayList3.get(i8);
                        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i8))));
                        try {
                            purchase = new Purchase(str2, str3);
                            if (TextUtils.isEmpty(purchase.e())) {
                                com.google.android.gms.internal.play_billing.G.l("BillingClient", "BUG: empty/null token!");
                                z6 = true;
                            }
                            arrayList.add(purchase);
                        } catch (JSONException e5) {
                            return d0(9, c0.f14068h, Z2.s0, "Got an exception trying to decode the purchase!", e5);
                        }
                    }
                    c1077c = this;
                    if (z6) {
                        c1077c.f0(Z2.A, 9, c1081g);
                    }
                    string = bundleV1.getString("INAPP_CONTINUATION_TOKEN");
                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                }
                c1081gA = c1081g;
                if (c1081gA != c0.f14069i) {
                    return c1077c.d0(9, c1081gA, z5, "Purchase bundle invalid", null);
                }
                stringArrayList = bundleV1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                stringArrayList2 = bundleV1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                stringArrayList3 = bundleV1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                z6 = false;
                while (i8 < stringArrayList2.size()) {
                    String str4 = stringArrayList2.get(i8);
                    String str5 = stringArrayList3.get(i8);
                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i8))));
                    purchase = new Purchase(str4, str5);
                    if (TextUtils.isEmpty(purchase.e())) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", "BUG: empty/null token!");
                        z6 = true;
                    }
                    arrayList.add(purchase);
                }
                c1077c = this;
                if (z6) {
                    c1077c.f0(Z2.A, 9, c1081g);
                }
                string = bundleV1.getString("INAPP_CONTINUATION_TOKEN");
                com.google.android.gms.internal.play_billing.G.k("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
            } catch (DeadObjectException e6) {
                return d0(9, c0.f14070j, Z2.t0, "Got exception trying to get purchases try to reconnect", e6);
            } catch (Exception e7) {
                return c1077c.d0(9, c0.f14068h, Z2.t0, "Got exception trying to get purchases try to reconnect", e7);
            }
        } while (!TextUtils.isEmpty(string));
        return new n0(c0.f14069i, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(Z2 z4, int i5, C1081g c1081g) {
        try {
            int i6 = Z.f14010a;
            w(Z.b(z4, i5, c1081g, null, g3.b));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    private final void g0(Z2 z4, int i5, C1081g c1081g, long j5) {
        try {
            int i6 = Z.f14010a;
            try {
                this.f14036h.d(Z.b(z4, 2, c1081g, null, g3.b), this.f14041m, j5);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th2);
        }
    }

    private void h(Context context, InterfaceC1089o interfaceC1089o, C1085k c1085k, D d5, String str, a0 a0Var, AbstractC1076b.a aVar) {
        this.f14035g = context.getApplicationContext();
        l3 l3VarO = n3.O();
        l3VarO.y(str);
        String str2 = this.f14032d;
        if (str2 != null) {
            l3VarO.z(str2);
        }
        l3VarO.w(this.f14035g.getPackageName());
        l3VarO.t(this.f14027I.longValue());
        l3VarO.x(aVar.f14018f);
        l3VarO.q(Build.VERSION.SDK_INT);
        l3VarO.v(772604006L);
        try {
            l3VarO.r(this.f14035g.getPackageManager().getPackageInfo(this.f14035g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error getting app version code.", th);
        }
        if (a0Var != null) {
            this.f14036h = a0Var;
        } else {
            this.f14036h = new e0(this.f14035g, l3VarO.m());
        }
        if (interfaceC1089o == null) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f14034f = new r0(this.f14035g, interfaceC1089o, null, d5, null, this.f14036h);
        this.f14022D = c1085k;
        this.f14024F = d5 != null;
        this.f14035g.getPackageName();
        this.f14023E = aVar.f14018f;
    }

    private final void h0(Z2 z4, int i5, C1081g c1081g, String str) {
        try {
            int i6 = Z.f14010a;
            w(Z.b(z4, i5, c1081g, str, g3.b));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    private final void i0(Z2 z4, int i5, C1081g c1081g, long j5, boolean z5) {
        try {
            int i6 = Z.f14010a;
            x(Z.b(z4, 2, c1081g, null, g3.b), j5, z5);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    static Future j(Callable callable, long j5, final Runnable runnable, Handler handler, ExecutorService executorService) {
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
            }, (long) (j5 * 0.95d));
            return futureSubmit;
        } catch (Exception e5) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Async task throws exception!", e5);
            return null;
        }
    }

    private final void j0(Z2 z4, int i5, C1081g c1081g, String str, long j5, boolean z5) {
        try {
            int i6 = Z.f14010a;
            x(Z.b(z4, 2, c1081g, str, g3.b), j5, z5);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ void k(C1077c c1077c, InterfaceC1083i interfaceC1083i, C1082h c1082h) {
        Z2 z4 = Z2.y;
        C1081g c1081g = c0.f14071k;
        c1077c.f0(z4, 4, c1081g);
        interfaceC1083i.a(c1081g, c1082h.a());
    }

    private void k0(int i5) {
        try {
            int i6 = Z.f14010a;
            y(Z.c(i5, g3.b));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ void l(C1077c c1077c, InterfaceC1088n interfaceC1088n) {
        Z2 z4 = Z2.y;
        C1081g c1081g = c0.f14071k;
        c1077c.f0(z4, 9, c1081g);
        interfaceC1088n.a(c1081g, com.google.android.gms.internal.play_billing.z.t());
    }

    public static /* synthetic */ void m(C1077c c1077c, InterfaceC1087m interfaceC1087m) {
        Z2 z4 = Z2.y;
        C1081g c1081g = c0.f14071k;
        c1077c.f0(z4, 7, c1081g);
        interfaceC1087m.a(c1081g, new C1091q(com.google.android.gms.internal.play_billing.z.t(), com.google.android.gms.internal.play_billing.z.t()));
    }

    public static /* synthetic */ void n(C1077c c1077c, C1081g c1081g) {
        if (c1077c.f14034f.d() != null) {
            c1077c.f14034f.d().a(c1081g, null);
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
    private final void u(C1082h c1082h, InterfaceC1083i interfaceC1083i) throws Throwable {
        ?? r5;
        zzam zzamVar;
        int iI0;
        String strH;
        String strA = c1082h.a();
        try {
            StringBuilder sb = new StringBuilder();
            r5 = "Consuming purchase with token: ";
            sb.append("Consuming purchase with token: ");
            sb.append(strA);
            com.google.android.gms.internal.play_billing.G.k("BillingClient", sb.toString());
            synchronized (this.f14029a) {
                try {
                    try {
                        zzamVar = this.f14037i;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            throw th;
                        }
                    }
                } catch (DeadObjectException e5) {
                    e = e5;
                } catch (Exception e6) {
                    e = e6;
                    r5.v(interfaceC1083i, strA, c0.f14068h, Z2.D, "Error consuming purchase!", e);
                    return;
                }
            }
            if (zzamVar == null) {
                v(interfaceC1083i, strA, c0.f14070j, Z2.w1, "Service has been reset to null.", null);
                return;
            }
            if (this.f14044p) {
                String packageName = this.f14035g.getPackageName();
                boolean z4 = this.f14044p;
                String str = this.f14031c;
                String str2 = this.f14032d;
                long jLongValue = this.f14027I.longValue();
                Bundle bundle = new Bundle();
                if (z4) {
                    com.google.android.gms.internal.play_billing.G.c(bundle, str, str2, jLongValue);
                }
                Bundle bundleI2 = zzamVar.I2(9, packageName, strA, bundle);
                iI0 = bundleI2.getInt("RESPONSE_CODE");
                strH = com.google.android.gms.internal.play_billing.G.h(bundleI2, "BillingClient");
            } else {
                iI0 = zzamVar.i0(3, this.f14035g.getPackageName(), strA);
                strH = "";
            }
            C1081g c1081gA = c0.a(iI0, strH);
            if (iI0 == 0) {
                com.google.android.gms.internal.play_billing.G.k("BillingClient", "Successfully consumed purchase.");
                interfaceC1083i.a(c1081gA, strA);
                return;
            }
            v(interfaceC1083i, strA, c1081gA, Z2.x, "Error consuming purchase with token. Response code: " + iI0, null);
            return;
        } catch (DeadObjectException e7) {
            e = e7;
            r5 = this;
        } catch (Exception e8) {
            e = e8;
            r5 = this;
        }
        r5.v(interfaceC1083i, strA, c0.f14070j, Z2.D, "Error consuming purchase!", e);
    }

    static /* bridge */ /* synthetic */ C1081g u0(Exception exc) {
        return exc instanceof DeadObjectException ? c0.f14070j : c0.f14068h;
    }

    private final void v(InterfaceC1083i interfaceC1083i, String str, C1081g c1081g, Z2 z4, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.G.m("BillingClient", str2, exc);
        h0(z4, 4, c1081g, Z.a(exc));
        interfaceC1083i.a(c1081g, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(R2 r5) {
        try {
            this.f14036h.k(r5, this.f14041m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    private final void x(R2 r5, long j5, boolean z4) {
        try {
            this.f14036h.a(r5, this.f14041m, j5, z4);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(W2 w4) {
        try {
            this.f14036h.f(w4, this.f14041m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(Z2 z4, C1081g c1081g, int i5) {
        try {
            int i6 = Z.f14010a;
            P2 p2Q = Z.b(z4, 6, c1081g, null, g3.b).q();
            P3 p3I = R3.I();
            p3I.q(i5 > 0);
            p3I.r(i5);
            p2Q.t(p3I);
            w((R2) p2Q.m());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ Object z0(C1077c c1077c, int i5, X3 x4) {
        c1077c.C(new G(c1077c, x4), i5);
        return "reconnectIfNeeded";
    }

    public final void O(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f14033e.post(runnable);
        }
    }

    @Override // com.android.billingclient.api.AbstractC1076b
    public void a(final C1082h c1082h, final InterfaceC1083i interfaceC1083i) {
        if (j(new Callable() { // from class: com.android.billingclient.api.w
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                C1077c.A0(this.f14224a, interfaceC1083i, c1082h);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.y
            @Override // java.lang.Runnable
            public final void run() {
                C1077c.k(this.f14230a, interfaceC1083i, c1082h);
            }
        }, V(), i()) == null) {
            C1081g c1081gY = Y();
            f0(Z2.z, 4, c1081gY);
            interfaceC1083i.a(c1081gY, c1082h.a());
        }
    }

    @Override // com.android.billingclient.api.AbstractC1076b
    public void b() {
        k0(12);
        synchronized (this.f14029a) {
            try {
                if (this.f14034f != null) {
                    this.f14034f.f();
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
                            this.f14025G = null;
                            throw th3;
                        }
                    }
                    this.f14025G = null;
                } else {
                    com.google.android.gms.internal.play_billing.G.k("BillingClient", "Unbinding from service.");
                    D();
                    B();
                    A(3);
                    this.f14025G = null;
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
    @Override // com.android.billingclient.api.AbstractC1076b
    public C1081g c(Activity activity, C1080f c1080f) {
        boolean zD;
        String strC;
        String strD;
        long j5;
        Future futureJ;
        ?? r5;
        ?? r6;
        ?? r7;
        Z2 z2A;
        Object obj;
        String str;
        boolean z4;
        C1080f.b bVar;
        boolean z5;
        long j6;
        boolean z6;
        Intent intent;
        int i5;
        long jNextLong = new Random().nextLong();
        if (this.f14034f == null || this.f14034f.d() == null) {
            Z2 z7 = Z2.m;
            C1081g c1081g = c0.f14059E;
            g0(z7, 2, c1081g, jNextLong);
            return c1081g;
        }
        if (!E(3000L)) {
            Z2 z8 = Z2.c;
            C1081g c1081g2 = c0.f14070j;
            g0(z8, 2, c1081g2, jNextLong);
            v0(c1081g2);
            return c1081g2;
        }
        synchronized (this.f14029a) {
            try {
                zD = this.f14038j != null ? this.f14038j.d() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList<SkuDetails> arrayListK = c1080f.k();
        List listL = c1080f.l();
        String string = null;
        SkuDetails skuDetails = (SkuDetails) com.google.android.gms.internal.play_billing.E.a(arrayListK, (Object) null);
        C1080f.b bVar2 = (C1080f.b) com.google.android.gms.internal.play_billing.E.a(listL, (Object) null);
        if (skuDetails != null) {
            strC = skuDetails.a();
            strD = skuDetails.b();
        } else {
            strC = bVar2.b().c();
            strD = bVar2.b().d();
        }
        if (strD.equals("subs") && !this.f14039k) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Current client doesn't support subscriptions.");
            Z2 z9 = Z2.j;
            C1081g c1081g3 = c0.f14072l;
            i0(z9, 2, c1081g3, jNextLong, zD);
            v0(c1081g3);
            return c1081g3;
        }
        if (c1080f.u() && !this.f14042n) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Current client doesn't support extra params for buy intent.");
            Z2 z10 = Z2.s;
            C1081g c1081g4 = c0.f14066f;
            i0(z10, 2, c1081g4, jNextLong, zD);
            v0(c1081g4);
            return c1081g4;
        }
        if (arrayListK.size() > 1 && !this.f14048t) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Current client doesn't support multi-item purchases.");
            Z2 z11 = Z2.t;
            C1081g c1081g5 = c0.f14076p;
            i0(z11, 2, c1081g5, jNextLong, zD);
            v0(c1081g5);
            return c1081g5;
        }
        if (!listL.isEmpty() && !this.f14049u) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            Z2 z12 = Z2.u;
            C1081g c1081g6 = c0.f14078r;
            i0(z12, 2, c1081g6, jNextLong, zD);
            v0(c1081g6);
            return c1081g6;
        }
        C1081g c1081gE = c1080f.e();
        if (c1081gE != c0.f14069i) {
            i0(Z2.x1, 2, c1081gE, jNextLong, zD);
            v0(c1081gE);
            return c1081gE;
        }
        if (this.f14042n) {
            boolean z13 = this.f14044p;
            boolean z14 = this.f14051w;
            boolean zA = this.f14022D.a();
            boolean zB = this.f14022D.b();
            boolean z15 = this.f14024F;
            String str2 = this.f14031c;
            String str3 = this.f14032d;
            boolean z16 = zD;
            long jLongValue = this.f14027I.longValue();
            this.f14035g.getPackageName();
            int i6 = com.google.android.gms.internal.play_billing.G.a;
            final Bundle bundle = new Bundle();
            com.google.android.gms.internal.play_billing.G.c(bundle, str2, str3, jLongValue);
            bundle.putLong("billingClientTransactionId", jNextLong);
            if (c1080f.c() != 0) {
                bundle.putInt("prorationMode", c1080f.c());
            }
            if (!TextUtils.isEmpty(c1080f.f())) {
                bundle.putString("accountId", c1080f.f());
            }
            if (!TextUtils.isEmpty(c1080f.g())) {
                bundle.putString("obfuscatedProfileId", c1080f.g());
            }
            if (c1080f.t()) {
                bundle.putBoolean("isOfferPersonalizedByDeveloper", true);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(null)));
            }
            if (!TextUtils.isEmpty(c1080f.i())) {
                bundle.putString("oldSkuPurchaseToken", c1080f.i());
            }
            c1080f.h();
            if (TextUtils.isEmpty(null)) {
                str = null;
            } else {
                c1080f.h();
                str = null;
                bundle.putString("oldSkuPurchaseId", null);
            }
            if (!TextUtils.isEmpty(c1080f.j())) {
                bundle.putString("originalExternalTransactionId", c1080f.j());
            }
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("paymentsPurchaseParams", str);
            }
            if (z13 && zA) {
                z4 = true;
                bundle.putBoolean("enablePendingPurchases", true);
            } else {
                z4 = true;
            }
            if (z14 && zB) {
                bundle.putBoolean("enablePendingPurchaseForSubscriptions", z4);
            }
            if (z15) {
                bundle.putBoolean("enableAlternativeBilling", z4);
            }
            c1080f.d();
            c1080f.b();
            ArrayList arrayList = new ArrayList();
            for (C1080f.b bVar3 : c1080f.l()) {
            }
            if (!arrayList.isEmpty()) {
                D0 d0E = E0.E();
                d0E.q(arrayList);
                bundle.putByteArray("subscriptionProductReplacementParamsList", d0E.m().a());
            }
            if (arrayListK.isEmpty()) {
                long j7 = jNextLong;
                bVar = bVar2;
                ArrayList<String> arrayList2 = new ArrayList<>(listL.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>(listL.size() - 1);
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<String> arrayList6 = new ArrayList<>();
                ArrayList<Integer> arrayList7 = new ArrayList<>();
                for (int i7 = 0; i7 < listL.size(); i7++) {
                    C1080f.b bVar4 = (C1080f.b) listL.get(i7);
                    C1086l c1086lB = bVar4.b();
                    if (!c1086lB.g().isEmpty()) {
                        arrayList4.add(c1086lB.g());
                    }
                    arrayList5.add(bVar4.c());
                    String strH = c1086lB.h();
                    if (c1086lB.i() != null && !c1086lB.i().isEmpty()) {
                        for (C1086l.b bVar5 : c1086lB.i()) {
                            if (!TextUtils.isEmpty(bVar5.c())) {
                                strH = bVar5.c();
                                break;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strH)) {
                        arrayList6.add(strH);
                    }
                    if (i7 > 0) {
                        arrayList2.add(((C1080f.b) listL.get(i7)).b().c());
                        arrayList3.add(((C1080f.b) listL.get(i7)).b().d());
                    }
                }
                z5 = true;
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
                j6 = j7;
                if (!arrayList2.isEmpty()) {
                    bundle.putStringArrayList("additionalSkus", arrayList2);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList3);
                    j6 = j7;
                }
            } else {
                ArrayList<String> arrayList8 = new ArrayList<>();
                ArrayList<String> arrayList9 = new ArrayList<>();
                ArrayList<String> arrayList10 = new ArrayList<>();
                ArrayList<Integer> arrayList11 = new ArrayList<>();
                ArrayList<String> arrayList12 = new ArrayList<>();
                boolean z17 = false;
                boolean z18 = false;
                boolean z19 = false;
                boolean z20 = false;
                long j8 = jNextLong;
                for (SkuDetails skuDetails2 : arrayListK) {
                    if (!skuDetails2.h().isEmpty()) {
                        arrayList8.add(skuDetails2.h());
                    }
                    String strE = skuDetails2.e();
                    String strD2 = skuDetails2.d();
                    int iC = skuDetails2.c();
                    C1080f.b bVar6 = bVar2;
                    String strG = skuDetails2.g();
                    arrayList9.add(strE);
                    z17 |= !TextUtils.isEmpty(strE);
                    arrayList10.add(strD2);
                    z18 |= !TextUtils.isEmpty(strD2);
                    arrayList11.add(Integer.valueOf(iC));
                    z19 |= iC != 0;
                    z20 |= !TextUtils.isEmpty(strG);
                    arrayList12.add(strG);
                    j8 = j8;
                    bVar2 = bVar6;
                }
                long j9 = j8;
                bVar = bVar2;
                if (!arrayList8.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList8);
                }
                if (z17) {
                    bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList9);
                }
                if (z18) {
                    bundle.putStringArrayList("SKU_OFFER_ID_LIST", arrayList10);
                }
                if (z19) {
                    bundle.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList11);
                }
                if (z20) {
                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList12);
                }
                if (arrayListK.size() > 1) {
                    ArrayList<String> arrayList13 = new ArrayList<>(arrayListK.size() - 1);
                    ArrayList<String> arrayList14 = new ArrayList<>(arrayListK.size() - 1);
                    for (int i8 = 1; i8 < arrayListK.size(); i8++) {
                        arrayList13.add(((SkuDetails) arrayListK.get(i8)).a());
                        arrayList14.add(((SkuDetails) arrayListK.get(i8)).b());
                    }
                    bundle.putStringArrayList("additionalSkus", arrayList13);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList14);
                    z5 = true;
                    j6 = j9;
                } else {
                    z5 = true;
                    j6 = j9;
                }
            }
            if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f14046r) {
                Z2 z21 = Z2.v;
                C1081g c1081g7 = c0.f14077q;
                i0(z21, 2, c1081g7, j6, z16);
                v0(c1081g7);
                return c1081g7;
            }
            zD = z16;
            if (skuDetails == null || TextUtils.isEmpty(skuDetails.f())) {
                if (bVar == null || TextUtils.isEmpty(bVar.b().f())) {
                    z6 = false;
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
                        bundle.putString("proxyPackageVersion", this.f14035g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                    } catch (PackageManager.NameNotFoundException unused) {
                        bundle.putString("proxyPackageVersion", "package not found");
                    }
                }
                if (!this.f14049u && !listL.isEmpty()) {
                    i5 = 17;
                } else if (!this.f14047s && z6) {
                    i5 = 15;
                } else if (this.f14044p) {
                    i5 = 9;
                } else {
                    i5 = 6;
                }
                final int i9 = i5;
                final C1080f c1080f2 = c1080f;
                final String str4 = strC;
                final String str5 = strD;
                futureJ = j(new Callable() { // from class: com.android.billingclient.api.u0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.f14213a.T(i9, str4, str5, c1080f2, bundle);
                    }
                }, 5000L, null, this.f14033e, i());
                r5 = c1080f2;
                j5 = j6;
            } else {
                bundle.putString("skuPackageName", skuDetails.f());
            }
            z6 = z5;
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
                bundle.putString("proxyPackageVersion", this.f14035g.getPackageManager().getPackageInfo(stringExtra2, 0).versionName);
            }
            if (!this.f14049u) {
                if (!this.f14047s) {
                    if (this.f14044p) {
                        i5 = 9;
                    } else {
                        i5 = 6;
                    }
                } else if (this.f14044p) {
                    i5 = 9;
                } else {
                    i5 = 6;
                }
            } else if (!this.f14047s) {
                if (this.f14044p) {
                    i5 = 9;
                } else {
                    i5 = 6;
                }
            } else if (this.f14044p) {
                i5 = 9;
            } else {
                i5 = 6;
            }
            final int i10 = i5;
            final C1080f c1080f3 = c1080f;
            final String str6 = strC;
            final String str7 = strD;
            futureJ = j(new Callable() { // from class: com.android.billingclient.api.u0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f14213a.T(i10, str6, str7, c1080f3, bundle);
                }
            }, 5000L, null, this.f14033e, i());
            r5 = c1080f3;
            j5 = j6;
        } else {
            j5 = jNextLong;
            final String str8 = strC;
            final String str9 = strD;
            futureJ = j(new Callable() { // from class: com.android.billingclient.api.v0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f14221a.U(str8, str9);
                }
            }, 5000L, null, this.f14033e, i());
            r5 = jNextLong;
        }
        try {
            try {
                if (futureJ != null) {
                    long j10 = j5;
                    Bundle bundle2 = (Bundle) futureJ.get(5000L, TimeUnit.MILLISECONDS);
                    int iB = com.google.android.gms.internal.play_billing.G.b(bundle2, "BillingClient");
                    String strH2 = com.google.android.gms.internal.play_billing.G.h(bundle2, "BillingClient");
                    if (iB == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j10);
                        intent2.putExtra("wasServiceAutoReconnected", zD);
                        activity.startActivity(intent2);
                        return c0.f14069i;
                    }
                    com.google.android.gms.internal.play_billing.G.l("BillingClient", "Unable to buy item, Error response code: " + iB);
                    C1081g c1081gA = c0.a(iB, strH2);
                    try {
                        if (bundle2 == null || (obj = bundle2.get("LOG_REASON")) == null) {
                            z2A = Z2.b;
                        } else if (obj instanceof Integer) {
                            z2A = Z2.a(((Integer) obj).intValue());
                        } else {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                            z2A = Z2.b;
                        }
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                        z2A = Z2.b;
                    }
                    if (z2A == Z2.b) {
                        z2A = Z2.x;
                    }
                    Z2 z22 = z2A;
                    if (bundle2 != null) {
                        try {
                            string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                        } catch (Throwable th3) {
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                        }
                    }
                    try {
                        j0(z22, 2, c1081gA, string, j10, zD);
                        v0(c1081gA);
                        return c1081gA;
                    } catch (CancellationException | TimeoutException e5) {
                        e = e5;
                        r7 = j10;
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        Z2 z23 = Z2.e;
                        C1081g c1081g8 = c0.f14071k;
                        j0(z23, 2, c1081g8, Z.a(e), r7, zD);
                        v0(c1081g8);
                        return c1081g8;
                    } catch (Exception e6) {
                        e = e6;
                        r6 = j10;
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        Z2 z24 = Z2.f;
                        C1081g c1081g9 = c0.f14070j;
                        j0(z24, 2, c1081g9, Z.a(e), r6, zD);
                        v0(c1081g9);
                        return c1081g9;
                    }
                }
                try {
                    Z2 z25 = Z2.z;
                    C1081g c1081g10 = c0.f14063c;
                    boolean z26 = zD;
                    long j11 = j5;
                    try {
                        i0(z25, 2, c1081g10, j11, z26);
                        v0(c1081g10);
                        return c1081g10;
                    } catch (CancellationException | TimeoutException e7) {
                        e = e7;
                        zD = z26;
                        r7 = j11;
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        Z2 z27 = Z2.e;
                        C1081g c1081g11 = c0.f14071k;
                        j0(z27, 2, c1081g11, Z.a(e), r7, zD);
                        v0(c1081g11);
                        return c1081g11;
                    } catch (Exception e8) {
                        e = e8;
                        zD = z26;
                        r6 = j11;
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        Z2 z28 = Z2.f;
                        C1081g c1081g12 = c0.f14070j;
                        j0(z28, 2, c1081g12, Z.a(e), r6, zD);
                        v0(c1081g12);
                        return c1081g12;
                    }
                } catch (CancellationException | TimeoutException e9) {
                    e = e9;
                    r7 = j5;
                } catch (Exception e10) {
                    e = e10;
                    r6 = j5;
                }
            } catch (Exception e11) {
                e = e11;
                r6 = r5;
            }
        } catch (CancellationException | TimeoutException e12) {
            e = e12;
            r7 = r5;
        }
    }

    @Override // com.android.billingclient.api.AbstractC1076b
    public void e(final C1090p c1090p, final InterfaceC1087m interfaceC1087m) {
        if (j(new Callable() { // from class: com.android.billingclient.api.x
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                C1077c.B0(this.f14227a, interfaceC1087m, c1090p);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.z
            @Override // java.lang.Runnable
            public final void run() {
                C1077c.m(this.f14233a, interfaceC1087m);
            }
        }, V(), i()) == null) {
            C1081g c1081gY = Y();
            f0(Z2.z, 7, c1081gY);
            interfaceC1087m.a(c1081gY, new C1091q(com.google.android.gms.internal.play_billing.z.t(), com.google.android.gms.internal.play_billing.z.t()));
        }
    }

    @Override // com.android.billingclient.api.AbstractC1076b
    public final void f(r rVar, final InterfaceC1088n interfaceC1088n) {
        if (j(new C(this, interfaceC1088n, rVar.b(), false), 30000L, new Runnable() { // from class: com.android.billingclient.api.A
            @Override // java.lang.Runnable
            public final void run() {
                C1077c.l(this.f13945a, interfaceC1088n);
            }
        }, V(), i()) == null) {
            C1081g c1081gY = Y();
            f0(Z2.z, 9, c1081gY);
            interfaceC1088n.a(c1081gY, com.google.android.gms.internal.play_billing.z.t());
        }
    }

    @Override // com.android.billingclient.api.AbstractC1076b
    public void g(InterfaceC1078d interfaceC1078d) {
        C(interfaceC1078d, 0);
    }

    final synchronized ExecutorService i() {
        try {
            if (this.f14026H == null) {
                this.f14026H = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.G.a, new B(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f14026H;
    }

    final K p0(C1090p c1090p) throws JSONException {
        zzam zzamVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strC = c1090p.c();
        com.google.android.gms.internal.play_billing.z zVarB = c1090p.b();
        int size = zVarB.size();
        int i5 = 0;
        while (i5 < size) {
            int i6 = i5 + 20;
            ArrayList<C1090p.b> arrayList3 = new ArrayList(zVarB.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                arrayList4.add(((C1090p.b) arrayList3.get(i7)).b());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.f14031c;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.f14029a) {
                    zzamVar = this.f14037i;
                }
                if (zzamVar == null) {
                    return W(c0.f14070j, Z2.w1, "Service has been reset to null.", null);
                }
                boolean z4 = this.f14051w && this.f14022D.b();
                a0(c1090p);
                a0(c1090p);
                a0(c1090p);
                a0(c1090p);
                Bundle bundleI4 = zzamVar.i4(true != this.f14052x ? 17 : 20, this.f14035g.getPackageName(), strC, bundle, com.google.android.gms.internal.play_billing.G.f(str, this.f14032d, arrayList3, (String) null, (String) null, com.google.android.gms.internal.play_billing.a.a(z4, true, false, true, false, true), this.f14027I.longValue()));
                if (bundleI4 == null) {
                    return W(c0.f14056B, Z2.l0, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!bundleI4.containsKey("DETAILS_LIST")) {
                    int iB = com.google.android.gms.internal.play_billing.G.b(bundleI4, "BillingClient");
                    String strH = com.google.android.gms.internal.play_billing.G.h(bundleI4, "BillingClient");
                    if (iB == 0) {
                        return W(c0.a(6, strH), Z2.m0, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                    return W(c0.a(iB, strH), Z2.x, "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + iB, null);
                }
                ArrayList<String> stringArrayList = bundleI4.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return W(c0.f14056B, Z2.n0, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    try {
                        C1086l c1086l = new C1086l(stringArrayList.get(i8));
                        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Got product details: ".concat(c1086l.toString()));
                        arrayList5.add(c1086l);
                    } catch (JSONException e5) {
                        return W(c0.a(6, "Error trying to decode SkuDetails."), Z2.o0, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e5);
                    }
                }
                ArrayList<String> stringArrayList2 = bundleI4.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 == null) {
                        for (C1090p.b bVar : arrayList3) {
                            Iterator it = arrayList5.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    arrayList6.add(new C1092s(new JSONObject().put("productId", bVar.b()).put("type", bVar.c()).put("statusCode", 0).toString()));
                                    break;
                                }
                                C1086l c1086l2 = (C1086l) it.next();
                                if (bVar.b().equals(c1086l2.c()) && bVar.c().equals(c1086l2.d())) {
                                    break;
                                }
                            }
                        }
                    } else {
                        Iterator<String> it2 = stringArrayList2.iterator();
                        while (it2.hasNext()) {
                            C1092s c1092s = new C1092s(it2.next());
                            com.google.android.gms.internal.play_billing.G.k("BillingClient", "Got unfetchedProduct: ".concat(c1092s.toString()));
                            arrayList6.add(c1092s);
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i5 = i6;
                } catch (JSONException e6) {
                    return W(c0.a(6, "Error trying to decode SkuDetails."), Z2.o0, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e6);
                }
            } catch (DeadObjectException e7) {
                return W(c0.f14070j, Z2.k0, "queryProductDetailsAsync got a remote exception (try to reconnect).", e7);
            } catch (Exception e8) {
                return W(c0.f14068h, Z2.k0, "queryProductDetailsAsync got a remote exception (try to reconnect).", e8);
            }
        }
        return new K(0, "", arrayList, arrayList2);
    }

    final a0 s0() {
        return this.f14036h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final C1081g v0(final C1081g c1081g) {
        if (Thread.interrupted()) {
            return c1081g;
        }
        this.f14033e.post(new Runnable() { // from class: com.android.billingclient.api.u
            @Override // java.lang.Runnable
            public final void run() {
                C1077c.n(this.f14211a, c1081g);
            }
        });
        return c1081g;
    }

    C1077c(String str, C1085k c1085k, Context context, h0 h0Var, a0 a0Var, ExecutorService executorService, AbstractC1076b.a aVar) {
        this.f14029a = new Object();
        this.f14030b = 0;
        this.f14033e = new Handler(Looper.getMainLooper());
        this.f14041m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f14027I = lValueOf;
        this.f14028J = com.google.android.gms.internal.play_billing.e.a();
        this.f14031c = "8.0.0";
        String strB0 = b0();
        this.f14032d = strB0;
        this.f14035g = context.getApplicationContext();
        l3 l3VarO = n3.O();
        l3VarO.y("8.0.0");
        if (strB0 != null) {
            l3VarO.z(strB0);
        }
        l3VarO.w(this.f14035g.getPackageName());
        l3VarO.t(lValueOf.longValue());
        l3VarO.x(aVar.f14018f);
        l3VarO.q(Build.VERSION.SDK_INT);
        l3VarO.v(772604006L);
        try {
            l3VarO.r(this.f14035g.getPackageManager().getPackageInfo(this.f14035g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error getting app version code.", th);
        }
        this.f14036h = new e0(this.f14035g, l3VarO.m());
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f14034f = new r0(this.f14035g, null, null, null, null, this.f14036h);
        this.f14022D = c1085k;
        this.f14035g.getPackageName();
        this.f14023E = aVar.f14018f;
    }

    C1077c(String str, C1085k c1085k, Context context, InterfaceC1089o interfaceC1089o, D d5, a0 a0Var, ExecutorService executorService, AbstractC1076b.a aVar) {
        this.f14029a = new Object();
        this.f14030b = 0;
        this.f14033e = new Handler(Looper.getMainLooper());
        this.f14041m = 0;
        this.f14027I = Long.valueOf(new Random().nextLong());
        this.f14028J = com.google.android.gms.internal.play_billing.e.a();
        this.f14031c = "8.0.0";
        this.f14032d = b0();
        h(context, interfaceC1089o, c1085k, null, "8.0.0", null, aVar);
    }
}
