package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pc2 extends dx2 {
    public int c = 0;
    public int d = 0;
    public String e = Utils.Str.EMPTY_STRING;

    public pc2() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.b(1, this.d);
        }
        return (this.c & 2) != 0 ? py4.g(2, this.e) + iA : iA;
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
                if (iM == 0 || iM == 1 || iM == 2 || iM == 3 || iM == 4) {
                    this.d = iM;
                    this.c |= 1;
                }
            } else if (iP == 18) {
                this.e = sw2Var.o();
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
        if ((this.c & 2) != 0) {
            String str = this.e;
            py4Var.w(2, 2);
            py4Var.t(str);
        }
        super.c(py4Var);
    }
}
