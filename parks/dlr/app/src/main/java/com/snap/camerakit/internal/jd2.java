package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jd2 extends dx2 {
    public int c = 0;
    public p8[] d = p8.f();
    public String[] e = vr5.b;
    public int f = 0;

    public jd2() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        p8[] p8VarArr = this.d;
        int i = 0;
        if (p8VarArr != null && p8VarArr.length > 0) {
            int i2 = 0;
            while (true) {
                p8[] p8VarArr2 = this.d;
                if (i2 >= p8VarArr2.length) {
                    break;
                }
                p8 p8Var = p8VarArr2[i2];
                if (p8Var != null) {
                    iA = py4.f(1, p8Var) + iA;
                }
                i2++;
            }
        }
        String[] strArr = this.e;
        if (strArr != null && strArr.length > 0) {
            int iA2 = 0;
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.e;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    i3++;
                    int i4 = py4.i(str);
                    iA2 = py4.a(i4) + i4 + iA2;
                }
                i++;
            }
            iA = iA + iA2 + i3;
        }
        return (this.c & 1) != 0 ? py4.b(3, this.f) + iA : iA;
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
                p8[] p8VarArr = this.d;
                int length = p8VarArr == null ? 0 : p8VarArr.length;
                int i = iA + length;
                p8[] p8VarArr2 = new p8[i];
                if (length != 0) {
                    System.arraycopy(p8VarArr, 0, p8VarArr2, 0, length);
                }
                while (length < i - 1) {
                    p8 p8Var = new p8();
                    p8VarArr2[length] = p8Var;
                    sw2Var.c(p8Var);
                    sw2Var.p();
                    length++;
                }
                p8 p8Var2 = new p8();
                p8VarArr2[length] = p8Var2;
                sw2Var.c(p8Var2);
                this.d = p8VarArr2;
            } else if (iP == 18) {
                int iA2 = vr5.a(sw2Var, 18);
                String[] strArr = this.e;
                int length2 = strArr == null ? 0 : strArr.length;
                int i2 = iA2 + length2;
                String[] strArr2 = new String[i2];
                if (length2 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    strArr2[length2] = sw2Var.o();
                    sw2Var.p();
                    length2++;
                }
                strArr2[length2] = sw2Var.o();
                this.e = strArr2;
            } else if (iP == 24) {
                this.f = sw2Var.m();
                this.c |= 1;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        p8[] p8VarArr = this.d;
        if (p8VarArr != null && p8VarArr.length > 0) {
            int i = 0;
            while (true) {
                p8[] p8VarArr2 = this.d;
                if (i >= p8VarArr2.length) {
                    break;
                }
                p8 p8Var = p8VarArr2[i];
                if (p8Var != null) {
                    py4Var.s(1, p8Var);
                }
                i++;
            }
        }
        String[] strArr = this.e;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.e;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    py4Var.w(2, 2);
                    py4Var.t(str);
                }
                i2++;
            }
        }
        if ((this.c & 1) != 0) {
            int i3 = this.f;
            py4Var.w(3, 0);
            py4Var.z(i3);
        }
        super.c(py4Var);
    }
}
