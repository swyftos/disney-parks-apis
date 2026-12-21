package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2928s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f28704a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f28705b = 0;

    static int a(byte[] bArr, int i10, C2923r0 c2923r0) throws zzer {
        int iJ = j(bArr, i10, c2923r0);
        int i11 = c2923r0.f28696a;
        if (i11 < 0) {
            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iJ) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            c2923r0.f28698c = D0.f27767b;
            return iJ;
        }
        c2923r0.f28698c = D0.B(bArr, iJ, i11);
        return iJ + i11;
    }

    static int b(int i10, byte[] bArr, int i11, int i12, AbstractC2845b1 abstractC2845b1, C2855d1 c2855d1, AbstractC2911o2 abstractC2911o2, C2923r0 c2923r0) throws IOException {
        U0 u10 = abstractC2845b1.zzb;
        C2 c10 = c2855d1.f28600b.f27930b;
        Object objValueOf = null;
        if (c10 == C2.f27760o) {
            j(bArr, i11, c2923r0);
            throw null;
        }
        switch (c10.ordinal()) {
            case 0:
                i11 += 8;
                objValueOf = Double.valueOf(Double.longBitsToDouble(q(bArr, i11)));
                break;
            case 1:
                i11 += 4;
                objValueOf = Float.valueOf(Float.intBitsToFloat(c(bArr, i11)));
                break;
            case 2:
            case 3:
                i11 = m(bArr, i11, c2923r0);
                objValueOf = Long.valueOf(c2923r0.f28697b);
                break;
            case 4:
            case 12:
                i11 = j(bArr, i11, c2923r0);
                objValueOf = Integer.valueOf(c2923r0.f28696a);
                break;
            case 5:
            case 15:
                i11 += 8;
                objValueOf = Long.valueOf(q(bArr, i11));
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case 14:
                i11 += 4;
                objValueOf = Integer.valueOf(c(bArr, i11));
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                i11 = m(bArr, i11, c2923r0);
                objValueOf = Boolean.valueOf(c2923r0.f28697b != 0);
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                i11 = h(bArr, i11, c2923r0);
                objValueOf = c2923r0.f28698c;
                break;
            case 9:
                int i13 = ((i10 >>> 3) << 3) | 4;
                InterfaceC2846b2 interfaceC2846b2B = Q1.a().b(c2855d1.f28599a.getClass());
                Object objE = u10.e(c2855d1.f28600b);
                if (objE == null) {
                    objE = interfaceC2846b2B.e();
                    u10.i(c2855d1.f28600b, objE);
                }
                return n(objE, interfaceC2846b2B, bArr, i11, i12, i13, c2923r0);
            case 10:
                InterfaceC2846b2 interfaceC2846b2B2 = Q1.a().b(c2855d1.f28599a.getClass());
                Object objE2 = u10.e(c2855d1.f28600b);
                if (objE2 == null) {
                    objE2 = interfaceC2846b2B2.e();
                    u10.i(c2855d1.f28600b, objE2);
                }
                return o(objE2, interfaceC2846b2B2, bArr, i11, i12, c2923r0);
            case 11:
                i11 = a(bArr, i11, c2923r0);
                objValueOf = c2923r0.f28698c;
                break;
            case 13:
                throw new IllegalStateException("Shouldn't reach here.");
            case 16:
                i11 = j(bArr, i11, c2923r0);
                objValueOf = Integer.valueOf(H0.a(c2923r0.f28696a));
                break;
            case 17:
                i11 = m(bArr, i11, c2923r0);
                objValueOf = Long.valueOf(H0.b(c2923r0.f28697b));
                break;
        }
        u10.i(c2855d1.f28600b, objValueOf);
        return i11;
    }

    static int c(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    static int d(InterfaceC2846b2 interfaceC2846b2, byte[] bArr, int i10, int i11, int i12, C2923r0 c2923r0) throws IOException {
        Object objE = interfaceC2846b2.e();
        int iN = n(objE, interfaceC2846b2, bArr, i10, i11, i12, c2923r0);
        interfaceC2846b2.b(objE);
        c2923r0.f28698c = objE;
        return iN;
    }

    static int e(InterfaceC2846b2 interfaceC2846b2, byte[] bArr, int i10, int i11, C2923r0 c2923r0) throws IOException {
        Object objE = interfaceC2846b2.e();
        int iO = o(objE, interfaceC2846b2, bArr, i10, i11, c2923r0);
        interfaceC2846b2.b(objE);
        c2923r0.f28698c = objE;
        return iO;
    }

    static int f(InterfaceC2846b2 interfaceC2846b2, int i10, byte[] bArr, int i11, int i12, InterfaceC2895l1 interfaceC2895l1, C2923r0 c2923r0) throws IOException {
        int iE = e(interfaceC2846b2, bArr, i11, i12, c2923r0);
        interfaceC2895l1.add(c2923r0.f28698c);
        while (iE < i12) {
            int iJ = j(bArr, iE, c2923r0);
            if (i10 != c2923r0.f28696a) {
                break;
            }
            iE = e(interfaceC2846b2, bArr, iJ, i12, c2923r0);
            interfaceC2895l1.add(c2923r0.f28698c);
        }
        return iE;
    }

    static int g(byte[] bArr, int i10, InterfaceC2895l1 interfaceC2895l1, C2923r0 c2923r0) throws IOException {
        C2865f1 c2865f1 = (C2865f1) interfaceC2895l1;
        int iJ = j(bArr, i10, c2923r0);
        int i11 = c2923r0.f28696a + iJ;
        while (iJ < i11) {
            iJ = j(bArr, iJ, c2923r0);
            c2865f1.h(c2923r0.f28696a);
        }
        if (iJ == i11) {
            return iJ;
        }
        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int h(byte[] bArr, int i10, C2923r0 c2923r0) throws zzer {
        int iJ = j(bArr, i10, c2923r0);
        int i11 = c2923r0.f28696a;
        if (i11 < 0) {
            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 == 0) {
            c2923r0.f28698c = "";
            return iJ;
        }
        c2923r0.f28698c = new String(bArr, iJ, i11, C2900m1.f28629a);
        return iJ + i11;
    }

    static int i(int i10, byte[] bArr, int i11, int i12, C2916p2 c2916p2, C2923r0 c2923r0) throws zzer {
        if ((i10 >>> 3) == 0) {
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM = m(bArr, i11, c2923r0);
            c2916p2.j(i10, Long.valueOf(c2923r0.f28697b));
            return iM;
        }
        if (i13 == 1) {
            c2916p2.j(i10, Long.valueOf(q(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iJ = j(bArr, i11, c2923r0);
            int i14 = c2923r0.f28696a;
            if (i14 < 0) {
                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - iJ) {
                throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                c2916p2.j(i10, D0.f27767b);
            } else {
                c2916p2.j(i10, D0.B(bArr, iJ, i14));
            }
            return iJ + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new zzer("Protocol message contained an invalid tag (zero).");
            }
            c2916p2.j(i10, Integer.valueOf(c(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        C2916p2 c2916p2F = C2916p2.f();
        int i16 = c2923r0.f28700e + 1;
        c2923r0.f28700e = i16;
        r(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iJ2 = j(bArr, i11, c2923r0);
            int i18 = c2923r0.f28696a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iJ2;
                break;
            }
            i11 = i(i18, bArr, iJ2, i12, c2916p2F, c2923r0);
            i17 = i18;
        }
        c2923r0.f28700e--;
        if (i11 > i12 || i17 != i15) {
            throw new zzer("Failed to parse the message.");
        }
        c2916p2.j(i10, c2916p2F);
        return i11;
    }

    static int j(byte[] bArr, int i10, C2923r0 c2923r0) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return k(b10, bArr, i11, c2923r0);
        }
        c2923r0.f28696a = b10;
        return i11;
    }

    static int k(int i10, byte[] bArr, int i11, C2923r0 c2923r0) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            c2923r0.f28696a = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            c2923r0.f28696a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            c2923r0.f28696a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            c2923r0.f28696a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c2923r0.f28696a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int l(int i10, byte[] bArr, int i11, int i12, InterfaceC2895l1 interfaceC2895l1, C2923r0 c2923r0) {
        C2865f1 c2865f1 = (C2865f1) interfaceC2895l1;
        int iJ = j(bArr, i11, c2923r0);
        c2865f1.h(c2923r0.f28696a);
        while (iJ < i12) {
            int iJ2 = j(bArr, iJ, c2923r0);
            if (i10 != c2923r0.f28696a) {
                break;
            }
            iJ = j(bArr, iJ2, c2923r0);
            c2865f1.h(c2923r0.f28696a);
        }
        return iJ;
    }

    static int m(byte[] bArr, int i10, C2923r0 c2923r0) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            c2923r0.f28697b = j10;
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
        c2923r0.f28697b = j11;
        return i12;
    }

    static int n(Object obj, InterfaceC2846b2 interfaceC2846b2, byte[] bArr, int i10, int i11, int i12, C2923r0 c2923r0) throws IOException {
        int i13 = c2923r0.f28700e + 1;
        c2923r0.f28700e = i13;
        r(i13);
        int iY = ((L1) interfaceC2846b2).y(obj, bArr, i10, i11, i12, c2923r0);
        c2923r0.f28700e--;
        c2923r0.f28698c = obj;
        return iY;
    }

    static int o(Object obj, InterfaceC2846b2 interfaceC2846b2, byte[] bArr, int i10, int i11, C2923r0 c2923r0) throws IOException {
        int iK = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iK = k(i12, bArr, iK, c2923r0);
            i12 = c2923r0.f28696a;
        }
        int i13 = iK;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = c2923r0.f28700e + 1;
        c2923r0.f28700e = i14;
        r(i14);
        int i15 = i13 + i12;
        interfaceC2846b2.i(obj, bArr, i13, i15, c2923r0);
        c2923r0.f28700e--;
        c2923r0.f28698c = obj;
        return i15;
    }

    static int p(int i10, byte[] bArr, int i11, int i12, C2923r0 c2923r0) throws zzer {
        if ((i10 >>> 3) == 0) {
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return m(bArr, i11, c2923r0);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return j(bArr, i11, c2923r0) + c2923r0.f28696a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = j(bArr, i11, c2923r0);
            i15 = c2923r0.f28696a;
            if (i15 == i14) {
                break;
            }
            i11 = p(i15, bArr, i11, i12, c2923r0);
        }
        if (i11 > i12 || i15 != i14) {
            throw new zzer("Failed to parse the message.");
        }
        return i11;
    }

    static long q(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    private static void r(int i10) throws zzer {
        if (i10 >= f28704a) {
            throw new zzer("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
