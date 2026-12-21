package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m0 f18184f = new m0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f18186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f18187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18189e;

    private m0() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i10) {
        int[] iArr = this.f18186b;
        if (i10 > iArr.length) {
            int i11 = this.f18185a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f18186b = Arrays.copyOf(iArr, i10);
            this.f18187c = Arrays.copyOf(this.f18187c, i10);
        }
    }

    public static m0 c() {
        return f18184f;
    }

    private static int f(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    private static int g(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    static m0 j(m0 m0Var, m0 m0Var2) {
        int i10 = m0Var.f18185a + m0Var2.f18185a;
        int[] iArrCopyOf = Arrays.copyOf(m0Var.f18186b, i10);
        System.arraycopy(m0Var2.f18186b, 0, iArrCopyOf, m0Var.f18185a, m0Var2.f18185a);
        Object[] objArrCopyOf = Arrays.copyOf(m0Var.f18187c, i10);
        System.arraycopy(m0Var2.f18187c, 0, objArrCopyOf, m0Var.f18185a, m0Var2.f18185a);
        return new m0(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static m0 k() {
        return new m0();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i10, Object obj, r0 r0Var) throws IOException {
        int iA = q0.a(i10);
        int iB = q0.b(i10);
        if (iB == 0) {
            r0Var.A(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            r0Var.x(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            r0Var.j(iA, (AbstractC2283g) obj);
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
        if (!this.f18189e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iX;
        int i10 = this.f18188d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f18185a; i12++) {
            int i13 = this.f18186b[i12];
            int iA = q0.a(i13);
            int iB = q0.b(i13);
            if (iB == 0) {
                iX = CodedOutputStream.X(iA, ((Long) this.f18187c[i12]).longValue());
            } else if (iB == 1) {
                iX = CodedOutputStream.o(iA, ((Long) this.f18187c[i12]).longValue());
            } else if (iB == 2) {
                iX = CodedOutputStream.g(iA, (AbstractC2283g) this.f18187c[i12]);
            } else if (iB == 3) {
                iX = (CodedOutputStream.U(iA) * 2) + ((m0) this.f18187c[i12]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iX = CodedOutputStream.m(iA, ((Integer) this.f18187c[i12]).intValue());
            }
            i11 += iX;
        }
        this.f18188d = i11;
        return i11;
    }

    public int e() {
        int i10 = this.f18188d;
        if (i10 != -1) {
            return i10;
        }
        int iJ = 0;
        for (int i11 = 0; i11 < this.f18185a; i11++) {
            iJ += CodedOutputStream.J(q0.a(this.f18186b[i11]), (AbstractC2283g) this.f18187c[i11]);
        }
        this.f18188d = iJ;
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
        int i10 = this.f18185a;
        return i10 == m0Var.f18185a && o(this.f18186b, m0Var.f18186b, i10) && l(this.f18187c, m0Var.f18187c, this.f18185a);
    }

    public void h() {
        if (this.f18189e) {
            this.f18189e = false;
        }
    }

    public int hashCode() {
        int i10 = this.f18185a;
        return ((((527 + i10) * 31) + f(this.f18186b, i10)) * 31) + g(this.f18187c, this.f18185a);
    }

    m0 i(m0 m0Var) {
        if (m0Var.equals(c())) {
            return this;
        }
        a();
        int i10 = this.f18185a + m0Var.f18185a;
        b(i10);
        System.arraycopy(m0Var.f18186b, 0, this.f18186b, this.f18185a, m0Var.f18185a);
        System.arraycopy(m0Var.f18187c, 0, this.f18187c, this.f18185a, m0Var.f18185a);
        this.f18185a = i10;
        return this;
    }

    final void m(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f18185a; i11++) {
            S.d(sb2, i10, String.valueOf(q0.a(this.f18186b[i11])), this.f18187c[i11]);
        }
    }

    void n(int i10, Object obj) {
        a();
        b(this.f18185a + 1);
        int[] iArr = this.f18186b;
        int i11 = this.f18185a;
        iArr[i11] = i10;
        this.f18187c[i11] = obj;
        this.f18185a = i11 + 1;
    }

    void p(r0 r0Var) throws IOException {
        if (r0Var.y() == r0.a.DESCENDING) {
            for (int i10 = this.f18185a - 1; i10 >= 0; i10--) {
                r0Var.b(q0.a(this.f18186b[i10]), this.f18187c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f18185a; i11++) {
            r0Var.b(q0.a(this.f18186b[i11]), this.f18187c[i11]);
        }
    }

    public void r(r0 r0Var) throws IOException {
        if (this.f18185a == 0) {
            return;
        }
        if (r0Var.y() == r0.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f18185a; i10++) {
                q(this.f18186b[i10], this.f18187c[i10], r0Var);
            }
            return;
        }
        for (int i11 = this.f18185a - 1; i11 >= 0; i11--) {
            q(this.f18186b[i11], this.f18187c[i11], r0Var);
        }
    }

    private m0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f18188d = -1;
        this.f18185a = i10;
        this.f18186b = iArr;
        this.f18187c = objArr;
        this.f18189e = z10;
    }
}
