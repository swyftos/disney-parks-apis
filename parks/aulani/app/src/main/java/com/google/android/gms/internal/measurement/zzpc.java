package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzpc implements zzdv<zzpb> {
    private static zzpc zza = new zzpc();
    private final zzdv<zzpb> zzb;

    public static boolean zzb() {
        return ((zzpb) zza.zza()).zza();
    }

    private zzpc(zzdv<zzpb> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzpc() {
        this(zzdu.zza(new zzpe()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzpb zza() {
        return this.zzb.zza();
    }
}
