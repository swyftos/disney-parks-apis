package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C2 f28770f = new C2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f28772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f28773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f28774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f28775e;

    private C2(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f28774d = -1;
        this.f28771a = i10;
        this.f28772b = iArr;
        this.f28773c = objArr;
        this.f28775e = z10;
    }

    public static C2 c() {
        return f28770f;
    }

    static C2 e(C2 c10, C2 c11) {
        int i10 = c10.f28771a + c11.f28771a;
        int[] iArrCopyOf = Arrays.copyOf(c10.f28772b, i10);
        System.arraycopy(c11.f28772b, 0, iArrCopyOf, c10.f28771a, c11.f28771a);
        Object[] objArrCopyOf = Arrays.copyOf(c10.f28773c, i10);
        System.arraycopy(c11.f28773c, 0, objArrCopyOf, c10.f28771a, c11.f28771a);
        return new C2(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static C2 f() {
        return new C2(0, new int[8], new Object[8], true);
    }

    private final void m(int i10) {
        int[] iArr = this.f28772b;
        if (i10 > iArr.length) {
            int i11 = this.f28771a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f28772b = Arrays.copyOf(iArr, i10);
            this.f28773c = Arrays.copyOf(this.f28773c, i10);
        }
    }

    public final int a() {
        int iC;
        int iD;
        int iC2;
        int i10 = this.f28774d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f28771a; i12++) {
            int i13 = this.f28772b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f28773c[i12]).getClass();
                    iC2 = AbstractC3014j1.c(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    AbstractC2984d1 abstractC2984d1 = (AbstractC2984d1) this.f28773c[i12];
                    int iC3 = AbstractC3014j1.c(i16);
                    int iG = abstractC2984d1.g();
                    iC2 = iC3 + AbstractC3014j1.c(iG) + iG;
                } else if (i15 == 3) {
                    int iC4 = AbstractC3014j1.c(i14 << 3);
                    iC = iC4 + iC4;
                    iD = ((C2) this.f28773c[i12]).a();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(new zzfp("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f28773c[i12]).getClass();
                    iC2 = AbstractC3014j1.c(i14 << 3) + 4;
                }
                i11 += iC2;
            } else {
                int i17 = i14 << 3;
                long jLongValue = ((Long) this.f28773c[i12]).longValue();
                iC = AbstractC3014j1.c(i17);
                iD = AbstractC3014j1.d(jLongValue);
            }
            iC2 = iC + iD;
            i11 += iC2;
        }
        this.f28774d = i11;
        return i11;
    }

    public final int b() {
        int i10 = this.f28774d;
        if (i10 != -1) {
            return i10;
        }
        int iC = 0;
        for (int i11 = 0; i11 < this.f28771a; i11++) {
            int i12 = this.f28772b[i11] >>> 3;
            AbstractC2984d1 abstractC2984d1 = (AbstractC2984d1) this.f28773c[i11];
            int iC2 = AbstractC3014j1.c(8);
            int iC3 = AbstractC3014j1.c(16) + AbstractC3014j1.c(i12);
            int iC4 = AbstractC3014j1.c(24);
            int iG = abstractC2984d1.g();
            iC += iC2 + iC2 + iC3 + iC4 + AbstractC3014j1.c(iG) + iG;
        }
        this.f28774d = iC;
        return iC;
    }

    final C2 d(C2 c10) {
        if (c10.equals(f28770f)) {
            return this;
        }
        g();
        int i10 = this.f28771a + c10.f28771a;
        m(i10);
        System.arraycopy(c10.f28772b, 0, this.f28772b, this.f28771a, c10.f28771a);
        System.arraycopy(c10.f28773c, 0, this.f28773c, this.f28771a, c10.f28771a);
        this.f28771a = i10;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2)) {
            return false;
        }
        C2 c10 = (C2) obj;
        int i10 = this.f28771a;
        if (i10 == c10.f28771a) {
            int[] iArr = this.f28772b;
            int[] iArr2 = c10.f28772b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f28773c;
            Object[] objArr2 = c10.f28773c;
            int i12 = this.f28771a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    final void g() {
        if (!this.f28775e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f28775e) {
            this.f28775e = false;
        }
    }

    public final int hashCode() {
        int i10 = this.f28771a;
        int i11 = i10 + 527;
        int[] iArr = this.f28772b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.f28773c;
        int i15 = this.f28771a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    final void i(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f28771a; i11++) {
            C3005h2.b(sb2, i10, String.valueOf(this.f28772b[i11] >>> 3), this.f28773c[i11]);
        }
    }

    final void j(int i10, Object obj) {
        g();
        m(this.f28771a + 1);
        int[] iArr = this.f28772b;
        int i11 = this.f28771a;
        iArr[i11] = i10;
        this.f28773c[i11] = obj;
        this.f28771a = i11 + 1;
    }

    final void k(O2 o10) throws IOException {
        for (int i10 = 0; i10 < this.f28771a; i10++) {
            o10.E(this.f28772b[i10] >>> 3, this.f28773c[i10]);
        }
    }

    public final void l(O2 o10) throws IOException {
        if (this.f28771a != 0) {
            for (int i10 = 0; i10 < this.f28771a; i10++) {
                int i11 = this.f28772b[i10];
                Object obj = this.f28773c[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    o10.c(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    o10.r(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    o10.J(i13, (AbstractC2984d1) obj);
                } else if (i12 == 3) {
                    o10.y(i13);
                    ((C2) obj).l(o10);
                    o10.j(i13);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new zzfp("Protocol message tag had invalid wire type."));
                    }
                    o10.k(i13, ((Integer) obj).intValue());
                }
            }
        }
    }

    private C2() {
        this(0, new int[8], new Object[8], true);
    }
}
