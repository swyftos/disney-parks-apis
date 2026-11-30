package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzgg implements Runnable {
    private final /* synthetic */ zzn zza;
    private final /* synthetic */ zzge zzb;

    zzgg(zzge zzgeVar, zzn zznVar) {
        this.zzb = zzgeVar;
        this.zza = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzo();
        zzkk zzkkVar = this.zzb.zza;
        zzn zznVar = this.zza;
        zzkkVar.zzq().zzd();
        zzkkVar.zzk();
        Preconditions.checkNotEmpty(zznVar.zza);
        zzkkVar.zzc(zznVar);
    }
}
