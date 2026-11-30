package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzlr implements zzdv<zzlu> {
    private static zzlr zza = new zzlr();
    private final zzdv<zzlu> zzb;

    public static boolean zzb() {
        return ((zzlu) zza.zza()).zza();
    }

    private zzlr(zzdv<zzlu> zzdvVar) {
        this.zzb = zzdu.zza((zzdv) zzdvVar);
    }

    public zzlr() {
        this(zzdu.zza(new zzlt()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdv
    public final /* synthetic */ zzlu zza() {
        return this.zzb.zza();
    }
}
