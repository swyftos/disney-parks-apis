package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zznh implements zzdv<zznk> {
    private static zznh zza = new zznh();
    private final zzdv<zznk> zzb;

    public static boolean zzb() {
        return ((zznk) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zznk) zza.zza()).zzb();
    }

    private zznh(zzdv<zznk> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zznh() {
        this(zzdu.zza(new zznj()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zznk zza() {
        return this.zzb.zza();
    }
}
