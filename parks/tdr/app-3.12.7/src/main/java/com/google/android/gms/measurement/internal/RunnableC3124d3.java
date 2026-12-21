package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3124d3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f29909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C3142g3 f29910b;

    RunnableC3124d3(C3142g3 c3142g3, long j10) {
        this.f29910b = c3142g3;
        this.f29909a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29910b.f30193a.y().n(this.f29909a);
        this.f29910b.f29934e = null;
    }
}
