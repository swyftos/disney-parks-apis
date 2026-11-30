package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class c26 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    public static fi5 a(byte[] bArr, int i, int i2) {
        ph0 ph0Var = new ph0(bArr, i + 2, i2);
        int i3 = 4;
        ph0Var.f(4);
        int iA = ph0Var.a(3);
        ph0Var.h();
        int iA2 = ph0Var.a(2);
        boolean zC = ph0Var.c();
        int iA3 = ph0Var.a(5);
        int i4 = 0;
        for (int i5 = 0; i5 < 32; i5++) {
            if (ph0Var.c()) {
                i4 |= 1 << i5;
            }
        }
        int i6 = 6;
        int[] iArr = new int[6];
        for (int i7 = 0; i7 < 6; i7++) {
            iArr[i7] = ph0Var.a(8);
        }
        int i8 = 0;
        int iA4 = ph0Var.a(8);
        for (int i9 = 0; i9 < iA; i9++) {
            if (ph0Var.c()) {
                i8 += 89;
            }
            if (ph0Var.c()) {
                i8 += 8;
            }
        }
        ph0Var.f(i8);
        if (iA > 0) {
            ph0Var.f((8 - iA) * 2);
        }
        ph0Var.e();
        int iE = ph0Var.e();
        if (iE == 3) {
            ph0Var.h();
        }
        int iE2 = ph0Var.e();
        int iE3 = ph0Var.e();
        if (ph0Var.c()) {
            int iE4 = ph0Var.e();
            int iE5 = ph0Var.e();
            int iE6 = ph0Var.e();
            int iE7 = ph0Var.e();
            iE2 -= (iE4 + iE5) * ((iE == 1 || iE == 2) ? 2 : 1);
            iE3 -= (iE6 + iE7) * (iE == 1 ? 2 : 1);
        }
        ph0Var.e();
        ph0Var.e();
        int iE8 = ph0Var.e();
        for (int i10 = ph0Var.c() ? 0 : iA; i10 <= iA; i10++) {
            ph0Var.e();
            ph0Var.e();
            ph0Var.e();
        }
        ph0Var.e();
        ph0Var.e();
        ph0Var.e();
        ph0Var.e();
        ph0Var.e();
        ph0Var.e();
        if (ph0Var.c() && ph0Var.c()) {
            int i11 = 0;
            while (i11 < i3) {
                int i12 = 0;
                while (i12 < i6) {
                    if (ph0Var.c()) {
                        int iMin = Math.min(64, 1 << ((i11 << 1) + 4));
                        if (i11 > 1) {
                            ph0Var.g();
                        }
                        for (int i13 = 0; i13 < iMin; i13++) {
                            ph0Var.g();
                        }
                    } else {
                        ph0Var.e();
                    }
                    i12 += i11 == 3 ? 3 : 1;
                    i6 = 6;
                }
                i11++;
                i3 = 4;
                i6 = 6;
            }
        }
        ph0Var.f(2);
        if (ph0Var.c()) {
            ph0Var.f(8);
            ph0Var.e();
            ph0Var.e();
            ph0Var.h();
        }
        int iE9 = ph0Var.e();
        boolean zC2 = false;
        int i14 = 0;
        for (int i15 = 0; i15 < iE9; i15++) {
            if (i15 != 0) {
                zC2 = ph0Var.c();
            }
            if (zC2) {
                ph0Var.h();
                ph0Var.e();
                for (int i16 = 0; i16 <= i14; i16++) {
                    if (ph0Var.c()) {
                        ph0Var.h();
                    }
                }
            } else {
                int iE10 = ph0Var.e();
                int iE11 = ph0Var.e();
                int i17 = iE10 + iE11;
                for (int i18 = 0; i18 < iE10; i18++) {
                    ph0Var.e();
                    ph0Var.h();
                }
                for (int i19 = 0; i19 < iE11; i19++) {
                    ph0Var.e();
                    ph0Var.h();
                }
                i14 = i17;
            }
        }
        if (ph0Var.c()) {
            for (int i20 = 0; i20 < ph0Var.e(); i20++) {
                ph0Var.f(iE8 + 5);
            }
        }
        ph0Var.f(2);
        float f = 1.0f;
        if (ph0Var.c()) {
            if (ph0Var.c()) {
                int iA5 = ph0Var.a(8);
                if (iA5 == 255) {
                    int iA6 = ph0Var.a(16);
                    int iA7 = ph0Var.a(16);
                    if (iA6 != 0 && iA7 != 0) {
                        f = iA6 / iA7;
                    }
                } else {
                    float[] fArr = b;
                    if (iA5 < 17) {
                        f = fArr[iA5];
                    } else {
                        LogInstrumentation.w("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iA5);
                    }
                }
            }
            if (ph0Var.c()) {
                ph0Var.h();
            }
            if (ph0Var.c()) {
                ph0Var.f(4);
                if (ph0Var.c()) {
                    ph0Var.f(24);
                }
            }
            if (ph0Var.c()) {
                ph0Var.e();
                ph0Var.e();
            }
            ph0Var.h();
            if (ph0Var.c()) {
                iE3 *= 2;
            }
        }
        return new fi5(iA2, zC, iA3, i4, iArr, iA4, iE2, iE3, f);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x014c  */
    public static as5 b(byte[] bArr, int i, int i2) {
        int iE;
        float f;
        int i3 = 1;
        ph0 ph0Var = new ph0(bArr, i + 1, i2);
        int iA = ph0Var.a(8);
        int iA2 = ph0Var.a(8);
        int iA3 = ph0Var.a(8);
        ph0Var.e();
        if (iA == 100 || iA == 110 || iA == 122 || iA == 244 || iA == 44 || iA == 83 || iA == 86 || iA == 118 || iA == 128 || iA == 138) {
            iE = ph0Var.e();
            if (iE == 3) {
                ph0Var.c();
            }
            ph0Var.e();
            ph0Var.e();
            ph0Var.h();
            if (ph0Var.c()) {
                int i4 = iE != 3 ? 8 : 12;
                int i5 = 0;
                while (i5 < i4) {
                    if (ph0Var.c()) {
                        int i6 = i5 < 6 ? 16 : 64;
                        int iG = 8;
                        int i7 = 8;
                        for (int i8 = 0; i8 < i6; i8++) {
                            if (iG != 0) {
                                iG = ((ph0Var.g() + i7) + n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) % n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                            }
                            if (iG != 0) {
                                i7 = iG;
                            }
                        }
                    }
                    i5++;
                }
            }
        } else {
            iE = 1;
        }
        ph0Var.e();
        int iE2 = ph0Var.e();
        if (iE2 == 0) {
            ph0Var.e();
        } else if (iE2 == 1) {
            ph0Var.c();
            ph0Var.g();
            ph0Var.g();
            long jE = ph0Var.e();
            for (int i9 = 0; i9 < jE; i9++) {
                ph0Var.e();
            }
        }
        ph0Var.e();
        ph0Var.h();
        int iE3 = ph0Var.e() + 1;
        int iE4 = ph0Var.e() + 1;
        boolean zC = ph0Var.c();
        int i10 = 2 - (zC ? 1 : 0);
        int i11 = iE4 * i10;
        if (!zC) {
            ph0Var.h();
        }
        ph0Var.h();
        int i12 = iE3 * 16;
        int i13 = i11 * 16;
        if (ph0Var.c()) {
            int iE5 = ph0Var.e();
            int iE6 = ph0Var.e();
            int iE7 = ph0Var.e();
            int iE8 = ph0Var.e();
            if (iE != 0) {
                int i14 = iE == 3 ? 1 : 2;
                i10 *= iE == 1 ? 2 : 1;
                i3 = i14;
            }
            i12 -= (iE5 + iE6) * i3;
            i13 -= (iE7 + iE8) * i10;
        }
        int i15 = i13;
        if (ph0Var.c() && ph0Var.c()) {
            int iA4 = ph0Var.a(8);
            if (iA4 == 255) {
                int iA5 = ph0Var.a(16);
                int iA6 = ph0Var.a(16);
                if (iA5 == 0 || iA6 == 0) {
                    f = 1.0f;
                } else {
                    f = iA5 / iA6;
                }
            } else {
                float[] fArr = b;
                if (iA4 < 17) {
                    f = fArr[iA4];
                } else {
                    LogInstrumentation.w("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iA4);
                    f = 1.0f;
                }
            }
        } else {
            f = 1.0f;
        }
        return new as5(iA, iA2, iA3, i12, i15, f);
    }
}
