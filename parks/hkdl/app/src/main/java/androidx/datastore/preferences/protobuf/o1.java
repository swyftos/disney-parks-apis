package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final o1 f7820f = new o1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f7822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f7823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7825e;

    private o1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i6) {
        int[] iArr = this.f7822b;
        if (i6 > iArr.length) {
            int i7 = this.f7821a;
            int i8 = i7 + (i7 / 2);
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f7822b = Arrays.copyOf(iArr, i6);
            this.f7823c = Arrays.copyOf(this.f7823c, i6);
        }
    }

    public static o1 c() {
        return f7820f;
    }

    private static int f(int[] iArr, int i6) {
        int i7 = 17;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 = (i7 * 31) + iArr[i8];
        }
        return i7;
    }

    private static int g(Object[] objArr, int i6) {
        int iHashCode = 17;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return iHashCode;
    }

    static o1 j(o1 o1Var, o1 o1Var2) {
        int i6 = o1Var.f7821a + o1Var2.f7821a;
        int[] iArrCopyOf = Arrays.copyOf(o1Var.f7822b, i6);
        System.arraycopy(o1Var2.f7822b, 0, iArrCopyOf, o1Var.f7821a, o1Var2.f7821a);
        Object[] objArrCopyOf = Arrays.copyOf(o1Var.f7823c, i6);
        System.arraycopy(o1Var2.f7823c, 0, objArrCopyOf, o1Var.f7821a, o1Var2.f7821a);
        return new o1(i6, iArrCopyOf, objArrCopyOf, true);
    }

    static o1 k() {
        return new o1();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (!objArr[i7].equals(objArr2[i7])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (iArr[i7] != iArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i6, Object obj, t1 t1Var) throws IOException {
        int iA = s1.a(i6);
        int iB = s1.b(i6);
        if (iB == 0) {
            t1Var.C(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            t1Var.m(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            t1Var.J(iA, (g) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(a0.e());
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
        if (!this.f7825e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iX;
        int i6 = this.f7824d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f7821a; i8++) {
            int i9 = this.f7822b[i8];
            int iA = s1.a(i9);
            int iB = s1.b(i9);
            if (iB == 0) {
                iX = j.X(iA, ((Long) this.f7823c[i8]).longValue());
            } else if (iB == 1) {
                iX = j.o(iA, ((Long) this.f7823c[i8]).longValue());
            } else if (iB == 2) {
                iX = j.g(iA, (g) this.f7823c[i8]);
            } else if (iB == 3) {
                iX = (j.U(iA) * 2) + ((o1) this.f7823c[i8]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(a0.e());
                }
                iX = j.m(iA, ((Integer) this.f7823c[i8]).intValue());
            }
            i7 += iX;
        }
        this.f7824d = i7;
        return i7;
    }

    public int e() {
        int i6 = this.f7824d;
        if (i6 != -1) {
            return i6;
        }
        int iJ = 0;
        for (int i7 = 0; i7 < this.f7821a; i7++) {
            iJ += j.J(s1.a(this.f7822b[i7]), (g) this.f7823c[i7]);
        }
        this.f7824d = iJ;
        return iJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        int i6 = this.f7821a;
        return i6 == o1Var.f7821a && o(this.f7822b, o1Var.f7822b, i6) && l(this.f7823c, o1Var.f7823c, this.f7821a);
    }

    public void h() {
        if (this.f7825e) {
            this.f7825e = false;
        }
    }

    public int hashCode() {
        int i6 = this.f7821a;
        return ((((527 + i6) * 31) + f(this.f7822b, i6)) * 31) + g(this.f7823c, this.f7821a);
    }

    o1 i(o1 o1Var) {
        if (o1Var.equals(c())) {
            return this;
        }
        a();
        int i6 = this.f7821a + o1Var.f7821a;
        b(i6);
        System.arraycopy(o1Var.f7822b, 0, this.f7822b, this.f7821a, o1Var.f7821a);
        System.arraycopy(o1Var.f7823c, 0, this.f7823c, this.f7821a, o1Var.f7821a);
        this.f7821a = i6;
        return this;
    }

    final void m(StringBuilder sb, int i6) {
        for (int i7 = 0; i7 < this.f7821a; i7++) {
            t0.d(sb, i6, String.valueOf(s1.a(this.f7822b[i7])), this.f7823c[i7]);
        }
    }

    void n(int i6, Object obj) {
        a();
        b(this.f7821a + 1);
        int[] iArr = this.f7822b;
        int i7 = this.f7821a;
        iArr[i7] = i6;
        this.f7823c[i7] = obj;
        this.f7821a = i7 + 1;
    }

    void p(t1 t1Var) throws IOException {
        if (t1Var.B() == t1.a.DESCENDING) {
            for (int i6 = this.f7821a - 1; i6 >= 0; i6--) {
                t1Var.b(s1.a(this.f7822b[i6]), this.f7823c[i6]);
            }
            return;
        }
        for (int i7 = 0; i7 < this.f7821a; i7++) {
            t1Var.b(s1.a(this.f7822b[i7]), this.f7823c[i7]);
        }
    }

    public void r(t1 t1Var) throws IOException {
        if (this.f7821a == 0) {
            return;
        }
        if (t1Var.B() == t1.a.ASCENDING) {
            for (int i6 = 0; i6 < this.f7821a; i6++) {
                q(this.f7822b[i6], this.f7823c[i6], t1Var);
            }
            return;
        }
        for (int i7 = this.f7821a - 1; i7 >= 0; i7--) {
            q(this.f7822b[i7], this.f7823c[i7], t1Var);
        }
    }

    private o1(int i6, int[] iArr, Object[] objArr, boolean z6) {
        this.f7824d = -1;
        this.f7821a = i6;
        this.f7822b = iArr;
        this.f7823c = objArr;
        this.f7825e = z6;
    }
}
