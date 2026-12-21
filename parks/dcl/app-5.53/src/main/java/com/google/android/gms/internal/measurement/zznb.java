package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zznb implements zzdj<zzna> {
    private static zznb zza = new zznb();
    private final zzdj<zzna> zzb;

    public static boolean zzb() {
        return ((zzna) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzna) zza.zza()).zzb();
    }

    private zznb(zzdj<zzna> zzdjVar) {
        this.zzb = zzdm.zza((zzdj) zzdjVar);
    }

    public zznb() {
        this(zzdm.zza(new zznd()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final /* synthetic */ zzna zza() {
        return this.zzb.zza();
    }
}
