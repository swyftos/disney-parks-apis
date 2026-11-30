package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d91 extends nr3 {
    public boolean b;
    public final lg2 c;
    public final ug3 d;
    public final d24[] e;

    public d91(lg2 lg2Var, ug3 ug3Var, d24[] d24VarArr) {
        if (lg2Var.f()) {
            throw new IllegalArgumentException("error must not be OK");
        }
        this.c = lg2Var;
        this.d = ug3Var;
        this.e = d24VarArr;
    }

    @Override // com.snap.camerakit.internal.nr3, com.snap.camerakit.internal.n63
    public final void g(ir3 ir3Var) {
        gt0.f("already started", !this.b);
        this.b = true;
        for (d24 d24Var : this.e) {
            d24Var.getClass();
        }
        ir3Var.a(this.c, this.d, new jg1());
    }

    @Override // com.snap.camerakit.internal.nr3, com.snap.camerakit.internal.n63
    public final void h(hc0 hc0Var) {
        hc0Var.a(this.c, "error").a(this.d, "progress");
    }
}
