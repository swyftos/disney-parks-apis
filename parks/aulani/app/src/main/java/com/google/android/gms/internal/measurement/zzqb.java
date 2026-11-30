package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzqb implements zzdv<zzqe> {
    private static zzqb zza = new zzqb();
    private final zzdv<zzqe> zzb;

    public static boolean zzb() {
        return ((zzqe) zza.zza()).zza();
    }

    private zzqb(zzdv<zzqe> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzqb() {
        this(zzdu.zza(new zzqd()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzqe zza() {
        return this.zzb.zza();
    }
}
