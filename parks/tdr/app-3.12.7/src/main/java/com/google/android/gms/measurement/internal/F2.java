package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class F2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f29566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f29567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f29568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ U2 f29569d;

    F2(U2 u10, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f29569d = u10;
        this.f29566a = atomicReference;
        this.f29567b = str2;
        this.f29568c = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29569d.f30193a.L().U(this.f29566a, null, this.f29567b, this.f29568c);
    }
}
