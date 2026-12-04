package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1314a0 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ B0 b;

    RunnableC1314a0(B0 b0, long j) {
        this.b = b0;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.q(this.a);
    }
}
