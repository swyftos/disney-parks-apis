package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x81 implements pq2 {
    public final /* synthetic */ cj1 a;

    public x81(cj1 cj1Var) {
        this.a = cj1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        st1 st1Var = (st1) obj;
        vc0.j(st1Var, "request");
        rq0 rq0Var = new rq0(this.a.a);
        Boolean bool = Boolean.FALSE;
        xa5 xa5VarC = new ga1(rq0Var, bool).C(new az0(st1Var));
        cj1 cj1Var = this.a;
        return cj1Var.b.l(500L, TimeUnit.MILLISECONDS, cj1Var.d.g).w(bool).f(new zo0(this.a, st1Var, xa5VarC));
    }
}
