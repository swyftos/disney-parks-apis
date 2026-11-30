package com.snap.camerakit.internal;

import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class dx2 {
    public volatile int a = -1;
    public mf4 b;

    public int a() {
        int i = 0;
        if (this.b == null) {
            return 0;
        }
        int iA = 0;
        while (true) {
            mf4 mf4Var = this.b;
            if (i >= mf4Var.c) {
                return iA;
            }
            iA += mf4Var.b[i].a();
            i++;
        }
    }

    public abstract dx2 b(sw2 sw2Var);

    public void c(py4 py4Var) {
        if (this.b == null) {
            return;
        }
        int i = 0;
        while (true) {
            mf4 mf4Var = this.b;
            if (i >= mf4Var.c) {
                return;
            }
            np4 np4Var = mf4Var.b[i];
            if (np4Var.a != null) {
                throw null;
            }
            for (uj2 uj2Var : np4Var.b) {
                py4Var.F(uj2Var.a);
                py4Var.m(uj2Var.b);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6 A[LOOP:1: B:44:0x009a->B:49:0x00a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a4 A[SYNTHETIC] */
    public final boolean d(sw2 sw2Var, int i) {
        byte[] bArr;
        int i2;
        np4 np4Var;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = sw2Var.d;
        if (!sw2Var.i(i)) {
            return false;
        }
        int i9 = i >>> 3;
        int i10 = sw2Var.d - i8;
        if (i10 == 0) {
            bArr = vr5.c;
        } else {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(sw2Var.a, i8, bArr2, 0, i10);
            bArr = bArr2;
        }
        uj2 uj2Var = new uj2(bArr, i);
        mf4 mf4Var = this.b;
        np4 np4Var2 = null;
        if (mf4Var == null) {
            this.b = new mf4(10);
        } else {
            int i11 = mf4Var.c - 1;
            int i12 = 0;
            while (true) {
                if (i12 > i11) {
                    i2 = ~i12;
                    break;
                }
                i2 = (i12 + i11) >>> 1;
                int i13 = mf4Var.a[i2];
                if (i13 >= i9) {
                    if (i13 <= i9) {
                        break;
                    }
                    i11 = i2 - 1;
                } else {
                    i12 = i2 + 1;
                }
            }
            if (i2 >= 0 && (np4Var = mf4Var.b[i2]) != mf4.d) {
                np4Var2 = np4Var;
            }
        }
        if (np4Var2 == null) {
            np4Var2 = new np4();
            mf4 mf4Var2 = this.b;
            int i14 = mf4Var2.c - 1;
            int i15 = 0;
            while (true) {
                if (i15 > i14) {
                    i3 = ~i15;
                    break;
                }
                i3 = (i15 + i14) >>> 1;
                int i16 = mf4Var2.a[i3];
                if (i16 >= i9) {
                    if (i16 <= i9) {
                        break;
                    }
                    i14 = i3 - 1;
                } else {
                    i15 = i3 + 1;
                }
            }
            if (i3 >= 0) {
                mf4Var2.b[i3] = np4Var2;
            } else {
                int i17 = ~i3;
                int i18 = mf4Var2.c;
                if (i17 < i18) {
                    np4[] np4VarArr = mf4Var2.b;
                    if (np4VarArr[i17] == mf4.d) {
                        mf4Var2.a[i17] = i9;
                        np4VarArr[i17] = np4Var2;
                    } else {
                        if (i18 >= mf4Var2.a.length) {
                            i5 = (i18 + 1) * 4;
                            for (i6 = 4; i6 < 32; i6++) {
                                i7 = (1 << i6) - 12;
                                if (i5 <= i7) {
                                    i5 = i7;
                                    break;
                                }
                            }
                            int i19 = i5 / 4;
                            int[] iArr = new int[i19];
                            np4[] np4VarArr2 = new np4[i19];
                            int[] iArr2 = mf4Var2.a;
                            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                            np4[] np4VarArr3 = mf4Var2.b;
                            System.arraycopy(np4VarArr3, 0, np4VarArr2, 0, np4VarArr3.length);
                            mf4Var2.a = iArr;
                            mf4Var2.b = np4VarArr2;
                        }
                        i4 = mf4Var2.c - i17;
                        if (i4 != 0) {
                            int[] iArr3 = mf4Var2.a;
                            int i20 = i17 + 1;
                            System.arraycopy(iArr3, i17, iArr3, i20, i4);
                            np4[] np4VarArr4 = mf4Var2.b;
                            System.arraycopy(np4VarArr4, i17, np4VarArr4, i20, mf4Var2.c - i17);
                        }
                        mf4Var2.a[i17] = i9;
                        mf4Var2.b[i17] = np4Var2;
                        mf4Var2.c++;
                    }
                } else {
                    if (i18 >= mf4Var2.a.length) {
                        i5 = (i18 + 1) * 4;
                        while (i6 < 32) {
                            i7 = (1 << i6) - 12;
                            if (i5 <= i7) {
                                i5 = i7;
                                break;
                            }
                        }
                        int i110 = i5 / 4;
                        int[] iArr4 = new int[i110];
                        np4[] np4VarArr5 = new np4[i110];
                        int[] iArr5 = mf4Var2.a;
                        System.arraycopy(iArr5, 0, iArr4, 0, iArr5.length);
                        np4[] np4VarArr6 = mf4Var2.b;
                        System.arraycopy(np4VarArr6, 0, np4VarArr5, 0, np4VarArr6.length);
                        mf4Var2.a = iArr4;
                        mf4Var2.b = np4VarArr5;
                    }
                    i4 = mf4Var2.c - i17;
                    if (i4 != 0) {
                        int[] iArr6 = mf4Var2.a;
                        int i21 = i17 + 1;
                        System.arraycopy(iArr6, i17, iArr6, i21, i4);
                        np4[] np4VarArr7 = mf4Var2.b;
                        System.arraycopy(np4VarArr7, i17, np4VarArr7, i21, mf4Var2.c - i17);
                    }
                    mf4Var2.a[i17] = i9;
                    mf4Var2.b[i17] = np4Var2;
                    mf4Var2.c++;
                }
            }
        }
        np4Var2.b.add(uj2Var);
        return true;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final dx2 clone() {
        dx2 dx2Var = (dx2) super.clone();
        Charset charset = a12.a;
        mf4 mf4Var = this.b;
        if (mf4Var != null) {
            int i = mf4Var.c;
            mf4 mf4Var2 = new mf4(i);
            System.arraycopy(mf4Var.a, 0, mf4Var2.a, 0, i);
            for (int i2 = 0; i2 < i; i2++) {
                np4 np4Var = mf4Var.b[i2];
                if (np4Var != null) {
                    mf4Var2.b[i2] = np4Var.clone();
                }
            }
            mf4Var2.c = i;
            dx2Var.b = mf4Var2;
        }
        return dx2Var;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            mg5.b(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            return "Error printing proto: " + e.getMessage();
        } catch (InvocationTargetException e2) {
            return "Error printing proto: " + e2.getMessage();
        }
    }
}
