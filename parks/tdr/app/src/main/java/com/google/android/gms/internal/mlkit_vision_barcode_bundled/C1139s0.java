package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1139s0 {
    private static volatile int a = 100;
    public static final /* synthetic */ int b = 0;

    static int a(byte[] bArr, int i, C1134r0 c1134r0) throws zzer {
        int iJ = j(bArr, i, c1134r0);
        int i2 = c1134r0.a;
        if (i2 < 0) {
            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iJ) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            c1134r0.c = D0.b;
            return iJ;
        }
        c1134r0.c = D0.z(bArr, iJ, i2);
        return iJ + i2;
    }

    static int b(int i, byte[] bArr, int i2, int i3, AbstractC1056b1 abstractC1056b1, C1066d1 c1066d1, AbstractC1122o2 abstractC1122o2, C1134r0 c1134r0) throws IOException {
        U0 u0 = abstractC1056b1.zzb;
        C2 c2 = c1066d1.b.b;
        Object objValueOf = null;
        if (c2 == C2.o) {
            j(bArr, i2, c1134r0);
            throw null;
        }
        switch (c2.ordinal()) {
            case 0:
                i2 += 8;
                objValueOf = Double.valueOf(Double.longBitsToDouble(q(bArr, i2)));
                break;
            case 1:
                i2 += 4;
                objValueOf = Float.valueOf(Float.intBitsToFloat(c(bArr, i2)));
                break;
            case 2:
            case 3:
                i2 = m(bArr, i2, c1134r0);
                objValueOf = Long.valueOf(c1134r0.b);
                break;
            case 4:
            case 12:
                i2 = j(bArr, i2, c1134r0);
                objValueOf = Integer.valueOf(c1134r0.a);
                break;
            case 5:
            case 15:
                i2 += 8;
                objValueOf = Long.valueOf(q(bArr, i2));
                break;
            case 6:
            case 14:
                i2 += 4;
                objValueOf = Integer.valueOf(c(bArr, i2));
                break;
            case 7:
                i2 = m(bArr, i2, c1134r0);
                objValueOf = Boolean.valueOf(c1134r0.b != 0);
                break;
            case 8:
                i2 = h(bArr, i2, c1134r0);
                objValueOf = c1134r0.c;
                break;
            case 9:
                int i4 = ((i >>> 3) << 3) | 4;
                InterfaceC1057b2 interfaceC1057b2B = Q1.a().b(c1066d1.a.getClass());
                Object objE = u0.e(c1066d1.b);
                if (objE == null) {
                    objE = interfaceC1057b2B.e();
                    u0.i(c1066d1.b, objE);
                }
                return n(objE, interfaceC1057b2B, bArr, i2, i3, i4, c1134r0);
            case 10:
                InterfaceC1057b2 interfaceC1057b2B2 = Q1.a().b(c1066d1.a.getClass());
                Object objE2 = u0.e(c1066d1.b);
                if (objE2 == null) {
                    objE2 = interfaceC1057b2B2.e();
                    u0.i(c1066d1.b, objE2);
                }
                return o(objE2, interfaceC1057b2B2, bArr, i2, i3, c1134r0);
            case 11:
                i2 = a(bArr, i2, c1134r0);
                objValueOf = c1134r0.c;
                break;
            case 13:
                throw new IllegalStateException("Shouldn't reach here.");
            case 16:
                i2 = j(bArr, i2, c1134r0);
                objValueOf = Integer.valueOf(H0.a(c1134r0.a));
                break;
            case 17:
                i2 = m(bArr, i2, c1134r0);
                objValueOf = Long.valueOf(H0.b(c1134r0.b));
                break;
        }
        u0.i(c1066d1.b, objValueOf);
        return i2;
    }

    static int c(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    static int d(InterfaceC1057b2 interfaceC1057b2, byte[] bArr, int i, int i2, int i3, C1134r0 c1134r0) throws IOException {
        Object objE = interfaceC1057b2.e();
        int iN = n(objE, interfaceC1057b2, bArr, i, i2, i3, c1134r0);
        interfaceC1057b2.b(objE);
        c1134r0.c = objE;
        return iN;
    }

    static int e(InterfaceC1057b2 interfaceC1057b2, byte[] bArr, int i, int i2, C1134r0 c1134r0) throws IOException {
        Object objE = interfaceC1057b2.e();
        int iO = o(objE, interfaceC1057b2, bArr, i, i2, c1134r0);
        interfaceC1057b2.b(objE);
        c1134r0.c = objE;
        return iO;
    }

    static int f(InterfaceC1057b2 interfaceC1057b2, int i, byte[] bArr, int i2, int i3, InterfaceC1106l1 interfaceC1106l1, C1134r0 c1134r0) throws IOException {
        int iE = e(interfaceC1057b2, bArr, i2, i3, c1134r0);
        interfaceC1106l1.add(c1134r0.c);
        while (iE < i3) {
            int iJ = j(bArr, iE, c1134r0);
            if (i != c1134r0.a) {
                break;
            }
            iE = e(interfaceC1057b2, bArr, iJ, i3, c1134r0);
            interfaceC1106l1.add(c1134r0.c);
        }
        return iE;
    }

    static int g(byte[] bArr, int i, InterfaceC1106l1 interfaceC1106l1, C1134r0 c1134r0) throws IOException {
        C1076f1 c1076f1 = (C1076f1) interfaceC1106l1;
        int iJ = j(bArr, i, c1134r0);
        int i2 = c1134r0.a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, c1134r0);
            c1076f1.h(c1134r0.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int h(byte[] bArr, int i, C1134r0 c1134r0) throws zzer {
        int iJ = j(bArr, i, c1134r0);
        int i2 = c1134r0.a;
        if (i2 < 0) {
            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            c1134r0.c = "";
            return iJ;
        }
        c1134r0.c = new String(bArr, iJ, i2, C1111m1.a);
        return iJ + i2;
    }

    static int i(int i, byte[] bArr, int i2, int i3, C1127p2 c1127p2, C1134r0 c1134r0) throws zzer {
        if ((i >>> 3) == 0) {
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, c1134r0);
            c1127p2.j(i, Long.valueOf(c1134r0.b));
            return iM;
        }
        if (i4 == 1) {
            c1127p2.j(i, Long.valueOf(q(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, c1134r0);
            int i9 = c1134r0.a;
            if (i9 < 0) {
                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i9 > bArr.length - iJ) {
                throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i9 == 0) {
                c1127p2.j(i, D0.b);
            } else {
                c1127p2.j(i, D0.z(bArr, iJ, i9));
            }
            return iJ + i9;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzer("Protocol message contained an invalid tag (zero).");
            }
            c1127p2.j(i, Integer.valueOf(c(bArr, i2)));
            return i2 + 4;
        }
        int i10 = (i & (-8)) | 4;
        C1127p2 c1127p2F = C1127p2.f();
        int i11 = c1134r0.e + 1;
        c1134r0.e = i11;
        r(i11);
        int i12 = 0;
        while (i2 < i3) {
            int iJ2 = j(bArr, i2, c1134r0);
            int i13 = c1134r0.a;
            if (i13 == i10) {
                i12 = i13;
                i2 = iJ2;
                break;
            }
            i2 = i(i13, bArr, iJ2, i3, c1127p2F, c1134r0);
            i12 = i13;
        }
        c1134r0.e--;
        if (i2 > i3 || i12 != i10) {
            throw new zzer("Failed to parse the message.");
        }
        c1127p2.j(i, c1127p2F);
        return i2;
    }

    static int j(byte[] bArr, int i, C1134r0 c1134r0) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return k(b2, bArr, i2, c1134r0);
        }
        c1134r0.a = b2;
        return i2;
    }

    static int k(int i, byte[] bArr, int i2, C1134r0 c1134r0) {
        byte b2 = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b2 >= 0) {
            c1134r0.a = i4 | (b2 << 7);
            return i3;
        }
        int i9 = i4 | ((b2 & 127) << 7);
        int i10 = i2 + 2;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            c1134r0.a = i9 | (b3 << 14);
            return i10;
        }
        int i11 = i9 | ((b3 & 127) << 14);
        int i12 = i2 + 3;
        byte b4 = bArr[i10];
        if (b4 >= 0) {
            c1134r0.a = i11 | (b4 << 21);
            return i12;
        }
        int i13 = i11 | ((b4 & 127) << 21);
        int i14 = i2 + 4;
        byte b9 = bArr[i12];
        if (b9 >= 0) {
            c1134r0.a = i13 | (b9 << 28);
            return i14;
        }
        int i15 = i13 | ((b9 & 127) << 28);
        while (true) {
            int i16 = i14 + 1;
            if (bArr[i14] >= 0) {
                c1134r0.a = i15;
                return i16;
            }
            i14 = i16;
        }
    }

    static int l(int i, byte[] bArr, int i2, int i3, InterfaceC1106l1 interfaceC1106l1, C1134r0 c1134r0) {
        C1076f1 c1076f1 = (C1076f1) interfaceC1106l1;
        int iJ = j(bArr, i2, c1134r0);
        c1076f1.h(c1134r0.a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, c1134r0);
            if (i != c1134r0.a) {
                break;
            }
            iJ = j(bArr, iJ2, c1134r0);
            c1076f1.h(c1134r0.a);
        }
        return iJ;
    }

    static int m(byte[] bArr, int i, C1134r0 c1134r0) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            c1134r0.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i9 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i9;
        }
        c1134r0.b = j2;
        return i3;
    }

    static int n(Object obj, InterfaceC1057b2 interfaceC1057b2, byte[] bArr, int i, int i2, int i3, C1134r0 c1134r0) throws IOException {
        int i4 = c1134r0.e + 1;
        c1134r0.e = i4;
        r(i4);
        int iY = ((L1) interfaceC1057b2).y(obj, bArr, i, i2, i3, c1134r0);
        c1134r0.e--;
        c1134r0.c = obj;
        return iY;
    }

    static int o(Object obj, InterfaceC1057b2 interfaceC1057b2, byte[] bArr, int i, int i2, C1134r0 c1134r0) throws IOException {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, c1134r0);
            i3 = c1134r0.a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i9 = c1134r0.e + 1;
        c1134r0.e = i9;
        r(i9);
        int i10 = i4 + i3;
        interfaceC1057b2.i(obj, bArr, i4, i10, c1134r0);
        c1134r0.e--;
        c1134r0.c = obj;
        return i10;
    }

    static int p(int i, byte[] bArr, int i2, int i3, C1134r0 c1134r0) throws zzer {
        if ((i >>> 3) == 0) {
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return m(bArr, i2, c1134r0);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return j(bArr, i2, c1134r0) + c1134r0.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i9 = (i & (-8)) | 4;
        int i10 = 0;
        while (i2 < i3) {
            i2 = j(bArr, i2, c1134r0);
            i10 = c1134r0.a;
            if (i10 == i9) {
                break;
            }
            i2 = p(i10, bArr, i2, i3, c1134r0);
        }
        if (i2 > i3 || i10 != i9) {
            throw new zzer("Failed to parse the message.");
        }
        return i2;
    }

    static long q(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    private static void r(int i) throws zzer {
        if (i >= a) {
            throw new zzer("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
