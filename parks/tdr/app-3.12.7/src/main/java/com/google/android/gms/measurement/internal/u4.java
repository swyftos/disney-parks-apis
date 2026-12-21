package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class u4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzcf f30331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f30332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f30333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f30334d;

    u4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2) {
        this.f30334d = appMeasurementDynamiteService;
        this.f30331a = zzcfVar;
        this.f30332b = str;
        this.f30333c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f30334d.f29492f.L().T(this.f30331a, this.f30332b, this.f30333c);
    }
}
