package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private R3 f29733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ W3 f29734b;

    S3(W3 w10) {
        this.f29734b = w10;
    }

    final void a(long j10) {
        this.f29733a = new R3(this, this.f29734b.f30193a.c().a(), j10);
        this.f29734b.f29823c.postDelayed(this.f29733a, 2000L);
    }

    final void b() {
        this.f29734b.h();
        R3 r10 = this.f29733a;
        if (r10 != null) {
            this.f29734b.f29823c.removeCallbacks(r10);
        }
        this.f29734b.f30193a.F().f29592q.a(false);
    }
}
