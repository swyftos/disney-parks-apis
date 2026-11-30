package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ub2 implements pq2 {
    public final /* synthetic */ xl2 a;

    public ub2(xl2 xl2Var) {
        this.a = xl2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        n0 n0Var = (n0) obj;
        vc0.j(n0Var, "requestStream");
        return n0Var.c0(new u12(this.a));
    }
}
