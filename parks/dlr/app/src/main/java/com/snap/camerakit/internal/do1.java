package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class do1 extends dx2 {
    public xd1[] c;

    public do1() {
        if (xd1.f == null) {
            synchronized (a12.b) {
                try {
                    if (xd1.f == null) {
                        xd1.f = new xd1[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.c = xd1.f;
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        xd1[] xd1VarArr = this.c;
        if (xd1VarArr != null && xd1VarArr.length > 0) {
            int i = 0;
            while (true) {
                xd1[] xd1VarArr2 = this.c;
                if (i >= xd1VarArr2.length) {
                    break;
                }
                xd1 xd1Var = xd1VarArr2[i];
                if (xd1Var != null) {
                    iA = py4.f(1, xd1Var) + iA;
                }
                i++;
            }
        }
        return iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 10) {
                int iA = vr5.a(sw2Var, 10);
                xd1[] xd1VarArr = this.c;
                int length = xd1VarArr == null ? 0 : xd1VarArr.length;
                int i = iA + length;
                xd1[] xd1VarArr2 = new xd1[i];
                if (length != 0) {
                    System.arraycopy(xd1VarArr, 0, xd1VarArr2, 0, length);
                }
                while (length < i - 1) {
                    xd1 xd1Var = new xd1();
                    xd1VarArr2[length] = xd1Var;
                    sw2Var.c(xd1Var);
                    sw2Var.p();
                    length++;
                }
                xd1 xd1Var2 = new xd1();
                xd1VarArr2[length] = xd1Var2;
                sw2Var.c(xd1Var2);
                this.c = xd1VarArr2;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) {
        xd1[] xd1VarArr = this.c;
        if (xd1VarArr != null && xd1VarArr.length > 0) {
            int i = 0;
            while (true) {
                xd1[] xd1VarArr2 = this.c;
                if (i >= xd1VarArr2.length) {
                    break;
                }
                xd1 xd1Var = xd1VarArr2[i];
                if (xd1Var != null) {
                    py4Var.s(1, xd1Var);
                }
                i++;
            }
        }
        super.c(py4Var);
    }
}
