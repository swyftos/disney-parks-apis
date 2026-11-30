package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzpj implements zzdv<zzpm> {
    private static zzpj zza = new zzpj();
    private final zzdv<zzpm> zzb;

    public static boolean zzb() {
        return ((zzpm) zza.zza()).zza();
    }

    private zzpj(zzdv<zzpm> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzpj() {
        this(zzdu.zza(new zzpl()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzpm zza() {
        return this.zzb.zza();
    }
}
