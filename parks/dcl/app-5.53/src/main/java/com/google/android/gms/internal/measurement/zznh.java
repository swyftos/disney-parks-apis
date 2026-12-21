package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zznh implements zzdj<zzng> {
    private static zznh zza = new zznh();
    private final zzdj<zzng> zzb;

    public static boolean zzb() {
        return ((zzng) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzng) zza.zza()).zzb();
    }

    private zznh(zzdj<zzng> zzdjVar) {
        this.zzb = zzdm.zza((zzdj) zzdjVar);
    }

    public zznh() {
        this(zzdm.zza(new zznj()));
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final /* synthetic */ zzng zza() {
        return this.zzb.zza();
    }
}
