package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nv1 extends dx2 {
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = false;

    public nv1() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.b(1, this.d);
        }
        if ((this.c & 2) != 0) {
            iA += py4.b(2, this.e);
        }
        return (this.c & 4) != 0 ? s90.a(3, 1, iA) : iA;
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
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 1) != 0) {
            int i = this.d;
            py4Var.w(1, 0);
            py4Var.z(i);
        }
        if ((this.c & 2) != 0) {
            int i2 = this.e;
            py4Var.w(2, 0);
            py4Var.z(i2);
        }
        if ((this.c & 4) != 0) {
            py4Var.k(3, this.f);
        }
        super.c(py4Var);
    }
}
