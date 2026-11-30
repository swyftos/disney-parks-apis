package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzpi implements zzdv<zzph> {
    private static zzpi zza = new zzpi();
    private final zzdv<zzph> zzb;

    public static boolean zzb() {
        return ((zzph) zza.zza()).zza();
    }

    private zzpi(zzdv<zzph> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzpi() {
        this(zzdu.zza(new zzpk()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzph zza() {
        return this.zzb.zza();
    }
}
