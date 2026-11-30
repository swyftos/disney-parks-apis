package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzkn implements Runnable {
    private final /* synthetic */ zzkq zza;
    private final /* synthetic */ zzkk zzb;

    zzkn(zzkk zzkkVar, zzkq zzkqVar) {
        this.zzb = zzkkVar;
        this.zza = zzkqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza(this.zza);
        this.zzb.zza();
    }
}
