package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3103a0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f29856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ B0 f29857b;

    RunnableC3103a0(B0 b10, long j10) {
        this.f29857b = b10;
        this.f29856a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29857b.q(this.f29856a);
    }
}
