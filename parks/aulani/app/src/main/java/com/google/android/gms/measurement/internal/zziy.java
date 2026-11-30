package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zziy implements Runnable {
    private final /* synthetic */ zzn zza;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzw zzb;
    private final /* synthetic */ zzis zzc;

    zziy(zzis zzisVar, zzn zznVar, com.google.android.gms.internal.measurement.zzw zzwVar) {
        this.zzc = zzisVar;
        this.zza = zznVar;
        this.zzb = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                zzer zzerVar = this.zzc.zzb;
                if (zzerVar == null) {
                    this.zzc.zzr().zzf().zza("Failed to get app instance id");
                    this.zzc.zzp().zza(this.zzb, (String) null);
                    return;
                }
                String strZzc = zzerVar.zzc(this.zza);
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
