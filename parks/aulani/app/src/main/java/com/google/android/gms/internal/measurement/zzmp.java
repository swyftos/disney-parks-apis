package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzmp implements zzdv<zzms> {
    private static zzmp zza = new zzmp();
    private final zzdv<zzms> zzb;

    public static boolean zzb() {
        return ((zzms) zza.zza()).zza();
    }

    private zzmp(zzdv<zzms> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzmp() {
        this(zzdu.zza(new zzmr()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzms zza() {
        return this.zzb.zza();
    }
}
