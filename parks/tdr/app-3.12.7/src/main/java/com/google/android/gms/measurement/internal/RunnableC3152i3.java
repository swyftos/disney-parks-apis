package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3152i3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzcf f29979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C3212v f29980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f29981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f29982d;

    RunnableC3152i3(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, C3212v c3212v, String str) {
        this.f29982d = appMeasurementDynamiteService;
        this.f29979a = zzcfVar;
        this.f29980b = c3212v;
        this.f29981c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29982d.f29492f.L().p(this.f29979a, this.f29980b, this.f29981c);
    }
}
