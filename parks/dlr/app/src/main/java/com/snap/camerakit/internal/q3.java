package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q3 extends dx2 {
    public c42[] c = c42.f();
    public mc d = null;

    public q3() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        c42[] c42VarArr = this.c;
        if (c42VarArr != null && c42VarArr.length > 0) {
            int i = 0;
            while (true) {
                c42[] c42VarArr2 = this.c;
                if (i >= c42VarArr2.length) {
                    break;
                }
                c42 c42Var = c42VarArr2[i];
                if (c42Var != null) {
                    iA = py4.f(1, c42Var) + iA;
                }
                i++;
            }
        }
        mc mcVar = this.d;
        return mcVar != null ? py4.f(2, mcVar) + iA : iA;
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
                c42[] c42VarArr = this.c;
                int length = c42VarArr == null ? 0 : c42VarArr.length;
                int i = iA + length;
                c42[] c42VarArr2 = new c42[i];
                if (length != 0) {
                    System.arraycopy(c42VarArr, 0, c42VarArr2, 0, length);
                }
                while (length < i - 1) {
                    c42 c42Var = new c42();
                    c42VarArr2[length] = c42Var;
                    sw2Var.c(c42Var);
                    sw2Var.p();
                    length++;
                }
                c42 c42Var2 = new c42();
                c42VarArr2[length] = c42Var2;
                sw2Var.c(c42Var2);
                this.c = c42VarArr2;
            } else if (iP == 18) {
                if (this.d == null) {
                    this.d = new mc();
                }
                sw2Var.c(this.d);
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) {
        c42[] c42VarArr = this.c;
        if (c42VarArr != null && c42VarArr.length > 0) {
            int i = 0;
            while (true) {
                c42[] c42VarArr2 = this.c;
                if (i >= c42VarArr2.length) {
                    break;
                }
                c42 c42Var = c42VarArr2[i];
                if (c42Var != null) {
                    py4Var.s(1, c42Var);
                }
                i++;
            }
        }
        mc mcVar = this.d;
        if (mcVar != null) {
            py4Var.s(2, mcVar);
        }
        super.c(py4Var);
    }
}
