package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzjk implements zzdj<zzjn> {
    private static zzjk zza = new zzjk();
    private final zzdj<zzjn> zzb;

    public static boolean zzb() {
        return ((zzjn) zza.zza()).zza();
    }

    public static long zzc() {
        return ((zzjn) zza.zza()).zzb();
    }

    private zzjk(zzdj<zzjn> zzdjVar) {
        this.zzb = zzdm.zza((zzdj) zzdjVar);
    }

    public zzjk() {
        this(zzdm.zza(new zzjm()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final /* synthetic */ zzjn zza() {
        return this.zzb.zza();
    }
}
