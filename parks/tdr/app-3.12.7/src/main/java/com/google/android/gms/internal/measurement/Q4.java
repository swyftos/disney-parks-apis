package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Q4 f27254f = new Q4(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f27256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f27257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f27259e;

    private Q4(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f27258d = -1;
        this.f27255a = i10;
        this.f27256b = iArr;
        this.f27257c = objArr;
        this.f27259e = z10;
    }

    public static Q4 c() {
        return f27254f;
    }

    static Q4 d(Q4 q10, Q4 q11) {
        int i10 = q10.f27255a + q11.f27255a;
        int[] iArrCopyOf = Arrays.copyOf(q10.f27256b, i10);
        System.arraycopy(q11.f27256b, 0, iArrCopyOf, q10.f27255a, q11.f27255a);
        Object[] objArrCopyOf = Arrays.copyOf(q10.f27257c, i10);
        System.arraycopy(q11.f27257c, 0, objArrCopyOf, q10.f27255a, q11.f27255a);
        return new Q4(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static Q4 e() {
        return new Q4(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i10 = this.f27258d;
        if (i10 != -1) {
            return i10;
        }
        int iA3 = 0;
        for (int i11 = 0; i11 < this.f27255a; i11++) {
            int i12 = this.f27256b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 == 2) {
                        AbstractC2721j3 abstractC2721j3 = (AbstractC2721j3) this.f27257c[i11];
                        int iA4 = AbstractC2773q3.a(i13 << 3);
                        int iG = abstractC2721j3.g();
                        iA3 += iA4 + AbstractC2773q3.a(iG) + iG;
                    } else if (i14 == 3) {
                        int iD = AbstractC2773q3.D(i13);
                        iA = iD + iD;
                        iB = ((Q4) this.f27257c[i11]).a();
                    } else {
                        if (i14 != 5) {
                            throw new IllegalStateException(zzko.a());
                        }
                        ((Integer) this.f27257c[i11]).getClass();
                        iA2 = AbstractC2773q3.a(i13 << 3) + 4;
                    }
                } else {
                    ((Long) this.f27257c[i11]).getClass();
                    iA2 = AbstractC2773q3.a(i13 << 3) + 8;
                }
                iA3 += iA2;
            } else {
                long jLongValue = ((Long) this.f27257c[i11]).longValue();
                iA = AbstractC2773q3.a(i13 << 3);
                iB = AbstractC2773q3.b(jLongValue);
            }
            iA2 = iA + iB;
            iA3 += iA2;
        }
        this.f27258d = iA3;
        return iA3;
    }

    public final int b() {
        int i10 = this.f27258d;
        if (i10 != -1) {
            return i10;
        }
        int iA = 0;
        for (int i11 = 0; i11 < this.f27255a; i11++) {
            int i12 = this.f27256b[i11];
            AbstractC2721j3 abstractC2721j3 = (AbstractC2721j3) this.f27257c[i11];
            int iA2 = AbstractC2773q3.a(8);
            int iG = abstractC2721j3.g();
            iA += iA2 + iA2 + AbstractC2773q3.a(16) + AbstractC2773q3.a(i12 >>> 3) + AbstractC2773q3.a(24) + AbstractC2773q3.a(iG) + iG;
        }
        this.f27258d = iA;
        return iA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Q4)) {
            return false;
        }
        Q4 q10 = (Q4) obj;
        int i10 = this.f27255a;
        if (i10 == q10.f27255a) {
            int[] iArr = this.f27256b;
            int[] iArr2 = q10.f27256b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f27257c;
            Object[] objArr2 = q10.f27257c;
            int i12 = this.f27255a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f() {
        this.f27259e = false;
    }

    final void g(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f27255a; i11++) {
            C2767p4.b(sb2, i10, String.valueOf(this.f27256b[i11] >>> 3), this.f27257c[i11]);
        }
    }

    final void h(int i10, Object obj) {
        if (!this.f27259e) {
            throw new UnsupportedOperationException();
        }
        int i11 = this.f27255a;
        int[] iArr = this.f27256b;
        if (i11 == iArr.length) {
            int i12 = i11 + (i11 < 4 ? 8 : i11 >> 1);
            this.f27256b = Arrays.copyOf(iArr, i12);
            this.f27257c = Arrays.copyOf(this.f27257c, i12);
        }
        int[] iArr2 = this.f27256b;
        int i13 = this.f27255a;
        iArr2[i13] = i10;
        this.f27257c[i13] = obj;
        this.f27255a = i13 + 1;
    }

    public final int hashCode() {
        int i10 = this.f27255a;
        int i11 = (i10 + 527) * 31;
        int[] iArr = this.f27256b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f27257c;
        int i15 = this.f27255a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public final void i(InterfaceC2715i5 interfaceC2715i5) throws IOException {
        if (this.f27255a != 0) {
            for (int i10 = 0; i10 < this.f27255a; i10++) {
                int i11 = this.f27256b[i10];
                Object obj = this.f27257c[i10];
                int i12 = i11 >>> 3;
                int i13 = i11 & 7;
                if (i13 == 0) {
                    interfaceC2715i5.c(i12, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    interfaceC2715i5.r(i12, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    interfaceC2715i5.u(i12, (AbstractC2721j3) obj);
                } else if (i13 == 3) {
                    interfaceC2715i5.y(i12);
                    ((Q4) obj).i(interfaceC2715i5);
                    interfaceC2715i5.j(i12);
                } else {
                    if (i13 != 5) {
                        throw new RuntimeException(zzko.a());
                    }
                    interfaceC2715i5.k(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    private Q4() {
        this(0, new int[8], new Object[8], true);
    }
}
