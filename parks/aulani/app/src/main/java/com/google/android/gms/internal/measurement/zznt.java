package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zznt implements zzdv<zznw> {
    private static zznt zza = new zznt();
    private final zzdv<zznw> zzb;

    public static boolean zzb() {
        return ((zznw) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zznw) zza.zza()).zzb();
    }

    private zznt(zzdv<zznw> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zznt() {
        this(zzdu.zza(new zznv()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zznw zza() {
        return this.zzb.zza();
    }
}
