package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzoe implements zzdv<zzod> {
    private static zzoe zza = new zzoe();
    private final zzdv<zzod> zzb;

    public static boolean zzb() {
        return ((zzod) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzod) zza.zza()).zzb();
    }

    private zzoe(zzdv<zzod> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzoe() {
        this(zzdu.zza(new zzog()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzod zza() {
        return this.zzb.zza();
    }
}
