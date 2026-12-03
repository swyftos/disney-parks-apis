package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1427v3 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ boolean b;
    final /* synthetic */ C1423v c;
    final /* synthetic */ String d;
    final /* synthetic */ G3 e;

    RunnableC1427v3(G3 g3, boolean z, y4 y4Var, boolean z2, C1423v c1423v, String str) {
        this.e = g3;
        this.a = y4Var;
        this.b = z2;
        this.c = c1423v;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g3 = this.e;
        zzek zzekVar = g3.d;
        if (zzekVar == null) {
            g3.a.b().r().a("Discarding data. Failed to send event to service");
            return;
        }
        C0819m.l(this.a);
        this.e.r(zzekVar, this.b ? null : this.c, this.a);
        this.e.E();
    }
}
