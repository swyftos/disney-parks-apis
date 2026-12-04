package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class v4 implements Runnable {
    final /* synthetic */ zzcf a;
    final /* synthetic */ AppMeasurementDynamiteService b;

    v4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar) {
        this.b = appMeasurementDynamiteService;
        this.a = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.N().D(this.a, this.b.f.n());
    }
}
