package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tn implements pq2 {
    public final /* synthetic */ tb0 a;
    public final /* synthetic */ qy2 b;
    public final /* synthetic */ fn1 c;

    public tn(tb0 tb0Var, qy2 qy2Var, fn1 fn1Var) {
        this.a = tb0Var;
        this.b = qy2Var;
        this.c = fn1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        pq4 pq4Var = (pq4) obj;
        vc0.j(pq4Var, "status");
        if (this.a == null) {
            return u40.a;
        }
        if (pq4Var instanceof q44) {
            wj3 wj3VarB = this.b.h().a().b(this.a, pf2.b, tp2.b);
            wj3VarB.getClass();
            return new gj1(wj3VarB);
        }
        if (pq4Var.equals(qg4.a)) {
            return wj3.n(TimeUnit.MILLISECONDS, this.c.e.g).u(new nd(this.b, this.a));
        }
        if (pq4Var.equals(nt3.a)) {
            return u40.a;
        }
        throw new vh3();
    }
}
