package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzji implements Runnable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzn zzc;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzw zzd;
    private final /* synthetic */ zzis zze;

    zzji(zzis zzisVar, String str, String str2, zzn zznVar, com.google.android.gms.internal.measurement.zzw zzwVar) {
        this.zze = zzisVar;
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
                zzer zzerVar = this.zze.zzb;
                if (zzerVar == null) {
                    this.zze.zzr().zzf().zza("Failed to get conditional properties; not connected to service", this.zza, this.zzb);
                    this.zze.zzp().zza(this.zzd, arrayList);
                } else {
                    ArrayList<Bundle> arrayListZzb = zzkw.zzb(zzerVar.zza(this.zza, this.zzb, this.zzc));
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
