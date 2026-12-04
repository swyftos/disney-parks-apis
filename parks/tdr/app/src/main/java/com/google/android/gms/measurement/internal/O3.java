package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class O3 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ W3 b;

    O3(W3 w3, long j) {
        this.b = w3;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W3.r(this.b, this.a);
    }
}
