package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hj3 extends dx2 {
    public int c = 0;
    public int d = 0;
    public sj0 e = null;
    public sj0 f = null;
    public String g = Utils.Str.EMPTY_STRING;

    public hj3() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.b(1, this.d);
        }
        sj0 sj0Var = this.e;
        if (sj0Var != null) {
            iA += py4.f(2, sj0Var);
        }
        sj0 sj0Var2 = this.f;
        if (sj0Var2 != null) {
            iA += py4.f(3, sj0Var2);
        }
        return (this.c & 2) != 0 ? py4.g(4, this.g) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 8) {
                int iM = sw2Var.m();
                if (iM == 0 || iM == 1 || iM == 2) {
                    this.d = iM;
                    this.c |= 1;
                }
            } else if (iP == 18) {
                if (this.e == null) {
                    this.e = new sj0();
                }
                sw2Var.c(this.e);
            } else if (iP == 26) {
                if (this.f == null) {
                    this.f = new sj0();
                }
                sw2Var.c(this.f);
            } else if (iP == 34) {
                this.g = sw2Var.o();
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
            int i = this.d;
            py4Var.w(1, 0);
            py4Var.z(i);
        }
        sj0 sj0Var = this.e;
        if (sj0Var != null) {
            py4Var.s(2, sj0Var);
        }
        sj0 sj0Var2 = this.f;
        if (sj0Var2 != null) {
            py4Var.s(3, sj0Var2);
        }
        if ((this.c & 2) != 0) {
            String str = this.g;
            py4Var.w(4, 2);
            py4Var.t(str);
        }
        super.c(py4Var);
    }
}
