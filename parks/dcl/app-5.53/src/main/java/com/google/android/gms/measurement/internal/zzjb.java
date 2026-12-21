package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzjb implements Runnable {
    private final /* synthetic */ zzao zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzw zzc;
    private final /* synthetic */ zzir zzd;

    zzjb(zzir zzirVar, zzao zzaoVar, String str, com.google.android.gms.internal.measurement.zzw zzwVar) {
        this.zzd = zzirVar;
        this.zza = zzaoVar;
        this.zzb = str;
        this.zzc = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                zzem zzemVar = this.zzd.zzb;
                if (zzemVar == null) {
                    this.zzd.zzr().zzf().zza("Discarding data. Failed to send event to service to bundle");
                    this.zzd.zzp().zza(this.zzc, (byte[]) null);
                } else {
                    byte[] bArrZza = zzemVar.zza(this.zza, this.zzb);
                    this.zzd.zzak();
                    this.zzd.zzp().zza(this.zzc, bArrZza);
                }
            } catch (RemoteException e) {
                this.zzd.zzr().zzf().zza("Failed to send event to the service to bundle", e);
                this.zzd.zzp().zza(this.zzc, (byte[]) null);
            }
        } catch (Throwable th) {
            this.zzd.zzp().zza(this.zzc, (byte[]) null);
            throw th;
        }
    }
}
