package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ij1 implements oy4 {
    public final lg2 a;
    public final ug3 b;

    public ij1(lg2 lg2Var, ug3 ug3Var) {
        if (lg2Var.f()) {
            throw new IllegalArgumentException("error must not be OK");
        }
        this.a = lg2Var;
        this.b = ug3Var;
    }

    @Override // com.snap.camerakit.internal.dx0
    public final w61 a() {
        throw new UnsupportedOperationException("Not a real transport");
    }

    @Override // com.snap.camerakit.internal.oy4
    public final n63 c(rp3 rp3Var, jg1 jg1Var, v41 v41Var, d24[] d24VarArr) {
        return new d91(this.a, this.b, d24VarArr);
    }
}
