package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xv3 extends dx2 {
    public int c = 0;
    public String d = Utils.Str.EMPTY_STRING;
    public String e = Utils.Str.EMPTY_STRING;
    public int f = 0;

    public xv3() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.g(1, this.d);
        }
        if ((this.c & 2) != 0) {
            iA += py4.g(2, this.e);
        }
        return (this.c & 4) != 0 ? py4.b(3, this.f) + iA : iA;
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
                this.e = sw2Var.o();
                this.c |= 2;
            } else if (iP == 24) {
                this.f = sw2Var.m();
                this.c |= 4;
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
        if ((this.c & 2) != 0) {
            String str2 = this.e;
            py4Var.w(2, 2);
            py4Var.t(str2);
        }
        if ((this.c & 4) != 0) {
            int i = this.f;
            py4Var.w(3, 0);
            py4Var.z(i);
        }
        super.c(py4Var);
    }
}
