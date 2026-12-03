package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1363i3 implements Runnable {
    final /* synthetic */ zzcf a;
    final /* synthetic */ C1423v b;
    final /* synthetic */ String c;
    final /* synthetic */ AppMeasurementDynamiteService d;

    RunnableC1363i3(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, C1423v c1423v, String str) {
        this.d = appMeasurementDynamiteService;
        this.a = zzcfVar;
        this.b = c1423v;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.f.L().p(this.a, this.b, this.c);
    }
}
