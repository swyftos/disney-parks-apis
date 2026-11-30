package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aj3 extends dx2 {
    public int c = 0;
    public c42[] d = c42.f();
    public String e = Utils.Str.EMPTY_STRING;
    public xm5 f = null;
    public boolean g = false;
    public int h = 0;
    public String i = Utils.Str.EMPTY_STRING;
    public us3 j = null;

    public aj3() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        c42[] c42VarArr = this.d;
        if (c42VarArr != null && c42VarArr.length > 0) {
            int i = 0;
            while (true) {
                c42[] c42VarArr2 = this.d;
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
        if ((this.c & 1) != 0) {
            iA += py4.g(2, this.e);
        }
        xm5 xm5Var = this.f;
        if (xm5Var != null) {
            iA += py4.f(3, xm5Var);
        }
        if ((this.c & 2) != 0) {
            iA = s90.a(4, 1, iA);
        }
        if ((this.c & 4) != 0) {
            iA += py4.b(5, this.h);
        }
        if ((this.c & 8) != 0) {
            iA += py4.g(6, this.i);
        }
        us3 us3Var = this.j;
        return us3Var != null ? py4.f(7, us3Var) + iA : iA;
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
                c42[] c42VarArr = this.d;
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
                this.d = c42VarArr2;
            } else if (iP == 18) {
                this.e = sw2Var.o();
                this.c |= 1;
            } else if (iP == 26) {
                if (this.f == null) {
                    this.f = new xm5();
                }
                sw2Var.c(this.f);
            } else if (iP == 32) {
                this.g = sw2Var.d();
                this.c |= 2;
            } else if (iP == 40) {
                this.h = sw2Var.m();
                this.c |= 4;
            } else if (iP == 50) {
                this.i = sw2Var.o();
                this.c |= 8;
            } else if (iP == 58) {
                if (this.j == null) {
                    this.j = new us3();
                }
                sw2Var.c(this.j);
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        c42[] c42VarArr = this.d;
        if (c42VarArr != null && c42VarArr.length > 0) {
            int i = 0;
            while (true) {
                c42[] c42VarArr2 = this.d;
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
        if ((this.c & 1) != 0) {
            String str = this.e;
            py4Var.w(2, 2);
            py4Var.t(str);
        }
        xm5 xm5Var = this.f;
        if (xm5Var != null) {
            py4Var.s(3, xm5Var);
        }
        if ((this.c & 2) != 0) {
            py4Var.k(4, this.g);
        }
        if ((this.c & 4) != 0) {
            int i2 = this.h;
            py4Var.w(5, 0);
            py4Var.z(i2);
        }
        if ((this.c & 8) != 0) {
            String str2 = this.i;
            py4Var.w(6, 2);
            py4Var.t(str2);
        }
        us3 us3Var = this.j;
        if (us3Var != null) {
            py4Var.s(7, us3Var);
        }
        super.c(py4Var);
    }
}
