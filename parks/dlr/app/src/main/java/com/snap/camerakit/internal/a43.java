package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a43 extends dx2 {
    public int c = 0;
    public long d = 0;
    public int e = 0;
    public String f = Utils.Str.EMPTY_STRING;
    public byte[] g = vr5.c;
    public String h = Utils.Str.EMPTY_STRING;
    public String i = Utils.Str.EMPTY_STRING;
    public sg1 j = null;
    public int k = 0;

    public a43() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 4) != 0) {
            iA += py4.g(2, this.f);
        }
        if ((this.c & 8) != 0) {
            iA += py4.j(this.g, 3);
        }
        sg1 sg1Var = this.j;
        if (sg1Var != null) {
            iA += py4.f(5, sg1Var);
        }
        if ((this.c & 1) != 0) {
            iA += py4.e(6, this.d);
        }
        if ((this.c & 2) != 0) {
            iA += py4.b(7, this.e);
        }
        if ((this.c & 64) != 0) {
            iA += py4.b(8, this.k);
        }
        if ((this.c & 16) != 0) {
            iA += py4.g(9, this.h);
        }
        return (this.c & 32) != 0 ? py4.g(10, this.i) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP != 0) {
                if (iP == 18) {
                    this.f = sw2Var.o();
                    this.c |= 4;
                } else if (iP == 26) {
                    this.g = sw2Var.g();
                    this.c |= 8;
                } else if (iP == 42) {
                    if (this.j == null) {
                        this.j = new sg1();
                    }
                    sw2Var.c(this.j);
                } else if (iP == 48) {
                    this.d = sw2Var.n();
                    this.c |= 1;
                } else if (iP == 56) {
                    int iM = sw2Var.m();
                    if (iM == 0 || iM == 1) {
                        this.e = iM;
                        this.c |= 2;
                    }
                } else if (iP == 64) {
                    int iM2 = sw2Var.m();
                    switch (iM2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                            this.k = iM2;
                            this.c |= 64;
                            break;
                    }
                } else if (iP == 74) {
                    this.h = sw2Var.o();
                    this.c |= 16;
                } else if (iP == 82) {
                    this.i = sw2Var.o();
                    this.c |= 32;
                } else if (!d(sw2Var, iP)) {
                }
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 4) != 0) {
            String str = this.f;
            py4Var.w(2, 2);
            py4Var.t(str);
        }
        if ((this.c & 8) != 0) {
            py4Var.u(this.g, 3);
        }
        sg1 sg1Var = this.j;
        if (sg1Var != null) {
            py4Var.s(5, sg1Var);
        }
        if ((this.c & 1) != 0) {
            py4Var.x(6, this.d);
        }
        if ((this.c & 2) != 0) {
            int i = this.e;
            py4Var.w(7, 0);
            py4Var.z(i);
        }
        if ((this.c & 64) != 0) {
            int i2 = this.k;
            py4Var.w(8, 0);
            py4Var.z(i2);
        }
        if ((this.c & 16) != 0) {
            String str2 = this.h;
            py4Var.w(9, 2);
            py4Var.t(str2);
        }
        if ((this.c & 32) != 0) {
            String str3 = this.i;
            py4Var.w(10, 2);
            py4Var.t(str3);
        }
        super.c(py4Var);
    }
}
