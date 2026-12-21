package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class i4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w4 f29983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f29984b;

    i4(AppMeasurementDynamiteService appMeasurementDynamiteService, w4 w4Var) {
        this.f29984b = appMeasurementDynamiteService;
        this.f29983a = w4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29984b.f29492f.I().H(this.f29983a);
    }
}
