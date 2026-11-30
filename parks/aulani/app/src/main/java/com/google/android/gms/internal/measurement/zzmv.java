package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzmv implements zzdv<zzmy> {
    private static zzmv zza = new zzmv();
    private final zzdv<zzmy> zzb;

    public static boolean zzb() {
        return ((zzmy) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzmy) zza.zza()).zzb();
    }

    private zzmv(zzdv<zzmy> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzmv() {
        this(zzdu.zza(new zzmx()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzmy zza() {
        return this.zzb.zza();
    }
}
