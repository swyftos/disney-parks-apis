package com.google.android.gms.measurement.internal;

import T4.C0755b;
import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class G1 extends AbstractC1397p2 {

    @VisibleForTesting
    static final Pair x = new Pair("", 0L);
    private SharedPreferences c;
    public E1 d;
    public final D1 e;
    public final D1 f;
    public final F1 g;
    private String h;
    private boolean i;
    private long j;
    public final D1 k;
    public final B1 l;
    public final F1 m;
    public final B1 n;
    public final D1 o;
    public boolean p;
    public final B1 q;
    public final B1 r;
    public final D1 s;
    public final F1 t;
    public final F1 u;
    public final D1 v;
    public final C1 w;

    G1(W1 w1) {
        super(w1);
        this.k = new D1(this, "session_timeout", 1800000L);
        this.l = new B1(this, "start_new_session", true);
        this.o = new D1(this, "last_pause_time", 0L);
        this.m = new F1(this, "non_personalized_ads", null);
        this.n = new B1(this, "allow_remote_dynamite", false);
        this.e = new D1(this, "first_open_time", 0L);
        this.f = new D1(this, "app_install_time", 0L);
        this.g = new F1(this, "app_instance_id", null);
        this.q = new B1(this, "app_backgrounded", false);
        this.r = new B1(this, "deep_link_retrieval_complete", false);
        this.s = new D1(this, "deep_link_retrieval_attempts", 0L);
        this.t = new F1(this, "firebase_feature_rollouts", null);
        this.u = new F1(this, "deferred_attribution_cache", null);
        this.v = new D1(this, "deferred_attribution_cache_timestamp", 0L);
        this.w = new C1(this, "default_event_parameters", null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1397p2
    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    protected final void i() {
        SharedPreferences sharedPreferences = this.a.f().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.p = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.a.z();
        this.d = new E1(this, "health_monitor", Math.max(0L, ((Long) C1366j1.d.a(null)).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1397p2
    protected final boolean j() {
        return true;
    }

    @VisibleForTesting
    protected final SharedPreferences o() {
        h();
        k();
        C0819m.l(this.c);
        return this.c;
    }

    final Pair p(String str) {
        h();
        long jC = this.a.c().c();
        String str2 = this.h;
        if (str2 != null && jC < this.j) {
            return new Pair(str2, Boolean.valueOf(this.i));
        }
        this.j = jC + this.a.z().r(str, C1366j1.c);
        p058u4.a.b(true);
        try {
            p058u4.a.C0104a c0104aA = p058u4.a.a(this.a.f());
            this.h = "";
            String strA = c0104aA.a();
            if (strA != null) {
                this.h = strA;
            }
            this.i = c0104aA.b();
        } catch (Exception e) {
            this.a.b().q().b("Unable to get advertising id", e);
            this.h = "";
        }
        p058u4.a.b(false);
        return new Pair(this.h, Boolean.valueOf(this.i));
    }

    final C0755b q() {
        h();
        return C0755b.b(o().getString("consent_settings", "G1"));
    }

    final Boolean r() {
        h();
        if (o().contains("measurement_enabled")) {
            return Boolean.valueOf(o().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final void s(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = o().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    final void t(boolean z) {
        h();
        this.a.b().v().b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = o().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    final boolean u() {
        SharedPreferences sharedPreferences = this.c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    final boolean v(long j) {
        return j - this.k.a() > this.o.a();
    }

    final boolean w(int i) {
        return C0755b.j(i, o().getInt("consent_source", 100));
    }
}
