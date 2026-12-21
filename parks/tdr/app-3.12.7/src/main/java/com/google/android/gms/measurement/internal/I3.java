package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class I3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzcf f29626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f29627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f29628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f29629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f29630e;

    I3(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2, boolean z10) {
        this.f29630e = appMeasurementDynamiteService;
        this.f29626a = zzcfVar;
        this.f29627b = str;
        this.f29628c = str2;
        this.f29629d = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29630e.f29492f.L().V(this.f29626a, this.f29627b, this.f29628c, this.f29629d);
    }
}
