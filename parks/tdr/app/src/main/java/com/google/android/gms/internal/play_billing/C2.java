package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C2 {
    private static final C2 f = new C2(0, new int[0], new Object[0], false);
    private int a;
    private int[] b;
    private Object[] c;
    private int d;
    private boolean e;

    private C2(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static C2 c() {
        return f;
    }

    static C2 e(C2 c2, C2 c3) {
        int i = c2.a + c3.a;
        int[] iArrCopyOf = Arrays.copyOf(c2.b, i);
        System.arraycopy(c3.b, 0, iArrCopyOf, c2.a, c3.a);
        Object[] objArrCopyOf = Arrays.copyOf(c2.c, i);
        System.arraycopy(c3.c, 0, objArrCopyOf, c2.a, c3.a);
        return new C2(i, iArrCopyOf, objArrCopyOf, true);
    }

    static C2 f() {
        return new C2(0, new int[8], new Object[8], true);
    }

    private final void m(int i) {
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

    public final int a() {
        int iC;
        int iD;
        int iC2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i9 = i4 >>> 3;
            int i10 = i4 & 7;
            if (i10 != 0) {
                if (i10 == 1) {
                    ((Long) this.c[i3]).getClass();
                    iC2 = AbstractC1225j1.c(i9 << 3) + 8;
                } else if (i10 == 2) {
                    int i11 = i9 << 3;
                    AbstractC1195d1 abstractC1195d1 = (AbstractC1195d1) this.c[i3];
                    int iC3 = AbstractC1225j1.c(i11);
                    int iG = abstractC1195d1.g();
                    iC2 = iC3 + AbstractC1225j1.c(iG) + iG;
                } else if (i10 == 3) {
                    int iC4 = AbstractC1225j1.c(i9 << 3);
                    iC = iC4 + iC4;
                    iD = ((C2) this.c[i3]).a();
                } else {
                    if (i10 != 5) {
                        throw new IllegalStateException(new zzfp("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.c[i3]).getClass();
                    iC2 = AbstractC1225j1.c(i9 << 3) + 4;
                }
                i2 += iC2;
            } else {
                int i12 = i9 << 3;
                long jLongValue = ((Long) this.c[i3]).longValue();
                iC = AbstractC1225j1.c(i12);
                iD = AbstractC1225j1.d(jLongValue);
            }
            iC2 = iC + iD;
            i2 += iC2;
        }
        this.d = i2;
        return i2;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iC = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2] >>> 3;
            AbstractC1195d1 abstractC1195d1 = (AbstractC1195d1) this.c[i2];
            int iC2 = AbstractC1225j1.c(8);
            int iC3 = AbstractC1225j1.c(16) + AbstractC1225j1.c(i3);
            int iC4 = AbstractC1225j1.c(24);
            int iG = abstractC1195d1.g();
            iC += iC2 + iC2 + iC3 + iC4 + AbstractC1225j1.c(iG) + iG;
        }
        this.d = iC;
        return iC;
    }

    final C2 d(C2 c2) {
        if (c2.equals(f)) {
            return this;
        }
        g();
        int i = this.a + c2.a;
        m(i);
        System.arraycopy(c2.b, 0, this.b, this.a, c2.a);
        System.arraycopy(c2.c, 0, this.c, this.a, c2.a);
        this.a = i;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2)) {
            return false;
        }
        C2 c2 = (C2) obj;
        int i = this.a;
        if (i == c2.a) {
            int[] iArr = this.b;
            int[] iArr2 = c2.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = c2.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    final void g() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.e) {
            this.e = false;
        }
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i9 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i10 = this.a;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return i9 + iHashCode;
    }

    final void i(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            C1216h2.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    final void j(int i, Object obj) {
        g();
        m(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    final void k(O2 o2) throws IOException {
        for (int i = 0; i < this.a; i++) {
            o2.E(this.b[i] >>> 3, this.c[i]);
        }
    }

    public final void l(O2 o2) throws IOException {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    o2.c(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    o2.r(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    o2.J(i4, (AbstractC1195d1) obj);
                } else if (i3 == 3) {
                    o2.y(i4);
                    ((C2) obj).l(o2);
                    o2.j(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzfp("Protocol message tag had invalid wire type."));
                    }
                    o2.k(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    private C2() {
        this(0, new int[8], new Object[8], true);
    }
}
