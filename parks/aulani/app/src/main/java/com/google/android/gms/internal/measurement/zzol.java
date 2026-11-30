package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzol implements zzdv<zzoo> {
    private static zzol zza = new zzol();
    private final zzdv<zzoo> zzb;

    public static boolean zzb() {
        return ((zzoo) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzoo) zza.zza()).zzb();
    }

    public static boolean zzd() {
        return ((zzoo) zza.zza()).zzc();
    }

    public static boolean zze() {
        return ((zzoo) zza.zza()).zzd();
    }

    private zzol(zzdv<zzoo> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzol() {
        this(zzdu.zza(new zzon()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzoo zza() {
        return this.zzb.zza();
    }
}
