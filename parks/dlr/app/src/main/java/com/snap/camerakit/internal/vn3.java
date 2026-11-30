package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vn3 extends cu {
    public final y22 b;

    public vn3(wj0 wj0Var, y22 y22Var) {
        super(wj0Var);
        this.b = y22Var;
    }

    @Override // com.snap.camerakit.internal.wj0
    public final void l(k41 k41Var) {
        x23 x23Var = new x23(k41Var);
        k41Var.c(x23Var);
        lu luVar = x23Var.a;
        gc0 gc0VarL = this.b.l(new yc3(x23Var, this.a));
        luVar.getClass();
        d04.a((AtomicReference) luVar, gc0VarL);
    }
}
