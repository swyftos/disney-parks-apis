package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzmg implements zzmh {
    private static final zzcv<Long> zza;
    private static final zzcv<Long> zzb;

    @Override // com.google.android.gms.internal.measurement.zzmh
    public final long zza() {
        return zzb.zzc().longValue();
    }

    static {
        zzdb zzdbVar = new zzdb(zzcw.zza("com.google.android.gms.measurement"));
        zza = zzdbVar.zza("measurement.id.max_bundles_per_iteration", 0L);
        zzb = zzdbVar.zza("measurement.max_bundles_per_iteration", 2L);
    }
}
