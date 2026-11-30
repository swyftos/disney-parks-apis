package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzoa implements zznx {
    private static final zzcw<Boolean> zza;
    private static final zzcw<Boolean> zzb;
    private static final zzcw<Long> zzc;

    @Override // com.google.android.gms.internal.measurement.zznx
    public final boolean zza() {
        return zza.zzc().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final boolean zzb() {
        return zzb.zzc().booleanValue();
    }

    static {
        zzdf zzdfVar = new zzdf(zzcx.zza("com.google.android.gms.measurement"));
        zza = zzdfVar.zza("measurement.collection.efficient_engagement_reporting_enabled_2", true);
        zzb = zzdfVar.zza("measurement.collection.redundant_engagement_removal_enabled", false);
        zzc = zzdfVar.zza("measurement.id.collection.redundant_engagement_removal_enabled", 0L);
    }
}
