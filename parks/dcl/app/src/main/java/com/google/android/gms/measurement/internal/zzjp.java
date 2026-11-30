package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzjp implements Runnable {
    private final /* synthetic */ zzji zza;

    zzjp(zzji zzjiVar) {
        this.zza = zzjiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzir.zza(this.zza.zza, (zzem) null);
        this.zza.zza.zzan();
    }
}
