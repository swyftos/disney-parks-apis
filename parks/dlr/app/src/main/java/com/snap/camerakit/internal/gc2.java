package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gc2 {
    public final si3 a;
    public final t70 b;
    public i22 c;
    public i22 d;
    public i22 e;
    public long f;

    public gc2(si3 si3Var) {
        this.a = si3Var;
        ((pa3) si3Var).getClass();
        this.b = new t70(32);
        i22 i22Var = new i22(0L);
        this.c = i22Var;
        this.d = i22Var;
        this.e = i22Var;
    }

    public static i22 b(i22 i22Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= i22Var.b) {
            i22Var = i22Var.e;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (i22Var.b - j));
            p73 p73Var = i22Var.d;
            byteBuffer.put(p73Var.a, ((int) (j - i22Var.a)) + p73Var.b, iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == i22Var.b) {
                i22Var = i22Var.e;
            }
        }
        return i22Var;
    }

    public static i22 c(i22 i22Var, long j, byte[] bArr, int i) {
        while (j >= i22Var.b) {
            i22Var = i22Var.e;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (i22Var.b - j));
            p73 p73Var = i22Var.d;
            System.arraycopy(p73Var.a, ((int) (j - i22Var.a)) + p73Var.b, bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == i22Var.b) {
                i22Var = i22Var.e;
            }
        }
        return i22Var;
    }

    public static i22 d(i22 i22Var, fs0 fs0Var, lm2 lm2Var, t70 t70Var) {
        if (fs0Var.a(1073741824)) {
            long j = lm2Var.b;
            int iU = 1;
            t70Var.h(1);
            i22 i22VarC = c(i22Var, j, t70Var.a, 1);
            long j2 = j + 1;
            byte b = t70Var.a[0];
            boolean z = (b & ByteCompanionObject.MIN_VALUE) != 0;
            int i = b & ByteCompanionObject.MAX_VALUE;
            b54 b54Var = fs0Var.b;
            byte[] bArr = b54Var.a;
            if (bArr == null) {
                b54Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            i22Var = c(i22VarC, j2, b54Var.a, i);
            long j3 = j2 + ((long) i);
            if (z) {
                t70Var.h(2);
                i22Var = c(i22Var, j3, t70Var.a, 2);
                j3 += 2;
                iU = t70Var.u();
            }
            int i2 = iU;
            int[] iArr = b54Var.d;
            if (iArr == null || iArr.length < i2) {
                iArr = new int[i2];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = b54Var.e;
            if (iArr3 == null || iArr3.length < i2) {
                iArr3 = new int[i2];
            }
            int[] iArr4 = iArr3;
            if (z) {
                int i3 = i2 * 6;
                t70Var.h(i3);
                i22Var = c(i22Var, j3, t70Var.a, i3);
                j3 += (long) i3;
                t70Var.l(0);
                for (int i4 = 0; i4 < i2; i4++) {
                    iArr2[i4] = t70Var.u();
                    iArr4[i4] = t70Var.s();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = lm2Var.a - ((int) (j3 - lm2Var.b));
            }
            z23 z23Var = lm2Var.c;
            int i5 = up3.a;
            b54Var.a(i2, iArr2, iArr4, z23Var.a, b54Var.a);
            long j4 = lm2Var.b;
            int i6 = (int) (j3 - j4);
            lm2Var.b = j4 + ((long) i6);
            lm2Var.a -= i6;
        }
        if (!fs0Var.a(268435456)) {
            fs0Var.c(lm2Var.a);
            return b(i22Var, lm2Var.b, fs0Var.c, lm2Var.a);
        }
        t70Var.h(4);
        i22 i22VarC2 = c(i22Var, lm2Var.b, t70Var.a, 4);
        int iS = t70Var.s();
        lm2Var.b += 4;
        lm2Var.a -= 4;
        fs0Var.c(iS);
        i22 i22VarB = b(i22VarC2, lm2Var.b, fs0Var.c, iS);
        lm2Var.b += (long) iS;
        int i7 = lm2Var.a - iS;
        lm2Var.a = i7;
        ByteBuffer byteBuffer = fs0Var.f;
        if (byteBuffer == null || byteBuffer.capacity() < i7) {
            fs0Var.f = ByteBuffer.allocate(i7);
        } else {
            fs0Var.f.clear();
        }
        return b(i22VarB, lm2Var.b, fs0Var.f, lm2Var.a);
    }

    public final int a(int i) {
        p73 p73Var;
        i22 i22Var = this.e;
        if (!i22Var.c) {
            pa3 pa3Var = (pa3) this.a;
            synchronized (pa3Var) {
                try {
                    pa3Var.c++;
                    int i2 = pa3Var.d;
                    if (i2 > 0) {
                        p73[] p73VarArr = pa3Var.e;
                        int i3 = i2 - 1;
                        pa3Var.d = i3;
                        p73Var = p73VarArr[i3];
                        p73Var.getClass();
                        pa3Var.e[pa3Var.d] = null;
                    } else {
                        p73Var = new p73(new byte[65536], 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i22 i22Var2 = new i22(this.e.b);
            i22Var.d = p73Var;
            i22Var.e = i22Var2;
            i22Var.c = true;
        }
        return Math.min(i, (int) (this.e.b - this.f));
    }

    public final void e(long j) {
        i22 i22Var;
        if (j == -1) {
            return;
        }
        while (true) {
            i22Var = this.c;
            if (j < i22Var.b) {
                break;
            }
            si3 si3Var = this.a;
            p73 p73Var = i22Var.d;
            pa3 pa3Var = (pa3) si3Var;
            synchronized (pa3Var) {
                p73[] p73VarArr = pa3Var.a;
                p73VarArr[0] = p73Var;
                pa3Var.c(p73VarArr);
            }
            i22 i22Var2 = this.c;
            i22Var2.d = null;
            i22 i22Var3 = i22Var2.e;
            i22Var2.e = null;
            this.c = i22Var3;
        }
        if (this.d.a < i22Var.a) {
            this.d = i22Var;
        }
    }
}
