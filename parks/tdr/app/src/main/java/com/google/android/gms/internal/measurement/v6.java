package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class v6 implements u6 {
    public static final F2 a = new B2(C1003t2.a("com.google.android.gms.measurement")).a().f("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.u6
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.u6
    public final boolean zzb() {
        return ((Boolean) a.b()).booleanValue();
    }
}
