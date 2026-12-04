package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class i4 implements Runnable {
    final /* synthetic */ w4 a;
    final /* synthetic */ AppMeasurementDynamiteService b;

    i4(AppMeasurementDynamiteService appMeasurementDynamiteService, w4 w4Var) {
        this.b = appMeasurementDynamiteService;
        this.a = w4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.I().H(this.a);
    }
}
