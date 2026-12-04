package com.google.android.gms.measurement.internal;

import T4.C0755b;
import com.google.android.gms.internal.measurement.n6;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class P2 implements Runnable {
    final /* synthetic */ C0755b a;
    final /* synthetic */ long b;
    final /* synthetic */ int c;
    final /* synthetic */ long d;
    final /* synthetic */ boolean e;
    final /* synthetic */ C0755b f;
    final /* synthetic */ U2 g;

    P2(U2 u2, C0755b c0755b, long j, int i, long j2, boolean z, C0755b c0755b2) {
        this.g = u2;
        this.a = c0755b;
        this.b = j;
        this.c = i;
        this.d = j2;
        this.e = z;
        this.f = c0755b2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.J(this.a);
        this.g.z(this.b, false);
        U2.c0(this.g, this.a, this.c, this.d, true, this.e);
        n6.b();
        if (this.g.a.z().B(null, C1366j1.B0)) {
            U2.b0(this.g, this.a, this.f);
        }
    }
}
