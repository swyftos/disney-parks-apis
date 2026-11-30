package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l73 extends dx2 {
    public int c = 0;
    public boolean d = false;
    public boolean e = false;
    public int f = 0;

    public l73() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA = s90.a(1, 1, iA);
        }
        if ((this.c & 2) != 0) {
            iA = s90.a(2, 1, iA);
        }
        return (this.c & 4) != 0 ? py4.b(3, this.f) + iA : iA;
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
            } else if (iP == 24) {
                int iM = sw2Var.m();
                if (iM == 0 || iM == 1 || iM == 2 || iM == 3 || iM == 4) {
                    this.f = iM;
                    this.c |= 4;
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
            py4Var.k(1, this.d);
        }
        if ((this.c & 2) != 0) {
            py4Var.k(2, this.e);
        }
        if ((this.c & 4) != 0) {
            int i = this.f;
            py4Var.w(3, 0);
            py4Var.z(i);
        }
        super.c(py4Var);
    }
}
