package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzny implements zzdv<zznx> {
    private static zzny zza = new zzny();
    private final zzdv<zznx> zzb;

    public static boolean zzb() {
        return ((zznx) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zznx) zza.zza()).zzb();
    }

    private zzny(zzdv<zznx> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzny() {
        this(zzdu.zza(new zzoa()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zznx zza() {
        return this.zzb.zza();
    }
}
