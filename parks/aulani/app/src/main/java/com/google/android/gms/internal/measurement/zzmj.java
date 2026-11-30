package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzmj implements zzdv<zzmm> {
    private static zzmj zza = new zzmj();
    private final zzdv<zzmm> zzb;

    public static boolean zzb() {
        return ((zzmm) zza.zza()).zza();
    }

    private zzmj(zzdv<zzmm> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzmj() {
        this(zzdu.zza(new zzml()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzmm zza() {
        return this.zzb.zza();
    }
}
