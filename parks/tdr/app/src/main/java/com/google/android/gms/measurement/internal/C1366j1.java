package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.internal.measurement.B5;
import com.google.android.gms.internal.measurement.C0863a6;
import com.google.android.gms.internal.measurement.C0887d6;
import com.google.android.gms.internal.measurement.C0919h6;
import com.google.android.gms.internal.measurement.C0923i2;
import com.google.android.gms.internal.measurement.C0934j5;
import com.google.android.gms.internal.measurement.C0943k6;
import com.google.android.gms.internal.measurement.C0958m5;
import com.google.android.gms.internal.measurement.C0979p5;
import com.google.android.gms.internal.measurement.C0999s5;
import com.google.android.gms.internal.measurement.C1003t2;
import com.google.android.gms.internal.measurement.C1020v5;
import com.google.android.gms.internal.measurement.C1041y5;
import com.google.android.gms.internal.measurement.F2;
import com.google.android.gms.internal.measurement.F5;
import com.google.android.gms.internal.measurement.I5;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.O5;
import com.google.android.gms.internal.measurement.R5;
import com.google.android.gms.internal.measurement.U5;
import com.google.android.gms.internal.measurement.X5;
import com.google.android.gms.internal.measurement.n6;
import com.google.android.gms.internal.measurement.q6;
import com.google.android.gms.internal.measurement.t6;
import com.google.android.gms.internal.measurement.w6;
import com.google.android.gms.internal.measurement.z6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
public final class C1366j1 {
    public static final C1361i1 A;
    public static final C1361i1 A0;
    public static final C1361i1 B;
    public static final C1361i1 B0;
    public static final C1361i1 C;
    public static final C1361i1 C0;
    public static final C1361i1 D;
    public static final C1361i1 D0;
    public static final C1361i1 E;
    public static final C1361i1 E0;
    public static final C1361i1 F;
    public static final C1361i1 F0;
    public static final C1361i1 G;
    public static final C1361i1 G0;
    public static final C1361i1 H;
    public static final C1361i1 H0;
    public static final C1361i1 I;
    public static final C1361i1 I0;
    public static final C1361i1 J;
    public static final C1361i1 J0;
    public static final C1361i1 K;
    public static final C1361i1 L;
    public static final C1361i1 M;
    public static final C1361i1 N;
    public static final C1361i1 O;
    public static final C1361i1 P;
    public static final C1361i1 Q;
    public static final C1361i1 R;
    public static final C1361i1 S;
    public static final C1361i1 T;
    public static final C1361i1 U;
    public static final C1361i1 V;
    public static final C1361i1 W;
    public static final C1361i1 X;
    public static final C1361i1 Y;
    public static final C1361i1 Z;
    public static final C1361i1 a0;
    public static final C1361i1 b0;
    public static final C1361i1 c0;
    public static final C1361i1 d0;
    public static final C1361i1 e0;
    public static final C1361i1 f0;
    public static final C1361i1 g0;
    public static final C1361i1 h0;
    public static final C1361i1 i0;
    public static final C1361i1 j0;
    public static final C1361i1 k0;
    public static final C1361i1 l0;
    public static final C1361i1 m0;
    public static final C1361i1 n0;
    public static final C1361i1 o;
    public static final C1361i1 o0;
    public static final C1361i1 p;
    public static final C1361i1 p0;
    public static final C1361i1 q;
    public static final C1361i1 q0;
    public static final C1361i1 r;
    public static final C1361i1 r0;
    public static final C1361i1 s;
    public static final C1361i1 s0;
    public static final C1361i1 t;
    public static final C1361i1 t0;
    public static final C1361i1 u;
    public static final C1361i1 u0;
    public static final C1361i1 v;
    public static final C1361i1 v0;
    public static final C1361i1 w;
    public static final C1361i1 w0;
    public static final C1361i1 x;
    public static final C1361i1 x0;
    public static final C1361i1 y;
    public static final C1361i1 y0;
    public static final C1361i1 z;
    public static final C1361i1 z0;
    private static final List a = Collections.synchronizedList(new ArrayList());
    private static final Set b = Collections.synchronizedSet(new HashSet());
    public static final C1361i1 c = a("measurement.ad_id_cache_time", 10000L, 10000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.I
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Long.valueOf(C0999s5.m());
        }
    });
    public static final C1361i1 d = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.A
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Long.valueOf(C0999s5.w());
        }
    });
    public static final C1361i1 e = a("measurement.config.cache_time", 86400000L, 3600000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.M
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Long.valueOf(C0999s5.o());
        }
    });
    public static final C1361i1 f = a("measurement.config.url_scheme", "https", "https", new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.Z
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return C0999s5.k();
        }
    });
    public static final C1361i1 g = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.m0
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return C0999s5.j();
        }
    });
    public static final C1361i1 h = a("measurement.upload.max_bundles", 100, 100, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.y0
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Integer.valueOf((int) C0999s5.H());
        }
    });
    public static final C1361i1 i = a("measurement.upload.max_batch_size", 65536, 65536, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.L0
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Integer.valueOf((int) C0999s5.e());
        }
    });
    public static final C1361i1 j = a("measurement.upload.max_bundle_size", 65536, 65536, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.X0
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Integer.valueOf((int) C0999s5.G());
        }
    });
    public static final C1361i1 k = a("measurement.upload.max_events_per_bundle", 1000, 1000, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.b1
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Integer.valueOf((int) C0999s5.K());
        }
    });
    public static final C1361i1 l = a("measurement.upload.max_events_per_day", 100000, 100000, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.d1
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Integer.valueOf((int) C0999s5.a());
        }
    });
    public static final C1361i1 m = a("measurement.upload.max_error_events_per_day", 1000, 1000, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.U
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Integer.valueOf((int) C0999s5.J());
        }
    });
    public static final C1361i1 n = a("measurement.upload.max_public_events_per_day", 50000, 50000, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.g0
        @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
        public final Object zza() {
            C1361i1 c1361i1 = C1366j1.c;
            return Integer.valueOf((int) C0999s5.b());
        }
    });

    static {
        Integer numValueOf = Integer.valueOf(ModuleDescriptor.MODULE_VERSION);
        o = a("measurement.upload.max_conversions_per_day", numValueOf, numValueOf, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.r0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) C0999s5.I());
            }
        });
        p = a("measurement.upload.max_realtime_events_per_day", 10, 10, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.D0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) C0999s5.d());
            }
        });
        q = a("measurement.store.max_stored_events_per_app", 100000, 100000, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.O0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) C0999s5.r());
            }
        });
        r = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.Z0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return C0999s5.l();
            }
        });
        s = a("measurement.upload.backoff_period", 43200000L, 43200000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.e1
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.D());
            }
        });
        t = a("measurement.upload.window_interval", 3600000L, 3600000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.f1
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.h());
            }
        });
        u = a("measurement.upload.interval", 3600000L, 3600000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.x
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.F());
            }
        });
        v = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.z
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.x());
            }
        });
        w = a("measurement.upload.debug_upload_interval", 1000L, 1000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.B
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.p());
            }
        });
        x = a("measurement.upload.minimum_delay", 500L, 500L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.C
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.v());
            }
        });
        y = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.D
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.u());
            }
        });
        z = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.E
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.A());
            }
        });
        A = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.F
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.y());
            }
        });
        B = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.G
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.E());
            }
        });
        C = a("measurement.upload.retry_time", 1800000L, 1800000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.H
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.g());
            }
        });
        D = a("measurement.upload.retry_count", 6, 6, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.J
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) C0999s5.f());
            }
        });
        E = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.K
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.c());
            }
        });
        F = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.L
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) C0999s5.q());
            }
        });
        G = a("measurement.audience.filter_result_max_count", 200, 200, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.N
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) C0999s5.t());
            }
        });
        H = a("measurement.upload.max_public_user_properties", 25, 25, null);
        I = a("measurement.upload.max_event_name_cardinality", 500, 500, null);
        J = a("measurement.upload.max_public_event_params", 25, 25, null);
        K = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.O
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.z());
            }
        });
        Boolean bool = Boolean.FALSE;
        L = a("measurement.test.boolean_flag", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.P
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(X5.f());
            }
        });
        M = a("measurement.test.string_flag", "---", "---", new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.Q
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return X5.e();
            }
        });
        N = a("measurement.test.long_flag", -1L, -1L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.S
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(X5.c());
            }
        });
        O = a("measurement.test.int_flag", -2, -2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.T
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) X5.b());
            }
        });
        Double dValueOf = Double.valueOf(-3.0d);
        P = a("measurement.test.double_flag", dValueOf, dValueOf, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.V
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Double.valueOf(X5.a());
            }
        });
        Q = a("measurement.experiment.max_ids", 50, 50, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.W
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) C0999s5.s());
            }
        });
        R = a("measurement.max_bundles_per_iteration", 100, 100, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.X
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) C0999s5.n());
            }
        });
        S = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.Y
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.B());
            }
        });
        T = a("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.b0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Long.valueOf(C0999s5.C());
            }
        });
        Boolean bool2 = Boolean.TRUE;
        U = a("measurement.collection.log_event_and_bundle_v2", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.c0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0887d6.b());
            }
        });
        V = a("measurement.quality.checksum", bool, bool, null);
        W = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.d0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(I5.d());
            }
        });
        X = a("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.e0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(I5.c());
            }
        });
        Y = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.f0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(I5.e());
            }
        });
        Z = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.h0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(w6.b());
            }
        });
        a0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.i0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(R5.b());
            }
        });
        b0 = a("measurement.lifecycle.app_in_background_parameter", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.j0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(U5.b());
            }
        });
        c0 = a("measurement.integration.disable_firebase_instance_id", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.k0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(t6.c());
            }
        });
        d0 = a("measurement.collection.service.update_with_analytics_fix", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.l0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(z6.b());
            }
        });
        e0 = a("measurement.client.firebase_feature_rollout.v1.enable", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.n0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(F5.c());
            }
        });
        f0 = a("measurement.client.sessions.check_on_reset_and_enable2", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.o0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(O5.c());
            }
        });
        g0 = a("measurement.collection.synthetic_data_mitigation", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.p0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(q6.b());
            }
        });
        h0 = a("measurement.service.storage_consent_support_version", 203600, 203600, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.q0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Integer.valueOf((int) C1020v5.a());
            }
        });
        i0 = a("measurement.client.click_identifier_control.dev", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.s0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0958m5.b());
            }
        });
        j0 = a("measurement.service.click_identifier_control", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.t0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0979p5.b());
            }
        });
        k0 = a("measurement.module.pixie.fix_array", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.u0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0863a6.c());
            }
        });
        l0 = a("measurement.adid_zero.only_request_adid_if_enabled", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.v0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0934j5.b());
            }
        });
        m0 = a("measurement.service.refactor.package_side_screen", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.w0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0943k6.c());
            }
        });
        n0 = a("measurement.enhanced_campaign.service", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.x0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C1041y5.d());
            }
        });
        o0 = a("measurement.enhanced_campaign.client", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.z0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C1041y5.c());
            }
        });
        p0 = a("measurement.enhanced_campaign.srsltid.client", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.A0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C1041y5.e());
            }
        });
        q0 = a("measurement.enhanced_campaign.srsltid.service", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.C0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C1041y5.f());
            }
        });
        r0 = a("measurement.service.store_null_safelist", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.E0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(B5.c());
            }
        });
        s0 = a("measurement.service.store_safelist", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.F0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(B5.d());
            }
        });
        t0 = a("measurement.redaction.no_aiid_in_config_request", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.G0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.k());
            }
        });
        u0 = a("measurement.redaction.config_redacted_fields", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.H0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.e());
            }
        });
        v0 = a("measurement.redaction.upload_redacted_fields", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.I0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.n());
            }
        });
        w0 = a("measurement.redaction.upload_subdomain_override", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.J0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.o());
            }
        });
        x0 = a("measurement.redaction.device_info", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.K0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.f());
            }
        });
        y0 = a("measurement.redaction.user_id", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.M0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.p());
            }
        });
        z0 = a("measurement.redaction.google_signals", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.N0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.j());
            }
        });
        A0 = a("measurement.collection.enable_session_stitching_token.service", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.P0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(n6.d());
            }
        });
        B0 = a("measurement.collection.enable_session_stitching_token.client.dev", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.Q0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(n6.c());
            }
        });
        C0 = a("measurement.redaction.app_instance_id", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.R0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.c());
            }
        });
        D0 = a("measurement.redaction.populate_ephemeral_app_instance_id", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.S0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.i());
            }
        });
        E0 = a("measurement.redaction.enhanced_uid", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.T0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.h());
            }
        });
        F0 = a("measurement.redaction.e_tag", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.U0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.g());
            }
        });
        G0 = a("measurement.redaction.client_ephemeral_aiid_generation", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.V0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.d());
            }
        });
        H0 = a("measurement.redaction.retain_major_os_version", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.W0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.l());
            }
        });
        I0 = a("measurement.redaction.scion_payload_generator", bool, bool, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.Y0
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(C0919h6.m());
            }
        });
        J0 = a("measurement.audience.dynamic_filters.oob_fix", bool2, bool2, new InterfaceC1351g1() { // from class: com.google.android.gms.measurement.internal.a1
            @Override // com.google.android.gms.measurement.internal.InterfaceC1351g1
            public final Object zza() {
                C1361i1 c1361i1 = C1366j1.c;
                return Boolean.valueOf(L5.c());
            }
        });
    }

    @VisibleForTesting
    static C1361i1 a(String str, Object obj, Object obj2, InterfaceC1351g1 interfaceC1351g1) {
        C1361i1 c1361i1 = new C1361i1(str, obj, obj2, interfaceC1351g1, null);
        a.add(c1361i1);
        return c1361i1;
    }

    public static Map c(Context context) {
        C0923i2 c0923i2B = C0923i2.b(context.getContentResolver(), C1003t2.a("com.google.android.gms.measurement"), new Runnable() { // from class: T4.c
            @Override // java.lang.Runnable
            public final void run() {
                F2.d();
            }
        });
        return c0923i2B == null ? Collections.EMPTY_MAP : c0923i2B.c();
    }
}
