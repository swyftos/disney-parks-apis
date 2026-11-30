package com.snap.camerakit.internal;

import android.util.Pair;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class xh3 extends ps2 {
    public final int b;
    public final lg4 c;

    public xh3(lg4 lg4Var) {
        this.c = lg4Var;
        this.b = lg4Var.a();
    }

    public static Object p(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    public static Object t(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object v(Object obj) {
        return ((Pair) obj).first;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x002e, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x002e, code lost:
    
        r0 = r0 + 1;
     */
    @Override // com.snap.camerakit.internal.ps2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(int i, int i2, boolean z) {
        int iC;
        int iS = s(i);
        int iX = x(iS);
        int iB = y(iS).b(i - iX, i2 == 2 ? 0 : i2, z);
        if (iB != -1) {
            return iX + iB;
        }
        if (z) {
            iC = this.c.c(iS);
        } else {
            iC = iS < this.b + (-1) ? iC + 1 : -1;
        }
        while (iC != -1 && y(iC).o()) {
            if (z) {
                iC = this.c.c(iC);
            } else if (iC < this.b - 1) {
            }
        }
        if (iC != -1) {
            return y(iC).e(z) + x(iC);
        }
        if (i2 == 2) {
            return e(z);
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int d(Object obj) {
        int iD;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iR = r(obj2);
        if (iR == -1 || (iD = y(iR).d(obj3)) == -1) {
            return -1;
        }
        return w(iR) + iD;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int e(boolean z) {
        if (this.b == 0) {
            return -1;
        }
        int iB = z ? this.c.b() : 0;
        while (y(iB).o()) {
            if (z) {
                iB = this.c.c(iB);
            } else {
                iB = iB < this.b + (-1) ? iB + 1 : -1;
            }
            if (iB == -1) {
                return -1;
            }
        }
        return y(iB).e(z) + x(iB);
    }

    @Override // com.snap.camerakit.internal.ps2
    public final dy1 h(int i, dy1 dy1Var, boolean z) {
        int iQ = q(i);
        int iX = x(iQ);
        y(iQ).h(i - w(iQ), dy1Var, z);
        dy1Var.c += iX;
        if (z) {
            Object objU = u(iQ);
            Object obj = dy1Var.b;
            obj.getClass();
            dy1Var.b = Pair.create(objU, obj);
        }
        return dy1Var;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final dy1 i(Object obj, dy1 dy1Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iR = r(obj2);
        int iX = x(iR);
        y(iR).i(obj3, dy1Var);
        dy1Var.c += iX;
        dy1Var.b = obj;
        return dy1Var;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final di2 j(int i, di2 di2Var, long j) {
        int iS = s(i);
        int iX = x(iS);
        int iW = w(iS);
        y(iS).j(i - iX, di2Var, j);
        Object objU = u(iS);
        if (!di2.p.equals(di2Var.a)) {
            objU = Pair.create(objU, di2Var.a);
        }
        di2Var.a = objU;
        di2Var.m += iW;
        di2Var.n += iW;
        return di2Var;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final Object k(int i) {
        int iQ = q(i);
        return Pair.create(u(iQ), y(iQ).k(i - w(iQ)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x002a, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x002a, code lost:
    
        r0 = r0 - 1;
     */
    @Override // com.snap.camerakit.internal.ps2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m(int i, int i2, boolean z) {
        int iD;
        int iS = s(i);
        int iX = x(iS);
        int iM = y(iS).m(i - iX, i2 == 2 ? 0 : i2, z);
        if (iM != -1) {
            return iX + iM;
        }
        if (z) {
            iD = this.c.d(iS);
        } else {
            iD = iS > 0 ? iD - 1 : -1;
        }
        while (iD != -1 && y(iD).o()) {
            if (z) {
                iD = this.c.d(iD);
            } else if (iD > 0) {
            }
        }
        if (iD != -1) {
            return y(iD).n(z) + x(iD);
        }
        if (i2 == 2) {
            return n(z);
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int n(boolean z) {
        int i = this.b;
        if (i == 0) {
            return -1;
        }
        int iC = z ? this.c.c() : i - 1;
        while (y(iC).o()) {
            if (z) {
                iC = this.c.d(iC);
            } else {
                iC = iC > 0 ? iC - 1 : -1;
            }
            if (iC == -1) {
                return -1;
            }
        }
        return y(iC).n(z) + x(iC);
    }

    public abstract int q(int i);

    public abstract int r(Object obj);

    public abstract int s(int i);

    public abstract Object u(int i);

    public abstract int w(int i);

    public abstract int x(int i);

    public abstract ps2 y(int i);
}
