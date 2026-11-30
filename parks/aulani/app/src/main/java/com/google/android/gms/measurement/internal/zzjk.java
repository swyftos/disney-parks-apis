package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzjk implements Runnable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ boolean zzc;
    private final /* synthetic */ zzn zzd;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzw zze;
    private final /* synthetic */ zzis zzf;

    zzjk(zzis zzisVar, String str, String str2, boolean z, zzn zznVar, com.google.android.gms.internal.measurement.zzw zzwVar) {
        this.zzf = zzisVar;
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
                zzer zzerVar = this.zzf.zzb;
                if (zzerVar == null) {
                    this.zzf.zzr().zzf().zza("Failed to get user properties; not connected to service", this.zza, this.zzb);
                    this.zzf.zzp().zza(this.zze, bundle);
                } else {
                    Bundle bundleZza = zzkw.zza(zzerVar.zza(this.zza, this.zzb, this.zzc, this.zzd));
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
