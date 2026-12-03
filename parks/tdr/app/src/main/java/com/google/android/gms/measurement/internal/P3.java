package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class P3 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ W3 b;

    P3(W3 w3, long j) {
        this.b = w3;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W3.q(this.b, this.a);
    }
}
