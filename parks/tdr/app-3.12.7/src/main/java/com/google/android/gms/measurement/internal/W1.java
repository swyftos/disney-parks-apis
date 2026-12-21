package com.google.android.gms.measurement.internal;

import S4.C1796b;
import S4.EnumC1795a;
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
import com.google.android.gms.common.internal.C2608m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class W1 implements InterfaceC3191q2 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static volatile W1 f29785H;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile Boolean f29786A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @VisibleForTesting
    protected Boolean f29787B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @VisibleForTesting
    protected Boolean f29788C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile boolean f29789D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f29790E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    @VisibleForTesting
    final long f29792G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f29796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f29797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C3114c f29798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C3143h f29799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final G1 f29800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C3199s1 f29801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final U1 f29802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final W3 f29803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final t4 f29804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C3175n1 f29805m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final A4.d f29806n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C3142g3 f29807o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final U2 f29808p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final B0 f29809q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final X2 f29810r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f29811s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C3170m1 f29812t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private G3 f29813u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C3183p f29814v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C3160k1 f29815w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Boolean f29817y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f29818z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f29816x = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final AtomicInteger f29791F = new AtomicInteger(0);

    W1(C3205t2 c3205t2) {
        Bundle bundle;
        C2608m.l(c3205t2);
        Context context = c3205t2.f30307a;
        C3114c c3114c = new C3114c(context);
        this.f29798f = c3114c;
        C3145h1.f29950a = c3114c;
        this.f29793a = context;
        this.f29794b = c3205t2.f30308b;
        this.f29795c = c3205t2.f30309c;
        this.f29796d = c3205t2.f30310d;
        this.f29797e = c3205t2.f30314h;
        this.f29786A = c3205t2.f30311e;
        this.f29811s = c3205t2.f30316j;
        this.f29789D = true;
        com.google.android.gms.internal.measurement.Y y10 = c3205t2.f30313g;
        if (y10 != null && (bundle = y10.f27327g) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.f29787B = (Boolean) obj;
            }
            Object obj2 = y10.f27327g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.f29788C = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.F2.e(context);
        A4.d dVarD = A4.g.d();
        this.f29806n = dVarD;
        Long l10 = c3205t2.f30315i;
        this.f29792G = l10 != null ? l10.longValue() : dVarD.a();
        this.f29799g = new C3143h(this);
        G1 g10 = new G1(this);
        g10.l();
        this.f29800h = g10;
        C3199s1 c3199s1 = new C3199s1(this);
        c3199s1.l();
        this.f29801i = c3199s1;
        t4 t4Var = new t4(this);
        t4Var.l();
        this.f29804l = t4Var;
        this.f29805m = new C3175n1(new C3200s2(c3205t2, this));
        this.f29809q = new B0(this);
        C3142g3 c3142g3 = new C3142g3(this);
        c3142g3.j();
        this.f29807o = c3142g3;
        U2 u10 = new U2(this);
        u10.j();
        this.f29808p = u10;
        W3 w10 = new W3(this);
        w10.j();
        this.f29803k = w10;
        X2 x10 = new X2(this);
        x10.l();
        this.f29810r = x10;
        U1 u11 = new U1(this);
        u11.l();
        this.f29802j = u11;
        com.google.android.gms.internal.measurement.Y y11 = c3205t2.f30313g;
        boolean z10 = y11 == null || y11.f27322b == 0;
        if (context.getApplicationContext() instanceof Application) {
            U2 u2I = I();
            if (u2I.f30193a.f29793a.getApplicationContext() instanceof Application) {
                Application application = (Application) u2I.f30193a.f29793a.getApplicationContext();
                if (u2I.f29755c == null) {
                    u2I.f29755c = new T2(u2I, null);
                }
                if (z10) {
                    application.unregisterActivityLifecycleCallbacks(u2I.f29755c);
                    application.registerActivityLifecycleCallbacks(u2I.f29755c);
                    u2I.f30193a.b().v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            b().w().a("Application context is not an Application");
        }
        u11.z(new V1(this, c3205t2));
    }

    public static W1 H(Context context, com.google.android.gms.internal.measurement.Y y10, Long l10) {
        Bundle bundle;
        if (y10 != null && (y10.f27325e == null || y10.f27326f == null)) {
            y10 = new com.google.android.gms.internal.measurement.Y(y10.f27321a, y10.f27322b, y10.f27323c, y10.f27324d, null, null, y10.f27327g, null);
        }
        C2608m.l(context);
        C2608m.l(context.getApplicationContext());
        if (f29785H == null) {
            synchronized (W1.class) {
                try {
                    if (f29785H == null) {
                        f29785H = new W1(new C3205t2(context, y10, l10));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (y10 != null && (bundle = y10.f27327g) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            C2608m.l(f29785H);
            f29785H.f29786A = Boolean.valueOf(y10.f27327g.getBoolean("dataCollectionDefaultEnabled"));
        }
        C2608m.l(f29785H);
        return f29785H;
    }

    static /* bridge */ /* synthetic */ void e(W1 w10, C3205t2 c3205t2) {
        w10.a().h();
        w10.f29799g.w();
        C3183p c3183p = new C3183p(w10);
        c3183p.l();
        w10.f29814v = c3183p;
        C3160k1 c3160k1 = new C3160k1(w10, c3205t2.f30312f);
        c3160k1.j();
        w10.f29815w = c3160k1;
        C3170m1 c3170m1 = new C3170m1(w10);
        c3170m1.j();
        w10.f29812t = c3170m1;
        G3 g10 = new G3(w10);
        g10.j();
        w10.f29813u = g10;
        w10.f29804l.m();
        w10.f29800h.m();
        w10.f29815w.k();
        C3190q1 c3190q1U = w10.b().u();
        w10.f29799g.q();
        c3190q1U.b("App measurement initialized, version", 68000L);
        w10.b().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strS = c3160k1.s();
        if (TextUtils.isEmpty(w10.f29794b)) {
            if (w10.N().T(strS)) {
                w10.b().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                w10.b().u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strS)));
            }
        }
        w10.b().q().a("Debug-level message logging enabled");
        if (w10.f29790E != w10.f29791F.get()) {
            w10.b().r().c("Not all components initialized", Integer.valueOf(w10.f29790E), Integer.valueOf(w10.f29791F.get()));
        }
        w10.f29816x = true;
    }

    static final void t() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void u(C3181o2 c3181o2) {
        if (c3181o2 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void v(AbstractC3224x1 abstractC3224x1) {
        if (abstractC3224x1 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC3224x1.m()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC3224x1.getClass())));
        }
    }

    private static final void w(AbstractC3186p2 abstractC3186p2) {
        if (abstractC3186p2 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC3186p2.n()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC3186p2.getClass())));
        }
    }

    @Pure
    public final C3183p A() {
        w(this.f29814v);
        return this.f29814v;
    }

    @Pure
    public final C3160k1 B() {
        v(this.f29815w);
        return this.f29815w;
    }

    @Pure
    public final C3170m1 C() {
        v(this.f29812t);
        return this.f29812t;
    }

    @Pure
    public final C3175n1 D() {
        return this.f29805m;
    }

    public final C3199s1 E() {
        C3199s1 c3199s1 = this.f29801i;
        if (c3199s1 == null || !c3199s1.n()) {
            return null;
        }
        return c3199s1;
    }

    @Pure
    public final G1 F() {
        u(this.f29800h);
        return this.f29800h;
    }

    @SideEffectFree
    final U1 G() {
        return this.f29802j;
    }

    @Pure
    public final U2 I() {
        v(this.f29808p);
        return this.f29808p;
    }

    @Pure
    public final X2 J() {
        w(this.f29810r);
        return this.f29810r;
    }

    @Pure
    public final C3142g3 K() {
        v(this.f29807o);
        return this.f29807o;
    }

    @Pure
    public final G3 L() {
        v(this.f29813u);
        return this.f29813u;
    }

    @Pure
    public final W3 M() {
        v(this.f29803k);
        return this.f29803k;
    }

    @Pure
    public final t4 N() {
        u(this.f29804l);
        return this.f29804l;
    }

    @Pure
    public final String O() {
        return this.f29794b;
    }

    @Pure
    public final String P() {
        return this.f29795c;
    }

    @Pure
    public final String Q() {
        return this.f29796d;
    }

    @Pure
    public final String R() {
        return this.f29811s;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    @Pure
    public final U1 a() {
        w(this.f29802j);
        return this.f29802j;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    @Pure
    public final C3199s1 b() {
        w(this.f29801i);
        return this.f29801i;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    @Pure
    public final A4.d c() {
        return this.f29806n;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    @Pure
    public final C3114c d() {
        return this.f29798f;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3191q2
    @Pure
    public final Context f() {
        return this.f29793a;
    }

    final void g() {
        this.f29791F.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    final /* synthetic */ void h(String str, int i10, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> listQueryIntentActivities;
        if (i10 == 200 || i10 == 204) {
            if (th == null) {
                F().f29593r.a(true);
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
                    W1 w10 = t4VarN.f30193a;
                    if (!TextUtils.isEmpty(strOptString) && (listQueryIntentActivities = t4VarN.f30193a.f29793a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) != null && !listQueryIntentActivities.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.f29808p.u("auto", "_cmp", bundle);
                        t4 t4VarN2 = N();
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = t4VarN2.f30193a.f29793a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                t4VarN2.f30193a.f29793a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                return;
                            }
                            return;
                        } catch (RuntimeException e10) {
                            t4VarN2.f30193a.b().r().b("Failed to persist Deferred Deep Link. exception", e10);
                            return;
                        }
                    }
                    b().w().c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                    return;
                } catch (JSONException e11) {
                    b().r().b("Failed to parse the Deferred Deep Link response. exception", e11);
                    return;
                }
            }
        } else if (i10 == 304) {
            i10 = 304;
            if (th == null) {
                F().f29593r.a(true);
                if (bArr != null) {
                }
                b().q().a("Deferred Deep Link response empty.");
                return;
            }
        }
        b().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i10), th);
    }

    final void i() {
        this.f29790E++;
    }

    public final void j() {
        a().h();
        w(J());
        String strS = B().s();
        Pair pairP = F().p(strS);
        if (!this.f29799g.A() || ((Boolean) pairP.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairP.first)) {
            b().q().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        X2 x2J = J();
        x2J.k();
        ConnectivityManager connectivityManager = (ConnectivityManager) x2J.f30193a.f29793a.getSystemService("connectivity");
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
        B().f30193a.f29799g.q();
        URL urlS = t4VarN.s(68000L, strS, (String) pairP.first, F().f29594s.a() - 1);
        if (urlS != null) {
            X2 x2J2 = J();
            S4.m mVar = new S4.m(this);
            x2J2.h();
            x2J2.k();
            C2608m.l(urlS);
            C2608m.l(mVar);
            x2J2.f30193a.a().y(new W2(x2J2, strS, urlS, null, null, mVar, null));
        }
    }

    final void k(boolean z10) {
        this.f29786A = Boolean.valueOf(z10);
    }

    public final void l(boolean z10) {
        a().h();
        this.f29789D = z10;
    }

    protected final void m(com.google.android.gms.internal.measurement.Y y10) {
        C1796b c1796b;
        a().h();
        C1796b c1796bQ = F().q();
        G1 g1F = F();
        W1 w10 = g1F.f30193a;
        g1F.h();
        int i10 = 100;
        int i11 = g1F.o().getInt("consent_source", 100);
        C3143h c3143h = this.f29799g;
        W1 w11 = c3143h.f30193a;
        Boolean boolT = c3143h.t("google_analytics_default_allow_ad_storage");
        C3143h c3143h2 = this.f29799g;
        W1 w12 = c3143h2.f30193a;
        Boolean boolT2 = c3143h2.t("google_analytics_default_allow_analytics_storage");
        if (!(boolT == null && boolT2 == null) && F().w(-10)) {
            c1796b = new C1796b(boolT, boolT2);
            i10 = -10;
        } else {
            if (!TextUtils.isEmpty(B().t()) && (i11 == 0 || i11 == 30 || i11 == 10 || i11 == 30 || i11 == 30 || i11 == 40)) {
                I().G(C1796b.f11109b, -10, this.f29792G);
            } else if (TextUtils.isEmpty(B().t()) && y10 != null && y10.f27327g != null && F().w(30)) {
                c1796b = C1796b.a(y10.f27327g);
                if (!c1796b.equals(C1796b.f11109b)) {
                    i10 = 30;
                }
            }
            c1796b = null;
        }
        if (c1796b != null) {
            I().G(c1796b, i10, this.f29792G);
            c1796bQ = c1796b;
        }
        I().J(c1796bQ);
        if (F().f29580e.a() == 0) {
            b().v().b("Persisting first open", Long.valueOf(this.f29792G));
            F().f29580e.b(this.f29792G);
        }
        I().f29766n.c();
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
                    this.f29813u.Q();
                    this.f29813u.P();
                    F().f29580e.b(this.f29792G);
                    F().f29582g.b(null);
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
            if (!F().q().i(EnumC1795a.ANALYTICS_STORAGE)) {
                F().f29582g.b(null);
            }
            I().C(F().f29582g.a());
            F5.b();
            if (this.f29799g.B(null, C3155j1.f30036e0)) {
                try {
                    N().f30193a.f29793a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(F().f29595t.a())) {
                        b().w().a("Remote config removed with active feature rollouts");
                        F().f29595t.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                boolean zO = o();
                if (!F().u() && !this.f29799g.E()) {
                    F().t(!zO);
                }
                if (zO) {
                    I().f0();
                }
                M().f29824d.a();
                L().S(new AtomicReference());
                L().v(F().f29598w.a());
            }
        } else if (o()) {
            if (!N().S("android.permission.INTERNET")) {
                b().r().a("App is missing INTERNET permission");
            }
            if (!N().S("android.permission.ACCESS_NETWORK_STATE")) {
                b().r().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!C4.c.a(this.f29793a).f() && !this.f29799g.G()) {
                if (!t4.Y(this.f29793a)) {
                    b().r().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!t4.Z(this.f29793a, false)) {
                    b().r().a("AppMeasurementService not registered/enabled");
                }
            }
            b().r().a("Uploading is not possible. App measurement disabled");
        }
        F().f29589n.a(true);
    }

    public final boolean n() {
        return this.f29786A != null && this.f29786A.booleanValue();
    }

    public final boolean o() {
        return x() == 0;
    }

    public final boolean p() {
        a().h();
        return this.f29789D;
    }

    @Pure
    public final boolean q() {
        return TextUtils.isEmpty(this.f29794b);
    }

    protected final boolean r() {
        if (!this.f29816x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        a().h();
        Boolean bool = this.f29817y;
        if (bool == null || this.f29818z == 0 || (!bool.booleanValue() && Math.abs(this.f29806n.c() - this.f29818z) > 1000)) {
            this.f29818z = this.f29806n.c();
            boolean z10 = true;
            Boolean boolValueOf = Boolean.valueOf(N().S("android.permission.INTERNET") && N().S("android.permission.ACCESS_NETWORK_STATE") && (C4.c.a(this.f29793a).f() || this.f29799g.G() || (t4.Y(this.f29793a) && t4.Z(this.f29793a, false))));
            this.f29817y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!N().L(B().t(), B().r()) && TextUtils.isEmpty(B().r())) {
                    z10 = false;
                }
                this.f29817y = Boolean.valueOf(z10);
            }
        }
        return this.f29817y.booleanValue();
    }

    @Pure
    public final boolean s() {
        return this.f29797e;
    }

    public final int x() {
        a().h();
        if (this.f29799g.E()) {
            return 1;
        }
        Boolean bool = this.f29788C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        a().h();
        if (!this.f29789D) {
            return 8;
        }
        Boolean boolR = F().r();
        if (boolR != null) {
            return boolR.booleanValue() ? 0 : 3;
        }
        C3143h c3143h = this.f29799g;
        C3114c c3114c = c3143h.f30193a.f29798f;
        Boolean boolT = c3143h.t("firebase_analytics_collection_enabled");
        if (boolT != null) {
            return boolT.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.f29787B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.f29786A == null || this.f29786A.booleanValue()) ? 0 : 7;
    }

    @Pure
    public final B0 y() {
        B0 b10 = this.f29809q;
        if (b10 != null) {
            return b10;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    public final C3143h z() {
        return this.f29799g;
    }
}
