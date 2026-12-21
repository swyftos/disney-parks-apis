package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class O2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Boolean f29677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ U2 f29678b;

    O2(U2 u10, Boolean bool) {
        this.f29678b = u10;
        this.f29677a = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29678b.O(this.f29677a, true);
    }
}
