package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3130e3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Z2 f29917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f29918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C3142g3 f29919c;

    RunnableC3130e3(C3142g3 c3142g3, Z2 z10, long j10) {
        this.f29919c = c3142g3;
        this.f29917a = z10;
        this.f29918b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29919c.q(this.f29917a, false, this.f29918b);
        C3142g3 c3142g3 = this.f29919c;
        c3142g3.f29934e = null;
        c3142g3.f30193a.L().u(null);
    }
}
