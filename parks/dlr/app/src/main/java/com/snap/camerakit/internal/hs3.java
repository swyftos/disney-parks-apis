package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hs3 implements yd1 {
    public final q54 a;

    public hs3(q54 q54Var) {
        this.a = q54Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        lk lkVar = (lk) this.a.get();
        vt5 vt5Var = vt5.a;
        bd4 bd4VarC = bd4.C(new rq0(lkVar.a(vt5Var).g(qr4.l)), new rq0(lkVar.a(vt5Var).g(qr4.m)), new rq0(lkVar.a(vt5Var).g(qr4.n)), new jj1());
        s81.a(16, "initialCapacity");
        return new bz0(bd4VarC);
    }
}
