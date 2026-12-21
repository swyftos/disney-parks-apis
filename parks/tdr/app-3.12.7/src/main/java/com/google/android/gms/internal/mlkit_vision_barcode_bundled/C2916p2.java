package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2916p2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C2916p2 f28669f = new C2916p2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f28671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f28672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f28673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f28674e;

    private C2916p2(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f28673d = -1;
        this.f28670a = i10;
        this.f28671b = iArr;
        this.f28672c = objArr;
        this.f28674e = z10;
    }

    public static C2916p2 c() {
        return f28669f;
    }

    static C2916p2 e(C2916p2 c2916p2, C2916p2 c2916p3) {
        int i10 = c2916p2.f28670a + c2916p3.f28670a;
        int[] iArrCopyOf = Arrays.copyOf(c2916p2.f28671b, i10);
        System.arraycopy(c2916p3.f28671b, 0, iArrCopyOf, c2916p2.f28670a, c2916p3.f28670a);
        Object[] objArrCopyOf = Arrays.copyOf(c2916p2.f28672c, i10);
        System.arraycopy(c2916p3.f28672c, 0, objArrCopyOf, c2916p2.f28670a, c2916p3.f28670a);
        return new C2916p2(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static C2916p2 f() {
        return new C2916p2(0, new int[8], new Object[8], true);
    }

    private final void m(int i10) {
        int[] iArr = this.f28671b;
        if (i10 > iArr.length) {
            int i11 = this.f28670a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f28671b = Arrays.copyOf(iArr, i10);
            this.f28672c = Arrays.copyOf(this.f28672c, i10);
        }
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i10 = this.f28673d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f28670a; i12++) {
            int i13 = this.f28671b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f28672c[i12]).getClass();
                    iA2 = K0.a(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    D0 d10 = (D0) this.f28672c[i12];
                    int iA3 = K0.a(i16);
                    int iH = d10.h();
                    iA2 = iA3 + K0.a(iH) + iH;
                } else if (i15 == 3) {
                    int iA4 = K0.a(i14 << 3);
                    iA = iA4 + iA4;
                    iB = ((C2916p2) this.f28672c[i12]).a();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(new zzeq("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f28672c[i12]).getClass();
                    iA2 = K0.a(i14 << 3) + 4;
                }
                i11 += iA2;
            } else {
                int i17 = i14 << 3;
                long jLongValue = ((Long) this.f28672c[i12]).longValue();
                iA = K0.a(i17);
                iB = K0.b(jLongValue);
            }
            iA2 = iA + iB;
            i11 += iA2;
        }
        this.f28673d = i11;
        return i11;
    }

    public final int b() {
        int i10 = this.f28673d;
        if (i10 != -1) {
            return i10;
        }
        int iA = 0;
        for (int i11 = 0; i11 < this.f28670a; i11++) {
            int i12 = this.f28671b[i11] >>> 3;
            D0 d10 = (D0) this.f28672c[i11];
            int iA2 = K0.a(8);
            int iA3 = K0.a(16) + K0.a(i12);
            int iA4 = K0.a(24);
            int iH = d10.h();
            iA += iA2 + iA2 + iA3 + iA4 + K0.a(iH) + iH;
        }
        this.f28673d = iA;
        return iA;
    }

    final C2916p2 d(C2916p2 c2916p2) {
        if (c2916p2.equals(f28669f)) {
            return this;
        }
        g();
        int i10 = this.f28670a + c2916p2.f28670a;
        m(i10);
        System.arraycopy(c2916p2.f28671b, 0, this.f28671b, this.f28670a, c2916p2.f28670a);
        System.arraycopy(c2916p2.f28672c, 0, this.f28672c, this.f28670a, c2916p2.f28670a);
        this.f28670a = i10;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2916p2)) {
            return false;
        }
        C2916p2 c2916p2 = (C2916p2) obj;
        int i10 = this.f28670a;
        if (i10 == c2916p2.f28670a) {
            int[] iArr = this.f28671b;
            int[] iArr2 = c2916p2.f28671b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f28672c;
            Object[] objArr2 = c2916p2.f28672c;
            int i12 = this.f28670a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    final void g() {
        if (!this.f28674e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f28674e) {
            this.f28674e = false;
        }
    }

    public final int hashCode() {
        int i10 = this.f28670a;
        int i11 = i10 + 527;
        int[] iArr = this.f28671b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.f28672c;
        int i15 = this.f28670a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    final void i(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f28670a; i11++) {
            K1.b(sb2, i10, String.valueOf(this.f28671b[i11] >>> 3), this.f28672c[i11]);
        }
    }

    final void j(int i10, Object obj) {
        g();
        m(this.f28670a + 1);
        int[] iArr = this.f28671b;
        int i11 = this.f28670a;
        iArr[i11] = i10;
        this.f28672c[i11] = obj;
        this.f28670a = i11 + 1;
    }

    final void k(E2 e10) throws IOException {
        for (int i10 = 0; i10 < this.f28670a; i10++) {
            e10.E(this.f28671b[i10] >>> 3, this.f28672c[i10]);
        }
    }

    public final void l(E2 e10) throws IOException {
        if (this.f28670a != 0) {
            for (int i10 = 0; i10 < this.f28670a; i10++) {
                int i11 = this.f28671b[i10];
                Object obj = this.f28672c[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    e10.c(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    e10.r(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    e10.J(i13, (D0) obj);
                } else if (i12 == 3) {
                    e10.y(i13);
                    ((C2916p2) obj).l(e10);
                    e10.j(i13);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new zzeq("Protocol message tag had invalid wire type."));
                    }
                    e10.k(i13, ((Integer) obj).intValue());
                }
            }
        }
    }

    private C2916p2() {
        this(0, new int[8], new Object[8], true);
    }
}
