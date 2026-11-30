package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mc extends dx2 {
    public int c = 0;
    public pc2 d = null;
    public ir4 e = null;
    public int f = 0;

    public mc() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        pc2 pc2Var = this.d;
        if (pc2Var != null) {
            iA += py4.f(1, pc2Var);
        }
        ir4 ir4Var = this.e;
        if (ir4Var != null) {
            iA += py4.f(2, ir4Var);
        }
        return (this.c & 1) != 0 ? py4.o(3, this.f) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 10) {
                if (this.d == null) {
                    this.d = new pc2();
                }
                sw2Var.c(this.d);
            } else if (iP == 18) {
                if (this.e == null) {
                    this.e = new ir4();
                }
                sw2Var.c(this.e);
            } else if (iP == 24) {
                this.f = sw2Var.m();
                this.c |= 1;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) {
        pc2 pc2Var = this.d;
        if (pc2Var != null) {
            py4Var.s(1, pc2Var);
        }
        ir4 ir4Var = this.e;
        if (ir4Var != null) {
            py4Var.s(2, ir4Var);
        }
        if ((this.c & 1) != 0) {
            py4Var.A(3, this.f);
        }
        super.c(py4Var);
    }
}
