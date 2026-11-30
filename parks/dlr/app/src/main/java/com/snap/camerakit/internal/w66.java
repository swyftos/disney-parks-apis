package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w66 extends dx2 {
    public int c = 0;
    public Object d = null;

    public w66() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if (this.c == 1) {
            iA += py4.b(1, ((Integer) this.d).intValue());
        }
        if (this.c == 2) {
            iA += py4.e(2, ((Long) this.d).longValue());
        }
        if (this.c == 3) {
            ((Boolean) this.d).getClass();
            iA += py4.n(3) + 1;
        }
        if (this.c != 4) {
            return iA;
        }
        ((Float) this.d).getClass();
        return py4.n(4) + 4 + iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 8) {
                this.d = Integer.valueOf(sw2Var.m());
                this.c = 1;
            } else if (iP == 16) {
                this.d = Long.valueOf(sw2Var.n());
                this.c = 2;
            } else if (iP == 24) {
                this.d = Boolean.valueOf(sw2Var.d());
                this.c = 3;
            } else if (iP == 37) {
                this.d = Float.valueOf(Float.intBitsToFloat(sw2Var.j()));
                this.c = 4;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if (this.c == 1) {
            int iIntValue = ((Integer) this.d).intValue();
            py4Var.w(1, 0);
            py4Var.z(iIntValue);
        }
        if (this.c == 2) {
            py4Var.x(2, ((Long) this.d).longValue());
        }
        if (this.c == 3) {
            py4Var.k(3, ((Boolean) this.d).booleanValue());
        }
        if (this.c == 4) {
            float fFloatValue = ((Float) this.d).floatValue();
            py4Var.w(4, 5);
            py4Var.E(Float.floatToIntBits(fFloatValue));
        }
        super.c(py4Var);
    }
}
