package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i84 extends dx2 {
    public int c = 0;
    public long d = 0;
    public int e = 0;

    public i84() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.e(1, this.d);
        }
        return (this.c & 2) != 0 ? py4.b(2, this.e) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 8) {
                this.d = sw2Var.n();
                this.c |= 1;
            } else if (iP == 16) {
                this.e = sw2Var.m();
                this.c |= 2;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 1) != 0) {
            py4Var.x(1, this.d);
        }
        if ((this.c & 2) != 0) {
            int i = this.e;
            py4Var.w(2, 0);
            py4Var.z(i);
        }
        super.c(py4Var);
    }
}
