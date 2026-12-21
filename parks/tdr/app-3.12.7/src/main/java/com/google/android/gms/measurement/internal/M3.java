package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class M3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m4 f29666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f29667b;

    M3(N3 n10, m4 m4Var, Runnable runnable) {
        this.f29666a = m4Var;
        this.f29667b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29666a.e();
        this.f29666a.l0(this.f29667b);
        this.f29666a.C();
    }
}
