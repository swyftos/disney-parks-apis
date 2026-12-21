package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzjg implements zzjh {
    private static final zzcv<Boolean> zza;
    private static final zzcv<Boolean> zzb;

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final boolean zza() {
        return zza.zzc().booleanValue();
    }

    static {
        zzdb zzdbVar = new zzdb(zzcw.zza("com.google.android.gms.measurement"));
        zza = zzdbVar.zza("measurement.androidId.delete_feature", true);
        zzb = zzdbVar.zza("measurement.log_androidId_enabled", false);
    }
}
