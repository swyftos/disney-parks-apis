package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzjq implements Runnable {
    private final /* synthetic */ zzjn zza;

    zzjq(zzjn zzjnVar) {
        this.zza = zzjnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzis.zza(this.zza.zza, (zzer) null);
        this.zza.zza.zzan();
    }
}
