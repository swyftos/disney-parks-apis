package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tj1 extends dx2 {
    public static volatile tj1[] f;
    public int c = 0;
    public po4 d = null;
    public int e = 0;

    public tj1() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        po4 po4Var = this.d;
        if (po4Var != null) {
            iA += py4.f(1, po4Var);
        }
        return (this.c & 1) != 0 ? py4.b(2, this.e) + iA : iA;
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
                    this.d = new po4();
                }
                sw2Var.c(this.d);
            } else if (iP == 16) {
                this.e = sw2Var.m();
                this.c |= 1;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        po4 po4Var = this.d;
        if (po4Var != null) {
            py4Var.s(1, po4Var);
        }
        if ((this.c & 1) != 0) {
            int i = this.e;
            py4Var.w(2, 0);
            py4Var.z(i);
        }
        super.c(py4Var);
    }
}
