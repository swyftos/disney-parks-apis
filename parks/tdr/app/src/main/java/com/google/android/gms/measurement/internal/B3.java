package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class B3 implements Runnable {
    final /* synthetic */ ComponentName a;
    final /* synthetic */ F3 b;

    B3(F3 f3, ComponentName componentName) {
        this.b = f3;
        this.a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3.M(this.b.c, this.a);
    }
}
