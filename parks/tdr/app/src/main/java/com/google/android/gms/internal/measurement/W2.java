package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class W2 {
    static int a(byte[] bArr, int i, V2 v2) throws zzko {
        int iJ = j(bArr, i, v2);
        int i2 = v2.a;
        if (i2 < 0) {
            throw zzko.d();
        }
        if (i2 > bArr.length - iJ) {
            throw zzko.f();
        }
        if (i2 == 0) {
            v2.c = AbstractC0932j3.b;
            return iJ;
        }
        v2.c = AbstractC0932j3.t(bArr, iJ, i2);
        return iJ + i2;
    }

    static int b(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int c(InterfaceC1040y4 interfaceC1040y4, byte[] bArr, int i, int i2, int i3, V2 v2) throws IOException {
        C0985q4 c0985q4 = (C0985q4) interfaceC1040y4;
        Object objE = c0985q4.e();
        int iD = c0985q4.D(objE, bArr, i, i2, i3, v2);
        c0985q4.b(objE);
        v2.c = objE;
        return iD;
    }

    static int d(InterfaceC1040y4 interfaceC1040y4, byte[] bArr, int i, int i2, V2 v2) throws IOException {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, v2);
            i3 = v2.a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzko.f();
        }
        Object objE = interfaceC1040y4.e();
        int i9 = i4 + i3;
        interfaceC1040y4.i(objE, bArr, i4, i9, v2);
        interfaceC1040y4.b(objE);
        v2.c = objE;
        return i9;
    }

    static int e(InterfaceC1040y4 interfaceC1040y4, int i, byte[] bArr, int i2, int i3, P3 p3, V2 v2) throws IOException {
        int iD = d(interfaceC1040y4, bArr, i2, i3, v2);
        p3.add(v2.c);
        while (iD < i3) {
            int iJ = j(bArr, iD, v2);
            if (i != v2.a) {
                break;
            }
            iD = d(interfaceC1040y4, bArr, iJ, i3, v2);
            p3.add(v2.c);
        }
        return iD;
    }

    static int f(byte[] bArr, int i, P3 p3, V2 v2) throws IOException {
        K3 k3 = (K3) p3;
        int iJ = j(bArr, i, v2);
        int i2 = v2.a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, v2);
            k3.h(v2.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw zzko.f();
    }

    static int g(byte[] bArr, int i, V2 v2) throws zzko {
        int iJ = j(bArr, i, v2);
        int i2 = v2.a;
        if (i2 < 0) {
            throw zzko.d();
        }
        if (i2 == 0) {
            v2.c = "";
            return iJ;
        }
        v2.c = new String(bArr, iJ, i2, Q3.b);
        return iJ + i2;
    }

    static int h(byte[] bArr, int i, V2 v2) throws zzko {
        int iJ = j(bArr, i, v2);
        int i2 = v2.a;
        if (i2 < 0) {
            throw zzko.d();
        }
        if (i2 == 0) {
            v2.c = "";
            return iJ;
        }
        v2.c = C0902f5.d(bArr, iJ, i2);
        return iJ + i2;
    }

    static int i(int i, byte[] bArr, int i2, int i3, Q4 q4, V2 v2) throws zzko {
        if ((i >>> 3) == 0) {
            throw zzko.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, v2);
            q4.h(i, Long.valueOf(v2.b));
            return iM;
        }
        if (i4 == 1) {
            q4.h(i, Long.valueOf(n(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, v2);
            int i9 = v2.a;
            if (i9 < 0) {
                throw zzko.d();
            }
            if (i9 > bArr.length - iJ) {
                throw zzko.f();
            }
            if (i9 == 0) {
                q4.h(i, AbstractC0932j3.b);
            } else {
                q4.h(i, AbstractC0932j3.t(bArr, iJ, i9));
            }
            return iJ + i9;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzko.b();
            }
            q4.h(i, Integer.valueOf(b(bArr, i2)));
            return i2 + 4;
        }
        int i10 = (i & (-8)) | 4;
        Q4 q4E = Q4.e();
        int i11 = 0;
        while (i2 < i3) {
            int iJ2 = j(bArr, i2, v2);
            i11 = v2.a;
            if (i11 == i10) {
                i2 = iJ2;
                break;
            }
            i2 = i(i11, bArr, iJ2, i3, q4E, v2);
        }
        if (i2 > i3 || i11 != i10) {
            throw zzko.e();
        }
        q4.h(i, q4E);
        return i2;
    }

    static int j(byte[] bArr, int i, V2 v2) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return k(b, bArr, i2, v2);
        }
        v2.a = b;
        return i2;
    }

    static int k(int i, byte[] bArr, int i2, V2 v2) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            v2.a = i3 | (b << 7);
            return i4;
        }
        int i9 = i3 | ((b & 127) << 7);
        int i10 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            v2.a = i9 | (b2 << 14);
            return i10;
        }
        int i11 = i9 | ((b2 & 127) << 14);
        int i12 = i2 + 3;
        byte b3 = bArr[i10];
        if (b3 >= 0) {
            v2.a = i11 | (b3 << 21);
            return i12;
        }
        int i13 = i11 | ((b3 & 127) << 21);
        int i14 = i2 + 4;
        byte b4 = bArr[i12];
        if (b4 >= 0) {
            v2.a = i13 | (b4 << 28);
            return i14;
        }
        int i15 = i13 | ((b4 & 127) << 28);
        while (true) {
            int i16 = i14 + 1;
            if (bArr[i14] >= 0) {
                v2.a = i15;
                return i16;
            }
            i14 = i16;
        }
    }

    static int l(int i, byte[] bArr, int i2, int i3, P3 p3, V2 v2) {
        K3 k3 = (K3) p3;
        int iJ = j(bArr, i2, v2);
        k3.h(v2.a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, v2);
            if (i != v2.a) {
                break;
            }
            iJ = j(bArr, iJ2, v2);
            k3.h(v2.a);
        }
        return iJ;
    }

    static int m(byte[] bArr, int i, V2 v2) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            v2.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i9 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i9;
        }
        v2.b = j2;
        return i3;
    }

    static long n(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }
}
