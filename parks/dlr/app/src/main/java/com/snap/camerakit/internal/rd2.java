package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rd2 extends dx2 {
    public static volatile rd2[] f;
    public int c = 0;
    public int d = 0;
    public c42 e = null;

    public rd2() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.b(1, this.d);
        }
        c42 c42Var = this.e;
        return c42Var != null ? py4.f(2, c42Var) + iA : iA;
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
            } else if (iP == 18) {
                if (this.e == null) {
                    this.e = new c42();
                }
                sw2Var.c(this.e);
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
        c42 c42Var = this.e;
        if (c42Var != null) {
            py4Var.s(2, c42Var);
        }
        super.c(py4Var);
    }
}
