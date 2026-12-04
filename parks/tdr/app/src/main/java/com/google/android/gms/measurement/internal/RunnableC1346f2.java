package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1346f2 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ zzgw b;

    RunnableC1346f2(zzgw zzgwVar, y4 y4Var) {
        this.b = zzgwVar;
        this.a = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.e();
        m4 m4Var = this.b.f;
        y4 y4Var = this.a;
        m4Var.a().h();
        m4Var.g();
        C0819m.f(y4Var.a);
        m4Var.S(y4Var);
    }
}
