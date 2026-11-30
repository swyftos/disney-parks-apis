package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w90 implements hc {
    public final bd4 a;

    public w90(final m53 m53Var, a5 a5Var, gs5 gs5Var, r8 r8Var) {
        vc0.j(gs5Var, "responseTransformer");
        vc0.j(r8Var, "clock");
        ae2 ae2VarN = wj3.k(new Callable() { // from class: com.snap.camerakit.internal.v90
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return w90.c(m53Var);
            }
        }).A(new rz(this)).n(gs5Var.a());
        vc0.i(ae2VarN, "blockingStub.flatMapPubl…le(RetryPolicy.Infinite))");
        bi biVar = bi.a;
        this.a = new rq0(new vj5(ae2VarN.H(biVar).z(biVar).s(a5Var.j))).r0().A0();
    }

    public static final rv4 c(m53 m53Var) {
        vc0.j(m53Var, "$channel");
        return new rv4(m53Var, v41.j.b(w14.c, g63.BLOCKING), 0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return this.a;
    }
}
