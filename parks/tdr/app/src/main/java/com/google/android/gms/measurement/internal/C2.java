package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C2 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ U2 b;

    C2(U2 u2, long j) {
        this.b = u2;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.z(this.a, true);
        this.b.a.L().S(new AtomicReference());
    }
}
