package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3106a3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f29863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Z2 f29864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Z2 f29865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f29866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C3142g3 f29867e;

    RunnableC3106a3(C3142g3 c3142g3, Bundle bundle, Z2 z10, Z2 z11, long j10) {
        this.f29867e = c3142g3;
        this.f29863a = bundle;
        this.f29864b = z10;
        this.f29865c = z11;
        this.f29866d = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3142g3.x(this.f29867e, this.f29863a, this.f29864b, this.f29865c, this.f29866d);
    }
}
