package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzfi implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzfj zzb;

    zzfi(zzfj zzfjVar, boolean z) {
        this.zzb = zzfjVar;
        this.zza = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zza(this.zza);
    }
}
