package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class co extends dx2 {
    public oi3 c = null;

    public co() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        oi3 oi3Var = this.c;
        return oi3Var != null ? py4.f(1, oi3Var) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 10) {
                if (this.c == null) {
                    this.c = new oi3();
                }
                sw2Var.c(this.c);
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) {
        oi3 oi3Var = this.c;
        if (oi3Var != null) {
            py4Var.s(1, oi3Var);
        }
        super.c(py4Var);
    }
}
