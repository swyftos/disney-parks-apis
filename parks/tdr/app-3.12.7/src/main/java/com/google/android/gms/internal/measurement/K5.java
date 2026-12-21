package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K5 implements J5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2 f27151d;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).a();
        f27148a = b2A.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f27149b = b2A.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        f27150c = b2A.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f27151d = b2A.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean c() {
        return ((Boolean) f27150c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean d() {
        return ((Boolean) f27151d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean zzb() {
        return ((Boolean) f27149b.b()).booleanValue();
    }
}
