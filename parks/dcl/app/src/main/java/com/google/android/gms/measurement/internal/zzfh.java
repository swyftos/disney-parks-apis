package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzfh implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzfe zzb;

    zzfh(zzfe zzfeVar, boolean z) {
        this.zzb = zzfeVar;
        this.zza = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zza(this.zza);
    }
}
