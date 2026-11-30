package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzpv implements zzdv<zzpy> {
    private static zzpv zza = new zzpv();
    private final zzdv<zzpy> zzb;

    public static boolean zzb() {
        return ((zzpy) zza.zza()).zza();
    }

    private zzpv(zzdv<zzpy> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzpv() {
        this(zzdu.zza(new zzpx()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzpy zza() {
        return this.zzb.zza();
    }
}
