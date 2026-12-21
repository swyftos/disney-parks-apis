package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class L2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzcf f29655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f29656b;

    L2(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar) {
        this.f29656b = appMeasurementDynamiteService;
        this.f29655a = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29656b.f29492f.L().R(this.f29655a);
    }
}
