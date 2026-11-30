package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzpu implements zzdv<zzpt> {
    private static zzpu zza = new zzpu();
    private final zzdv<zzpt> zzb;

    public static boolean zzb() {
        return ((zzpt) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzpt) zza.zza()).zzb();
    }

    private zzpu(zzdv<zzpt> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzpu() {
        this(zzdu.zza(new zzpw()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzpt zza() {
        return this.zzb.zza();
    }
}
