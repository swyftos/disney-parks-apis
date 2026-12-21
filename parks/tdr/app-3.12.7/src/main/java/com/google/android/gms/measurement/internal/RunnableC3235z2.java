package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3235z2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f30420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ U2 f30421b;

    RunnableC3235z2(U2 u10, long j10) {
        this.f30421b = u10;
        this.f30420a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f30421b.f30193a.F().f29586k.b(this.f30420a);
        this.f30421b.f30193a.b().q().b("Session timeout duration set", Long.valueOf(this.f30420a));
    }
}
