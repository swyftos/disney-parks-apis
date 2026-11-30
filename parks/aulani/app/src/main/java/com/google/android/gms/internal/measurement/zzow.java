package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzow implements zzdv<zzov> {
    private static zzow zza = new zzow();
    private final zzdv<zzov> zzb;

    public static long zzb() {
        return ((zzov) zza.zza()).zza();
    }

    private zzow(zzdv<zzov> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzow() {
        this(zzdu.zza(new zzoy()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzov zza() {
        return this.zzb.zza();
    }
}
