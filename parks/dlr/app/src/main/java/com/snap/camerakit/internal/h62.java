package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h62 implements pq2 {
    public final /* synthetic */ fp2 a;
    public final /* synthetic */ cs1 b;

    public h62(fp2 fp2Var, cs1 cs1Var) {
        this.a = fp2Var;
        this.b = cs1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        xf4 xf4Var = (xf4) obj;
        vc0.j(xf4Var, "config");
        return new s44(xf4Var.a ? this.a.j(yp0.c(this.b, a.a)) : wj3.m(qi1.a));
    }
}
