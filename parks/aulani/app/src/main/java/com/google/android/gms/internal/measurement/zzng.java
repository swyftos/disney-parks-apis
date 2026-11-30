package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzng implements zzdv<zznf> {
    private static zzng zza = new zzng();
    private final zzdv<zznf> zzb;

    public static boolean zzb() {
        return ((zznf) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zznf) zza.zza()).zzb();
    }

    private zzng(zzdv<zznf> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzng() {
        this(zzdu.zza(new zzni()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zznf zza() {
        return this.zzb.zza();
    }
}
