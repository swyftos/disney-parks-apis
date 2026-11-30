package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzoy implements zzov {
    private static final zzcw<Long> zza;
    private static final zzcw<Long> zzb;

    @Override // com.google.android.gms.internal.measurement.zzov
    public final long zza() {
        return zzb.zzc().longValue();
    }

    static {
        zzdf zzdfVar = new zzdf(zzcx.zza("com.google.android.gms.measurement"));
        zza = zzdfVar.zza("measurement.id.max_bundles_per_iteration", 0L);
        zzb = zzdfVar.zza("measurement.max_bundles_per_iteration", 2L);
    }
}
