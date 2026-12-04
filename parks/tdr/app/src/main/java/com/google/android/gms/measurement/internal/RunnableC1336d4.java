package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1336d4 implements Runnable {
    final /* synthetic */ n4 a;
    final /* synthetic */ m4 b;

    RunnableC1336d4(m4 m4Var, n4 n4Var) {
        this.b = m4Var;
        this.a = n4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m4.k0(this.b, this.a);
        this.b.x();
    }
}
