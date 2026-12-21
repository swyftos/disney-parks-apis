package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3227y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f30382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f30383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ B0 f30384c;

    RunnableC3227y(B0 b10, String str, long j10) {
        this.f30384c = b10;
        this.f30382a = str;
        this.f30383b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B0.j(this.f30384c, this.f30382a, this.f30383b);
    }
}
