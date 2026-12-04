package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m0 f8832f = new m0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f8834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f8835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8837e;

    private m0() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i5) {
        int[] iArr = this.f8834b;
        if (i5 > iArr.length) {
            int i6 = this.f8833a;
            int i7 = i6 + (i6 / 2);
            if (i7 >= i5) {
                i5 = i7;
            }
            if (i5 < 8) {
                i5 = 8;
            }
            this.f8834b = Arrays.copyOf(iArr, i5);
            this.f8835c = Arrays.copyOf(this.f8835c, i5);
        }
    }

    public static m0 c() {
        return f8832f;
    }

    private static int f(int[] iArr, int i5) {
        int i6 = 17;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 = (i6 * 31) + iArr[i7];
        }
        return i6;
    }

    private static int g(Object[] objArr, int i5) {
        int iHashCode = 17;
        for (int i6 = 0; i6 < i5; i6++) {
            iHashCode = (iHashCode * 31) + objArr[i6].hashCode();
        }
        return iHashCode;
    }

    static m0 j(m0 m0Var, m0 m0Var2) {
        int i5 = m0Var.f8833a + m0Var2.f8833a;
        int[] iArrCopyOf = Arrays.copyOf(m0Var.f8834b, i5);
        System.arraycopy(m0Var2.f8834b, 0, iArrCopyOf, m0Var.f8833a, m0Var2.f8833a);
        Object[] objArrCopyOf = Arrays.copyOf(m0Var.f8835c, i5);
        System.arraycopy(m0Var2.f8835c, 0, objArrCopyOf, m0Var.f8833a, m0Var2.f8833a);
        return new m0(i5, iArrCopyOf, objArrCopyOf, true);
    }

    static m0 k() {
        return new m0();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (!objArr[i6].equals(objArr2[i6])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (iArr[i6] != iArr2[i6]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i5, Object obj, r0 r0Var) throws IOException {
        int iA = q0.a(i5);
        int iB = q0.b(i5);
        if (iB == 0) {
            r0Var.A(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            r0Var.x(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            r0Var.j(iA, (AbstractC0810g) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            r0Var.c(iA, ((Integer) obj).intValue());
        } else if (r0Var.y() == r0.a.ASCENDING) {
            r0Var.D(iA);
            ((m0) obj).r(r0Var);
            r0Var.I(iA);
        } else {
            r0Var.I(iA);
            ((m0) obj).r(r0Var);
            r0Var.D(iA);
        }
    }

    void a() {
        if (!this.f8837e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iX;
        int i5 = this.f8836d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f8833a; i7++) {
            int i8 = this.f8834b[i7];
            int iA = q0.a(i8);
            int iB = q0.b(i8);
            if (iB == 0) {
                iX = CodedOutputStream.X(iA, ((Long) this.f8835c[i7]).longValue());
            } else if (iB == 1) {
                iX = CodedOutputStream.o(iA, ((Long) this.f8835c[i7]).longValue());
            } else if (iB == 2) {
                iX = CodedOutputStream.g(iA, (AbstractC0810g) this.f8835c[i7]);
            } else if (iB == 3) {
                iX = (CodedOutputStream.U(iA) * 2) + ((m0) this.f8835c[i7]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iX = CodedOutputStream.m(iA, ((Integer) this.f8835c[i7]).intValue());
            }
            i6 += iX;
        }
        this.f8836d = i6;
        return i6;
    }

    public int e() {
        int i5 = this.f8836d;
        if (i5 != -1) {
            return i5;
        }
        int iJ = 0;
        for (int i6 = 0; i6 < this.f8833a; i6++) {
            iJ += CodedOutputStream.J(q0.a(this.f8834b[i6]), (AbstractC0810g) this.f8835c[i6]);
        }
        this.f8836d = iJ;
        return iJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        int i5 = this.f8833a;
        return i5 == m0Var.f8833a && o(this.f8834b, m0Var.f8834b, i5) && l(this.f8835c, m0Var.f8835c, this.f8833a);
    }

    public void h() {
        if (this.f8837e) {
            this.f8837e = false;
        }
    }

    public int hashCode() {
        int i5 = this.f8833a;
        return ((((527 + i5) * 31) + f(this.f8834b, i5)) * 31) + g(this.f8835c, this.f8833a);
    }

    m0 i(m0 m0Var) {
        if (m0Var.equals(c())) {
            return this;
        }
        a();
        int i5 = this.f8833a + m0Var.f8833a;
        b(i5);
        System.arraycopy(m0Var.f8834b, 0, this.f8834b, this.f8833a, m0Var.f8833a);
        System.arraycopy(m0Var.f8835c, 0, this.f8835c, this.f8833a, m0Var.f8833a);
        this.f8833a = i5;
        return this;
    }

    final void m(StringBuilder sb, int i5) {
        for (int i6 = 0; i6 < this.f8833a; i6++) {
            S.d(sb, i5, String.valueOf(q0.a(this.f8834b[i6])), this.f8835c[i6]);
        }
    }

    void n(int i5, Object obj) {
        a();
        b(this.f8833a + 1);
        int[] iArr = this.f8834b;
        int i6 = this.f8833a;
        iArr[i6] = i5;
        this.f8835c[i6] = obj;
        this.f8833a = i6 + 1;
    }

    void p(r0 r0Var) throws IOException {
        if (r0Var.y() == r0.a.DESCENDING) {
            for (int i5 = this.f8833a - 1; i5 >= 0; i5--) {
                r0Var.b(q0.a(this.f8834b[i5]), this.f8835c[i5]);
            }
            return;
        }
        for (int i6 = 0; i6 < this.f8833a; i6++) {
            r0Var.b(q0.a(this.f8834b[i6]), this.f8835c[i6]);
        }
    }

    public void r(r0 r0Var) throws IOException {
        if (this.f8833a == 0) {
            return;
        }
        if (r0Var.y() == r0.a.ASCENDING) {
            for (int i5 = 0; i5 < this.f8833a; i5++) {
                q(this.f8834b[i5], this.f8835c[i5], r0Var);
            }
            return;
        }
        for (int i6 = this.f8833a - 1; i6 >= 0; i6--) {
            q(this.f8834b[i6], this.f8835c[i6], r0Var);
        }
    }

    private m0(int i5, int[] iArr, Object[] objArr, boolean z4) {
        this.f8836d = -1;
        this.f8833a = i5;
        this.f8834b = iArr;
        this.f8835c = objArr;
        this.f8837e = z4;
    }
}
