package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gy2 extends dx2 {
    public aj3 c = null;

    public gy2() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        aj3 aj3Var = this.c;
        return aj3Var != null ? py4.f(1, aj3Var) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 10) {
                if (this.c == null) {
                    this.c = new aj3();
                }
                sw2Var.c(this.c);
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) {
        aj3 aj3Var = this.c;
        if (aj3Var != null) {
            py4Var.s(1, aj3Var);
        }
        super.c(py4Var);
    }
}
