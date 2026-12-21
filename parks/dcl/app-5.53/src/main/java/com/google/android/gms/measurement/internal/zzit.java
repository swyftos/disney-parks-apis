package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzit implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzkq zzb;
    private final /* synthetic */ zzn zzc;
    private final /* synthetic */ zzir zzd;

    zzit(zzir zzirVar, boolean z, zzkq zzkqVar, zzn zznVar) {
        this.zzd = zzirVar;
        this.zza = z;
        this.zzb = zzkqVar;
        this.zzc = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzem zzemVar = this.zzd.zzb;
        if (zzemVar == null) {
            this.zzd.zzr().zzf().zza("Discarding data. Failed to set user property");
        } else {
            this.zzd.zza(zzemVar, this.zza ? null : this.zzb, this.zzc);
            this.zzd.zzak();
        }
    }
}
