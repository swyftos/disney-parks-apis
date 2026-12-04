package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class V1 implements Runnable {
    final /* synthetic */ C1416t2 a;
    final /* synthetic */ W1 b;

    V1(W1 w1, C1416t2 c1416t2) {
        this.b = w1;
        this.a = c1416t2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W1.e(this.b, this.a);
        this.b.m(this.a.g);
    }
}
