package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3112b3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Z2 f29880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Z2 f29881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f29882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f29883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C3142g3 f29884e;

    RunnableC3112b3(C3142g3 c3142g3, Z2 z10, Z2 z11, long j10, boolean z12) {
        this.f29884e = c3142g3;
        this.f29880a = z10;
        this.f29881b = z11;
        this.f29882c = j10;
        this.f29883d = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29884e.p(this.f29880a, this.f29881b, this.f29882c, this.f29883d, null);
    }
}
