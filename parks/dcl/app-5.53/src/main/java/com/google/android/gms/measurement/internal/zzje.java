package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzje implements Runnable {
    private final /* synthetic */ AtomicReference zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ zzn zze;
    private final /* synthetic */ zzir zzf;

    zzje(zzir zzirVar, AtomicReference atomicReference, String str, String str2, String str3, zzn zznVar) {
        this.zzf = zzirVar;
        this.zza = atomicReference;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza) {
            try {
                try {
                    zzem zzemVar = this.zzf.zzb;
                    if (zzemVar == null) {
                        this.zzf.zzr().zzf().zza("(legacy) Failed to get conditional properties; not connected to service", zzeu.zza(this.zzb), this.zzc, this.zzd);
                        this.zza.set(Collections.EMPTY_LIST);
                        this.zza.notify();
                    } else {
                        if (TextUtils.isEmpty(this.zzb)) {
                            this.zza.set(zzemVar.zza(this.zzc, this.zzd, this.zze));
                        } else {
                            this.zza.set(zzemVar.zza(this.zzb, this.zzc, this.zzd));
                        }
                        this.zzf.zzak();
                        this.zza.notify();
                    }
                } catch (RemoteException e) {
                    this.zzf.zzr().zzf().zza("(legacy) Failed to get conditional properties; remote exception", zzeu.zza(this.zzb), this.zzc, e);
                    this.zza.set(Collections.EMPTY_LIST);
                    this.zza.notify();
                }
            } catch (Throwable th) {
                this.zza.notify();
                throw th;
            }
        }
    }
}
