package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzix implements Runnable {
    private final /* synthetic */ zzn zza;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzw zzb;
    private final /* synthetic */ zzir zzc;

    zzix(zzir zzirVar, zzn zznVar, com.google.android.gms.internal.measurement.zzw zzwVar) {
        this.zzc = zzirVar;
        this.zza = zznVar;
        this.zzb = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                zzem zzemVar = this.zzc.zzb;
                if (zzemVar == null) {
                    this.zzc.zzr().zzf().zza("Failed to get app instance id");
                    this.zzc.zzp().zza(this.zzb, (String) null);
                    return;
                }
                String strZzc = zzemVar.zzc(this.zza);
                if (strZzc != null) {
                    this.zzc.zzf().zza(strZzc);
                    this.zzc.zzs().zzj.zza(strZzc);
                }
                this.zzc.zzak();
                this.zzc.zzp().zza(this.zzb, strZzc);
            } catch (RemoteException e) {
                this.zzc.zzr().zzf().zza("Failed to get app instance id", e);
                this.zzc.zzp().zza(this.zzb, (String) null);
            }
        } catch (Throwable th) {
            this.zzc.zzp().zza(this.zzb, (String) null);
            throw th;
        }
    }
}
