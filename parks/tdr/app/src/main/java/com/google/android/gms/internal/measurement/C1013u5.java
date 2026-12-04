package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1013u5 implements InterfaceC1006t5 {
    public static final F2 A;
    public static final F2 B;
    public static final F2 C;
    public static final F2 D;
    public static final F2 E;
    public static final F2 F;
    public static final F2 G;
    public static final F2 H;
    public static final F2 I;
    public static final F2 J;
    public static final F2 K;
    public static final F2 L;
    public static final F2 M;
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;
    public static final F2 d;
    public static final F2 e;
    public static final F2 f;
    public static final F2 g;
    public static final F2 h;
    public static final F2 i;
    public static final F2 j;
    public static final F2 k;
    public static final F2 l;
    public static final F2 m;
    public static final F2 n;
    public static final F2 o;
    public static final F2 p;
    public static final F2 q;
    public static final F2 r;
    public static final F2 s;
    public static final F2 t;
    public static final F2 u;
    public static final F2 v;
    public static final F2 w;
    public static final F2 x;
    public static final F2 y;
    public static final F2 z;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).a();
        a = b2A.d("measurement.ad_id_cache_time", 10000L);
        b = b2A.d("measurement.max_bundles_per_iteration", 100L);
        c = b2A.d("measurement.config.cache_time", 86400000L);
        d = b2A.e("measurement.log_tag", "FA");
        e = b2A.e("measurement.config.url_authority", "app-measurement.com");
        f = b2A.e("measurement.config.url_scheme", "https");
        g = b2A.d("measurement.upload.debug_upload_interval", 1000L);
        h = b2A.d("measurement.lifetimevalue.max_currency_tracked", 4L);
        i = b2A.d("measurement.store.max_stored_events_per_app", 100000L);
        j = b2A.d("measurement.experiment.max_ids", 50L);
        k = b2A.d("measurement.audience.filter_result_max_count", 200L);
        l = b2A.d("measurement.alarm_manager.minimum_interval", 60000L);
        m = b2A.d("measurement.upload.minimum_delay", 500L);
        n = b2A.d("measurement.monitoring.sample_period_millis", 86400000L);
        o = b2A.d("measurement.upload.realtime_upload_interval", 10000L);
        p = b2A.d("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        q = b2A.d("measurement.config.cache_time.service", 3600000L);
        r = b2A.d("measurement.service_client.idle_disconnect_millis", 5000L);
        s = b2A.e("measurement.log_tag.service", "FA-SVC");
        t = b2A.d("measurement.upload.stale_data_deletion_interval", 86400000L);
        u = b2A.d("measurement.sdk.attribution.cache.ttl", 604800000L);
        v = b2A.d("measurement.redaction.app_instance_id.ttl", 7200000L);
        w = b2A.d("measurement.upload.backoff_period", 43200000L);
        x = b2A.d("measurement.upload.initial_upload_delay_time", 15000L);
        y = b2A.d("measurement.upload.interval", 3600000L);
        z = b2A.d("measurement.upload.max_bundle_size", 65536L);
        A = b2A.d("measurement.upload.max_bundles", 100L);
        B = b2A.d("measurement.upload.max_conversions_per_day", 500L);
        C = b2A.d("measurement.upload.max_error_events_per_day", 1000L);
        D = b2A.d("measurement.upload.max_events_per_bundle", 1000L);
        E = b2A.d("measurement.upload.max_events_per_day", 100000L);
        F = b2A.d("measurement.upload.max_public_events_per_day", 50000L);
        G = b2A.d("measurement.upload.max_queue_time", 2419200000L);
        H = b2A.d("measurement.upload.max_realtime_events_per_day", 10L);
        I = b2A.d("measurement.upload.max_batch_size", 65536L);
        J = b2A.d("measurement.upload.retry_count", 6L);
        K = b2A.d("measurement.upload.retry_time", 1800000L);
        L = b2A.e("measurement.upload.url", "https://app-measurement.com/a");
        M = b2A.d("measurement.upload.window_interval", 3600000L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long A() {
        return ((Long) D.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long B() {
        return ((Long) E.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long D() {
        return ((Long) C.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long O() {
        return ((Long) G.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long R() {
        return ((Long) z.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long X() {
        return ((Long) x.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long Y() {
        return ((Long) F.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long Z() {
        return ((Long) y.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long a() {
        return ((Long) l.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long b() {
        return ((Long) k.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long c() {
        return ((Long) c.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long d() {
        return ((Long) g.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long e() {
        return ((Long) h.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long f() {
        return ((Long) i.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long g() {
        return ((Long) p.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long h() {
        return ((Long) j.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long i() {
        return ((Long) m.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long j() {
        return ((Long) t.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long k() {
        return ((Long) n.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long l() {
        return ((Long) H.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long m() {
        return ((Long) M.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long n() {
        return ((Long) o.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long o() {
        return ((Long) I.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long p() {
        return ((Long) K.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long q() {
        return ((Long) B.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long r() {
        return ((Long) J.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final String s() {
        return (String) L.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final String t() {
        return (String) e.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long u() {
        return ((Long) r.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final String v() {
        return (String) f.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long w() {
        return ((Long) u.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long x() {
        return ((Long) A.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long y() {
        return ((Long) v.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long z() {
        return ((Long) w.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long zza() {
        return ((Long) a.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1006t5
    public final long zzb() {
        return ((Long) b.b()).longValue();
    }
}
