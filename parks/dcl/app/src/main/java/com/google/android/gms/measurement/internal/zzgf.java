package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzgf implements Runnable {
    private final /* synthetic */ zzn zza;
    private final /* synthetic */ zzgd zzb;

    zzgf(zzgd zzgdVar, zzn zznVar) {
        this.zzb = zzgdVar;
        this.zza = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzo();
        zzkj zzkjVar = this.zzb.zza;
        zzn zznVar = this.zza;
        zzkjVar.zzq().zzd();
        zzkjVar.zzk();
        Preconditions.checkNotEmpty(zznVar.zza);
        zzkjVar.zzc(zznVar);
    }
}
