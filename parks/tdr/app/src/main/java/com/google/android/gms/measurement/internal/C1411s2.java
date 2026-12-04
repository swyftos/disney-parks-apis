package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1411s2 implements T4.e {
    final /* synthetic */ W1 a;

    C1411s2(C1416t2 c1416t2, W1 w1) {
        this.a = w1;
    }

    @Override // T4.e
    public final boolean zza() {
        return this.a.q() && Log.isLoggable(this.a.b().C(), 3);
    }
}
