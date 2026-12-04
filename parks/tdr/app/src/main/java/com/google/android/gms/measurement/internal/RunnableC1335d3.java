package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1335d3 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ C1353g3 b;

    RunnableC1335d3(C1353g3 c1353g3, long j) {
        this.b = c1353g3;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.y().n(this.a);
        this.b.e = null;
    }
}
