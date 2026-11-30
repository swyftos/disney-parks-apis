package zd0;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class c {
    private static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int[] a(ce0.a aVar, int i, int i2) {
        int[] iArr = new int[i2];
        int iM = aVar.m() / i;
        for (int i3 = 0; i3 < iM; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i4 |= aVar.h((i3 * i) + i5) ? 1 << ((i - i5) - 1) : 0;
            }
            iArr[i3] = i4;
        }
        return iArr;
    }

    private static void b(ce0.b bVar, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bVar.s(i5, i4);
                    bVar.s(i5, i6);
                    bVar.s(i4, i5);
                    bVar.s(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bVar.s(i7, i7);
        int i8 = i7 + 1;
        bVar.s(i8, i7);
        bVar.s(i7, i8);
        int i9 = i + i2;
        bVar.s(i9, i7);
        bVar.s(i9, i8);
        bVar.s(i9, i9 - 1);
    }

    private static void c(ce0.b bVar, boolean z, int i, ce0.a aVar) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (aVar.h(i3)) {
                    bVar.s(i4, i2 - 5);
                }
                if (aVar.h(i3 + 7)) {
                    bVar.s(i2 + 5, i4);
                }
                if (aVar.h(20 - i3)) {
                    bVar.s(i4, i2 + 5);
                }
                if (aVar.h(27 - i3)) {
                    bVar.s(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (aVar.h(i3)) {
                bVar.s(i5, i2 - 7);
            }
            if (aVar.h(i3 + 10)) {
                bVar.s(i2 + 7, i5);
            }
            if (aVar.h(29 - i3)) {
                bVar.s(i5, i2 + 7);
            }
            if (aVar.h(39 - i3)) {
                bVar.s(i2 - 7, i5);
            }
            i3++;
        }
    }

    public static a d(String str, int i, int i2, Charset charset) {
        return e(str.getBytes(charset != null ? charset : StandardCharsets.ISO_8859_1), i, i2, charset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a e(byte[] bArr, int i, int i2, Charset charset) {
        ce0.a aVarI;
        int i3;
        boolean z;
        int iAbs;
        int iJ;
        int i4;
        ce0.a aVarA = new d(bArr, charset).a();
        int iM = ((aVarA.m() * i) / 100) + 11;
        int iM2 = aVarA.m() + iM;
        int i5 = 4;
        int i6 = 1;
        if (i2 != 0) {
            boolean z2 = i2 < 0;
            iAbs = Math.abs(i2);
            if (iAbs > (z2 ? 4 : 32)) {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i2)));
            }
            iJ = j(iAbs, z2);
            i3 = a[iAbs];
            int i7 = iJ - (iJ % i3);
            aVarI = i(aVarA, i3);
            if (aVarI.m() + iM > i7) {
                z = z2;
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z2) {
                z = z2;
                if (aVarI.m() > i3 * 64) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            }
        } else {
            ce0.a aVarI2 = null;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                if (i8 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z3 = i8 <= 3 ? i6 : 0;
                int i10 = z3 != 0 ? i8 + 1 : i8;
                int iJ2 = j(i10, z3);
                if (iM2 <= iJ2) {
                    if (aVarI2 == null || i9 != a[i10]) {
                        int i11 = a[i10];
                        i9 = i11;
                        aVarI2 = i(aVarA, i11);
                    }
                    int i12 = iJ2 - (iJ2 % i9);
                    if ((z3 == 0 || aVarI2.m() <= i9 * 64) && aVarI2.m() + iM <= i12) {
                        aVarI = aVarI2;
                        i3 = i9;
                        z = z3;
                        iAbs = i10;
                        iJ = iJ2;
                        break;
                    }
                }
                i8++;
                i6 = i6;
                i5 = 4;
            }
        }
        ce0.a aVarF = f(aVarI, iJ, i3);
        int iM3 = aVarI.m() / i3;
        ce0.a aVarG = g(z, iAbs, iM3);
        int i13 = (z ? 11 : 14) + (iAbs * 4);
        int[] iArr = new int[i13];
        int i14 = 2;
        if (z) {
            for (int i15 = 0; i15 < i13; i15++) {
                iArr[i15] = i15;
            }
            i4 = i13;
        } else {
            int i16 = i13 / 2;
            i4 = i13 + 1 + (((i16 - 1) / 15) * 2);
            int i17 = i4 / 2;
            for (int i18 = 0; i18 < i16; i18++) {
                int i19 = (i18 / 15) + i18;
                iArr[(i16 - i18) - 1] = (i17 - i19) - 1;
                iArr[i16 + i18] = i19 + i17 + i6;
            }
        }
        ce0.b bVar = new ce0.b(i4);
        int i20 = 0;
        int i21 = 0;
        while (i20 < iAbs) {
            int i22 = ((iAbs - i20) * i5) + (z ? 9 : 12);
            for (int i23 = 0; i23 < i22; i23++) {
                int i24 = i23 * 2;
                int i25 = 0;
                while (i25 < i14) {
                    int i26 = i6;
                    if (aVarF.h(i21 + i24 + i25)) {
                        int i27 = i20 * 2;
                        bVar.s(iArr[i27 + i25], iArr[i27 + i23]);
                    }
                    if (aVarF.h((i22 * 2) + i21 + i24 + i25)) {
                        int i28 = i20 * 2;
                        bVar.s(iArr[i28 + i23], iArr[((i13 - 1) - i28) - i25]);
                    }
                    if (aVarF.h((i22 * 4) + i21 + i24 + i25)) {
                        int i29 = (i13 - 1) - (i20 * 2);
                        bVar.s(iArr[i29 - i25], iArr[i29 - i23]);
                    }
                    if (aVarF.h((i22 * 6) + i21 + i24 + i25)) {
                        int i30 = i20 * 2;
                        bVar.s(iArr[((i13 - 1) - i30) - i23], iArr[i30 + i25]);
                    }
                    i25++;
                    i14 = i14;
                    i6 = i26;
                }
            }
            i21 += i22 * 8;
            i20++;
            i5 = 4;
        }
        c(bVar, z, i4, aVarG);
        if (z) {
            b(bVar, i4 / 2, 5);
        } else {
            int i31 = i4 / 2;
            b(bVar, i31, 7);
            int i32 = 0;
            int i33 = 0;
            while (i33 < (i13 / 2) - 1) {
                for (int i34 = i31 & 1; i34 < i4; i34 += 2) {
                    int i35 = i31 - i32;
                    bVar.s(i35, i34);
                    int i36 = i31 + i32;
                    bVar.s(i36, i34);
                    bVar.s(i34, i35);
                    bVar.s(i34, i36);
                }
                i33 += 15;
                i32 += 16;
            }
        }
        a aVar = new a();
        aVar.c(z);
        aVar.f(i4);
        aVar.d(iAbs);
        aVar.b(iM3);
        aVar.e(bVar);
        return aVar;
    }

    private static ce0.a f(ce0.a aVar, int i, int i2) {
        int iM = aVar.m() / i2;
        ee0.d dVar = new ee0.d(h(i2));
        int i3 = i / i2;
        int[] iArrA = a(aVar, i2, i3);
        dVar.b(iArrA, i3 - iM);
        ce0.a aVar2 = new ce0.a();
        aVar2.c(0, i % i2);
        for (int i4 : iArrA) {
            aVar2.c(i4, i2);
        }
        return aVar2;
    }

    static ce0.a g(boolean z, int i, int i2) {
        ce0.a aVar = new ce0.a();
        if (z) {
            aVar.c(i - 1, 2);
            aVar.c(i2 - 1, 6);
            return f(aVar, 28, 4);
        }
        aVar.c(i - 1, 5);
        aVar.c(i2 - 1, 11);
        return f(aVar, 40, 4);
    }

    private static ee0.a h(int i) {
        if (i == 4) {
            return ee0.a.k;
        }
        if (i == 6) {
            return ee0.a.j;
        }
        if (i == 8) {
            return ee0.a.n;
        }
        if (i == 10) {
            return ee0.a.i;
        }
        if (i == 12) {
            return ee0.a.h;
        }
        throw new IllegalArgumentException("Unsupported word size " + i);
    }

    static ce0.a i(ce0.a aVar, int i) {
        ce0.a aVar2 = new ce0.a();
        int iM = aVar.m();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < iM) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= iM || aVar.h(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                aVar2.c(i7, i);
            } else {
                if (i7 == 0) {
                    aVar2.c(i4 | 1, i);
                } else {
                    aVar2.c(i4, i);
                }
                i3 += i;
            }
            i3--;
            i3 += i;
        }
        return aVar2;
    }

    private static int j(int i, boolean z) {
        return ((z ? 88 : 112) + (i * 16)) * i;
    }
}
