package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u93 implements pq2 {
    public final /* synthetic */ gl0 a;
    public final /* synthetic */ tb0 b;
    public final /* synthetic */ kw0 c;
    public final /* synthetic */ kw0 d;

    public u93(gl0 gl0Var, tb0 tb0Var, kw0 kw0Var, kw0 kw0Var2) {
        this.a = gl0Var;
        this.b = tb0Var;
        this.c = kw0Var;
        this.d = kw0Var2;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        gr grVar = (gr) obj;
        vc0.j(grVar, "it");
        return new qz1(this.a, this.b, this.c, this.d, grVar);
    }
}
