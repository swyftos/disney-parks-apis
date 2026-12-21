package com.google.android.gms.measurement.internal;

import S4.C1796b;
import S4.EnumC1795a;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C2732k6;
import com.google.android.gms.internal.measurement.F5;
import com.google.android.gms.internal.measurement.O5;
import com.google.android.gms.internal.measurement.n6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U2 extends AbstractC3224x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    protected T2 f29755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private S4.r f29756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f29757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f29758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference f29759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f29760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C1796b f29761i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f29762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicLong f29763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f29764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f29765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final A4 f29766n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @VisibleForTesting
    protected boolean f29767o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s4 f29768p;

    protected U2(W1 w10) {
        super(w10);
        this.f29757e = new CopyOnWriteArraySet();
        this.f29760h = new Object();
        this.f29767o = true;
        this.f29768p = new I2(this);
        this.f29759g = new AtomicReference();
        this.f29761i = new C1796b(null, null);
        this.f29762j = 100;
        this.f29764l = -1L;
        this.f29765m = 100;
        this.f29763k = new AtomicLong(0L);
        this.f29766n = new A4(w10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(Boolean bool, boolean z10) {
        h();
        i();
        this.f30193a.b().q().b("Setting app measurement enabled (FE)", bool);
        this.f30193a.F().s(bool);
        if (z10) {
            G1 g1F = this.f30193a.F();
            W1 w10 = g1F.f30193a;
            g1F.h();
            SharedPreferences.Editor editorEdit = g1F.o().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.f30193a.p() || !(bool == null || bool.booleanValue())) {
            P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P() {
        U2 u10;
        h();
        String strA = this.f30193a.F().f29588m.a();
        if (strA == null) {
            u10 = this;
        } else if ("unset".equals(strA)) {
            u10 = this;
            u10.M("app", "_npa", null, this.f30193a.c().a());
        } else {
            u10 = this;
            u10.M("app", "_npa", Long.valueOf(true != "true".equals(strA) ? 0L : 1L), u10.f30193a.c().a());
        }
        if (!u10.f30193a.o() || !u10.f29767o) {
            u10.f30193a.b().q().a("Updating Scion state (FE)");
            u10.f30193a.L().w();
            return;
        }
        u10.f30193a.b().q().a("Recording app launch after enabling measurement for the first time (FE)");
        u10.f0();
        O5.b();
        if (u10.f30193a.z().B(null, C3155j1.f30038f0)) {
            u10.f30193a.M().f29824d.a();
        }
        u10.f30193a.a().z(new RunnableC3230y2(u10));
    }

    static /* bridge */ /* synthetic */ void b0(U2 u10, C1796b c1796b, C1796b c1796b2) {
        EnumC1795a[] enumC1795aArr = {EnumC1795a.ANALYTICS_STORAGE, EnumC1795a.AD_STORAGE};
        boolean z10 = false;
        for (int i10 = 0; i10 < 2; i10++) {
            EnumC1795a enumC1795a = enumC1795aArr[i10];
            if (!c1796b2.i(enumC1795a) && c1796b.i(enumC1795a)) {
                z10 = true;
                break;
            }
        }
        boolean zL = c1796b.l(c1796b2, EnumC1795a.ANALYTICS_STORAGE, EnumC1795a.AD_STORAGE);
        if (z10 || zL) {
            u10.f30193a.B().v();
        }
    }

    static /* synthetic */ void c0(U2 u10, C1796b c1796b, int i10, long j10, boolean z10, boolean z11) {
        u10.h();
        u10.i();
        if (j10 <= u10.f29764l && C1796b.j(u10.f29765m, i10)) {
            u10.f30193a.b().u().b("Dropped out-of-date consent setting, proposed settings", c1796b);
            return;
        }
        G1 g1F = u10.f30193a.F();
        W1 w10 = g1F.f30193a;
        g1F.h();
        if (!g1F.w(i10)) {
            u10.f30193a.b().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i10));
            return;
        }
        SharedPreferences.Editor editorEdit = g1F.o().edit();
        editorEdit.putString("consent_settings", c1796b.h());
        editorEdit.putInt("consent_source", i10);
        editorEdit.apply();
        u10.f29764l = j10;
        u10.f29765m = i10;
        u10.f30193a.L().t(z10);
        if (z11) {
            u10.f30193a.L().S(new AtomicReference());
        }
    }

    protected final void A(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i10 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i10 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i10];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i10] = new Bundle((Bundle) parcelable);
                        }
                        i10++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i10 < list.size()) {
                        Object obj2 = list.get(i10);
                        if (obj2 instanceof Bundle) {
                            list.set(i10, new Bundle((Bundle) obj2));
                        }
                        i10++;
                    }
                }
            }
        }
        this.f30193a.a().z(new A2(this, str, str2, j10, bundle2, z10, z11, z12, str3));
    }

    final void B(String str, String str2, long j10, Object obj) {
        this.f30193a.a().z(new B2(this, str, str2, obj, j10));
    }

    final void C(String str) {
        this.f29759g.set(str);
    }

    public final void D(Bundle bundle) {
        E(bundle, this.f30193a.c().a());
    }

    public final void E(Bundle bundle, long j10) {
        C2608m.l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f30193a.b().w().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        C2608m.l(bundle2);
        S4.n.a(bundle2, "app_id", String.class, null);
        S4.n.a(bundle2, "origin", String.class, null);
        S4.n.a(bundle2, "name", String.class, null);
        S4.n.a(bundle2, "value", Object.class, null);
        S4.n.a(bundle2, "trigger_event_name", String.class, null);
        S4.n.a(bundle2, "trigger_timeout", Long.class, 0L);
        S4.n.a(bundle2, "timed_out_event_name", String.class, null);
        S4.n.a(bundle2, "timed_out_event_params", Bundle.class, null);
        S4.n.a(bundle2, "triggered_event_name", String.class, null);
        S4.n.a(bundle2, "triggered_event_params", Bundle.class, null);
        S4.n.a(bundle2, "time_to_live", Long.class, 0L);
        S4.n.a(bundle2, "expired_event_name", String.class, null);
        S4.n.a(bundle2, "expired_event_params", Bundle.class, null);
        C2608m.f(bundle2.getString("name"));
        C2608m.f(bundle2.getString("origin"));
        C2608m.l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j10);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.f30193a.N().n0(string) != 0) {
            this.f30193a.b().r().b("Invalid conditional user property name", this.f30193a.D().f(string));
            return;
        }
        if (this.f30193a.N().j0(string, obj) != 0) {
            this.f30193a.b().r().c("Invalid conditional user property value", this.f30193a.D().f(string), obj);
            return;
        }
        Object objP = this.f30193a.N().p(string, obj);
        if (objP == null) {
            this.f30193a.b().r().c("Unable to normalize conditional user property value", this.f30193a.D().f(string), obj);
            return;
        }
        S4.n.b(bundle2, objP);
        long j11 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            this.f30193a.z();
            if (j11 > 15552000000L || j11 < 1) {
                this.f30193a.b().r().c("Invalid conditional user property timeout", this.f30193a.D().f(string), Long.valueOf(j11));
                return;
            }
        }
        long j12 = bundle2.getLong("time_to_live");
        this.f30193a.z();
        if (j12 > 15552000000L || j12 < 1) {
            this.f30193a.b().r().c("Invalid conditional user property time to live", this.f30193a.D().f(string), Long.valueOf(j12));
        } else {
            this.f30193a.a().z(new D2(this, bundle2));
        }
    }

    public final void F(Bundle bundle, int i10, long j10) {
        i();
        String strG = C1796b.g(bundle);
        if (strG != null) {
            this.f30193a.b().x().b("Ignoring invalid consent setting", strG);
            this.f30193a.b().x().a("Valid consent values are 'granted', 'denied'");
        }
        G(C1796b.a(bundle), i10, j10);
    }

    public final void G(C1796b c1796b, int i10, long j10) {
        C1796b c1796b2;
        boolean zK;
        boolean z10;
        C1796b c1796b3;
        boolean z11;
        i();
        if (i10 != -10 && c1796b.e() == null && c1796b.f() == null) {
            this.f30193a.b().x().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.f29760h) {
            try {
                c1796b2 = this.f29761i;
                boolean z12 = false;
                if (C1796b.j(i10, this.f29762j)) {
                    zK = c1796b.k(this.f29761i);
                    EnumC1795a enumC1795a = EnumC1795a.ANALYTICS_STORAGE;
                    z10 = true;
                    if (c1796b.i(enumC1795a) && !this.f29761i.i(enumC1795a)) {
                        z12 = true;
                    }
                    C1796b c1796bD = c1796b.d(this.f29761i);
                    this.f29761i = c1796bD;
                    this.f29762j = i10;
                    boolean z13 = z12;
                    c1796b3 = c1796bD;
                    z11 = z13;
                } else {
                    zK = false;
                    z10 = false;
                    c1796b3 = c1796b;
                    z11 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z10) {
            this.f30193a.b().u().b("Ignoring lower-priority consent settings, proposed settings", c1796b3);
            return;
        }
        long andIncrement = this.f29763k.getAndIncrement();
        if (zK) {
            this.f29759g.set(null);
            this.f30193a.a().A(new P2(this, c1796b3, j10, i10, andIncrement, z11, c1796b2));
            return;
        }
        Q2 q10 = new Q2(this, c1796b3, i10, andIncrement, z11, c1796b2);
        if (i10 == 30 || i10 == -10) {
            this.f30193a.a().A(q10);
        } else {
            this.f30193a.a().z(q10);
        }
    }

    public final void H(S4.r rVar) {
        S4.r rVar2;
        h();
        i();
        if (rVar != null && rVar != (rVar2 = this.f29756d)) {
            C2608m.q(rVar2 == null, "EventInterceptor already set.");
        }
        this.f29756d = rVar;
    }

    public final void I(Boolean bool) {
        i();
        this.f30193a.a().z(new O2(this, bool));
    }

    final void J(C1796b c1796b) {
        h();
        boolean z10 = (c1796b.i(EnumC1795a.ANALYTICS_STORAGE) && c1796b.i(EnumC1795a.AD_STORAGE)) || this.f30193a.L().A();
        if (z10 != this.f30193a.p()) {
            this.f30193a.l(z10);
            G1 g1F = this.f30193a.F();
            W1 w10 = g1F.f30193a;
            g1F.h();
            Boolean boolValueOf = g1F.o().contains("measurement_enabled_from_api") ? Boolean.valueOf(g1F.o().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z10 || boolValueOf == null || boolValueOf.booleanValue()) {
                O(Boolean.valueOf(z10), false);
            }
        }
    }

    public final void K(String str, String str2, Object obj, boolean z10) {
        L("auto", "_ldl", obj, true, this.f30193a.c().a());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    public final void L(String str, String str2, Object obj, boolean z10, long j10) {
        int iN0;
        String str3 = str == null ? "app" : str;
        if (z10) {
            iN0 = this.f30193a.N().n0(str2);
        } else {
            t4 t4VarN = this.f30193a.N();
            if (!t4VarN.R("user property", str2)) {
                iN0 = 6;
            } else if (t4VarN.N("user property", S4.q.f11124a, null, str2)) {
                t4VarN.f30193a.z();
                if (t4VarN.M("user property", 24, str2)) {
                    iN0 = 0;
                } else {
                    iN0 = 6;
                }
            } else {
                iN0 = 15;
            }
        }
        if (iN0 != 0) {
            t4 t4VarN2 = this.f30193a.N();
            this.f30193a.z();
            this.f30193a.N().B(this.f29768p, null, iN0, "_ev", t4VarN2.r(str2, 24, true), str2 != null ? str2.length() : 0);
        } else {
            if (obj == null) {
                B(str3, str2, j10, null);
                return;
            }
            int iJ0 = this.f30193a.N().j0(str2, obj);
            if (iJ0 != 0) {
                t4 t4VarN3 = this.f30193a.N();
                this.f30193a.z();
                this.f30193a.N().B(this.f29768p, null, iJ0, "_ev", t4VarN3.r(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
            } else {
                Object objP = this.f30193a.N().p(str2, obj);
                if (objP != null) {
                    B(str3, str2, j10, objP);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    final void M(String str, String str2, Object obj, long j10) {
        String str3;
        Object obj2;
        C2608m.f(str);
        C2608m.f(str2);
        h();
        i();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    long j11 = true != "false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    Long lValueOf = Long.valueOf(j11);
                    this.f30193a.F().f29588m.b(j11 == 1 ? "true" : "false");
                    obj2 = lValueOf;
                } else if (obj == null) {
                    this.f30193a.F().f29588m.b("unset");
                    obj2 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                this.f30193a.F().f29588m.b("unset");
                obj2 = obj;
            } else {
                str3 = str2;
                obj2 = obj;
            }
            str3 = "_npa";
        } else {
            str3 = str2;
            obj2 = obj;
        }
        if (!this.f30193a.o()) {
            this.f30193a.b().v().a("User property not set since app measurement is disabled");
        } else if (this.f30193a.r()) {
            this.f30193a.L().y(new p4(str3, j10, obj2, str));
        }
    }

    public final void N(S4.s sVar) {
        i();
        C2608m.l(sVar);
        if (this.f29757e.remove(sVar)) {
            return;
        }
        this.f30193a.b().w().a("OnEventListener had not been registered");
    }

    public final int Q(String str) {
        C2608m.f(str);
        this.f30193a.z();
        return 25;
    }

    public final Boolean R() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f30193a.a().r(atomicReference, 15000L, "boolean test flag value", new G2(this, atomicReference));
    }

    public final Double S() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f30193a.a().r(atomicReference, 15000L, "double test flag value", new N2(this, atomicReference));
    }

    public final Integer T() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f30193a.a().r(atomicReference, 15000L, "int test flag value", new M2(this, atomicReference));
    }

    public final Long U() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f30193a.a().r(atomicReference, 15000L, "long test flag value", new K2(this, atomicReference));
    }

    public final String V() {
        return (String) this.f29759g.get();
    }

    public final String W() {
        Z2 z2S = this.f30193a.K().s();
        if (z2S != null) {
            return z2S.f29845b;
        }
        return null;
    }

    public final String X() {
        Z2 z2S = this.f30193a.K().s();
        if (z2S != null) {
            return z2S.f29844a;
        }
        return null;
    }

    public final String Y() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f30193a.a().r(atomicReference, 15000L, "String test flag value", new J2(this, atomicReference));
    }

    public final ArrayList Z(String str, String str2) {
        if (this.f30193a.a().C()) {
            this.f30193a.b().r().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        this.f30193a.d();
        if (C3114c.a()) {
            this.f30193a.b().r().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f30193a.a().r(atomicReference, 5000L, "get conditional user properties", new F2(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return t4.v(list);
        }
        this.f30193a.b().r().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final Map a0(String str, String str2, boolean z10) {
        if (this.f30193a.a().C()) {
            this.f30193a.b().r().a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        this.f30193a.d();
        if (C3114c.a()) {
            this.f30193a.b().r().a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f30193a.a().r(atomicReference, 5000L, "get user properties", new H2(this, atomicReference, null, str, str2, z10));
        List<p4> list = (List) atomicReference.get();
        if (list == null) {
            this.f30193a.b().r().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z10));
            return Collections.EMPTY_MAP;
        }
        S.a aVar = new S.a(list.size());
        for (p4 p4Var : list) {
            Object objZza = p4Var.zza();
            if (objZza != null) {
                aVar.put(p4Var.f30213b, objZza);
            }
        }
        return aVar;
    }

    public final void f0() {
        h();
        i();
        if (this.f30193a.r()) {
            if (this.f30193a.z().B(null, C3155j1.f30026Z)) {
                C3143h c3143hZ = this.f30193a.z();
                c3143hZ.f30193a.d();
                Boolean boolT = c3143hZ.t("google_analytics_deferred_deep_link_enabled");
                if (boolT != null && boolT.booleanValue()) {
                    this.f30193a.b().q().a("Deferred Deep Link feature enabled.");
                    this.f30193a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.x2
                        @Override // java.lang.Runnable
                        public final void run() {
                            U2 u10 = this.f30374a;
                            u10.h();
                            if (u10.f30193a.F().f29593r.b()) {
                                u10.f30193a.b().q().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = u10.f30193a.F().f29594s.a();
                            u10.f30193a.F().f29594s.b(1 + jA);
                            u10.f30193a.z();
                            if (jA < 5) {
                                u10.f30193a.j();
                            } else {
                                u10.f30193a.b().w().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                u10.f30193a.F().f29593r.a(true);
                            }
                        }
                    });
                }
            }
            this.f30193a.L().O();
            this.f29767o = false;
            G1 g1F = this.f30193a.F();
            g1F.h();
            String string = g1F.o().getString("previous_os_version", null);
            g1F.f30193a.A().k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = g1F.o().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.f30193a.A().k();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            u("auto", "_ou", bundle);
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3224x1
    protected final boolean n() {
        return false;
    }

    public final void o(String str, String str2, Bundle bundle) {
        long jA = this.f30193a.c().a();
        C2608m.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.f30193a.a().z(new E2(this, bundle2));
    }

    public final void p() {
        if (!(this.f30193a.f().getApplicationContext() instanceof Application) || this.f29755c == null) {
            return;
        }
        ((Application) this.f30193a.f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f29755c);
    }

    final /* synthetic */ void q(Bundle bundle) {
        if (bundle == null) {
            this.f30193a.F().f29598w.b(new Bundle());
            return;
        }
        Bundle bundleA = this.f30193a.F().f29598w.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.f30193a.N().U(obj)) {
                    this.f30193a.N().B(this.f29768p, null, 27, null, null, 0);
                }
                this.f30193a.b().x().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (t4.W(str)) {
                this.f30193a.b().x().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else {
                t4 t4VarN = this.f30193a.N();
                this.f30193a.z();
                if (t4VarN.P("param", str, 100, obj)) {
                    this.f30193a.N().C(bundleA, str, obj);
                }
            }
        }
        this.f30193a.N();
        int iM = this.f30193a.z().m();
        if (bundleA.size() > iM) {
            int i10 = 0;
            for (String str2 : new TreeSet(bundleA.keySet())) {
                i10++;
                if (i10 > iM) {
                    bundleA.remove(str2);
                }
            }
            this.f30193a.N().B(this.f29768p, null, 26, null, null, 0);
            this.f30193a.b().x().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.f30193a.F().f29598w.b(bundleA);
        this.f30193a.L().v(bundleA);
    }

    public final void r(String str, String str2, Bundle bundle) {
        s(str, str2, bundle, true, true, this.f30193a.c().a());
    }

    public final void s(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (str2 == "screen_view" || (str2 != null && str2.equals("screen_view"))) {
            this.f30193a.K().F(bundle2, j10);
            return;
        }
        boolean z12 = true;
        if (z11 && this.f29756d != null && !t4.W(str2)) {
            z12 = false;
        }
        A(str3, str2, j10, bundle2, z11, z12, z10, null);
    }

    public final void t(String str, String str2, Bundle bundle, String str3) {
        W1.t();
        A("auto", str2, this.f30193a.c().a(), bundle, false, true, true, str3);
    }

    final void u(String str, String str2, Bundle bundle) {
        h();
        v(str, str2, this.f30193a.c().a(), bundle);
    }

    final void v(String str, String str2, long j10, Bundle bundle) {
        h();
        boolean z10 = true;
        if (this.f29756d != null && !t4.W(str2)) {
            z10 = false;
        }
        w(str, str2, j10, bundle, true, z10, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void w(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        boolean z13;
        int i10;
        long j11;
        long j12;
        String str4;
        long j13;
        Bundle[] bundleArr;
        String str5 = str;
        C2608m.f(str5);
        C2608m.l(bundle);
        h();
        i();
        if (!this.f30193a.o()) {
            this.f30193a.b().q().a("Event not sent since app measurement is disabled");
            return;
        }
        List listU = this.f30193a.B().u();
        if (listU != null && !listU.contains(str2)) {
            this.f30193a.b().q().c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.f29758f) {
            this.f29758f = true;
            try {
                try {
                    (!this.f30193a.s() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f30193a.f().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f30193a.f());
                } catch (Exception e10) {
                    this.f30193a.b().w().b("Failed to invoke Tag Manager's initialize() method", e10);
                }
            } catch (ClassNotFoundException unused) {
                this.f30193a.b().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            this.f30193a.d();
            M("auto", "_lgclid", bundle.getString("gclid"), this.f30193a.c().a());
        }
        U2 u10 = this;
        u10.f30193a.d();
        if (z10 && t4.a0(str2)) {
            u10.f30193a.N().z(bundle, u10.f30193a.F().f29598w.a());
        }
        if (!z12) {
            u10.f30193a.d();
            if (!"_iap".equals(str2)) {
                t4 t4VarN = u10.f30193a.N();
                int i11 = 2;
                if (t4VarN.R("event", str2)) {
                    if (t4VarN.N("event", S4.o.f11116a, S4.o.f11117b, str2)) {
                        t4VarN.f30193a.z();
                        if (t4VarN.M("event", 40, str2)) {
                            i11 = 0;
                        }
                    } else {
                        i11 = 13;
                    }
                }
                if (i11 != 0) {
                    u10.f30193a.b().s().b("Invalid public event name. Event will not be logged (FE)", u10.f30193a.D().d(str2));
                    t4 t4VarN2 = u10.f30193a.N();
                    u10.f30193a.z();
                    u10.f30193a.N().B(u10.f29768p, null, i11, "_ev", t4VarN2.r(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        C2732k6.b();
        if (u10.f30193a.z().B(null, C3155j1.f30052m0)) {
            u10.f30193a.d();
            Z2 z2T = u10.f30193a.K().t(false);
            if (z2T != null && !bundle.containsKey("_sc")) {
                z2T.f29847d = true;
            }
            t4.y(z2T, bundle, z10 && !z12);
        } else {
            u10.f30193a.d();
            Z2 z2T2 = u10.f30193a.K().t(false);
            if (z2T2 != null && !bundle.containsKey("_sc")) {
                z2T2.f29847d = true;
            }
            t4.y(z2T2, bundle, z10 && !z12);
        }
        boolean zEquals = "am".equals(str5);
        boolean zW = t4.W(str2);
        if (!z10 || u10.f29756d == null || zW) {
            z13 = zEquals;
        } else {
            if (!zEquals) {
                u10.f30193a.b().q().c("Passing event to registered event handler (FE)", u10.f30193a.D().d(str2), u10.f30193a.D().b(bundle));
                C2608m.l(u10.f29756d);
                u10.f29756d.a(str5, str2, bundle, j10);
                return;
            }
            z13 = true;
        }
        if (u10.f30193a.r()) {
            int iK0 = u10.f30193a.N().k0(str2);
            if (iK0 != 0) {
                u10.f30193a.b().s().b("Invalid event name. Event will not be logged (FE)", u10.f30193a.D().d(str2));
                t4 t4VarN3 = u10.f30193a.N();
                u10.f30193a.z();
                u10.f30193a.N().B(u10.f29768p, str3, iK0, "_ev", t4VarN3.r(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleV0 = u10.f30193a.N().v0(str3, str2, bundle, A4.e.b("_o", "_sn", "_sc", "_si"), z12);
            C2608m.l(bundleV0);
            u10.f30193a.d();
            if (u10.f30193a.K().t(false) == null || !"_ae".equals(str2)) {
                i10 = 0;
                j11 = 0;
            } else {
                U3 u11 = u10.f30193a.M().f29825e;
                j11 = 0;
                long jC = u11.f29772d.f30193a.c().c();
                i10 = 0;
                long j14 = jC - u11.f29770b;
                u11.f29770b = jC;
                if (j14 > 0) {
                    u10.f30193a.N().w(bundleV0, j14);
                }
            }
            F5.b();
            if (u10.f30193a.z().B(null, C3155j1.f30036e0)) {
                if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                    t4 t4VarN4 = u10.f30193a.N();
                    String string = bundleV0.getString("_ffr");
                    if (A4.n.a(string)) {
                        string = null;
                    } else if (string != null) {
                        string = string.trim();
                    }
                    if (S4.A.a(string, t4VarN4.f30193a.F().f29595t.a())) {
                        t4VarN4.f30193a.b().q().a("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    t4VarN4.f30193a.F().f29595t.b(string);
                } else if ("_ae".equals(str2)) {
                    String strA = u10.f30193a.N().f30193a.F().f29595t.a();
                    if (!TextUtils.isEmpty(strA)) {
                        bundleV0.putString("_ffr", strA);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleV0);
            if (u10.f30193a.F().f29590o.a() > j11 && u10.f30193a.F().v(j10) && u10.f30193a.F().f29592q.b()) {
                u10.f30193a.b().v().a("Current session is expired, remove the session number, ID, and engagement time");
                j12 = j11;
                str4 = "_ae";
                j13 = j10;
                u10.M("auto", "_sid", null, u10.f30193a.c().a());
                u10.M("auto", "_sno", null, u10.f30193a.c().a());
                u10.M("auto", "_se", null, u10.f30193a.c().a());
                u10 = u10;
            } else {
                j12 = j11;
                str4 = "_ae";
                j13 = j10;
            }
            if (bundleV0.getLong("extend_session", j12) == 1) {
                u10.f30193a.b().v().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                u10.f30193a.M().f29824d.b(j13, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleV0.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i12 = i10; i12 < size; i12++) {
                String str6 = (String) arrayList2.get(i12);
                if (str6 != null) {
                    u10.f30193a.N();
                    Object obj = bundleV0.get(str6);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[1];
                        bundleArr[i10] = (Bundle) obj;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleV0.putParcelableArray(str6, bundleArr);
                    }
                }
            }
            int i13 = i10;
            while (i13 < arrayList.size()) {
                ArrayList arrayList4 = arrayList;
                Bundle bundleU0 = (Bundle) arrayList4.get(i13);
                String str7 = i13 != 0 ? "_ep" : str2;
                bundleU0.putString("_o", str5);
                if (z11) {
                    bundleU0 = u10.f30193a.N().u0(bundleU0);
                }
                String str8 = str5;
                Bundle bundle2 = bundleU0;
                u10.f30193a.L().o(new C3212v(str7, new C3202t(bundleU0), str8, j13), str3);
                if (!z13) {
                    Iterator it = u10.f29757e.iterator();
                    while (it.hasNext()) {
                        ((S4.s) it.next()).a(str, str2, new Bundle(bundle2), j10);
                    }
                }
                i13++;
                str5 = str;
                j13 = j10;
                arrayList = arrayList4;
            }
            u10.f30193a.d();
            if (u10.f30193a.K().t(i10) == null || !str4.equals(str2)) {
                return;
            }
            u10.f30193a.M().f29825e.d(true, true, u10.f30193a.c().c());
        }
    }

    public final void x(S4.s sVar) {
        i();
        C2608m.l(sVar);
        if (this.f29757e.add(sVar)) {
            return;
        }
        this.f30193a.b().w().a("OnEventListener already registered");
    }

    public final void y(long j10) {
        this.f29759g.set(null);
        this.f30193a.a().z(new C2(this, j10));
    }

    final void z(long j10, boolean z10) {
        h();
        i();
        this.f30193a.b().q().a("Resetting analytics data (FE)");
        W3 w3M = this.f30193a.M();
        w3M.h();
        w3M.f29825e.a();
        n6.b();
        if (this.f30193a.z().B(null, C3155j1.f29994B0)) {
            this.f30193a.B().v();
        }
        boolean zO = this.f30193a.o();
        G1 g1F = this.f30193a.F();
        g1F.f29580e.b(j10);
        if (!TextUtils.isEmpty(g1F.f30193a.F().f29595t.a())) {
            g1F.f29595t.b(null);
        }
        O5.b();
        C3143h c3143hZ = g1F.f30193a.z();
        C3150i1 c3150i1 = C3155j1.f30038f0;
        if (c3143hZ.B(null, c3150i1)) {
            g1F.f29590o.b(0L);
        }
        if (!g1F.f30193a.z().E()) {
            g1F.t(!zO);
        }
        g1F.f29596u.b(null);
        g1F.f29597v.b(0L);
        g1F.f29598w.b(null);
        if (z10) {
            this.f30193a.L().q();
        }
        O5.b();
        if (this.f30193a.z().B(null, c3150i1)) {
            this.f30193a.M().f29824d.a();
        }
        this.f29767o = !zO;
    }
}
