package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzqa implements zzdv<zzpz> {
    private static zzqa zza = new zzqa();
    private final zzdv<zzpz> zzb;

    public static boolean zzb() {
        return ((zzpz) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzpz) zza.zza()).zzb();
    }

    private zzqa(zzdv<zzpz> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzqa() {
        this(zzdu.zza(new zzqc()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzpz zza() {
        return this.zzb.zza();
    }
}
