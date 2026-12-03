package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1323b3 implements Runnable {
    final /* synthetic */ Z2 a;
    final /* synthetic */ Z2 b;
    final /* synthetic */ long c;
    final /* synthetic */ boolean d;
    final /* synthetic */ C1353g3 e;

    RunnableC1323b3(C1353g3 c1353g3, Z2 z2, Z2 z3, long j, boolean z) {
        this.e = c1353g3;
        this.a = z2;
        this.b = z3;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.p(this.a, this.b, this.c, this.d, null);
    }
}
