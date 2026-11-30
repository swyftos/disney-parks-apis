package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class du2 {
    public static final du2 f = new du2(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public du2(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static du2 b(du2 du2Var, du2 du2Var2) {
        int i = du2Var.a + du2Var2.a;
        int[] iArrCopyOf = Arrays.copyOf(du2Var.b, i);
        System.arraycopy(du2Var2.b, 0, iArrCopyOf, du2Var.a, du2Var2.a);
        Object[] objArrCopyOf = Arrays.copyOf(du2Var.c, i);
        System.arraycopy(du2Var2.c, 0, objArrCopyOf, du2Var.a, du2Var2.a);
        return new du2(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static du2 f() {
        return new du2(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iP;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                iP = l26.P(i4) + l26.h(((Long) this.c[i2]).longValue());
            } else if (i5 == 1) {
                ((Long) this.c[i2]).getClass();
                iP = l26.P(i4) + 8;
            } else if (i5 != 2) {
                if (i5 == 3) {
                    iA = ((du2) this.c[i2]).a() + (l26.P(i4) * 2) + iA;
                } else {
                    if (i5 != 5) {
                        int i6 = hr1.b;
                        throw new IllegalStateException(new dh1());
                    }
                    ((Integer) this.c[i2]).getClass();
                    iP = l26.P(i4) + 4;
                }
            } else {
                iP = l26.i((cy3) this.c[i2]) + l26.P(i4);
            }
            iA = iP + iA;
        }
        this.d = iA;
        return iA;
    }

    public final void c(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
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

    public final void d(int i, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        c(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void e(h hVar) {
        if (this.a == 0) {
            return;
        }
        hVar.getClass();
        for (int i = 0; i < this.a; i++) {
            int i2 = this.b[i];
            Object obj = this.c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                hVar.a.I(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                hVar.a.E(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                hVar.a.u(i3, (cy3) obj);
            } else if (i4 == 3) {
                hVar.a.M(i3, 3);
                ((du2) obj).e(hVar);
                hVar.a.M(i3, 4);
            } else {
                if (i4 != 5) {
                    int i5 = hr1.b;
                    throw new RuntimeException(new dh1());
                }
                hVar.a.H(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof du2)) {
            return false;
        }
        du2 du2Var = (du2) obj;
        int i = this.a;
        if (i == du2Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = du2Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = du2Var.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
