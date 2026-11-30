package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zznm implements zzdv<zznl> {
    private static zznm zza = new zznm();
    private final zzdv<zznl> zzb;

    public static boolean zzb() {
        return ((zznl) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zznl) zza.zza()).zzb();
    }

    private zznm(zzdv<zznl> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zznm() {
        this(zzdu.zza(new zzno()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zznl zza() {
        return this.zzb.zza();
    }
}
