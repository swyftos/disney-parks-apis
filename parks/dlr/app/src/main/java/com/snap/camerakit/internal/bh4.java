package com.snap.camerakit.internal;

import io.flutter.embedding.android.KeyboardMap;
import java.lang.reflect.Array;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class bh4 {
    public static final /* synthetic */ int a = 0;

    static {
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        vc0.j(bArr, "key");
        if (bArr2.length <= 12) {
            throw new IllegalStateException("Input is not sufficiently long!");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, 0, 12);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, 12, bArr2.length);
        vc0.i(bArrCopyOfRange, "ctr");
        vc0.i(bArrCopyOfRange2, "cipherText");
        return b(bArr, bArrCopyOfRange, bArrCopyOfRange2);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0435  */
    /* JADX WARN: Code duplicated, block: B:118:0x03dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x03d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0324  */
    /* JADX WARN: Code duplicated, block: B:57:0x0331  */
    /* JADX WARN: Code duplicated, block: B:59:0x0335 A[LOOP:7: B:58:0x0333->B:59:0x0335, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0387  */
    /* JADX WARN: Code duplicated, block: B:66:0x0395  */
    /* JADX WARN: Code duplicated, block: B:67:0x0397 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0399  */
    /* JADX WARN: Code duplicated, block: B:69:0x039b  */
    /* JADX WARN: Code duplicated, block: B:72:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:76:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:78:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:80:0x03b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x03b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:84:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:87:0x03da A[LOOP:4: B:83:0x03bb->B:87:0x03da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:91:0x03e7 A[LOOP:5: B:90:0x03e5->B:91:0x03e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0401  */
    /* JADX WARN: Code duplicated, block: B:98:0x0412  */
    /* JADX WARN: Code duplicated, block: B:99:0x0425  */
    /* JADX WARN: Multi-variable type inference failed */
    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        char c;
        int i;
        char c2;
        byte[] bArr4;
        byte[] bArr5;
        int length;
        int i2;
        byte[] bArr6;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        byte[] bArr7;
        int length2;
        int i7;
        int i8;
        byte[] bArr8;
        int i9;
        int i10;
        int i11;
        int i12;
        byte[] bArr9;
        int i13;
        vc0.j(bArr, "key");
        vc0.j(bArr2, "nonce");
        mm5 mm5Var = new mm5(new fl1());
        int length3 = bArr.length;
        byte[] bArr10 = new byte[length3];
        System.arraycopy(bArr, 0, bArr10, 0, length3);
        byte[] bArrA = w42.a(bArr2);
        mm5Var.d = false;
        mm5Var.l = null;
        char c3 = 1;
        mm5Var.e = true;
        byte[] bArrA2 = w42.a(bArrA);
        mm5Var.h = w42.a(null);
        mm5Var.f = 16;
        mm5Var.k = new byte[32];
        if (bArrA2 == null || bArrA2.length < 1) {
            throw new IllegalArgumentException("IV must be at least 1 byte");
        }
        mm5Var.g = bArrA2;
        fl1 fl1Var = mm5Var.a;
        if (length3 < 16 || length3 > 32 || (length3 & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i14 = length3 >>> 2;
        fl1Var.a = i14 + 6;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i14 + 7, 4);
        char c4 = 15;
        if (i14 != 4) {
            i = 2;
            if (i14 == 6) {
                c = 1;
                int iA = am5.a(bArr10, 0);
                iArr[0][0] = iA;
                int iA2 = am5.a(bArr10, 4);
                iArr[0][1] = iA2;
                int iA3 = am5.a(bArr10, 8);
                iArr[0][2] = iA3;
                int iA4 = am5.a(bArr10, 12);
                iArr[0][3] = iA4;
                int iA5 = am5.a(bArr10, 16);
                int iA6 = am5.a(bArr10, 20);
                int i15 = 1;
                int i16 = 1;
                while (true) {
                    int[] iArr2 = iArr[i16];
                    iArr2[0] = iA5;
                    iArr2[1] = iA6;
                    int iA7 = iA ^ (fl1.a((iA6 >>> 8) | (iA6 << (-8))) ^ i15);
                    int[] iArr3 = iArr[i16];
                    iArr3[2] = iA7;
                    int i17 = iA2 ^ iA7;
                    iArr3[3] = i17;
                    int i18 = iA3 ^ i17;
                    int[] iArr4 = iArr[i16 + 1];
                    iArr4[0] = i18;
                    int i19 = iA4 ^ i18;
                    iArr4[1] = i19;
                    int i20 = iA5 ^ i19;
                    iArr4[2] = i20;
                    int i21 = iA6 ^ i20;
                    iArr4[3] = i21;
                    int iA8 = fl1.a((i21 >>> 8) | (i21 << (-8))) ^ (i15 << 1);
                    i15 <<= 2;
                    iA = iA7 ^ iA8;
                    int[] iArr5 = iArr[i16 + 2];
                    iArr5[0] = iA;
                    iA2 = i17 ^ iA;
                    iArr5[1] = iA2;
                    iA3 = i18 ^ iA2;
                    iArr5[2] = iA3;
                    iA4 = i19 ^ iA3;
                    iArr5[3] = iA4;
                    c2 = c4;
                    int i22 = i16 + 3;
                    if (i22 >= 13) {
                        break;
                    }
                    iA5 = i20 ^ iA4;
                    iA6 = i21 ^ iA5;
                    i16 = i22;
                    c4 = c2;
                }
            } else {
                if (i14 != 8) {
                    throw new IllegalStateException("Should never get here");
                }
                int iA9 = am5.a(bArr10, 0);
                iArr[0][0] = iA9;
                int iA10 = am5.a(bArr10, 4);
                iArr[0][1] = iA10;
                int iA11 = am5.a(bArr10, 8);
                iArr[0][2] = iA11;
                int iA12 = am5.a(bArr10, 12);
                iArr[0][3] = iA12;
                int iA13 = am5.a(bArr10, 16);
                iArr[1][0] = iA13;
                int iA14 = am5.a(bArr10, 20);
                iArr[1][1] = iA14;
                int iA15 = am5.a(bArr10, 24);
                iArr[1][2] = iA15;
                int iA16 = am5.a(bArr10, 28);
                iArr[1][3] = iA16;
                int i23 = 1;
                int i24 = 2;
                while (true) {
                    int iA17 = fl1.a((iA16 >>> 8) | (iA16 << (-8))) ^ i23;
                    i23 <<= 1;
                    iA9 ^= iA17;
                    int[] iArr6 = iArr[i24];
                    iArr6[0] = iA9;
                    iA10 ^= iA9;
                    iArr6[c3] = iA10;
                    iA11 ^= iA10;
                    iArr6[2] = iA11;
                    iA12 ^= iA11;
                    iArr6[3] = iA12;
                    c = c3;
                    int i25 = i24 + 1;
                    if (i25 >= 15) {
                        break;
                    }
                    iA13 ^= fl1.a(iA12);
                    int[] iArr7 = iArr[i25];
                    iArr7[0] = iA13;
                    iA14 ^= iA13;
                    iArr7[c] = iA14;
                    iA15 ^= iA14;
                    iArr7[2] = iA15;
                    iA16 ^= iA15;
                    iArr7[3] = iA16;
                    i24 += 2;
                    c3 = c;
                }
                c2 = 15;
            }
        } else {
            c = 1;
            i = 2;
            c2 = 15;
            int iA18 = am5.a(bArr10, 0);
            iArr[0][0] = iA18;
            int iA19 = am5.a(bArr10, 4);
            iArr[0][1] = iA19;
            int iA20 = am5.a(bArr10, 8);
            iArr[0][2] = iA20;
            int iA21 = am5.a(bArr10, 12);
            iArr[0][3] = iA21;
            for (int i26 = 1; i26 <= 10; i26++) {
                iA18 ^= fl1.a((iA21 >>> 8) | (iA21 << (-8))) ^ fl1.f[i26 - 1];
                int[] iArr8 = iArr[i26];
                iArr8[0] = iA18;
                iA19 ^= iA18;
                iArr8[1] = iA19;
                iA20 ^= iA19;
                iArr8[2] = iA20;
                iA21 ^= iA20;
                iArr8[3] = iA21;
            }
        }
        fl1Var.b = iArr;
        boolean z2 = c;
        fl1Var.c = z2;
        byte[] bArr11 = new byte[16];
        mm5Var.i = bArr11;
        mm5Var.a.b(bArr11, bArr11);
        sd sdVar = mm5Var.b;
        byte[] bArr12 = mm5Var.i;
        if (sdVar.b != null) {
            byte[] bArr13 = sdVar.a;
            int i27 = 0;
            for (int i28 = 0; i28 < 16; i28++) {
                i27 |= bArr13[i28] ^ bArr12[i28];
            }
            if (((byte) ((((i27 >>> 1) | (i27 & 1)) - 1) >> 31)) == 0) {
            }
            mm5Var.c = null;
            bArr4 = new byte[16];
            mm5Var.j = bArr4;
            bArr5 = mm5Var.g;
            if (bArr5.length == 12) {
                System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
                mm5Var.j[c2] = 1;
            } else {
                length = bArr5.length;
                for (i2 = 0; i2 < length; i2 += 16) {
                    mm5Var.b(i2, Math.min(length - i2, 16), bArr4, bArr5);
                }
                byte[] bArr14 = new byte[16];
                am5.b(((long) mm5Var.g.length) * 8, bArr14, 8);
                byte[] bArr15 = mm5Var.j;
                rw5.b(bArr15, bArr14);
                mm5Var.b.a(bArr15);
            }
            mm5Var.m = new byte[16];
            mm5Var.n = new byte[16];
            mm5Var.o = new byte[16];
            mm5Var.t = new byte[16];
            mm5Var.u = 0;
            mm5Var.v = 0L;
            mm5Var.w = 0L;
            mm5Var.p = w42.a(mm5Var.j);
            mm5Var.q = -2;
            mm5Var.r = 0;
            mm5Var.s = 0L;
            bArr6 = mm5Var.h;
            if (bArr6 != null) {
                mm5Var.f(bArr6, bArr6.length);
            }
            int length4 = bArr3.length;
            i3 = mm5Var.r;
            i4 = length4 + i3;
            z = mm5Var.d;
            i5 = mm5Var.f;
            if (z) {
                i6 = i4 + i5;
            } else if (i4 < i5) {
                i6 = 0;
            } else {
                i6 = i4 - i5;
            }
            bArr7 = new byte[i6];
            length2 = bArr3.length;
            if (!mm5Var.e) {
                if (z) {
                    throw new IllegalStateException("GCM cipher cannot be reused for encryption");
                }
                throw new IllegalStateException("GCM cipher needs to be initialised");
            }
            if (bArr3.length >= length2) {
                throw new ag2("Input buffer too short");
            }
            if (z) {
                if (i3 != 0) {
                    i12 = 0;
                    while (true) {
                        if (length2 > 0) {
                            i10 = 16;
                            i11 = i12;
                            i7 = 0;
                            break;
                        }
                        length2--;
                        bArr9 = mm5Var.k;
                        int i29 = mm5Var.r;
                        i11 = i12 + 1;
                        bArr9[i29] = bArr3[i12];
                        i13 = i29 + 1;
                        mm5Var.r = i13;
                        i10 = 16;
                        if (i13 == 16) {
                            mm5Var.e(0, 0, bArr9, bArr7);
                            mm5Var.r = 0;
                            i7 = 16;
                            break;
                        }
                        i12 = i11;
                    }
                } else {
                    i10 = 16;
                    i7 = 0;
                    i11 = 0;
                }
                while (length2 >= i10) {
                    mm5Var.e(i11, i7, bArr3, bArr7);
                    i11 += 16;
                    length2 -= 16;
                    i7 += 16;
                    i10 = 16;
                }
                if (length2 > 0) {
                    System.arraycopy(bArr3, i11, mm5Var.k, 0, length2);
                    mm5Var.r = length2;
                }
            } else {
                i7 = 0;
                for (byte b : bArr3) {
                    bArr8 = mm5Var.k;
                    int i30 = mm5Var.r;
                    bArr8[i30] = b;
                    i9 = i30 + 1;
                    mm5Var.r = i9;
                    if (i9 == bArr8.length) {
                        mm5Var.e(0, i7, bArr8, bArr7);
                        byte[] bArr16 = mm5Var.k;
                        System.arraycopy(bArr16, 16, bArr16, 0, mm5Var.f);
                        mm5Var.r = mm5Var.f;
                        i7 += 16;
                    }
                }
            }
            try {
                mm5Var.d(bArr7, i7);
                return bArr7;
            } catch (h71 e) {
                throw new GeneralSecurityException(e);
            }
        }
        int i31 = i;
        int[] iArr9 = new int[i31];
        iArr9[z2 ? 1 : 0] = i31;
        iArr9[0] = 256;
        sdVar.b = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iArr9);
        byte[] bArr17 = new byte[16];
        sdVar.a = bArr17;
        int i32 = 0;
        for (int i33 = 16; i32 < i33; i33 = 16) {
            bArr17[i32] = bArr12[i32];
            i32++;
        }
        byte[] bArr18 = sdVar.a;
        long[] jArr = sdVar.b[1];
        int i34 = 0;
        for (int i35 = 0; i35 < 2; i35++) {
            jArr[i35] = (((long) ((bArr18[i34 + 4] << 24) | ((bArr18[i34 + 5] & UByte.MAX_VALUE) << 16) | ((bArr18[i34 + 6] & UByte.MAX_VALUE) << 8) | (bArr18[i34 + 7] & UByte.MAX_VALUE))) & KeyboardMap.kValueMask) | ((((long) ((((bArr18[i34] << 24) | ((bArr18[i34 + 1] & UByte.MAX_VALUE) << 16)) | ((bArr18[i34 + 2] & UByte.MAX_VALUE) << 8)) | (bArr18[i34 + 3] & UByte.MAX_VALUE))) & KeyboardMap.kValueMask) << 32);
            i34 += 8;
        }
        char c5 = 1;
        long[] jArr2 = sdVar.b[1];
        long j = jArr2[0];
        long j2 = jArr2[1];
        long j3 = j2 << 57;
        jArr2[0] = ((((j >>> 7) ^ j3) ^ (j3 >>> 1)) ^ (j3 >>> 2)) ^ (j3 >>> 7);
        jArr2[1] = (j << 57) | (j2 >>> 7);
        int i36 = 2;
        while (i36 < 256) {
            long[][] jArr3 = sdVar.b;
            long[] jArr4 = jArr3[i36 >> 1];
            long[] jArr5 = jArr3[i36];
            long j4 = jArr4[0];
            long j5 = jArr4[c5];
            long j6 = j4 >> 63;
            long j7 = ((j4 ^ (j6 & (-2233785415175766016L))) << c5) | (j5 >>> 63);
            jArr5[0] = j7;
            long j8 = (-j6) | (j5 << c5);
            jArr5[c5] = j8;
            long[] jArr6 = jArr3[c5];
            long[] jArr7 = jArr3[i36 + 1];
            jArr7[0] = j7 ^ jArr6[0];
            jArr7[c5] = j8 ^ jArr6[c5];
            i36 += 2;
            c5 = 1;
        }
        mm5Var.c = null;
        bArr4 = new byte[16];
        mm5Var.j = bArr4;
        bArr5 = mm5Var.g;
        if (bArr5.length == 12) {
            System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
            mm5Var.j[c2] = 1;
        } else {
            length = bArr5.length;
            while (i2 < length) {
                mm5Var.b(i2, Math.min(length - i2, 16), bArr4, bArr5);
            }
            byte[] bArr19 = new byte[16];
            am5.b(((long) mm5Var.g.length) * 8, bArr19, 8);
            byte[] bArr110 = mm5Var.j;
            rw5.b(bArr110, bArr19);
            mm5Var.b.a(bArr110);
        }
        mm5Var.m = new byte[16];
        mm5Var.n = new byte[16];
        mm5Var.o = new byte[16];
        mm5Var.t = new byte[16];
        mm5Var.u = 0;
        mm5Var.v = 0L;
        mm5Var.w = 0L;
        mm5Var.p = w42.a(mm5Var.j);
        mm5Var.q = -2;
        mm5Var.r = 0;
        mm5Var.s = 0L;
        bArr6 = mm5Var.h;
        if (bArr6 != null) {
            mm5Var.f(bArr6, bArr6.length);
        }
        int length5 = bArr3.length;
        i3 = mm5Var.r;
        i4 = length5 + i3;
        z = mm5Var.d;
        i5 = mm5Var.f;
        if (z) {
            i6 = i4 + i5;
        } else if (i4 < i5) {
            i6 = 0;
        } else {
            i6 = i4 - i5;
        }
        bArr7 = new byte[i6];
        length2 = bArr3.length;
        if (!mm5Var.e) {
            if (z) {
                throw new IllegalStateException("GCM cipher cannot be reused for encryption");
            }
            throw new IllegalStateException("GCM cipher needs to be initialised");
        }
        if (bArr3.length >= length2) {
            throw new ag2("Input buffer too short");
        }
        if (z) {
            if (i3 != 0) {
                i12 = 0;
                while (true) {
                    if (length2 > 0) {
                        i10 = 16;
                        i11 = i12;
                        i7 = 0;
                        break;
                    }
                    length2--;
                    bArr9 = mm5Var.k;
                    int i210 = mm5Var.r;
                    i11 = i12 + 1;
                    bArr9[i210] = bArr3[i12];
                    i13 = i210 + 1;
                    mm5Var.r = i13;
                    i10 = 16;
                    if (i13 == 16) {
                        mm5Var.e(0, 0, bArr9, bArr7);
                        mm5Var.r = 0;
                        i7 = 16;
                        break;
                    }
                    i12 = i11;
                }
            } else {
                i10 = 16;
                i7 = 0;
                i11 = 0;
            }
            while (length2 >= i10) {
                mm5Var.e(i11, i7, bArr3, bArr7);
                i11 += 16;
                length2 -= 16;
                i7 += 16;
                i10 = 16;
            }
            if (length2 > 0) {
                System.arraycopy(bArr3, i11, mm5Var.k, 0, length2);
                mm5Var.r = length2;
            }
        } else {
            i7 = 0;
            while (i8 < length2) {
                bArr8 = mm5Var.k;
                int i37 = mm5Var.r;
                bArr8[i37] = b;
                i9 = i37 + 1;
                mm5Var.r = i9;
                if (i9 == bArr8.length) {
                    mm5Var.e(0, i7, bArr8, bArr7);
                    byte[] bArr111 = mm5Var.k;
                    System.arraycopy(bArr111, 16, bArr111, 0, mm5Var.f);
                    mm5Var.r = mm5Var.f;
                    i7 += 16;
                }
            }
        }
        mm5Var.d(bArr7, i7);
        return bArr7;
    }
}
