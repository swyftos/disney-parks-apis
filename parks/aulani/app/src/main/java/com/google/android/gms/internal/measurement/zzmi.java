package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzmi implements zzdv<zzmh> {
    private static zzmi zza = new zzmi();
    private final zzdv<zzmh> zzb;

    public static boolean zzb() {
        return ((zzmh) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzmh) zza.zza()).zzb();
    }

    private zzmi(zzdv<zzmh> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzmi() {
        this(zzdu.zza(new zzmk()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzmh zza() {
        return this.zzb.zza();
    }
}
