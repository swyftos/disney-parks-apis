package com.google.android.gms.measurement.internal;

import T4.C0755b;
import T4.EnumC0754a;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.F5;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W1 implements InterfaceC1402q2 {
    private static volatile W1 H;
    private volatile Boolean A;

    @VisibleForTesting
    protected Boolean B;

    @VisibleForTesting
    protected Boolean C;
    private volatile boolean D;
    private int E;

    @VisibleForTesting
    final long G;
    private final Context a;
    private final String b;
    private final String c;
    private final String d;
    private final boolean e;
    private final C1325c f;
    private final C1354h g;
    private final G1 h;
    private final C1410s1 i;
    private final U1 j;
    private final W3 k;
    private final t4 l;
    private final C1386n1 m;
    private final B4.e n;
    private final C1353g3 o;
    private final U2 p;
    private final B0 q;
    private final X2 r;
    private final String s;
    private C1381m1 t;
    private G3 u;
    private C1394p v;
    private C1371k1 w;
    private Boolean y;
    private long z;
    private boolean x = false;
    private final AtomicInteger F = new AtomicInteger(0);

    W1(C1416t2 c1416t2) {
        Bundle bundle;
        C0819m.l(c1416t2);
        Context context = c1416t2.a;
        C1325c c1325c = new C1325c(context);
        this.f = c1325c;
        C1356h1.a = c1325c;
        this.a = context;
        this.b = c1416t2.b;
        this.c = c1416t2.c;
        this.d = c1416t2.d;
        this.e = c1416t2.h;
        this.A = c1416t2.e;
        this.s = c1416t2.j;
        this.D = true;
        com.google.android.gms.internal.measurement.Y y = c1416t2.g;
        if (y != null && (bundle = y.g) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = y.g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.F2.e(context);
        B4.e eVarD = B4.h.d();
        this.n = eVarD;
        Long l = c1416t2.i;
        this.G = l != null ? l.longValue() : eVarD.a();
        this.g = new C1354h(this);
        G1 g1 = new G1(this);
        g1.l();
        this.h = g1;
        C1410s1 c1410s1 = new C1410s1(this);
        c1410s1.l();
        this.i = c1410s1;
        t4 t4Var = new t4(this);
        t4Var.l();
        this.l = t4Var;
        this.m = new C1386n1(new C1411s2(c1416t2, this));
        this.q = new B0(this);
        C1353g3 c1353g3 = new C1353g3(this);
        c1353g3.j();
        this.o = c1353g3;
        U2 u2 = new U2(this);
        u2.j();
        this.p = u2;
        W3 w3 = new W3(this);
        w3.j();
        this.k = w3;
        X2 x2 = new X2(this);
        x2.l();
        this.r = x2;
        U1 u1 = new U1(this);
        u1.l();
        this.j = u1;
        com.google.android.gms.internal.measurement.Y y2 = c1416t2.g;
        boolean z = y2 == null || y2.b == 0;
        if (context.getApplicationContext() instanceof Application) {
            U2 u2I = I();
            if (u2I.a.a.getApplicationContext() instanceof Application) {
                Application application = (Application) u2I.a.a.getApplicationContext();
                if (u2I.c == null) {
                    u2I.c = new T2(u2I, null);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(u2I.c);
                    application.registerActivityLifecycleCallbacks(u2I.c);
                    u2I.a.b().v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            b().w().a("Application context is not an Application");
        }
        u1.z(new V1(this, c1416t2));
    }

    public static W1 H(Context context, com.google.android.gms.internal.measurement.Y y, Long l) {
        Bundle bundle;
        if (y != null && (y.e == null || y.f == null)) {
            y = new com.google.android.gms.internal.measurement.Y(y.a, y.b, y.c, y.d, null, null, y.g, null);
        }
        C0819m.l(context);
        C0819m.l(context.getApplicationContext());
        if (H == null) {
            synchronized (W1.class) {
                try {
                    if (H == null) {
                        H = new W1(new C1416t2(context, y, l));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (y != null && (bundle = y.g) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            C0819m.l(H);
            H.A = Boolean.valueOf(y.g.getBoolean("dataCollectionDefaultEnabled"));
        }
        C0819m.l(H);
        return H;
    }

    static /* bridge */ /* synthetic */ void e(W1 w1, C1416t2 c1416t2) {
        w1.a().h();
        w1.g.w();
        C1394p c1394p = new C1394p(w1);
        c1394p.l();
        w1.v = c1394p;
        C1371k1 c1371k1 = new C1371k1(w1, c1416t2.f);
        c1371k1.j();
        w1.w = c1371k1;
        C1381m1 c1381m1 = new C1381m1(w1);
        c1381m1.j();
        w1.t = c1381m1;
        G3 g3 = new G3(w1);
        g3.j();
        w1.u = g3;
        w1.l.m();
        w1.h.m();
        w1.w.k();
        C1401q1 c1401q1U = w1.b().u();
        w1.g.q();
        c1401q1U.b("App measurement initialized, version", 68000L);
        w1.b().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strS = c1371k1.s();
        if (TextUtils.isEmpty(w1.b)) {
            if (w1.N().T(strS)) {
                w1.b().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                w1.b().u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strS)));
            }
        }
        w1.b().q().a("Debug-level message logging enabled");
        if (w1.E != w1.F.get()) {
            w1.b().r().c("Not all components initialized", Integer.valueOf(w1.E), Integer.valueOf(w1.F.get()));
        }
        w1.x = true;
    }

    static final void t() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void u(C1392o2 c1392o2) {
        if (c1392o2 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void v(AbstractC1435x1 abstractC1435x1) {
        if (abstractC1435x1 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC1435x1.m()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC1435x1.getClass())));
        }
    }

    private static final void w(AbstractC1397p2 abstractC1397p2) {
        if (abstractC1397p2 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC1397p2.n()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC1397p2.getClass())));
        }
    }

    @Pure
    public final C1394p A() {
        w(this.v);
        return this.v;
    }

    @Pure
    public final C1371k1 B() {
        v(this.w);
        return this.w;
    }

    @Pure
    public final C1381m1 C() {
        v(this.t);
        return this.t;
    }

    @Pure
    public final C1386n1 D() {
        return this.m;
    }

    public final C1410s1 E() {
        C1410s1 c1410s1 = this.i;
        if (c1410s1 == null || !c1410s1.n()) {
            return null;
        }
        return c1410s1;
    }

    @Pure
    public final G1 F() {
        u(this.h);
        return this.h;
    }

    @SideEffectFree
    final U1 G() {
        return this.j;
    }

    @Pure
    public final U2 I() {
        v(this.p);
        return this.p;
    }

    @Pure
    public final X2 J() {
        w(this.r);
        return this.r;
    }

    @Pure
    public final C1353g3 K() {
        v(this.o);
        return this.o;
    }

    @Pure
    public final G3 L() {
        v(this.u);
        return this.u;
    }

    @Pure
    public final W3 M() {
        v(this.k);
        return this.k;
    }

    @Pure
    public final t4 N() {
        u(this.l);
        return this.l;
    }

    @Pure
    public final String O() {
        return this.b;
    }

    @Pure
    public final String P() {
        return this.c;
    }

    @Pure
    public final String Q() {
        return this.d;
    }

    @Pure
    public final String R() {
        return this.s;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    @Pure
    public final U1 a() {
        w(this.j);
        return this.j;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    @Pure
    public final C1410s1 b() {
        w(this.i);
        return this.i;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    @Pure
    public final B4.e c() {
        return this.n;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    @Pure
    public final C1325c d() {
        return this.f;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1402q2
    @Pure
    public final Context f() {
        return this.a;
    }

    final void g() {
        this.F.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    final /* synthetic */ void h(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> listQueryIntentActivities;
        if (i == 200 || i == 204) {
            if (th == null) {
                F().r.a(true);
                if (bArr != null || bArr.length == 0) {
                    b().q().a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    String strOptString2 = jSONObject.optString("gclid", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    if (TextUtils.isEmpty(strOptString)) {
                        b().q().a("Deferred Deep Link is empty.");
                        return;
                    }
                    t4 t4VarN = N();
                    W1 w1 = t4VarN.a;
                    if (!TextUtils.isEmpty(strOptString) && (listQueryIntentActivities = t4VarN.a.a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) != null && !listQueryIntentActivities.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.p.u("auto", "_cmp", bundle);
                        t4 t4VarN2 = N();
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = t4VarN2.a.a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                t4VarN2.a.a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                return;
                            }
                            return;
                        } catch (RuntimeException e) {
                            t4VarN2.a.b().r().b("Failed to persist Deferred Deep Link. exception", e);
                            return;
                        }
                    }
                    b().w().c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                    return;
                } catch (JSONException e2) {
                    b().r().b("Failed to parse the Deferred Deep Link response. exception", e2);
                    return;
                }
            }
        } else if (i == 304) {
            i = 304;
            if (th == null) {
                F().r.a(true);
                if (bArr != null) {
                }
                b().q().a("Deferred Deep Link response empty.");
                return;
            }
        }
        b().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
    }

    final void i() {
        this.E++;
    }

    public final void j() {
        a().h();
        w(J());
        String strS = B().s();
        Pair pairP = F().p(strS);
        if (!this.g.A() || ((Boolean) pairP.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairP.first)) {
            b().q().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        X2 x2J = J();
        x2J.k();
        ConnectivityManager connectivityManager = (ConnectivityManager) x2J.a.a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            b().w().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        t4 t4VarN = N();
        B().a.g.q();
        URL urlS = t4VarN.s(68000L, strS, (String) pairP.first, F().s.a() - 1);
        if (urlS != null) {
            X2 x2J2 = J();
            T4.m mVar = new T4.m(this);
            x2J2.h();
            x2J2.k();
            C0819m.l(urlS);
            C0819m.l(mVar);
            x2J2.a.a().y(new W2(x2J2, strS, urlS, null, null, mVar, null));
        }
    }

    final void k(boolean z) {
        this.A = Boolean.valueOf(z);
    }

    public final void l(boolean z) {
        a().h();
        this.D = z;
    }

    protected final void m(com.google.android.gms.internal.measurement.Y y) {
        C0755b c0755b;
        a().h();
        C0755b c0755bQ = F().q();
        G1 g1F = F();
        W1 w1 = g1F.a;
        g1F.h();
        int i = 100;
        int i2 = g1F.o().getInt("consent_source", 100);
        C1354h c1354h = this.g;
        W1 w2 = c1354h.a;
        Boolean boolT = c1354h.t("google_analytics_default_allow_ad_storage");
        C1354h c1354h2 = this.g;
        W1 w3 = c1354h2.a;
        Boolean boolT2 = c1354h2.t("google_analytics_default_allow_analytics_storage");
        if (!(boolT == null && boolT2 == null) && F().w(-10)) {
            c0755b = new C0755b(boolT, boolT2);
            i = -10;
        } else {
            if (!TextUtils.isEmpty(B().t()) && (i2 == 0 || i2 == 30 || i2 == 10 || i2 == 30 || i2 == 30 || i2 == 40)) {
                I().G(C0755b.b, -10, this.G);
            } else if (TextUtils.isEmpty(B().t()) && y != null && y.g != null && F().w(30)) {
                c0755b = C0755b.a(y.g);
                if (!c0755b.equals(C0755b.b)) {
                    i = 30;
                }
            }
            c0755b = null;
        }
        if (c0755b != null) {
            I().G(c0755b, i, this.G);
            c0755bQ = c0755b;
        }
        I().J(c0755bQ);
        if (F().e.a() == 0) {
            b().v().b("Persisting first open", Long.valueOf(this.G));
            F().e.b(this.G);
        }
        I().n.c();
        if (r()) {
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                t4 t4VarN = N();
                String strT = B().t();
                G1 g1F2 = F();
                g1F2.h();
                String string = g1F2.o().getString("gmp_app_id", null);
                String strR = B().r();
                G1 g1F3 = F();
                g1F3.h();
                if (t4VarN.b0(strT, string, strR, g1F3.o().getString("admob_app_id", null))) {
                    b().u().a("Rechecking which service to use due to a GMP App Id change");
                    G1 g1F4 = F();
                    g1F4.h();
                    Boolean boolR = g1F4.r();
                    SharedPreferences.Editor editorEdit = g1F4.o().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolR != null) {
                        g1F4.s(boolR);
                    }
                    C().q();
                    this.u.Q();
                    this.u.P();
                    F().e.b(this.G);
                    F().g.b(null);
                }
                G1 g1F5 = F();
                String strT2 = B().t();
                g1F5.h();
                SharedPreferences.Editor editorEdit2 = g1F5.o().edit();
                editorEdit2.putString("gmp_app_id", strT2);
                editorEdit2.apply();
                G1 g1F6 = F();
                String strR2 = B().r();
                g1F6.h();
                SharedPreferences.Editor editorEdit3 = g1F6.o().edit();
                editorEdit3.putString("admob_app_id", strR2);
                editorEdit3.apply();
            }
            if (!F().q().i(EnumC0754a.ANALYTICS_STORAGE)) {
                F().g.b(null);
            }
            I().C(F().g.a());
            F5.b();
            if (this.g.B(null, C1366j1.e0)) {
                try {
                    N().a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(F().t.a())) {
                        b().w().a("Remote config removed with active feature rollouts");
                        F().t.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                boolean zO = o();
                if (!F().u() && !this.g.E()) {
                    F().t(!zO);
                }
                if (zO) {
                    I().f0();
                }
                M().d.a();
                L().S(new AtomicReference());
                L().v(F().w.a());
            }
        } else if (o()) {
            if (!N().S("android.permission.INTERNET")) {
                b().r().a("App is missing INTERNET permission");
            }
            if (!N().S("android.permission.ACCESS_NETWORK_STATE")) {
                b().r().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!D4.c.a(this.a).f() && !this.g.G()) {
                if (!t4.Y(this.a)) {
                    b().r().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!t4.Z(this.a, false)) {
                    b().r().a("AppMeasurementService not registered/enabled");
                }
            }
            b().r().a("Uploading is not possible. App measurement disabled");
        }
        F().n.a(true);
    }

    public final boolean n() {
        return this.A != null && this.A.booleanValue();
    }

    public final boolean o() {
        return x() == 0;
    }

    public final boolean p() {
        a().h();
        return this.D;
    }

    @Pure
    public final boolean q() {
        return TextUtils.isEmpty(this.b);
    }

    protected final boolean r() {
        if (!this.x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        a().h();
        Boolean bool = this.y;
        if (bool == null || this.z == 0 || (!bool.booleanValue() && Math.abs(this.n.c() - this.z) > 1000)) {
            this.z = this.n.c();
            boolean z = true;
            Boolean boolValueOf = Boolean.valueOf(N().S("android.permission.INTERNET") && N().S("android.permission.ACCESS_NETWORK_STATE") && (D4.c.a(this.a).f() || this.g.G() || (t4.Y(this.a) && t4.Z(this.a, false))));
            this.y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!N().L(B().t(), B().r()) && TextUtils.isEmpty(B().r())) {
                    z = false;
                }
                this.y = Boolean.valueOf(z);
            }
        }
        return this.y.booleanValue();
    }

    @Pure
    public final boolean s() {
        return this.e;
    }

    public final int x() {
        a().h();
        if (this.g.E()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        a().h();
        if (!this.D) {
            return 8;
        }
        Boolean boolR = F().r();
        if (boolR != null) {
            return boolR.booleanValue() ? 0 : 3;
        }
        C1354h c1354h = this.g;
        C1325c c1325c = c1354h.a.f;
        Boolean boolT = c1354h.t("firebase_analytics_collection_enabled");
        if (boolT != null) {
            return boolT.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    @Pure
    public final B0 y() {
        B0 b0 = this.q;
        if (b0 != null) {
            return b0;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    public final C1354h z() {
        return this.g;
    }
}
