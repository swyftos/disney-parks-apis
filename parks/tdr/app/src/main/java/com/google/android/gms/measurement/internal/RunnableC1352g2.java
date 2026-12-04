package com.google.android.gms.measurement.internal;

import T4.C0755b;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1352g2 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ zzgw b;

    RunnableC1352g2(zzgw zzgwVar, y4 y4Var) {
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
        C0755b c0755bB = C0755b.b(y4Var.v);
        C0755b c0755bV = m4Var.V(y4Var.a);
        m4Var.b().v().c("Setting consent, package, consent", y4Var.a, c0755bB);
        m4Var.A(y4Var.a, c0755bB);
        if (c0755bB.k(c0755bV)) {
            m4Var.v(y4Var);
        }
    }
}
