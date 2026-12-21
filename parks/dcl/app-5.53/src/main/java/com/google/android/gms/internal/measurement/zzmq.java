package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzmq implements zzdj<zzmt> {
    private static zzmq zza = new zzmq();
    private final zzdj<zzmt> zzb;

    public static boolean zzb() {
        return ((zzmt) zza.zza()).zza();
    }

    private zzmq(zzdj<zzmt> zzdjVar) {
        this.zzb = zzdm.zza((zzdj) zzdjVar);
    }

    public zzmq() {
        this(zzdm.zza(new zzms()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final /* synthetic */ zzmt zza() {
        return this.zzb.zza();
    }
}
