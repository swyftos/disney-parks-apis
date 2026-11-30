package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class o1 {
    private static final o1 f = new o1(0, new int[0], new Object[0], false);
    private int a;
    private int[] b;
    private Object[] c;
    private int d;
    private boolean e;

    private o1() {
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

    public static o1 c() {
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

    static o1 j(o1 o1Var, o1 o1Var2) {
        int i = o1Var.a + o1Var2.a;
        int[] iArrCopyOf = Arrays.copyOf(o1Var.b, i);
        System.arraycopy(o1Var2.b, 0, iArrCopyOf, o1Var.a, o1Var2.a);
        Object[] objArrCopyOf = Arrays.copyOf(o1Var.c, i);
        System.arraycopy(o1Var2.c, 0, objArrCopyOf, o1Var.a, o1Var2.a);
        return new o1(i, iArrCopyOf, objArrCopyOf, true);
    }

    static o1 k() {
        return new o1();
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

    private static void q(int i, Object obj, t1 t1Var) throws IOException {
        int iA = s1.a(i);
        int iB = s1.b(i);
        if (iB == 0) {
            t1Var.C(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            t1Var.m(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            t1Var.O(iA, (h) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(b0.e());
            }
            t1Var.c(iA, ((Integer) obj).intValue());
        } else if (t1Var.B() == t1.a.ASCENDING) {
            t1Var.p(iA);
            ((o1) obj).r(t1Var);
            t1Var.r(iA);
        } else {
            t1Var.r(iA);
            ((o1) obj).r(t1Var);
            t1Var.p(iA);
        }
    }

    void a() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iW;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int iA = s1.a(i4);
            int iB = s1.b(i4);
            if (iB == 0) {
                iW = k.W(iA, ((Long) this.c[i3]).longValue());
            } else if (iB == 1) {
                iW = k.o(iA, ((Long) this.c[i3]).longValue());
            } else if (iB == 2) {
                iW = k.g(iA, (h) this.c[i3]);
            } else if (iB == 3) {
                iW = (k.T(iA) * 2) + ((o1) this.c[i3]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(b0.e());
                }
                iW = k.m(iA, ((Integer) this.c[i3]).intValue());
            }
            i2 += iW;
        }
        this.d = i2;
        return i2;
    }

    public int e() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int I = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            I += k.I(s1.a(this.b[i2]), (h) this.c[i2]);
        }
        this.d = I;
        return I;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        int i = this.a;
        return i == o1Var.a && o(this.b, o1Var.b, i) && l(this.c, o1Var.c, this.a);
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

    o1 i(o1 o1Var) {
        if (o1Var.equals(c())) {
            return this;
        }
        a();
        int i = this.a + o1Var.a;
        b(i);
        System.arraycopy(o1Var.b, 0, this.b, this.a, o1Var.a);
        System.arraycopy(o1Var.c, 0, this.c, this.a, o1Var.a);
        this.a = i;
        return this;
    }

    final void m(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            u0.d(sb, i, String.valueOf(s1.a(this.b[i2])), this.c[i2]);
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

    void p(t1 t1Var) throws IOException {
        if (t1Var.B() == t1.a.DESCENDING) {
            for (int i = this.a - 1; i >= 0; i--) {
                t1Var.b(s1.a(this.b[i]), this.c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            t1Var.b(s1.a(this.b[i2]), this.c[i2]);
        }
    }

    public void r(t1 t1Var) throws IOException {
        if (this.a == 0) {
            return;
        }
        if (t1Var.B() == t1.a.ASCENDING) {
            for (int i = 0; i < this.a; i++) {
                q(this.b[i], this.c[i], t1Var);
            }
            return;
        }
        for (int i2 = this.a - 1; i2 >= 0; i2--) {
            q(this.b[i2], this.c[i2], t1Var);
        }
    }

    private o1(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }
}
