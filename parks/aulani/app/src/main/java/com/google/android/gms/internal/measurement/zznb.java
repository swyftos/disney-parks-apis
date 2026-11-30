package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zznb implements zzdv<zzne> {
    private static zznb zza = new zznb();
    private final zzdv<zzne> zzb;

    public static boolean zzb() {
        return ((zzne) zza.zza()).zza();
    }

    private zznb(zzdv<zzne> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zznb() {
        this(zzdu.zza(new zznd()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzne zza() {
        return this.zzb.zza();
    }
}
