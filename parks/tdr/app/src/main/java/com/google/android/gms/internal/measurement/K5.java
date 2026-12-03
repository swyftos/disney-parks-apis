package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K5 implements J5 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;
    public static final F2 d;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).a();
        a = b2A.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        b = b2A.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        c = b2A.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        d = b2A.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean c() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean d() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean zzb() {
        return ((Boolean) b.b()).booleanValue();
    }
}
