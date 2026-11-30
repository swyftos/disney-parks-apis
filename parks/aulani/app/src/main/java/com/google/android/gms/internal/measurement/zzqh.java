package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzqh implements zzdv<zzqk> {
    private static zzqh zza = new zzqh();
    private final zzdv<zzqk> zzb;

    public static boolean zzb() {
        return ((zzqk) zza.zza()).zza();
    }

    private zzqh(zzdv<zzqk> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzqh() {
        this(zzdu.zza(new zzqj()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzqk zza() {
        return this.zzb.zza();
    }
}
