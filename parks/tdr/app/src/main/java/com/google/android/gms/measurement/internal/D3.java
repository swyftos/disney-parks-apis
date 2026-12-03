package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class D3 implements Runnable {
    final /* synthetic */ F3 a;

    D3(F3 f3) {
        this.a = f3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g3 = this.a.c;
        Context contextF = g3.a.f();
        this.a.c.a.d();
        G3.M(g3, new ComponentName(contextF, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
