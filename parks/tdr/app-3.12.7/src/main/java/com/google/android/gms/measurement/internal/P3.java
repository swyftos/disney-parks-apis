package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class P3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f29692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ W3 f29693b;

    P3(W3 w10, long j10) {
        this.f29693b = w10;
        this.f29692a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W3.q(this.f29693b, this.f29692a);
    }
}
