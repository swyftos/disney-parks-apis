package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzns implements zzdv<zznr> {
    private static zzns zza = new zzns();
    private final zzdv<zznr> zzb;

    public static boolean zzb() {
        return ((zznr) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zznr) zza.zza()).zzb();
    }

    private zzns(zzdv<zznr> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzns() {
        this(zzdu.zza(new zznu()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zznr zza() {
        return this.zzb.zza();
    }
}
