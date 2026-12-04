package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1341e3 implements Runnable {
    final /* synthetic */ Z2 a;
    final /* synthetic */ long b;
    final /* synthetic */ C1353g3 c;

    RunnableC1341e3(C1353g3 c1353g3, Z2 z2, long j) {
        this.c = c1353g3;
        this.a = z2;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.q(this.a, false, this.b);
        C1353g3 c1353g3 = this.c;
        c1353g3.e = null;
        c1353g3.a.L().u(null);
    }
}
