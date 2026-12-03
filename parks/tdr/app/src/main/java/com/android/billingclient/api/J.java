package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.I3;
import com.google.android.gms.internal.play_billing.K3;
import com.google.android.gms.internal.play_billing.O3;
import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.P3;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.R3;
import com.google.android.gms.internal.play_billing.T2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.X2;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.b3;
import com.google.android.gms.internal.play_billing.e3;
import com.google.android.gms.internal.play_billing.zzal;
import com.google.android.gms.internal.play_billing.zzam;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class J implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1078d f13959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.o f13960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.o f13961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1077c f13963e;

    /* synthetic */ J(C1077c c1077c, InterfaceC1078d interfaceC1078d, int i5, L l5) {
        Objects.requireNonNull(c1077c);
        this.f13963e = c1077c;
        this.f13960b = com.google.android.gms.internal.play_billing.o.c(c1077c.f14028J);
        this.f13961c = com.google.android.gms.internal.play_billing.o.c(c1077c.f14028J);
        this.f13959a = interfaceC1078d;
        this.f13962d = i5;
    }

    public static /* synthetic */ Object a(J j5) {
        Bundle bundle;
        zzam zzamVar;
        Z2 z4;
        C1077c c1077c = j5.f13963e;
        synchronized (c1077c.f14029a) {
            try {
                if (c1077c.f14030b != 3) {
                    boolean z5 = c1077c.f14030b == 1;
                    if (TextUtils.isEmpty(null)) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("accountName", null);
                        com.google.android.gms.internal.play_billing.G.c(bundle, c1077c.f14031c, c1077c.f14032d, c1077c.f14027I.longValue());
                    }
                    Z2 z6 = Z2.b;
                    synchronized (c1077c.f14029a) {
                        zzamVar = c1077c.f14037i;
                    }
                    if (zzamVar == null) {
                        C1077c c1077c2 = j5.f13963e;
                        c1077c2.A(0);
                        int i5 = j5.f13962d;
                        Z2 z7 = Z2.w1;
                        C1081g c1081g = c0.f14070j;
                        c1077c2.z(z7, c1081g, i5);
                        j5.g(c1081g);
                    } else {
                        C1077c c1077c3 = j5.f13963e;
                        String packageName = c1077c3.f14035g.getPackageName();
                        int iL2 = 3;
                        int i6 = 25;
                        while (true) {
                            if (i6 < 3) {
                                i6 = 0;
                                break;
                            }
                            if (bundle == null) {
                                try {
                                    iL2 = zzamVar.l2(i6, packageName, "subs");
                                } catch (Exception e5) {
                                    com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception while checking if billing is supported; try to reconnect", e5);
                                    if (e5 instanceof DeadObjectException) {
                                        z4 = Z2.g1;
                                    } else if (e5 instanceof RemoteException) {
                                        z4 = Z2.f1;
                                    } else {
                                        z4 = e5 instanceof SecurityException ? Z2.h1 : Z2.j0;
                                    }
                                    String strA = z4.equals(Z2.j0) ? Z.a(e5) : null;
                                    j5.f13963e.A(0);
                                    j5.f(C1077c.u0(e5), z4, strA, z5);
                                    j5.g(C1077c.u0(e5));
                                }
                            } else {
                                iL2 = zzamVar.f4(i6, packageName, "subs", bundle);
                            }
                            if (iL2 == 0) {
                                com.google.android.gms.internal.play_billing.G.k("BillingClient", "highestLevelSupportedForSubs: " + i6);
                                break;
                            }
                            i6--;
                        }
                        c1077c3.f14040l = i6 >= 5;
                        c1077c3.f14039k = i6 >= 3;
                        if (i6 < 3) {
                            z6 = Z2.j;
                            com.google.android.gms.internal.play_billing.G.k("BillingClient", "In-app billing API does not support subscription on this device.");
                        }
                        for (int i7 = 25; i7 >= 3; i7--) {
                            iL2 = bundle == null ? zzamVar.l2(i7, packageName, "inapp") : zzamVar.f4(i7, packageName, "inapp", bundle);
                            if (iL2 == 0) {
                                c1077c3.f14041m = i7;
                                com.google.android.gms.internal.play_billing.G.k("BillingClient", "mHighestLevelSupportedForInApp: " + c1077c3.f14041m);
                                break;
                            }
                        }
                        C1077c.K(c1077c3, c1077c3.f14041m);
                        if (c1077c3.f14041m < 3) {
                            z6 = Z2.V;
                            com.google.android.gms.internal.play_billing.G.l("BillingClient", "In-app billing API version 3 is not supported on this device.");
                        }
                        C1077c.M(c1077c3, iL2);
                        if (iL2 != 0) {
                            C1081g c1081g2 = c0.f14062b;
                            j5.f(c1081g2, z6, null, z5);
                            j5.g(c1081g2);
                        } else {
                            try {
                                Long lE = j5.e(z5);
                                if (z5) {
                                    T2 t2J = W2.J();
                                    t2J.t(6);
                                    P3 p3I = R3.I();
                                    int i8 = j5.f13962d;
                                    p3I.q(i8 > 0);
                                    p3I.r(i8);
                                    if (lE != null) {
                                        p3I.s(lE.longValue());
                                    }
                                    C1077c c1077c4 = j5.f13963e;
                                    t2J.s(p3I);
                                    c1077c4.y(t2J.m());
                                } else {
                                    I3 i3G = K3.G();
                                    X2 x2J = b3.J();
                                    x2J.u(0);
                                    i3G.q(x2J);
                                    if (lE != null) {
                                        i3G.r(lE.longValue());
                                    }
                                    j5.f13963e.f14036h.g((K3) i3G.m());
                                }
                            } catch (Throwable th) {
                                com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
                            }
                            j5.g(c0.f14069i);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return null;
    }

    public static /* synthetic */ void b(J j5) {
        C1077c c1077c = j5.f13963e;
        c1077c.A(0);
        Z2 z4 = Z2.y;
        C1081g c1081g = c0.f14071k;
        c1077c.z(z4, c1081g, j5.f13962d);
        j5.g(c1081g);
    }

    private final Long e(boolean z4) {
        if (z4) {
            com.google.android.gms.internal.play_billing.o oVar = this.f13960b;
            if (!oVar.g()) {
                return null;
            }
            oVar.f();
            return Long.valueOf(oVar.a(TimeUnit.MILLISECONDS));
        }
        com.google.android.gms.internal.play_billing.o oVar2 = this.f13961c;
        if (!oVar2.g()) {
            return null;
        }
        oVar2.f();
        return Long.valueOf(oVar2.a(TimeUnit.MILLISECONDS));
    }

    private final void f(C1081g c1081g, Z2 z4, String str, boolean z5) {
        try {
            X2 x2J = b3.J();
            x2J.u(c1081g.c());
            x2J.r(c1081g.a());
            x2J.t(z4);
            if (str != null) {
                x2J.q(str);
            }
            Long lE = e(z5);
            if (!z5) {
                I3 i3G = K3.G();
                i3G.q(x2J);
                if (lE != null) {
                    i3G.r(lE.longValue());
                }
                this.f13963e.f14036h.g((K3) i3G.m());
                return;
            }
            P3 p3I = R3.I();
            int i5 = this.f13962d;
            p3I.q(i5 > 0);
            p3I.r(i5);
            if (lE != null) {
                p3I.s(lE.longValue());
            }
            C1077c c1077c = this.f13963e;
            P2 p2L = R2.L();
            p2L.r(x2J);
            p2L.u(6);
            p2L.t(p3I);
            c1077c.w(p2L.m());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
    }

    private final void g(C1081g c1081g) {
        C1077c c1077c = this.f13963e;
        synchronized (c1077c.f14029a) {
            try {
                if (c1077c.f14030b == 3) {
                    return;
                }
                try {
                    this.f13959a.a(c1081g);
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        com.google.android.gms.internal.play_billing.o oVar = this.f13960b;
        oVar.d();
        oVar.e();
    }

    final boolean d() {
        return this.f13962d > 0;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Billing service died.");
        try {
            C1077c c1077c = this.f13963e;
            if (C1077c.Q(c1077c)) {
                a0 a0Var = c1077c.f14036h;
                P2 p2L = R2.L();
                p2L.u(6);
                X2 x2J = b3.J();
                x2J.t(Z2.z1);
                p2L.r(x2J);
                P3 p3I = R3.I();
                int i5 = this.f13962d;
                p3I.q(i5 > 0);
                p3I.r(i5);
                p2L.t(p3I);
                a0Var.b((R2) p2L.m());
            } else {
                c1077c.f14036h.e(e3.F());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
        C1077c c1077c2 = this.f13963e;
        synchronized (c1077c2.f14029a) {
            if (c1077c2.f14030b != 3 && c1077c2.f14030b != 0) {
                c1077c2.A(0);
                c1077c2.D();
                try {
                    this.f13959a.b();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Billing service connected.");
        C1077c c1077c = this.f13963e;
        synchronized (c1077c.f14029a) {
            try {
                if (c1077c.f14030b == 3) {
                    return;
                }
                c1077c.f14037i = zzal.S(iBinder);
                if (C1077c.j(new Callable() { // from class: com.android.billingclient.api.H
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        J.a(this.f13957a);
                        return null;
                    }
                }, 30000L, new Runnable() { // from class: com.android.billingclient.api.I
                    @Override // java.lang.Runnable
                    public final void run() {
                        J.b(this.f13958a);
                    }
                }, c1077c.V(), c1077c.i()) == null) {
                    int i5 = this.f13962d;
                    C1081g c1081gY = c1077c.Y();
                    c1077c.z(Z2.z, c1081gY, i5);
                    g(c1081gY);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "Billing service disconnected.");
        try {
            C1077c c1077c = this.f13963e;
            if (C1077c.Q(c1077c)) {
                a0 a0Var = c1077c.f14036h;
                P2 p2L = R2.L();
                p2L.u(6);
                X2 x2J = b3.J();
                x2J.t(Z2.y1);
                p2L.r(x2J);
                P3 p3I = R3.I();
                int i5 = this.f13962d;
                p3I.q(i5 > 0);
                p3I.r(i5);
                p2L.t(p3I);
                a0Var.b((R2) p2L.m());
            } else {
                c1077c.f14036h.j(O3.F());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to log.", th);
        }
        com.google.android.gms.internal.play_billing.o oVar = this.f13961c;
        oVar.d();
        oVar.e();
        C1077c c1077c2 = this.f13963e;
        synchronized (c1077c2.f14029a) {
            try {
                if (c1077c2.f14030b == 3) {
                    return;
                }
                c1077c2.A(0);
                try {
                    this.f13959a.b();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
