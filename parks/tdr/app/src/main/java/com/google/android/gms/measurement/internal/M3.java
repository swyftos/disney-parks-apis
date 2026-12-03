package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class M3 implements Runnable {
    final /* synthetic */ m4 a;
    final /* synthetic */ Runnable b;

    M3(N3 n3, m4 m4Var, Runnable runnable) {
        this.a = m4Var;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.e();
        this.a.l0(this.b);
        this.a.C();
    }
}
