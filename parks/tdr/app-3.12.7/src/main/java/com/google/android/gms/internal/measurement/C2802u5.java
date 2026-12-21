package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2802u5 implements InterfaceC2795t5 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final F2 f27639A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final F2 f27640B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final F2 f27641C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final F2 f27642D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final F2 f27643E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final F2 f27644F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final F2 f27645G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final F2 f27646H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final F2 f27647I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final F2 f27648J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final F2 f27649K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final F2 f27650L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final F2 f27651M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2 f27655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F2 f27656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F2 f27657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final F2 f27658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F2 f27659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2 f27660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final F2 f27661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final F2 f27662k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final F2 f27663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final F2 f27664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final F2 f27665n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final F2 f27666o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final F2 f27667p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final F2 f27668q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final F2 f27669r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final F2 f27670s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final F2 f27671t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final F2 f27672u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final F2 f27673v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final F2 f27674w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final F2 f27675x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final F2 f27676y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final F2 f27677z;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).a();
        f27652a = b2A.d("measurement.ad_id_cache_time", 10000L);
        f27653b = b2A.d("measurement.max_bundles_per_iteration", 100L);
        f27654c = b2A.d("measurement.config.cache_time", 86400000L);
        f27655d = b2A.e("measurement.log_tag", "FA");
        f27656e = b2A.e("measurement.config.url_authority", "app-measurement.com");
        f27657f = b2A.e("measurement.config.url_scheme", "https");
        f27658g = b2A.d("measurement.upload.debug_upload_interval", 1000L);
        f27659h = b2A.d("measurement.lifetimevalue.max_currency_tracked", 4L);
        f27660i = b2A.d("measurement.store.max_stored_events_per_app", 100000L);
        f27661j = b2A.d("measurement.experiment.max_ids", 50L);
        f27662k = b2A.d("measurement.audience.filter_result_max_count", 200L);
        f27663l = b2A.d("measurement.alarm_manager.minimum_interval", 60000L);
        f27664m = b2A.d("measurement.upload.minimum_delay", 500L);
        f27665n = b2A.d("measurement.monitoring.sample_period_millis", 86400000L);
        f27666o = b2A.d("measurement.upload.realtime_upload_interval", 10000L);
        f27667p = b2A.d("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        f27668q = b2A.d("measurement.config.cache_time.service", 3600000L);
        f27669r = b2A.d("measurement.service_client.idle_disconnect_millis", 5000L);
        f27670s = b2A.e("measurement.log_tag.service", "FA-SVC");
        f27671t = b2A.d("measurement.upload.stale_data_deletion_interval", 86400000L);
        f27672u = b2A.d("measurement.sdk.attribution.cache.ttl", 604800000L);
        f27673v = b2A.d("measurement.redaction.app_instance_id.ttl", 7200000L);
        f27674w = b2A.d("measurement.upload.backoff_period", 43200000L);
        f27675x = b2A.d("measurement.upload.initial_upload_delay_time", 15000L);
        f27676y = b2A.d("measurement.upload.interval", 3600000L);
        f27677z = b2A.d("measurement.upload.max_bundle_size", 65536L);
        f27639A = b2A.d("measurement.upload.max_bundles", 100L);
        f27640B = b2A.d("measurement.upload.max_conversions_per_day", 500L);
        f27641C = b2A.d("measurement.upload.max_error_events_per_day", 1000L);
        f27642D = b2A.d("measurement.upload.max_events_per_bundle", 1000L);
        f27643E = b2A.d("measurement.upload.max_events_per_day", 100000L);
        f27644F = b2A.d("measurement.upload.max_public_events_per_day", 50000L);
        f27645G = b2A.d("measurement.upload.max_queue_time", 2419200000L);
        f27646H = b2A.d("measurement.upload.max_realtime_events_per_day", 10L);
        f27647I = b2A.d("measurement.upload.max_batch_size", 65536L);
        f27648J = b2A.d("measurement.upload.retry_count", 6L);
        f27649K = b2A.d("measurement.upload.retry_time", 1800000L);
        f27650L = b2A.e("measurement.upload.url", "https://app-measurement.com/a");
        f27651M = b2A.d("measurement.upload.window_interval", 3600000L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long A() {
        return ((Long) f27642D.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long B() {
        return ((Long) f27643E.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long D() {
        return ((Long) f27641C.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long O() {
        return ((Long) f27645G.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long R() {
        return ((Long) f27677z.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long X() {
        return ((Long) f27675x.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long Y() {
        return ((Long) f27644F.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long Z() {
        return ((Long) f27676y.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long a() {
        return ((Long) f27663l.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long b() {
        return ((Long) f27662k.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long c() {
        return ((Long) f27654c.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long d() {
        return ((Long) f27658g.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long e() {
        return ((Long) f27659h.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long f() {
        return ((Long) f27660i.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long g() {
        return ((Long) f27667p.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long h() {
        return ((Long) f27661j.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long i() {
        return ((Long) f27664m.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long j() {
        return ((Long) f27671t.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long k() {
        return ((Long) f27665n.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long l() {
        return ((Long) f27646H.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long m() {
        return ((Long) f27651M.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long n() {
        return ((Long) f27666o.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long o() {
        return ((Long) f27647I.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long p() {
        return ((Long) f27649K.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long q() {
        return ((Long) f27640B.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long r() {
        return ((Long) f27648J.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final String s() {
        return (String) f27650L.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final String t() {
        return (String) f27656e.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long u() {
        return ((Long) f27669r.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final String v() {
        return (String) f27657f.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long w() {
        return ((Long) f27672u.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long x() {
        return ((Long) f27639A.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long y() {
        return ((Long) f27673v.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long z() {
        return ((Long) f27674w.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long zza() {
        return ((Long) f27652a.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2795t5
    public final long zzb() {
        return ((Long) f27653b.b()).longValue();
    }
}
