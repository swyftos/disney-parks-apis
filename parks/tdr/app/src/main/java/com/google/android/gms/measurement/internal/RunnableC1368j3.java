package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1368j3 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ boolean b;
    final /* synthetic */ p4 c;
    final /* synthetic */ G3 d;

    RunnableC1368j3(G3 g3, y4 y4Var, boolean z, p4 p4Var) {
        this.d = g3;
        this.a = y4Var;
        this.b = z;
        this.c = p4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g3 = this.d;
        zzek zzekVar = g3.d;
        if (zzekVar == null) {
            g3.a.b().r().a("Discarding data. Failed to set user property");
            return;
        }
        C0819m.l(this.a);
        this.d.r(zzekVar, this.b ? null : this.c, this.a);
        this.d.E();
    }
}
