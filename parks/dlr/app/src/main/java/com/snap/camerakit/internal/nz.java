package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nz extends dx2 {
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = false;
    public int g = 0;

    public nz() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.o(1, this.d);
        }
        if ((this.c & 2) != 0) {
            iA += py4.o(2, this.e);
        }
        if ((this.c & 4) != 0) {
            iA = s90.a(3, 1, iA);
        }
        return (this.c & 8) != 0 ? py4.b(4, this.g) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 8) {
                this.d = sw2Var.m();
                this.c |= 1;
            } else if (iP == 16) {
                this.e = sw2Var.m();
                this.c |= 2;
            } else if (iP == 24) {
                this.f = sw2Var.d();
                this.c |= 4;
            } else if (iP == 32) {
                int iM = sw2Var.m();
                if (iM == 0 || iM == 1 || iM == 2) {
                    this.g = iM;
                    this.c |= 8;
                }
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 1) != 0) {
            py4Var.A(1, this.d);
        }
        if ((this.c & 2) != 0) {
            py4Var.A(2, this.e);
        }
        if ((this.c & 4) != 0) {
            py4Var.k(3, this.f);
        }
        if ((this.c & 8) != 0) {
            int i = this.g;
            py4Var.w(4, 0);
            py4Var.z(i);
        }
        super.c(py4Var);
    }
}
