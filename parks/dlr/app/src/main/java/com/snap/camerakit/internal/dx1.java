package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dx1 implements pq2 {
    public final /* synthetic */ nw3 a;

    public dx1(nw3 nw3Var) {
        this.a = nw3Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        wb0 wb0Var = (wb0) obj;
        vc0.j(wb0Var, "request");
        return wb0Var.i ? bd4.j0(new vl0(wb0Var.a, wb0Var.c, ru2.a, wb0Var.f)) : this.a.c(wb0Var);
    }
}
