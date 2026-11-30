package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p8 extends dx2 {
    public static volatile p8[] g;
    public int c = 0;
    public int d = 0;
    public String e = Utils.Str.EMPTY_STRING;
    public String f = Utils.Str.EMPTY_STRING;

    public p8() {
        this.b = null;
        this.a = -1;
    }

    public static p8[] f() {
        if (g == null) {
            synchronized (a12.b) {
                try {
                    if (g == null) {
                        g = new p8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.b(1, this.d);
        }
        if ((this.c & 2) != 0) {
            iA += py4.g(2, this.e);
        }
        return (this.c & 4) != 0 ? py4.g(3, this.f) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP != 0) {
                if (iP == 8) {
                    int iM = sw2Var.m();
                    switch (iM) {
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
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                            this.d = iM;
                            this.c |= 1;
                            break;
                    }
                } else if (iP == 18) {
                    this.e = sw2Var.o();
                    this.c |= 2;
                } else if (iP == 26) {
                    this.f = sw2Var.o();
                    this.c |= 4;
                } else if (!d(sw2Var, iP)) {
                }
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
        if ((this.c & 4) != 0) {
            String str2 = this.f;
            py4Var.w(3, 2);
            py4Var.t(str2);
        }
        super.c(py4Var);
    }
}
