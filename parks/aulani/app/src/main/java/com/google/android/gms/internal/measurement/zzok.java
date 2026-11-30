package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzok implements zzdv<zzoj> {
    private static zzok zza = new zzok();
    private final zzdv<zzoj> zzb;

    public static boolean zzb() {
        return ((zzoj) zza.zza()).zza();
    }

    private zzok(zzdv<zzoj> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzok() {
        this(zzdu.zza(new zzom()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzoj zza() {
        return this.zzb.zza();
    }
}
