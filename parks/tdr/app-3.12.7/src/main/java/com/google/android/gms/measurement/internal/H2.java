package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class H2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f29613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f29614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f29615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f29616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ U2 f29617e;

    H2(U2 u10, AtomicReference atomicReference, String str, String str2, String str3, boolean z10) {
        this.f29617e = u10;
        this.f29613a = atomicReference;
        this.f29614b = str2;
        this.f29615c = str3;
        this.f29616d = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29617e.f30193a.L().W(this.f29613a, null, this.f29614b, this.f29615c, this.f29616d);
    }
}
