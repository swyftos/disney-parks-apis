package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1317a3 implements Runnable {
    final /* synthetic */ Bundle a;
    final /* synthetic */ Z2 b;
    final /* synthetic */ Z2 c;
    final /* synthetic */ long d;
    final /* synthetic */ C1353g3 e;

    RunnableC1317a3(C1353g3 c1353g3, Bundle bundle, Z2 z2, Z2 z3, long j) {
        this.e = c1353g3;
        this.a = bundle;
        this.b = z2;
        this.c = z3;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1353g3.x(this.e, this.a, this.b, this.c, this.d);
    }
}
