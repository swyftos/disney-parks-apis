package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zznn implements zzdv<zznq> {
    private static zznn zza = new zznn();
    private final zzdv<zznq> zzb;

    public static boolean zzb() {
        return ((zznq) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zznq) zza.zza()).zzb();
    }

    private zznn(zzdv<zznq> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zznn() {
        this(zzdu.zza(new zznp()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zznq zza() {
        return this.zzb.zza();
    }
}
