package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zznz implements zzdv<zzoc> {
    private static zznz zza = new zznz();
    private final zzdv<zzoc> zzb;

    public static boolean zzb() {
        return ((zzoc) zza.zza()).zza();
    }

    private zznz(zzdv<zzoc> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zznz() {
        this(zzdu.zza(new zzob()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzoc zza() {
        return this.zzb.zza();
    }
}
