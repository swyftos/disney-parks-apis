package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q4 {
    private static final Q4 f = new Q4(0, new int[0], new Object[0], false);
    private int a;
    private int[] b;
    private Object[] c;
    private int d;
    private boolean e;

    private Q4(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static Q4 c() {
        return f;
    }

    static Q4 d(Q4 q4, Q4 q9) {
        int i = q4.a + q9.a;
        int[] iArrCopyOf = Arrays.copyOf(q4.b, i);
        System.arraycopy(q9.b, 0, iArrCopyOf, q4.a, q9.a);
        Object[] objArrCopyOf = Arrays.copyOf(q4.c, i);
        System.arraycopy(q9.c, 0, objArrCopyOf, q4.a, q9.a);
        return new Q4(i, iArrCopyOf, objArrCopyOf, true);
    }

    static Q4 e() {
        return new Q4(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA3 = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i9 = i3 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 == 2) {
                        AbstractC0932j3 abstractC0932j3 = (AbstractC0932j3) this.c[i2];
                        int iA4 = AbstractC0984q3.a(i4 << 3);
                        int iG = abstractC0932j3.g();
                        iA3 += iA4 + AbstractC0984q3.a(iG) + iG;
                    } else if (i9 == 3) {
                        int iD = AbstractC0984q3.D(i4);
                        iA = iD + iD;
                        iB = ((Q4) this.c[i2]).a();
                    } else {
                        if (i9 != 5) {
                            throw new IllegalStateException(zzko.a());
                        }
                        ((Integer) this.c[i2]).getClass();
                        iA2 = AbstractC0984q3.a(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iA2 = AbstractC0984q3.a(i4 << 3) + 8;
                }
                iA3 += iA2;
            } else {
                long jLongValue = ((Long) this.c[i2]).longValue();
                iA = AbstractC0984q3.a(i4 << 3);
                iB = AbstractC0984q3.b(jLongValue);
            }
            iA2 = iA + iB;
            iA3 += iA2;
        }
        this.d = iA3;
        return iA3;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            AbstractC0932j3 abstractC0932j3 = (AbstractC0932j3) this.c[i2];
            int iA2 = AbstractC0984q3.a(8);
            int iG = abstractC0932j3.g();
            iA += iA2 + iA2 + AbstractC0984q3.a(16) + AbstractC0984q3.a(i3 >>> 3) + AbstractC0984q3.a(24) + AbstractC0984q3.a(iG) + iG;
        }
        this.d = iA;
        return iA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Q4)) {
            return false;
        }
        Q4 q4 = (Q4) obj;
        int i = this.a;
        if (i == q4.a) {
            int[] iArr = this.b;
            int[] iArr2 = q4.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = q4.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f() {
        this.e = false;
    }

    final void g(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            C0978p4.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    final void h(int i, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.b = Arrays.copyOf(iArr, i3);
            this.c = Arrays.copyOf(this.c, i3);
        }
        int[] iArr2 = this.b;
        int i4 = this.a;
        iArr2[i4] = i;
        this.c[i4] = obj;
        this.a = i4 + 1;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i9 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i10 = this.a;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return i9 + iHashCode;
    }

    public final void i(InterfaceC0926i5 interfaceC0926i5) throws IOException {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    interfaceC0926i5.c(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    interfaceC0926i5.r(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    interfaceC0926i5.u(i3, (AbstractC0932j3) obj);
                } else if (i4 == 3) {
                    interfaceC0926i5.y(i3);
                    ((Q4) obj).i(interfaceC0926i5);
                    interfaceC0926i5.j(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(zzko.a());
                    }
                    interfaceC0926i5.k(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    private Q4() {
        this(0, new int[8], new Object[8], true);
    }
}
