package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzjh implements Runnable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzn zzc;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzw zzd;
    private final /* synthetic */ zzir zze;

    zzjh(zzir zzirVar, String str, String str2, zzn zznVar, com.google.android.gms.internal.measurement.zzw zzwVar) {
        this.zze = zzirVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = zznVar;
        this.zzd = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            try {
                zzem zzemVar = this.zze.zzb;
                if (zzemVar == null) {
                    this.zze.zzr().zzf().zza("Failed to get conditional properties; not connected to service", this.zza, this.zzb);
                    this.zze.zzp().zza(this.zzd, arrayList);
                } else {
                    ArrayList<Bundle> arrayListZzb = zzkr.zzb(zzemVar.zza(this.zza, this.zzb, this.zzc));
                    this.zze.zzak();
                    this.zze.zzp().zza(this.zzd, arrayListZzb);
                }
            } catch (RemoteException e) {
                this.zze.zzr().zzf().zza("Failed to get conditional properties; remote exception", this.zza, this.zzb, e);
                this.zze.zzp().zza(this.zzd, arrayList);
            }
        } catch (Throwable th) {
            this.zze.zzp().zza(this.zzd, arrayList);
            throw th;
        }
    }
}
