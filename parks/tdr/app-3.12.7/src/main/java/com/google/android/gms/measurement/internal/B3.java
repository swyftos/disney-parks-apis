package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class B3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ComponentName f29508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ F3 f29509b;

    B3(F3 f10, ComponentName componentName) {
        this.f29509b = f10;
        this.f29508a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3.M(this.f29509b.f29572c, this.f29508a);
    }
}
