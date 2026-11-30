package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qt1 extends dx2 {
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = false;
    public int g = 0;
    public tj1[] h;
    public int i;
    public long j;
    public boolean k;

    public qt1() {
        if (tj1.f == null) {
            synchronized (a12.b) {
                try {
                    if (tj1.f == null) {
                        tj1.f = new tj1[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.h = tj1.f;
        this.i = 0;
        this.j = 0L;
        this.k = false;
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.b(1, this.d);
        }
        if ((this.c & 2) != 0) {
            iA += py4.b(2, this.e);
        }
        if ((this.c & 4) != 0) {
            iA = s90.a(3, 1, iA);
        }
        if ((this.c & 8) != 0) {
            iA += py4.b(4, this.g);
        }
        tj1[] tj1VarArr = this.h;
        if (tj1VarArr != null && tj1VarArr.length > 0) {
            int i = 0;
            while (true) {
                tj1[] tj1VarArr2 = this.h;
                if (i >= tj1VarArr2.length) {
                    break;
                }
                tj1 tj1Var = tj1VarArr2[i];
                if (tj1Var != null) {
                    iA = py4.f(5, tj1Var) + iA;
                }
                i++;
            }
        }
        if ((this.c & 16) != 0) {
            iA += py4.b(6, this.i);
        }
        if ((this.c & 32) != 0) {
            iA += py4.p(7, this.j);
        }
        return (this.c & 64) != 0 ? s90.a(8, 1, iA) : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 8) {
                this.d = sw2Var.m();
                this.c |= 1;
            } else if (iP == 16) {
                this.e = sw2Var.m();
                this.c |= 2;
            } else if (iP == 24) {
                this.f = sw2Var.d();
                this.c |= 4;
            } else if (iP == 32) {
                this.g = sw2Var.m();
                this.c |= 8;
            } else if (iP == 42) {
                int iA = vr5.a(sw2Var, 42);
                tj1[] tj1VarArr = this.h;
                int length = tj1VarArr == null ? 0 : tj1VarArr.length;
                int i = iA + length;
                tj1[] tj1VarArr2 = new tj1[i];
                if (length != 0) {
                    System.arraycopy(tj1VarArr, 0, tj1VarArr2, 0, length);
                }
                while (length < i - 1) {
                    tj1 tj1Var = new tj1();
                    tj1VarArr2[length] = tj1Var;
                    sw2Var.c(tj1Var);
                    sw2Var.p();
                    length++;
                }
                tj1 tj1Var2 = new tj1();
                tj1VarArr2[length] = tj1Var2;
                sw2Var.c(tj1Var2);
                this.h = tj1VarArr2;
            } else if (iP == 48) {
                this.i = sw2Var.m();
                this.c |= 16;
            } else if (iP == 56) {
                this.j = sw2Var.n();
                this.c |= 32;
            } else if (iP == 64) {
                this.k = sw2Var.d();
                this.c |= 64;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 1) != 0) {
            int i = this.d;
            py4Var.w(1, 0);
            py4Var.z(i);
        }
        if ((this.c & 2) != 0) {
            int i2 = this.e;
            py4Var.w(2, 0);
            py4Var.z(i2);
        }
        if ((this.c & 4) != 0) {
            py4Var.k(3, this.f);
        }
        if ((this.c & 8) != 0) {
            int i3 = this.g;
            py4Var.w(4, 0);
            py4Var.z(i3);
        }
        tj1[] tj1VarArr = this.h;
        if (tj1VarArr != null && tj1VarArr.length > 0) {
            int i4 = 0;
            while (true) {
                tj1[] tj1VarArr2 = this.h;
                if (i4 >= tj1VarArr2.length) {
                    break;
                }
                tj1 tj1Var = tj1VarArr2[i4];
                if (tj1Var != null) {
                    py4Var.s(5, tj1Var);
                }
                i4++;
            }
        }
        if ((this.c & 16) != 0) {
            int i5 = this.i;
            py4Var.w(6, 0);
            py4Var.z(i5);
        }
        if ((this.c & 32) != 0) {
            py4Var.B(7, this.j);
        }
        if ((this.c & 64) != 0) {
            py4Var.k(8, this.k);
        }
        super.c(py4Var);
    }
}
