package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1445z1 implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ A1 b;

    RunnableC1445z1(A1 a1, boolean z) {
        this.b = a1;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.o(this.a);
    }
}
