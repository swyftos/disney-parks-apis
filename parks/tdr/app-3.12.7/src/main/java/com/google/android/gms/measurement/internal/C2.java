package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f29524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ U2 f29525b;

    C2(U2 u10, long j10) {
        this.f29525b = u10;
        this.f29524a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29525b.z(this.f29524a, true);
        this.f29525b.f30193a.L().S(new AtomicReference());
    }
}
