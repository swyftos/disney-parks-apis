package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class D3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ F3 f29541a;

    D3(F3 f10) {
        this.f29541a = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g10 = this.f29541a.f29572c;
        Context contextF = g10.f30193a.f();
        this.f29541a.f29572c.f30193a.d();
        G3.M(g10, new ComponentName(contextF, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
