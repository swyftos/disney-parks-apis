package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yi4 extends dx2 {
    public int c = 0;
    public String d = Utils.Str.EMPTY_STRING;
    public oi3 e = null;
    public int f = 0;

    public yi4() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.g(1, this.d);
        }
        oi3 oi3Var = this.e;
        if (oi3Var != null) {
            iA += py4.f(2, oi3Var);
        }
        return (this.c & 2) != 0 ? py4.b(3, this.f) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 10) {
                this.d = sw2Var.o();
                this.c |= 1;
            } else if (iP == 18) {
                if (this.e == null) {
                    this.e = new oi3();
                }
                sw2Var.c(this.e);
            } else if (iP == 24) {
                this.f = sw2Var.m();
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
            String str = this.d;
            py4Var.w(1, 2);
            py4Var.t(str);
        }
        oi3 oi3Var = this.e;
        if (oi3Var != null) {
            py4Var.s(2, oi3Var);
        }
        if ((this.c & 2) != 0) {
            int i = this.f;
            py4Var.w(3, 0);
            py4Var.z(i);
        }
        super.c(py4Var);
    }
}
