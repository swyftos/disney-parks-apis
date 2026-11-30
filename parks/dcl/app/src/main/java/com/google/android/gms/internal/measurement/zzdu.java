package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzdu extends zzdp {
    zzdu() {
    }

    @Override // com.google.android.gms.internal.measurement.zzdp
    public final void zza(Throwable th, Throwable th2) {
        th.addSuppressed(th2);
    }
}
