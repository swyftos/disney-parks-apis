package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzpr implements zzps {
    private static final zzcw<Boolean> zza;
    private static final zzcw<Long> zzb;

    @Override // com.google.android.gms.internal.measurement.zzps
    public final boolean zza() {
        return zza.zzc().booleanValue();
    }

    static {
        zzdf zzdfVar = new zzdf(zzcx.zza("com.google.android.gms.measurement"));
        zza = zzdfVar.zza("measurement.service.ssaid_removal", true);
        zzb = zzdfVar.zza("measurement.id.ssaid_removal", 0L);
    }
}
