package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class y2 {
    private static final y2 f = new y2(0, new int[0], new Object[0], false);
    private int a;
    private int[] b;
    private Object[] c;
    private int d;
    private boolean e;

    private y2() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public static y2 c() {
        return f;
    }

    private static int f(int[] iArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        return i2;
    }

    private static int g(Object[] objArr, int i) {
        int iHashCode = 17;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + objArr[i2].hashCode();
        }
        return iHashCode;
    }

    static y2 j(y2 y2Var, y2 y2Var2) {
        int i = y2Var.a + y2Var2.a;
        int[] iArrCopyOf = Arrays.copyOf(y2Var.b, i);
        System.arraycopy(y2Var2.b, 0, iArrCopyOf, y2Var.a, y2Var2.a);
        Object[] objArrCopyOf = Arrays.copyOf(y2Var.c, i);
        System.arraycopy(y2Var2.c, 0, objArrCopyOf, y2Var.a, y2Var2.a);
        return new y2(i, iArrCopyOf, objArrCopyOf, true);
    }

    static y2 k() {
        return new y2();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i, Object obj, f3 f3Var) throws IOException {
        int iA = e3.a(i);
        int iB = e3.b(i);
        if (iB == 0) {
            f3Var.C(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            f3Var.m(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            f3Var.K(iA, (j) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(n0.e());
            }
            f3Var.c(iA, ((Integer) obj).intValue());
        } else if (f3Var.B() == f3.a.ASCENDING) {
            f3Var.p(iA);
            ((y2) obj).r(f3Var);
            f3Var.r(iA);
        } else {
            f3Var.r(iA);
            ((y2) obj).r(f3Var);
            f3Var.p(iA);
        }
    }

    void a() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iZ;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int iA = e3.a(i4);
            int iB = e3.b(i4);
            if (iB == 0) {
                iZ = m.Z(iA, ((Long) this.c[i3]).longValue());
            } else if (iB == 1) {
                iZ = m.p(iA, ((Long) this.c[i3]).longValue());
            } else if (iB == 2) {
                iZ = m.h(iA, (j) this.c[i3]);
            } else if (iB == 3) {
                iZ = (m.W(iA) * 2) + ((y2) this.c[i3]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(n0.e());
                }
                iZ = m.n(iA, ((Integer) this.c[i3]).intValue());
            }
            i2 += iZ;
        }
        this.d = i2;
        return i2;
    }

    public int e() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iL = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            iL += m.L(e3.a(this.b[i2]), (j) this.c[i2]);
        }
        this.d = iL;
        return iL;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof y2)) {
            return false;
        }
        y2 y2Var = (y2) obj;
        int i = this.a;
        return i == y2Var.a && o(this.b, y2Var.b, i) && l(this.c, y2Var.c, this.a);
    }

    public void h() {
        if (this.e) {
            this.e = false;
        }
    }

    public int hashCode() {
        int i = this.a;
        return ((((527 + i) * 31) + f(this.b, i)) * 31) + g(this.c, this.a);
    }

    y2 i(y2 y2Var) {
        if (y2Var.equals(c())) {
            return this;
        }
        a();
        int i = this.a + y2Var.a;
        b(i);
        System.arraycopy(y2Var.b, 0, this.b, this.a, y2Var.a);
        System.arraycopy(y2Var.c, 0, this.c, this.a, y2Var.a);
        this.a = i;
        return this;
    }

    final void m(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            m1.d(sb, i, String.valueOf(e3.a(this.b[i2])), this.c[i2]);
        }
    }

    void n(int i, Object obj) {
        a();
        b(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    void p(f3 f3Var) throws IOException {
        if (f3Var.B() == f3.a.DESCENDING) {
            for (int i = this.a - 1; i >= 0; i--) {
                f3Var.b(e3.a(this.b[i]), this.c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            f3Var.b(e3.a(this.b[i2]), this.c[i2]);
        }
    }

    public void r(f3 f3Var) throws IOException {
        if (this.a == 0) {
            return;
        }
        if (f3Var.B() == f3.a.ASCENDING) {
            for (int i = 0; i < this.a; i++) {
                q(this.b[i], this.c[i], f3Var);
            }
            return;
        }
        for (int i2 = this.a - 1; i2 >= 0; i2--) {
            q(this.b[i2], this.c[i2], f3Var);
        }
    }

    private y2(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }
}
