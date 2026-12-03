package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class N5 implements M5 {
    public static final F2 a = new B2(C1003t2.a("com.google.android.gms.measurement")).b().a().f("measurement.audience.dynamic_filters.oob_fix", true);

    @Override // com.google.android.gms.internal.measurement.M5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.M5
    public final boolean zzb() {
        return ((Boolean) a.b()).booleanValue();
    }
}
