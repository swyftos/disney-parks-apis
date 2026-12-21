package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzjj implements Runnable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ boolean zzc;
    private final /* synthetic */ zzn zzd;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzw zze;
    private final /* synthetic */ zzir zzf;

    zzjj(zzir zzirVar, String str, String str2, boolean z, zzn zznVar, com.google.android.gms.internal.measurement.zzw zzwVar) {
        this.zzf = zzirVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = z;
        this.zzd = zznVar;
        this.zze = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        try {
            try {
                zzem zzemVar = this.zzf.zzb;
                if (zzemVar == null) {
                    this.zzf.zzr().zzf().zza("Failed to get user properties; not connected to service", this.zza, this.zzb);
                    this.zzf.zzp().zza(this.zze, bundle);
                } else {
                    Bundle bundleZza = zzkr.zza(zzemVar.zza(this.zza, this.zzb, this.zzc, this.zzd));
                    this.zzf.zzak();
                    this.zzf.zzp().zza(this.zze, bundleZza);
                }
            } catch (RemoteException e) {
                this.zzf.zzr().zzf().zza("Failed to get user properties; remote exception", this.zza, e);
                this.zzf.zzp().zza(this.zze, bundle);
            }
        } catch (Throwable th) {
            this.zzf.zzp().zza(this.zze, bundle);
            throw th;
        }
    }
}
