package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kj5 extends ep4 {
    public final ep4 a;
    public final y22 b;

    public kj5(ep4 ep4Var, y22 y22Var) {
        this.a = ep4Var;
        this.b = y22Var;
    }

    @Override // com.snap.camerakit.internal.ep4
    public final void o(j73 j73Var) {
        k95 k95Var = new k95(j73Var, this.a);
        j73Var.c(k95Var);
        gc0 gc0VarL = this.b.l(k95Var);
        lu luVar = k95Var.b;
        luVar.getClass();
        d04.a((AtomicReference) luVar, gc0VarL);
    }
}
