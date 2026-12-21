package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f28871a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f28872b = 0;

    static int a(byte[] bArr, int i10, Q0 q10) throws zzfq {
        int i11 = i(bArr, i10, q10);
        int i12 = q10.f28866a;
        if (i12 < 0) {
            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i12 > bArr.length - i11) {
            throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i12 == 0) {
            q10.f28868c = AbstractC2984d1.f29088b;
            return i11;
        }
        q10.f28868c = AbstractC2984d1.r(bArr, i11, i12);
        return i11 + i12;
    }

    static int b(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    static int c(InterfaceC3045p2 interfaceC3045p2, byte[] bArr, int i10, int i11, int i12, Q0 q10) throws IOException {
        Object objE = interfaceC3045p2.e();
        int iM = m(objE, interfaceC3045p2, bArr, i10, i11, i12, q10);
        interfaceC3045p2.b(objE);
        q10.f28868c = objE;
        return iM;
    }

    static int d(InterfaceC3045p2 interfaceC3045p2, byte[] bArr, int i10, int i11, Q0 q10) throws IOException {
        Object objE = interfaceC3045p2.e();
        int iN = n(objE, interfaceC3045p2, bArr, i10, i11, q10);
        interfaceC3045p2.b(objE);
        q10.f28868c = objE;
        return iN;
    }

    static int e(InterfaceC3045p2 interfaceC3045p2, int i10, byte[] bArr, int i11, int i12, I1 i13, Q0 q10) throws IOException {
        int iD = d(interfaceC3045p2, bArr, i11, i12, q10);
        i13.add(q10.f28868c);
        while (iD < i12) {
            int i14 = i(bArr, iD, q10);
            if (i10 != q10.f28866a) {
                break;
            }
            iD = d(interfaceC3045p2, bArr, i14, i12, q10);
            i13.add(q10.f28868c);
        }
        return iD;
    }

    static int f(byte[] bArr, int i10, I1 i11, Q0 q10) throws IOException {
        E1 e10 = (E1) i11;
        int i12 = i(bArr, i10, q10);
        int i13 = q10.f28866a + i12;
        while (i12 < i13) {
            i12 = i(bArr, i12, q10);
            e10.h(q10.f28866a);
        }
        if (i12 == i13) {
            return i12;
        }
        throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int g(byte[] bArr, int i10, Q0 q10) throws zzfq {
        int i11;
        int i12 = i(bArr, i10, q10);
        int i13 = q10.f28866a;
        if (i13 < 0) {
            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i13 == 0) {
            q10.f28868c = "";
            return i12;
        }
        int i14 = L2.f28819a;
        int length = bArr.length;
        if ((((length - i12) - i13) | i12 | i13) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i12), Integer.valueOf(i13)));
        }
        int i15 = i12 + i13;
        char[] cArr = new char[i13];
        int i16 = 0;
        while (i12 < i15) {
            byte b10 = bArr[i12];
            if (!J2.d(b10)) {
                break;
            }
            i12++;
            cArr[i16] = (char) b10;
            i16++;
        }
        int i17 = i16;
        while (i12 < i15) {
            int i18 = i12 + 1;
            byte b11 = bArr[i12];
            if (J2.d(b11)) {
                cArr[i17] = (char) b11;
                i17++;
                i12 = i18;
                while (i12 < i15) {
                    byte b12 = bArr[i12];
                    if (!J2.d(b12)) {
                        break;
                    }
                    i12++;
                    cArr[i17] = (char) b12;
                    i17++;
                }
            } else {
                if (b11 < -32) {
                    if (i18 >= i15) {
                        throw new zzfq("Protocol message had invalid UTF-8.");
                    }
                    i11 = i17 + 1;
                    i12 += 2;
                    J2.c(b11, bArr[i18], cArr, i17);
                } else if (b11 < -16) {
                    if (i18 >= i15 - 1) {
                        throw new zzfq("Protocol message had invalid UTF-8.");
                    }
                    i11 = i17 + 1;
                    int i19 = i12 + 2;
                    i12 += 3;
                    J2.b(b11, bArr[i18], bArr[i19], cArr, i17);
                } else {
                    if (i18 >= i15 - 2) {
                        throw new zzfq("Protocol message had invalid UTF-8.");
                    }
                    byte b13 = bArr[i18];
                    int i20 = i12 + 3;
                    byte b14 = bArr[i12 + 2];
                    i12 += 4;
                    J2.a(b11, b13, b14, bArr[i20], cArr, i17);
                    i17 += 2;
                }
                i17 = i11;
            }
        }
        q10.f28868c = new String(cArr, 0, i17);
        return i15;
    }

    static int h(int i10, byte[] bArr, int i11, int i12, C2 c10, Q0 q10) throws zzfq {
        if ((i10 >>> 3) == 0) {
            throw new zzfq("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iL = l(bArr, i11, q10);
            c10.j(i10, Long.valueOf(q10.f28867b));
            return iL;
        }
        if (i13 == 1) {
            c10.j(i10, Long.valueOf(o(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int i14 = i(bArr, i11, q10);
            int i15 = q10.f28866a;
            if (i15 < 0) {
                throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i15 > bArr.length - i14) {
                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i15 == 0) {
                c10.j(i10, AbstractC2984d1.f29088b);
            } else {
                c10.j(i10, AbstractC2984d1.r(bArr, i14, i15));
            }
            return i14 + i15;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new zzfq("Protocol message contained an invalid tag (zero).");
            }
            c10.j(i10, Integer.valueOf(b(bArr, i11)));
            return i11 + 4;
        }
        int i16 = (i10 & (-8)) | 4;
        C2 c2F = C2.f();
        int i17 = q10.f28870e + 1;
        q10.f28870e = i17;
        p(i17);
        int i18 = 0;
        while (i11 < i12) {
            int i19 = i(bArr, i11, q10);
            int i20 = q10.f28866a;
            if (i20 == i16) {
                i18 = i20;
                i11 = i19;
                break;
            }
            i11 = h(i20, bArr, i19, i12, c2F, q10);
            i18 = i20;
        }
        q10.f28870e--;
        if (i11 > i12 || i18 != i16) {
            throw new zzfq("Failed to parse the message.");
        }
        c10.j(i10, c2F);
        return i11;
    }

    static int i(byte[] bArr, int i10, Q0 q10) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return j(b10, bArr, i11, q10);
        }
        q10.f28866a = b10;
        return i11;
    }

    static int j(int i10, byte[] bArr, int i11, Q0 q10) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            q10.f28866a = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            q10.f28866a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            q10.f28866a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            q10.f28866a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                q10.f28866a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int k(int i10, byte[] bArr, int i11, int i12, I1 i13, Q0 q10) {
        E1 e10 = (E1) i13;
        int i14 = i(bArr, i11, q10);
        e10.h(q10.f28866a);
        while (i14 < i12) {
            int i15 = i(bArr, i14, q10);
            if (i10 != q10.f28866a) {
                break;
            }
            i14 = i(bArr, i15, q10);
            e10.h(q10.f28866a);
        }
        return i14;
    }

    static int l(byte[] bArr, int i10, Q0 q10) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            q10.f28867b = j10;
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
        q10.f28867b = j11;
        return i12;
    }

    static int m(Object obj, InterfaceC3045p2 interfaceC3045p2, byte[] bArr, int i10, int i11, int i12, Q0 q10) throws IOException {
        int i13 = q10.f28870e + 1;
        q10.f28870e = i13;
        p(i13);
        int iY = ((C3010i2) interfaceC3045p2).y(obj, bArr, i10, i11, i12, q10);
        q10.f28870e--;
        q10.f28868c = obj;
        return iY;
    }

    static int n(Object obj, InterfaceC3045p2 interfaceC3045p2, byte[] bArr, int i10, int i11, Q0 q10) throws IOException {
        int iJ = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iJ = j(i12, bArr, iJ, q10);
            i12 = q10.f28866a;
        }
        int i13 = iJ;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = q10.f28870e + 1;
        q10.f28870e = i14;
        p(i14);
        int i15 = i13 + i12;
        interfaceC3045p2.i(obj, bArr, i13, i15, q10);
        q10.f28870e--;
        q10.f28868c = obj;
        return i15;
    }

    static long o(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    private static void p(int i10) throws zzfq {
        if (i10 >= f28871a) {
            throw new zzfq("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
