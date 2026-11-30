package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzox implements zzdv<zzpa> {
    private static zzox zza = new zzox();
    private final zzdv<zzpa> zzb;

    public static boolean zzb() {
        return ((zzpa) zza.zza()).zza();
    }

    private zzox(zzdv<zzpa> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzox() {
        this(zzdu.zza(new zzoz()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzpa zza() {
        return this.zzb.zza();
    }
}
