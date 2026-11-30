package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fp2 extends wj3 {
    public final wj3 a;
    public final y22 b;

    public fp2(wj3 wj3Var, y22 y22Var) {
        this.a = wj3Var;
        this.b = y22Var;
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        ze2 ze2Var = new ze2(p1Var, this.a);
        p1Var.c(ze2Var);
        gc0 gc0VarL = this.b.l(ze2Var);
        lu luVar = ze2Var.b;
        luVar.getClass();
        d04.a((AtomicReference) luVar, gc0VarL);
    }
}
