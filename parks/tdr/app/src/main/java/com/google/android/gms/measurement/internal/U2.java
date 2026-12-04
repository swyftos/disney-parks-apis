package com.google.android.gms.measurement.internal;

import T4.C0755b;
import T4.EnumC0754a;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C0943k6;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U2 extends AbstractC1435x1 {

    @VisibleForTesting
    protected T2 c;
    private T4.r d;
    private final Set e;
    private boolean f;
    private final AtomicReference g;
    private final Object h;
    private C0755b i;
    private int j;
    private final AtomicLong k;
    private long l;
    private int m;
    final A4 n;

    @VisibleForTesting
    protected boolean o;
    private final s4 p;

    protected U2(W1 w1) {
        super(w1);
        this.e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.o = true;
        this.p = new I2(this);
        this.g = new AtomicReference();
        this.i = new C0755b(null, null);
        this.j = 100;
        this.l = -1L;
        this.m = 100;
        this.k = new AtomicLong(0L);
        this.n = new A4(w1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(Boolean bool, boolean z) {
        h();
        i();
        this.a.b().q().b("Setting app measurement enabled (FE)", bool);
        this.a.F().s(bool);
        if (z) {
            G1 g1F = this.a.F();
            W1 w1 = g1F.a;
            g1F.h();
            SharedPreferences.Editor editorEdit = g1F.o().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.a.p() || !(bool == null || bool.booleanValue())) {
            P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P() {
        U2 u2;
        h();
        String strA = this.a.F().m.a();
        if (strA == null) {
            u2 = this;
        } else if ("unset".equals(strA)) {
            u2 = this;
            u2.M("app", "_npa", null, this.a.c().a());
        } else {
            u2 = this;
            u2.M("app", "_npa", Long.valueOf(true != "true".equals(strA) ? 0L : 1L), u2.a.c().a());
        }
        if (!u2.a.o() || !u2.o) {
            u2.a.b().q().a("Updating Scion state (FE)");
            u2.a.L().w();
            return;
        }
        u2.a.b().q().a("Recording app launch after enabling measurement for the first time (FE)");
        u2.f0();
        O5.b();
        if (u2.a.z().B(null, C1366j1.f0)) {
            u2.a.M().d.a();
        }
        u2.a.a().z(new RunnableC1441y2(u2));
    }

    static /* bridge */ /* synthetic */ void b0(U2 u2, C0755b c0755b, C0755b c0755b2) {
        EnumC0754a[] enumC0754aArr = {EnumC0754a.ANALYTICS_STORAGE, EnumC0754a.AD_STORAGE};
        boolean z = false;
        for (int i = 0; i < 2; i++) {
            EnumC0754a enumC0754a = enumC0754aArr[i];
            if (!c0755b2.i(enumC0754a) && c0755b.i(enumC0754a)) {
                z = true;
                break;
            }
        }
        boolean zL = c0755b.l(c0755b2, EnumC0754a.ANALYTICS_STORAGE, EnumC0754a.AD_STORAGE);
        if (z || zL) {
            u2.a.B().v();
        }
    }

    static /* synthetic */ void c0(U2 u2, C0755b c0755b, int i, long j, boolean z, boolean z2) {
        u2.h();
        u2.i();
        if (j <= u2.l && C0755b.j(u2.m, i)) {
            u2.a.b().u().b("Dropped out-of-date consent setting, proposed settings", c0755b);
            return;
        }
        G1 g1F = u2.a.F();
        W1 w1 = g1F.a;
        g1F.h();
        if (!g1F.w(i)) {
            u2.a.b().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
            return;
        }
        SharedPreferences.Editor editorEdit = g1F.o().edit();
        editorEdit.putString("consent_settings", c0755b.h());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        u2.l = j;
        u2.m = i;
        u2.a.L().t(z);
        if (z2) {
            u2.a.L().S(new AtomicReference());
        }
    }

    protected final void A(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.a.a().z(new A2(this, str, str2, j, bundle2, z, z2, z3, str3));
    }

    final void B(String str, String str2, long j, Object obj) {
        this.a.a().z(new B2(this, str, str2, obj, j));
    }

    final void C(String str) {
        this.g.set(str);
    }

    public final void D(Bundle bundle) {
        E(bundle, this.a.c().a());
    }

    public final void E(Bundle bundle, long j) {
        C0819m.l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.a.b().w().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        C0819m.l(bundle2);
        T4.n.a(bundle2, "app_id", String.class, null);
        T4.n.a(bundle2, "origin", String.class, null);
        T4.n.a(bundle2, "name", String.class, null);
        T4.n.a(bundle2, "value", Object.class, null);
        T4.n.a(bundle2, "trigger_event_name", String.class, null);
        T4.n.a(bundle2, "trigger_timeout", Long.class, 0L);
        T4.n.a(bundle2, "timed_out_event_name", String.class, null);
        T4.n.a(bundle2, "timed_out_event_params", Bundle.class, null);
        T4.n.a(bundle2, "triggered_event_name", String.class, null);
        T4.n.a(bundle2, "triggered_event_params", Bundle.class, null);
        T4.n.a(bundle2, "time_to_live", Long.class, 0L);
        T4.n.a(bundle2, "expired_event_name", String.class, null);
        T4.n.a(bundle2, "expired_event_params", Bundle.class, null);
        C0819m.f(bundle2.getString("name"));
        C0819m.f(bundle2.getString("origin"));
        C0819m.l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.a.N().n0(string) != 0) {
            this.a.b().r().b("Invalid conditional user property name", this.a.D().f(string));
            return;
        }
        if (this.a.N().j0(string, obj) != 0) {
            this.a.b().r().c("Invalid conditional user property value", this.a.D().f(string), obj);
            return;
        }
        Object objP = this.a.N().p(string, obj);
        if (objP == null) {
            this.a.b().r().c("Unable to normalize conditional user property value", this.a.D().f(string), obj);
            return;
        }
        T4.n.b(bundle2, objP);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            this.a.z();
            if (j2 > 15552000000L || j2 < 1) {
                this.a.b().r().c("Invalid conditional user property timeout", this.a.D().f(string), Long.valueOf(j2));
                return;
            }
        }
        long j3 = bundle2.getLong("time_to_live");
        this.a.z();
        if (j3 > 15552000000L || j3 < 1) {
            this.a.b().r().c("Invalid conditional user property time to live", this.a.D().f(string), Long.valueOf(j3));
        } else {
            this.a.a().z(new D2(this, bundle2));
        }
    }

    public final void F(Bundle bundle, int i, long j) {
        i();
        String strG = C0755b.g(bundle);
        if (strG != null) {
            this.a.b().x().b("Ignoring invalid consent setting", strG);
            this.a.b().x().a("Valid consent values are 'granted', 'denied'");
        }
        G(C0755b.a(bundle), i, j);
    }

    public final void G(C0755b c0755b, int i, long j) {
        C0755b c0755b2;
        boolean zK;
        boolean z;
        C0755b c0755b3;
        boolean z2;
        i();
        if (i != -10 && c0755b.e() == null && c0755b.f() == null) {
            this.a.b().x().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.h) {
            try {
                c0755b2 = this.i;
                boolean z3 = false;
                if (C0755b.j(i, this.j)) {
                    zK = c0755b.k(this.i);
                    EnumC0754a enumC0754a = EnumC0754a.ANALYTICS_STORAGE;
                    z = true;
                    if (c0755b.i(enumC0754a) && !this.i.i(enumC0754a)) {
                        z3 = true;
                    }
                    C0755b c0755bD = c0755b.d(this.i);
                    this.i = c0755bD;
                    this.j = i;
                    boolean z8 = z3;
                    c0755b3 = c0755bD;
                    z2 = z8;
                } else {
                    zK = false;
                    z = false;
                    c0755b3 = c0755b;
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            this.a.b().u().b("Ignoring lower-priority consent settings, proposed settings", c0755b3);
            return;
        }
        long andIncrement = this.k.getAndIncrement();
        if (zK) {
            this.g.set(null);
            this.a.a().A(new P2(this, c0755b3, j, i, andIncrement, z2, c0755b2));
            return;
        }
        Q2 q2 = new Q2(this, c0755b3, i, andIncrement, z2, c0755b2);
        if (i == 30 || i == -10) {
            this.a.a().A(q2);
        } else {
            this.a.a().z(q2);
        }
    }

    public final void H(T4.r rVar) {
        T4.r rVar2;
        h();
        i();
        if (rVar != null && rVar != (rVar2 = this.d)) {
            C0819m.q(rVar2 == null, "EventInterceptor already set.");
        }
        this.d = rVar;
    }

    public final void I(Boolean bool) {
        i();
        this.a.a().z(new O2(this, bool));
    }

    final void J(C0755b c0755b) {
        h();
        boolean z = (c0755b.i(EnumC0754a.ANALYTICS_STORAGE) && c0755b.i(EnumC0754a.AD_STORAGE)) || this.a.L().A();
        if (z != this.a.p()) {
            this.a.l(z);
            G1 g1F = this.a.F();
            W1 w1 = g1F.a;
            g1F.h();
            Boolean boolValueOf = g1F.o().contains("measurement_enabled_from_api") ? Boolean.valueOf(g1F.o().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                O(Boolean.valueOf(z), false);
            }
        }
    }

    public final void K(String str, String str2, Object obj, boolean z) {
        L("auto", "_ldl", obj, true, this.a.c().a());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    public final void L(String str, String str2, Object obj, boolean z, long j) {
        int iN0;
        String str3 = str == null ? "app" : str;
        if (z) {
            iN0 = this.a.N().n0(str2);
        } else {
            t4 t4VarN = this.a.N();
            if (!t4VarN.R("user property", str2)) {
                iN0 = 6;
            } else if (t4VarN.N("user property", T4.q.a, null, str2)) {
                t4VarN.a.z();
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
            t4 t4VarN2 = this.a.N();
            this.a.z();
            this.a.N().B(this.p, null, iN0, "_ev", t4VarN2.r(str2, 24, true), str2 != null ? str2.length() : 0);
        } else {
            if (obj == null) {
                B(str3, str2, j, null);
                return;
            }
            int iJ0 = this.a.N().j0(str2, obj);
            if (iJ0 != 0) {
                t4 t4VarN3 = this.a.N();
                this.a.z();
                this.a.N().B(this.p, null, iJ0, "_ev", t4VarN3.r(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
            } else {
                Object objP = this.a.N().p(str2, obj);
                if (objP != null) {
                    B(str3, str2, j, objP);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    final void M(String str, String str2, Object obj, long j) {
        String str3;
        Object obj2;
        C0819m.f(str);
        C0819m.f(str2);
        h();
        i();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    long j2 = true != "false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    Long lValueOf = Long.valueOf(j2);
                    this.a.F().m.b(j2 == 1 ? "true" : "false");
                    obj2 = lValueOf;
                } else if (obj == null) {
                    this.a.F().m.b("unset");
                    obj2 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                this.a.F().m.b("unset");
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
        if (!this.a.o()) {
            this.a.b().v().a("User property not set since app measurement is disabled");
        } else if (this.a.r()) {
            this.a.L().y(new p4(str3, j, obj2, str));
        }
    }

    public final void N(T4.s sVar) {
        i();
        C0819m.l(sVar);
        if (this.e.remove(sVar)) {
            return;
        }
        this.a.b().w().a("OnEventListener had not been registered");
    }

    public final int Q(String str) {
        C0819m.f(str);
        this.a.z();
        return 25;
    }

    public final Boolean R() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.a.a().r(atomicReference, 15000L, "boolean test flag value", new G2(this, atomicReference));
    }

    public final Double S() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.a.a().r(atomicReference, 15000L, "double test flag value", new N2(this, atomicReference));
    }

    public final Integer T() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.a.a().r(atomicReference, 15000L, "int test flag value", new M2(this, atomicReference));
    }

    public final Long U() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.a.a().r(atomicReference, 15000L, "long test flag value", new K2(this, atomicReference));
    }

    public final String V() {
        return (String) this.g.get();
    }

    public final String W() {
        Z2 z2S = this.a.K().s();
        if (z2S != null) {
            return z2S.b;
        }
        return null;
    }

    public final String X() {
        Z2 z2S = this.a.K().s();
        if (z2S != null) {
            return z2S.a;
        }
        return null;
    }

    public final String Y() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.a.a().r(atomicReference, 15000L, "String test flag value", new J2(this, atomicReference));
    }

    public final ArrayList Z(String str, String str2) {
        if (this.a.a().C()) {
            this.a.b().r().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        this.a.d();
        if (C1325c.a()) {
            this.a.b().r().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.a().r(atomicReference, 5000L, "get conditional user properties", new F2(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return t4.v(list);
        }
        this.a.b().r().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final Map a0(String str, String str2, boolean z) {
        if (this.a.a().C()) {
            this.a.b().r().a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        this.a.d();
        if (C1325c.a()) {
            this.a.b().r().a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.a().r(atomicReference, 5000L, "get user properties", new H2(this, atomicReference, null, str, str2, z));
        List<p4> list = (List) atomicReference.get();
        if (list == null) {
            this.a.b().r().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.EMPTY_MAP;
        }
        S.a aVar = new S.a(list.size());
        for (p4 p4Var : list) {
            Object objZza = p4Var.zza();
            if (objZza != null) {
                aVar.put(p4Var.b, objZza);
            }
        }
        return aVar;
    }

    public final void f0() {
        h();
        i();
        if (this.a.r()) {
            if (this.a.z().B(null, C1366j1.Z)) {
                C1354h c1354hZ = this.a.z();
                c1354hZ.a.d();
                Boolean boolT = c1354hZ.t("google_analytics_deferred_deep_link_enabled");
                if (boolT != null && boolT.booleanValue()) {
                    this.a.b().q().a("Deferred Deep Link feature enabled.");
                    this.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.x2
                        @Override // java.lang.Runnable
                        public final void run() {
                            U2 u2 = this.a;
                            u2.h();
                            if (u2.a.F().r.b()) {
                                u2.a.b().q().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = u2.a.F().s.a();
                            u2.a.F().s.b(1 + jA);
                            u2.a.z();
                            if (jA < 5) {
                                u2.a.j();
                            } else {
                                u2.a.b().w().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                u2.a.F().r.a(true);
                            }
                        }
                    });
                }
            }
            this.a.L().O();
            this.o = false;
            G1 g1F = this.a.F();
            g1F.h();
            String string = g1F.o().getString("previous_os_version", null);
            g1F.a.A().k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = g1F.o().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.a.A().k();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            u("auto", "_ou", bundle);
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1435x1
    protected final boolean n() {
        return false;
    }

    public final void o(String str, String str2, Bundle bundle) {
        long jA = this.a.c().a();
        C0819m.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.a.a().z(new E2(this, bundle2));
    }

    public final void p() {
        if (!(this.a.f().getApplicationContext() instanceof Application) || this.c == null) {
            return;
        }
        ((Application) this.a.f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
    }

    final /* synthetic */ void q(Bundle bundle) {
        if (bundle == null) {
            this.a.F().w.b(new Bundle());
            return;
        }
        Bundle bundleA = this.a.F().w.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.a.N().U(obj)) {
                    this.a.N().B(this.p, null, 27, null, null, 0);
                }
                this.a.b().x().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (t4.W(str)) {
                this.a.b().x().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else {
                t4 t4VarN = this.a.N();
                this.a.z();
                if (t4VarN.P("param", str, 100, obj)) {
                    this.a.N().C(bundleA, str, obj);
                }
            }
        }
        this.a.N();
        int iM = this.a.z().m();
        if (bundleA.size() > iM) {
            int i = 0;
            for (String str2 : new TreeSet(bundleA.keySet())) {
                i++;
                if (i > iM) {
                    bundleA.remove(str2);
                }
            }
            this.a.N().B(this.p, null, 26, null, null, 0);
            this.a.b().x().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.a.F().w.b(bundleA);
        this.a.L().v(bundleA);
    }

    public final void r(String str, String str2, Bundle bundle) {
        s(str, str2, bundle, true, true, this.a.c().a());
    }

    public final void s(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (str2 == "screen_view" || (str2 != null && str2.equals("screen_view"))) {
            this.a.K().F(bundle2, j);
            return;
        }
        boolean z3 = true;
        if (z2 && this.d != null && !t4.W(str2)) {
            z3 = false;
        }
        A(str3, str2, j, bundle2, z2, z3, z, null);
    }

    public final void t(String str, String str2, Bundle bundle, String str3) {
        W1.t();
        A("auto", str2, this.a.c().a(), bundle, false, true, true, str3);
    }

    final void u(String str, String str2, Bundle bundle) {
        h();
        v(str, str2, this.a.c().a(), bundle);
    }

    final void v(String str, String str2, long j, Bundle bundle) {
        h();
        boolean z = true;
        if (this.d != null && !t4.W(str2)) {
            z = false;
        }
        w(str, str2, j, bundle, true, z, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void w(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        boolean z8;
        int i;
        long j2;
        long j3;
        String str4;
        long j4;
        Bundle[] bundleArr;
        String str5 = str;
        C0819m.f(str5);
        C0819m.l(bundle);
        h();
        i();
        if (!this.a.o()) {
            this.a.b().q().a("Event not sent since app measurement is disabled");
            return;
        }
        List listU = this.a.B().u();
        if (listU != null && !listU.contains(str2)) {
            this.a.b().q().c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.f) {
            this.f = true;
            try {
                try {
                    (!this.a.s() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.a.f().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.a.f());
                } catch (Exception e) {
                    this.a.b().w().b("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                this.a.b().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            this.a.d();
            M("auto", "_lgclid", bundle.getString("gclid"), this.a.c().a());
        }
        U2 u2 = this;
        u2.a.d();
        if (z && t4.a0(str2)) {
            u2.a.N().z(bundle, u2.a.F().w.a());
        }
        if (!z3) {
            u2.a.d();
            if (!"_iap".equals(str2)) {
                t4 t4VarN = u2.a.N();
                int i2 = 2;
                if (t4VarN.R("event", str2)) {
                    if (t4VarN.N("event", T4.o.a, T4.o.b, str2)) {
                        t4VarN.a.z();
                        if (t4VarN.M("event", 40, str2)) {
                            i2 = 0;
                        }
                    } else {
                        i2 = 13;
                    }
                }
                if (i2 != 0) {
                    u2.a.b().s().b("Invalid public event name. Event will not be logged (FE)", u2.a.D().d(str2));
                    t4 t4VarN2 = u2.a.N();
                    u2.a.z();
                    u2.a.N().B(u2.p, null, i2, "_ev", t4VarN2.r(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        C0943k6.b();
        if (u2.a.z().B(null, C1366j1.m0)) {
            u2.a.d();
            Z2 z2T = u2.a.K().t(false);
            if (z2T != null && !bundle.containsKey("_sc")) {
                z2T.d = true;
            }
            t4.y(z2T, bundle, z && !z3);
        } else {
            u2.a.d();
            Z2 z2T2 = u2.a.K().t(false);
            if (z2T2 != null && !bundle.containsKey("_sc")) {
                z2T2.d = true;
            }
            t4.y(z2T2, bundle, z && !z3);
        }
        boolean zEquals = "am".equals(str5);
        boolean zW = t4.W(str2);
        if (!z || u2.d == null || zW) {
            z8 = zEquals;
        } else {
            if (!zEquals) {
                u2.a.b().q().c("Passing event to registered event handler (FE)", u2.a.D().d(str2), u2.a.D().b(bundle));
                C0819m.l(u2.d);
                u2.d.a(str5, str2, bundle, j);
                return;
            }
            z8 = true;
        }
        if (u2.a.r()) {
            int iK0 = u2.a.N().k0(str2);
            if (iK0 != 0) {
                u2.a.b().s().b("Invalid event name. Event will not be logged (FE)", u2.a.D().d(str2));
                t4 t4VarN3 = u2.a.N();
                u2.a.z();
                u2.a.N().B(u2.p, str3, iK0, "_ev", t4VarN3.r(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleV0 = u2.a.N().v0(str3, str2, bundle, B4.f.b("_o", "_sn", "_sc", "_si"), z3);
            C0819m.l(bundleV0);
            u2.a.d();
            if (u2.a.K().t(false) == null || !"_ae".equals(str2)) {
                i = 0;
                j2 = 0;
            } else {
                U3 u3 = u2.a.M().e;
                j2 = 0;
                long jC = u3.d.a.c().c();
                i = 0;
                long j9 = jC - u3.b;
                u3.b = jC;
                if (j9 > 0) {
                    u2.a.N().w(bundleV0, j9);
                }
            }
            F5.b();
            if (u2.a.z().B(null, C1366j1.e0)) {
                if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                    t4 t4VarN4 = u2.a.N();
                    String string = bundleV0.getString("_ffr");
                    if (B4.o.a(string)) {
                        string = null;
                    } else if (string != null) {
                        string = string.trim();
                    }
                    if (T4.A.a(string, t4VarN4.a.F().t.a())) {
                        t4VarN4.a.b().q().a("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    t4VarN4.a.F().t.b(string);
                } else if ("_ae".equals(str2)) {
                    String strA = u2.a.N().a.F().t.a();
                    if (!TextUtils.isEmpty(strA)) {
                        bundleV0.putString("_ffr", strA);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleV0);
            if (u2.a.F().o.a() > j2 && u2.a.F().v(j) && u2.a.F().q.b()) {
                u2.a.b().v().a("Current session is expired, remove the session number, ID, and engagement time");
                j3 = j2;
                str4 = "_ae";
                j4 = j;
                u2.M("auto", "_sid", null, u2.a.c().a());
                u2.M("auto", "_sno", null, u2.a.c().a());
                u2.M("auto", "_se", null, u2.a.c().a());
                u2 = u2;
            } else {
                j3 = j2;
                str4 = "_ae";
                j4 = j;
            }
            if (bundleV0.getLong("extend_session", j3) == 1) {
                u2.a.b().v().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                u2.a.M().d.b(j4, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleV0.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i3 = i; i3 < size; i3++) {
                String str6 = (String) arrayList2.get(i3);
                if (str6 != null) {
                    u2.a.N();
                    Object obj = bundleV0.get(str6);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[1];
                        bundleArr[i] = (Bundle) obj;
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
            int i4 = i;
            while (i4 < arrayList.size()) {
                ArrayList arrayList4 = arrayList;
                Bundle bundleU0 = (Bundle) arrayList4.get(i4);
                String str7 = i4 != 0 ? "_ep" : str2;
                bundleU0.putString("_o", str5);
                if (z2) {
                    bundleU0 = u2.a.N().u0(bundleU0);
                }
                String str8 = str5;
                Bundle bundle2 = bundleU0;
                u2.a.L().o(new C1423v(str7, new C1413t(bundleU0), str8, j4), str3);
                if (!z8) {
                    Iterator it = u2.e.iterator();
                    while (it.hasNext()) {
                        ((T4.s) it.next()).a(str, str2, new Bundle(bundle2), j);
                    }
                }
                i4++;
                str5 = str;
                j4 = j;
                arrayList = arrayList4;
            }
            u2.a.d();
            if (u2.a.K().t(i) == null || !str4.equals(str2)) {
                return;
            }
            u2.a.M().e.d(true, true, u2.a.c().c());
        }
    }

    public final void x(T4.s sVar) {
        i();
        C0819m.l(sVar);
        if (this.e.add(sVar)) {
            return;
        }
        this.a.b().w().a("OnEventListener already registered");
    }

    public final void y(long j) {
        this.g.set(null);
        this.a.a().z(new C2(this, j));
    }

    final void z(long j, boolean z) {
        h();
        i();
        this.a.b().q().a("Resetting analytics data (FE)");
        W3 w3M = this.a.M();
        w3M.h();
        w3M.e.a();
        n6.b();
        if (this.a.z().B(null, C1366j1.B0)) {
            this.a.B().v();
        }
        boolean zO = this.a.o();
        G1 g1F = this.a.F();
        g1F.e.b(j);
        if (!TextUtils.isEmpty(g1F.a.F().t.a())) {
            g1F.t.b(null);
        }
        O5.b();
        C1354h c1354hZ = g1F.a.z();
        C1361i1 c1361i1 = C1366j1.f0;
        if (c1354hZ.B(null, c1361i1)) {
            g1F.o.b(0L);
        }
        if (!g1F.a.z().E()) {
            g1F.t(!zO);
        }
        g1F.u.b(null);
        g1F.v.b(0L);
        g1F.w.b(null);
        if (z) {
            this.a.L().q();
        }
        O5.b();
        if (this.a.z().B(null, c1361i1)) {
            this.a.M().d.a();
        }
        this.o = !zO;
    }
}
