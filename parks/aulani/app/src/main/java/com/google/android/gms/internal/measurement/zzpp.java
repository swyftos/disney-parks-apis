package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzpp implements zzdv<zzps> {
    private static zzpp zza = new zzpp();
    private final zzdv<zzps> zzb;

    public static boolean zzb() {
        return ((zzps) zza.zza()).zza();
    }

    private zzpp(zzdv<zzps> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzpp() {
        this(zzdu.zza(new zzpr()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzps zza() {
        return this.zzb.zza();
    }
}
