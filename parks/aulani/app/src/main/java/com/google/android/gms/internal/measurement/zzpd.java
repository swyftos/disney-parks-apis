package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzpd implements zzdv<zzpg> {
    private static zzpd zza = new zzpd();
    private final zzdv<zzpg> zzb;

    public static boolean zzb() {
        return ((zzpg) zza.zza()).zza();
    }

    public static double zzc() {
        return ((zzpg) zza.zza()).zzb();
    }

    public static long zzd() {
        return ((zzpg) zza.zza()).zzc();
    }

    public static long zze() {
        return ((zzpg) zza.zza()).zzd();
    }

    public static String zzf() {
        return ((zzpg) zza.zza()).zze();
    }

    private zzpd(zzdv<zzpg> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzpd() {
        this(zzdu.zza(new zzpf()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzpg zza() {
        return this.zzb.zza();
    }
}
