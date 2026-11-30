package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzjv implements zzdj<zzju> {
    private static zzjv zza = new zzjv();
    private final zzdj<zzju> zzb;

    public static boolean zzb() {
        return ((zzju) zza.zza()).zza();
    }

    private zzjv(zzdj<zzju> zzdjVar) {
        this.zzb = zzdm.zza((zzdj) zzdjVar);
    }

    public zzjv() {
        this(zzdm.zza(new zzjx()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final /* synthetic */ zzju zza() {
        return this.zzb.zza();
    }
}
