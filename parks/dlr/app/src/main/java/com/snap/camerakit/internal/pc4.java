package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pc4 extends dx2 {
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public String h = Utils.Str.EMPTY_STRING;
    public String i = Utils.Str.EMPTY_STRING;
    public String j = Utils.Str.EMPTY_STRING;
    public int k = 0;
    public int c = 0;
    public Integer d = null;

    public pc4() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.e & 1) != 0) {
            iA += py4.b(1, this.f);
        }
        if ((this.e & 2) != 0) {
            iA += py4.b(2, this.g);
        }
        if ((this.e & 4) != 0) {
            String str = this.h;
            int iN = py4.n(3);
            int i = py4.i(str);
            iA += py4.a(i) + i + iN;
        }
        if ((this.e & 8) != 0) {
            String str2 = this.i;
            int iN2 = py4.n(4);
            int i2 = py4.i(str2);
            iA += py4.a(i2) + i2 + iN2;
        }
        if (this.c == 5) {
            iA += py4.a(this.d.intValue()) + py4.n(5);
        }
        if ((this.e & 16) != 0) {
            String str3 = this.j;
            int iN3 = py4.n(6);
            int i3 = py4.i(str3);
            iA += py4.a(i3) + i3 + iN3;
        }
        return (this.e & 32) != 0 ? py4.b(7, this.k) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 8) {
                this.f = sw2Var.m();
                this.e |= 1;
            } else if (iP == 16) {
                int iM = sw2Var.m();
                if (iM == 0 || iM == 1 || iM == 2) {
                    this.g = iM;
                    this.e |= 2;
                }
            } else if (iP == 26) {
                this.h = sw2Var.o();
                this.e |= 4;
            } else if (iP == 34) {
                this.i = sw2Var.o();
                this.e |= 8;
            } else if (iP == 40) {
                this.d = Integer.valueOf(sw2Var.m());
                this.c = 5;
            } else if (iP == 50) {
                this.j = sw2Var.o();
                this.e |= 16;
            } else if (iP == 56) {
                this.k = sw2Var.m();
                this.e |= 32;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.e & 1) != 0) {
            int i = this.f;
            py4Var.w(1, 0);
            py4Var.z(i);
        }
        if ((this.e & 2) != 0) {
            int i2 = this.g;
            py4Var.w(2, 0);
            py4Var.z(i2);
        }
        if ((this.e & 4) != 0) {
            String str = this.h;
            py4Var.w(3, 2);
            py4Var.t(str);
        }
        if ((this.e & 8) != 0) {
            String str2 = this.i;
            py4Var.w(4, 2);
            py4Var.t(str2);
        }
        if (this.c == 5) {
            int iIntValue = this.d.intValue();
            py4Var.w(5, 0);
            py4Var.F(iIntValue);
        }
        if ((this.e & 16) != 0) {
            String str3 = this.j;
            py4Var.w(6, 2);
            py4Var.t(str3);
        }
        if ((this.e & 32) != 0) {
            int i3 = this.k;
            py4Var.w(7, 0);
            py4Var.z(i3);
        }
        super.c(py4Var);
    }
}
