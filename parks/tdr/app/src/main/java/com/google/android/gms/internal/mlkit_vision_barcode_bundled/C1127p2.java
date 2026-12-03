package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1127p2 {
    private static final C1127p2 f = new C1127p2(0, new int[0], new Object[0], false);
    private int a;
    private int[] b;
    private Object[] c;
    private int d;
    private boolean e;

    private C1127p2(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static C1127p2 c() {
        return f;
    }

    static C1127p2 e(C1127p2 c1127p2, C1127p2 c1127p3) {
        int i = c1127p2.a + c1127p3.a;
        int[] iArrCopyOf = Arrays.copyOf(c1127p2.b, i);
        System.arraycopy(c1127p3.b, 0, iArrCopyOf, c1127p2.a, c1127p3.a);
        Object[] objArrCopyOf = Arrays.copyOf(c1127p2.c, i);
        System.arraycopy(c1127p3.c, 0, objArrCopyOf, c1127p2.a, c1127p3.a);
        return new C1127p2(i, iArrCopyOf, objArrCopyOf, true);
    }

    static C1127p2 f() {
        return new C1127p2(0, new int[8], new Object[8], true);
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
        int iA;
        int iB;
        int iA2;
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
                    iA2 = K0.a(i9 << 3) + 8;
                } else if (i10 == 2) {
                    int i11 = i9 << 3;
                    D0 d0 = (D0) this.c[i3];
                    int iA3 = K0.a(i11);
                    int iH = d0.h();
                    iA2 = iA3 + K0.a(iH) + iH;
                } else if (i10 == 3) {
                    int iA4 = K0.a(i9 << 3);
                    iA = iA4 + iA4;
                    iB = ((C1127p2) this.c[i3]).a();
                } else {
                    if (i10 != 5) {
                        throw new IllegalStateException(new zzeq("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.c[i3]).getClass();
                    iA2 = K0.a(i9 << 3) + 4;
                }
                i2 += iA2;
            } else {
                int i12 = i9 << 3;
                long jLongValue = ((Long) this.c[i3]).longValue();
                iA = K0.a(i12);
                iB = K0.b(jLongValue);
            }
            iA2 = iA + iB;
            i2 += iA2;
        }
        this.d = i2;
        return i2;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2] >>> 3;
            D0 d0 = (D0) this.c[i2];
            int iA2 = K0.a(8);
            int iA3 = K0.a(16) + K0.a(i3);
            int iA4 = K0.a(24);
            int iH = d0.h();
            iA += iA2 + iA2 + iA3 + iA4 + K0.a(iH) + iH;
        }
        this.d = iA;
        return iA;
    }

    final C1127p2 d(C1127p2 c1127p2) {
        if (c1127p2.equals(f)) {
            return this;
        }
        g();
        int i = this.a + c1127p2.a;
        m(i);
        System.arraycopy(c1127p2.b, 0, this.b, this.a, c1127p2.a);
        System.arraycopy(c1127p2.c, 0, this.c, this.a, c1127p2.a);
        this.a = i;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1127p2)) {
            return false;
        }
        C1127p2 c1127p2 = (C1127p2) obj;
        int i = this.a;
        if (i == c1127p2.a) {
            int[] iArr = this.b;
            int[] iArr2 = c1127p2.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = c1127p2.c;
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
            K1.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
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

    final void k(E2 e2) throws IOException {
        for (int i = 0; i < this.a; i++) {
            e2.E(this.b[i] >>> 3, this.c[i]);
        }
    }

    public final void l(E2 e2) throws IOException {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    e2.c(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    e2.r(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    e2.J(i4, (D0) obj);
                } else if (i3 == 3) {
                    e2.y(i4);
                    ((C1127p2) obj).l(e2);
                    e2.j(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzeq("Protocol message tag had invalid wire type."));
                    }
                    e2.k(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    private C1127p2() {
        this(0, new int[8], new Object[8], true);
    }
}
