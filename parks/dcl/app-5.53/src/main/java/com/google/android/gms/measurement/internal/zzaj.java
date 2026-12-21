package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzaj implements Runnable {
    private final /* synthetic */ zzgu zza;
    private final /* synthetic */ zzag zzb;

    zzaj(zzag zzagVar, zzgu zzguVar) {
        this.zzb = zzagVar;
        this.zza = zzguVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzu();
        if (zzx.zza()) {
            this.zza.zzq().zza(this);
            return;
        }
        boolean zZzb = this.zzb.zzb();
        zzag.zza(this.zzb, 0L);
        if (zZzb) {
            this.zzb.zza();
        }
    }
}
