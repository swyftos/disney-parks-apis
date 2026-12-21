package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class V1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C3205t2 f29775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ W1 f29776b;

    V1(W1 w10, C3205t2 c3205t2) {
        this.f29776b = w10;
        this.f29775a = c3205t2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W1.e(this.f29776b, this.f29775a);
        this.f29776b.m(this.f29775a.f30313g);
    }
}
