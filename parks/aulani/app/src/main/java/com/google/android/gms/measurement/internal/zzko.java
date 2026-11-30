package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzko implements Callable<String> {
    private final /* synthetic */ zzn zza;
    private final /* synthetic */ zzkk zzb;

    zzko(zzkk zzkkVar, zzn zznVar) {
        this.zzb = zzkkVar;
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
