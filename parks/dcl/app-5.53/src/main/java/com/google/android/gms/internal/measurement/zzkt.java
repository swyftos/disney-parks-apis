package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzkt implements zzdj<zzks> {
    private static zzkt zza = new zzkt();
    private final zzdj<zzks> zzb;

    public static boolean zzb() {
        return ((zzks) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzks) zza.zza()).zzb();
    }

    private zzkt(zzdj<zzks> zzdjVar) {
        this.zzb = zzdm.zza((zzdj) zzdjVar);
    }

    public zzkt() {
        this(zzdm.zza(new zzkv()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final /* synthetic */ zzks zza() {
        return this.zzb.zza();
    }
}
