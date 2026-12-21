package com.google.android.gms.measurement.internal;

import S4.C1796b;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3141g2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y4 f29930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzgw f29931b;

    RunnableC3141g2(zzgw zzgwVar, y4 y4Var) {
        this.f29931b = zzgwVar;
        this.f29930a = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29931b.f30428f.e();
        m4 m4Var = this.f29931b.f30428f;
        y4 y4Var = this.f29930a;
        m4Var.a().h();
        m4Var.g();
        C2608m.f(y4Var.f30392a);
        C1796b c1796bB = C1796b.b(y4Var.f30413v);
        C1796b c1796bV = m4Var.V(y4Var.f30392a);
        m4Var.b().v().c("Setting consent, package, consent", y4Var.f30392a, c1796bB);
        m4Var.A(y4Var.f30392a, c1796bB);
        if (c1796bB.k(c1796bV)) {
            m4Var.v(y4Var);
        }
    }
}
