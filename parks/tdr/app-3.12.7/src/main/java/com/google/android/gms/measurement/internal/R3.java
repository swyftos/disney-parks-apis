package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class R3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f29719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f29720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ S3 f29721c;

    R3(S3 s10, long j10, long j11) {
        this.f29721c = s10;
        this.f29719a = j10;
        this.f29720b = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29721c.f29734b.f30193a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.Q3
            @Override // java.lang.Runnable
            public final void run() {
                R3 r10 = this.f29713a;
                S3 s10 = r10.f29721c;
                long j10 = r10.f29719a;
                long j11 = r10.f29720b;
                s10.f29734b.h();
                s10.f29734b.f30193a.b().q().a("Application going to the background");
                s10.f29734b.f30193a.F().f29592q.a(true);
                Bundle bundle = new Bundle();
                if (!s10.f29734b.f30193a.z().D()) {
                    s10.f29734b.f29825e.b(j11);
                    s10.f29734b.f29825e.d(false, false, j11);
                }
                s10.f29734b.f30193a.I().v("auto", "_ab", j10, bundle);
            }
        });
    }
}
