package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class W2 {
    static int a(byte[] bArr, int i10, V2 v10) throws zzko {
        int iJ = j(bArr, i10, v10);
        int i11 = v10.f27301a;
        if (i11 < 0) {
            throw zzko.d();
        }
        if (i11 > bArr.length - iJ) {
            throw zzko.f();
        }
        if (i11 == 0) {
            v10.f27303c = AbstractC2721j3.f27483b;
            return iJ;
        }
        v10.f27303c = AbstractC2721j3.t(bArr, iJ, i11);
        return iJ + i11;
    }

    static int b(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int c(InterfaceC2829y4 interfaceC2829y4, byte[] bArr, int i10, int i11, int i12, V2 v10) throws IOException {
        C2774q4 c2774q4 = (C2774q4) interfaceC2829y4;
        Object objE = c2774q4.e();
        int iD = c2774q4.D(objE, bArr, i10, i11, i12, v10);
        c2774q4.b(objE);
        v10.f27303c = objE;
        return iD;
    }

    static int d(InterfaceC2829y4 interfaceC2829y4, byte[] bArr, int i10, int i11, V2 v10) throws IOException {
        int iK = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iK = k(i12, bArr, iK, v10);
            i12 = v10.f27301a;
        }
        int i13 = iK;
        if (i12 < 0 || i12 > i11 - i13) {
            throw zzko.f();
        }
        Object objE = interfaceC2829y4.e();
        int i14 = i13 + i12;
        interfaceC2829y4.i(objE, bArr, i13, i14, v10);
        interfaceC2829y4.b(objE);
        v10.f27303c = objE;
        return i14;
    }

    static int e(InterfaceC2829y4 interfaceC2829y4, int i10, byte[] bArr, int i11, int i12, P3 p10, V2 v10) throws IOException {
        int iD = d(interfaceC2829y4, bArr, i11, i12, v10);
        p10.add(v10.f27303c);
        while (iD < i12) {
            int iJ = j(bArr, iD, v10);
            if (i10 != v10.f27301a) {
                break;
            }
            iD = d(interfaceC2829y4, bArr, iJ, i12, v10);
            p10.add(v10.f27303c);
        }
        return iD;
    }

    static int f(byte[] bArr, int i10, P3 p10, V2 v10) throws IOException {
        K3 k10 = (K3) p10;
        int iJ = j(bArr, i10, v10);
        int i11 = v10.f27301a + iJ;
        while (iJ < i11) {
            iJ = j(bArr, iJ, v10);
            k10.h(v10.f27301a);
        }
        if (iJ == i11) {
            return iJ;
        }
        throw zzko.f();
    }

    static int g(byte[] bArr, int i10, V2 v10) throws zzko {
        int iJ = j(bArr, i10, v10);
        int i11 = v10.f27301a;
        if (i11 < 0) {
            throw zzko.d();
        }
        if (i11 == 0) {
            v10.f27303c = "";
            return iJ;
        }
        v10.f27303c = new String(bArr, iJ, i11, Q3.f27249b);
        return iJ + i11;
    }

    static int h(byte[] bArr, int i10, V2 v10) throws zzko {
        int iJ = j(bArr, i10, v10);
        int i11 = v10.f27301a;
        if (i11 < 0) {
            throw zzko.d();
        }
        if (i11 == 0) {
            v10.f27303c = "";
            return iJ;
        }
        v10.f27303c = C2691f5.d(bArr, iJ, i11);
        return iJ + i11;
    }

    static int i(int i10, byte[] bArr, int i11, int i12, Q4 q10, V2 v10) throws zzko {
        if ((i10 >>> 3) == 0) {
            throw zzko.b();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM = m(bArr, i11, v10);
            q10.h(i10, Long.valueOf(v10.f27302b));
            return iM;
        }
        if (i13 == 1) {
            q10.h(i10, Long.valueOf(n(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iJ = j(bArr, i11, v10);
            int i14 = v10.f27301a;
            if (i14 < 0) {
                throw zzko.d();
            }
            if (i14 > bArr.length - iJ) {
                throw zzko.f();
            }
            if (i14 == 0) {
                q10.h(i10, AbstractC2721j3.f27483b);
            } else {
                q10.h(i10, AbstractC2721j3.t(bArr, iJ, i14));
            }
            return iJ + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw zzko.b();
            }
            q10.h(i10, Integer.valueOf(b(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        Q4 q4E = Q4.e();
        int i16 = 0;
        while (i11 < i12) {
            int iJ2 = j(bArr, i11, v10);
            i16 = v10.f27301a;
            if (i16 == i15) {
                i11 = iJ2;
                break;
            }
            i11 = i(i16, bArr, iJ2, i12, q4E, v10);
        }
        if (i11 > i12 || i16 != i15) {
            throw zzko.e();
        }
        q10.h(i10, q4E);
        return i11;
    }

    static int j(byte[] bArr, int i10, V2 v10) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return k(b10, bArr, i11, v10);
        }
        v10.f27301a = b10;
        return i11;
    }

    static int k(int i10, byte[] bArr, int i11, V2 v10) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            v10.f27301a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            v10.f27301a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            v10.f27301a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            v10.f27301a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                v10.f27301a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int l(int i10, byte[] bArr, int i11, int i12, P3 p10, V2 v10) {
        K3 k10 = (K3) p10;
        int iJ = j(bArr, i11, v10);
        k10.h(v10.f27301a);
        while (iJ < i12) {
            int iJ2 = j(bArr, iJ, v10);
            if (i10 != v10.f27301a) {
                break;
            }
            iJ = j(bArr, iJ2, v10);
            k10.h(v10.f27301a);
        }
        return iJ;
    }

    static int m(byte[] bArr, int i10, V2 v10) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            v10.f27302b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        v10.f27302b = j11;
        return i12;
    }

    static long n(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }
}
