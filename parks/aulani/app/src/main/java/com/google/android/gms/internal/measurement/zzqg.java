package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzqg implements zzdv<zzqf> {
    private static zzqg zza = new zzqg();
    private final zzdv<zzqf> zzb;

    public static boolean zzb() {
        return ((zzqf) zza.zza()).zza();
    }

    private zzqg(zzdv<zzqf> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzqg() {
        this(zzdu.zza(new zzqi()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzqf zza() {
        return this.zzb.zza();
    }
}
