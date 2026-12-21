package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzkm implements Callable<String> {
    private final /* synthetic */ zzn zza;
    private final /* synthetic */ zzkj zzb;

    zzkm(zzkj zzkjVar, zzn zznVar) {
        this.zzb = zzkjVar;
        this.zza = zznVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        zzf zzfVarZzc = this.zzb.zzc(this.zza);
        if (zzfVarZzc == null) {
            this.zzb.zzr().zzi().zza("App info was null when attempting to get app instance id");
            return null;
        }
        return zzfVarZzc.zzd();
    }
}
