package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H5 implements G5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27131a = new B2(C2792t2.a("com.google.android.gms.measurement")).a().f("measurement.client.firebase_feature_rollout.v1.enable", true);

    @Override // com.google.android.gms.internal.measurement.G5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.G5
    public final boolean zzb() {
        return ((Boolean) f27131a.b()).booleanValue();
    }
}
