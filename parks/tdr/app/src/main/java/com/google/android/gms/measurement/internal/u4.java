package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class u4 implements Runnable {
    final /* synthetic */ zzcf a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ AppMeasurementDynamiteService d;

    u4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2) {
        this.d = appMeasurementDynamiteService;
        this.a = zzcfVar;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.f.L().T(this.a, this.b, this.c);
    }
}
