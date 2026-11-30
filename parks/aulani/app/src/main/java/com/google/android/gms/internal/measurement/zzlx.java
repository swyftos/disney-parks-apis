package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzlx implements zzdv<zzma> {
    private static zzlx zza = new zzlx();
    private final zzdv<zzma> zzb;

    public static boolean zzb() {
        return ((zzma) zza.zza()).zza();
    }

    public static long zzc() {
        return ((zzma) zza.zza()).zzb();
    }

    private zzlx(zzdv<zzma> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzlx() {
        this(zzdu.zza(new zzlz()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzma zza() {
        return this.zzb.zza();
    }
}
