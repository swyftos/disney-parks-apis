package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzoq implements zzdv<zzop> {
    private static zzoq zza = new zzoq();
    private final zzdv<zzop> zzb;

    public static boolean zzb() {
        return ((zzop) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzop) zza.zza()).zzb();
    }

    public static boolean zzd() {
        return ((zzop) zza.zza()).zzc();
    }

    private zzoq(zzdv<zzop> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzoq() {
        this(zzdu.zza(new zzos()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzop zza() {
        return this.zzb.zza();
    }
}
