package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n61 extends dx2 {
    public int c = 0;
    public boolean d = false;
    public boolean e = false;

    public n61() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA = s90.a(1, 1, iA);
        }
        return (this.c & 2) != 0 ? s90.a(2, 1, iA) : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 8) {
                this.d = sw2Var.d();
                this.c |= 1;
            } else if (iP == 16) {
                this.e = sw2Var.d();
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
            py4Var.k(1, this.d);
        }
        if ((this.c & 2) != 0) {
            py4Var.k(2, this.e);
        }
        super.c(py4Var);
    }
}
