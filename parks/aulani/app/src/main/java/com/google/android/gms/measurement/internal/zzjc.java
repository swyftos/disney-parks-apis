package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzjc implements Runnable {
    private final /* synthetic */ zzao zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzw zzc;
    private final /* synthetic */ zzis zzd;

    zzjc(zzis zzisVar, zzao zzaoVar, String str, com.google.android.gms.internal.measurement.zzw zzwVar) {
        this.zzd = zzisVar;
        this.zza = zzaoVar;
        this.zzb = str;
        this.zzc = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                zzer zzerVar = this.zzd.zzb;
                if (zzerVar == null) {
                    this.zzd.zzr().zzf().zza("Discarding data. Failed to send event to service to bundle");
                    this.zzd.zzp().zza(this.zzc, (byte[]) null);
                } else {
                    byte[] bArrZza = zzerVar.zza(this.zza, this.zzb);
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
