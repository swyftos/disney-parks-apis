package com.google.android.gms.measurement.internal;

import S4.C1796b;
import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class G1 extends AbstractC3186p2 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @VisibleForTesting
    static final Pair f29577x = new Pair("", 0L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f29578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E1 f29579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D1 f29580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D1 f29581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F1 f29582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f29583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f29584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f29585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final D1 f29586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B1 f29587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final F1 f29588m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final B1 f29589n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final D1 f29590o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f29591p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final B1 f29592q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final B1 f29593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final D1 f29594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final F1 f29595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final F1 f29596u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final D1 f29597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C1 f29598w;

    G1(W1 w10) {
        super(w10);
        this.f29586k = new D1(this, "session_timeout", 1800000L);
        this.f29587l = new B1(this, "start_new_session", true);
        this.f29590o = new D1(this, "last_pause_time", 0L);
        this.f29588m = new F1(this, "non_personalized_ads", null);
        this.f29589n = new B1(this, "allow_remote_dynamite", false);
        this.f29580e = new D1(this, "first_open_time", 0L);
        this.f29581f = new D1(this, "app_install_time", 0L);
        this.f29582g = new F1(this, "app_instance_id", null);
        this.f29592q = new B1(this, "app_backgrounded", false);
        this.f29593r = new B1(this, "deep_link_retrieval_complete", false);
        this.f29594s = new D1(this, "deep_link_retrieval_attempts", 0L);
        this.f29595t = new F1(this, "firebase_feature_rollouts", null);
        this.f29596u = new F1(this, "deferred_attribution_cache", null);
        this.f29597v = new D1(this, "deferred_attribution_cache_timestamp", 0L);
        this.f29598w = new C1(this, "default_event_parameters", null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3186p2
    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    protected final void i() {
        SharedPreferences sharedPreferences = this.f30193a.f().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f29578c = sharedPreferences;
        boolean z10 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f29591p = z10;
        if (!z10) {
            SharedPreferences.Editor editorEdit = this.f29578c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.f30193a.z();
        this.f29579d = new E1(this, "health_monitor", Math.max(0L, ((Long) C3155j1.f30033d.a(null)).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3186p2
    protected final boolean j() {
        return true;
    }

    @VisibleForTesting
    protected final SharedPreferences o() {
        h();
        k();
        C2608m.l(this.f29578c);
        return this.f29578c;
    }

    final Pair p(String str) {
        h();
        long jC = this.f30193a.c().c();
        String str2 = this.f29583h;
        if (str2 != null && jC < this.f29585j) {
            return new Pair(str2, Boolean.valueOf(this.f29584i));
        }
        this.f29585j = jC + this.f30193a.z().r(str, C3155j1.f30031c);
        p253t4.a.b(true);
        try {
            p253t4.a.C0495a c0495aA = p253t4.a.a(this.f30193a.f());
            this.f29583h = "";
            String strA = c0495aA.a();
            if (strA != null) {
                this.f29583h = strA;
            }
            this.f29584i = c0495aA.b();
        } catch (Exception e10) {
            this.f30193a.b().q().b("Unable to get advertising id", e10);
            this.f29583h = "";
        }
        p253t4.a.b(false);
        return new Pair(this.f29583h, Boolean.valueOf(this.f29584i));
    }

    final C1796b q() {
        h();
        return C1796b.b(o().getString("consent_settings", "G1"));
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

    final void t(boolean z10) {
        h();
        this.f30193a.b().v().b("App measurement setting deferred collection", Boolean.valueOf(z10));
        SharedPreferences.Editor editorEdit = o().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z10);
        editorEdit.apply();
    }

    final boolean u() {
        SharedPreferences sharedPreferences = this.f29578c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    final boolean v(long j10) {
        return j10 - this.f29586k.a() > this.f29590o.a();
    }

    final boolean w(int i10) {
        return C1796b.j(i10, o().getInt("consent_source", 100));
    }
}
