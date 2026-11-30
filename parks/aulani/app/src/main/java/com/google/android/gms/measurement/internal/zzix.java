package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzix implements Runnable {
    private final /* synthetic */ AtomicReference zza;
    private final /* synthetic */ zzn zzb;
    private final /* synthetic */ boolean zzc;
    private final /* synthetic */ zzis zzd;

    zzix(zzis zzisVar, AtomicReference atomicReference, zzn zznVar, boolean z) {
        this.zzd = zzisVar;
        this.zza = atomicReference;
        this.zzb = zznVar;
        this.zzc = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza) {
            try {
                try {
                    zzer zzerVar = this.zzd.zzb;
                    if (zzerVar == null) {
                        this.zzd.zzr().zzf().zza("Failed to get all user properties; not connected to service");
                        this.zza.notify();
                    } else {
                        this.zza.set(zzerVar.zza(this.zzb, this.zzc));
                        this.zzd.zzak();
                        this.zza.notify();
                    }
                } catch (RemoteException e) {
                    this.zzd.zzr().zzf().zza("Failed to get all user properties; remote exception", e);
                    this.zza.notify();
                }
            } catch (Throwable th) {
                this.zza.notify();
                throw th;
            }
        }
    }
}
