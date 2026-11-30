package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t80 extends dx2 {
    public int c = 0;
    public byte[] d = vr5.c;

    public t80() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        return (this.c & 1) != 0 ? py4.j(this.d, 1) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 10) {
                this.d = sw2Var.g();
                this.c |= 1;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) {
        if ((this.c & 1) != 0) {
            py4Var.u(this.d, 1);
        }
        super.c(py4Var);
    }
}
