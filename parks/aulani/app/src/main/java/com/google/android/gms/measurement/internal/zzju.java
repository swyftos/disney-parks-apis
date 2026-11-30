package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzju implements Runnable {
    private final /* synthetic */ zzkk zza;
    private final /* synthetic */ Runnable zzb;

    zzju(zzjt zzjtVar, zzkk zzkkVar, Runnable runnable) {
        this.zza = zzkkVar;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzo();
        this.zza.zza(this.zzb);
        this.zza.zzl();
    }
}
