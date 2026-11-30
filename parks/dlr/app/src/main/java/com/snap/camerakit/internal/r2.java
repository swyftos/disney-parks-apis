package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r2 implements pq2 {
    public final /* synthetic */ th0 a;

    public r2(th0 th0Var) {
        this.a = th0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        wb0 wb0Var = (wb0) obj;
        vc0.j(wb0Var, "request");
        return wb0Var.i ? bd4.j0(new vl0(wb0Var.a, wb0Var.c, ru2.a, wb0Var.f)) : this.a.k(wb0Var);
    }
}
