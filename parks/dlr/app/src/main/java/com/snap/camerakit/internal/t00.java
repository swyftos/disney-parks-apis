package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t00 extends dx2 {
    public static volatile t00[] e;
    public int c = 0;
    public dx2 d = null;

    public t00() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if (this.c == 1) {
            iA += py4.f(1, this.d);
        }
        if (this.c == 2) {
            iA += py4.f(2, this.d);
        }
        if (this.c == 3) {
            iA += py4.f(3, this.d);
        }
        if (this.c == 4) {
            iA += py4.f(4, this.d);
        }
        if (this.c == 5) {
            iA += py4.f(5, this.d);
        }
        return this.c == 6 ? py4.f(6, this.d) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 10) {
                if (this.c != 1) {
                    this.d = new yk0();
                }
                sw2Var.c(this.d);
                this.c = 1;
            } else if (iP == 18) {
                if (this.c != 2) {
                    this.d = new mv0();
                }
                sw2Var.c(this.d);
                this.c = 2;
            } else if (iP == 26) {
                if (this.c != 3) {
                    this.d = new g51();
                }
                sw2Var.c(this.d);
                this.c = 3;
            } else if (iP == 34) {
                if (this.c != 4) {
                    this.d = new gf1();
                }
                sw2Var.c(this.d);
                this.c = 4;
            } else if (iP == 42) {
                if (this.c != 5) {
                    this.d = new ab0();
                }
                sw2Var.c(this.d);
                this.c = 5;
            } else if (iP == 50) {
                if (this.c != 6) {
                    this.d = new of3();
                }
                sw2Var.c(this.d);
                this.c = 6;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) {
        if (this.c == 1) {
            py4Var.s(1, this.d);
        }
        if (this.c == 2) {
            py4Var.s(2, this.d);
        }
        if (this.c == 3) {
            py4Var.s(3, this.d);
        }
        if (this.c == 4) {
            py4Var.s(4, this.d);
        }
        if (this.c == 5) {
            py4Var.s(5, this.d);
        }
        if (this.c == 6) {
            py4Var.s(6, this.d);
        }
        super.c(py4Var);
    }
}
