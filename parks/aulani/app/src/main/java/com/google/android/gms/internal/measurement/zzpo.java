package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzpo implements zzdv<zzpn> {
    private static zzpo zza = new zzpo();
    private final zzdv<zzpn> zzb;

    public static boolean zzb() {
        return ((zzpn) zza.zza()).zza();
    }

    private zzpo(zzdv<zzpn> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzpo() {
        this(zzdu.zza(new zzpq()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzpn zza() {
        return this.zzb.zza();
    }
}
