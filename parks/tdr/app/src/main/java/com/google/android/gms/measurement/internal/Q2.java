package com.google.android.gms.measurement.internal;

import T4.C0755b;
import com.google.android.gms.internal.measurement.n6;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Q2 implements Runnable {
    final /* synthetic */ C0755b a;
    final /* synthetic */ int b;
    final /* synthetic */ long c;
    final /* synthetic */ boolean d;
    final /* synthetic */ C0755b e;
    final /* synthetic */ U2 f;

    Q2(U2 u2, C0755b c0755b, int i, long j, boolean z, C0755b c0755b2) {
        this.f = u2;
        this.a = c0755b;
        this.b = i;
        this.c = j;
        this.d = z;
        this.e = c0755b2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.J(this.a);
        U2.c0(this.f, this.a, this.b, this.c, false, this.d);
        n6.b();
        if (this.f.a.z().B(null, C1366j1.B0)) {
            U2.b0(this.f, this.a, this.e);
        }
    }
}
