package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class R0 {
    private static volatile int a = 100;
    public static final /* synthetic */ int b = 0;

    static int a(byte[] bArr, int i, Q0 q0) throws zzfq {
        int i2 = i(bArr, i, q0);
        int i3 = q0.a;
        if (i3 < 0) {
            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i3 > bArr.length - i2) {
            throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i3 == 0) {
            q0.c = AbstractC1195d1.b;
            return i2;
        }
        q0.c = AbstractC1195d1.r(bArr, i2, i3);
        return i2 + i3;
    }

    static int b(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    static int c(InterfaceC1256p2 interfaceC1256p2, byte[] bArr, int i, int i2, int i3, Q0 q0) throws IOException {
        Object objE = interfaceC1256p2.e();
        int iM = m(objE, interfaceC1256p2, bArr, i, i2, i3, q0);
        interfaceC1256p2.b(objE);
        q0.c = objE;
        return iM;
    }

    static int d(InterfaceC1256p2 interfaceC1256p2, byte[] bArr, int i, int i2, Q0 q0) throws IOException {
        Object objE = interfaceC1256p2.e();
        int iN = n(objE, interfaceC1256p2, bArr, i, i2, q0);
        interfaceC1256p2.b(objE);
        q0.c = objE;
        return iN;
    }

    static int e(InterfaceC1256p2 interfaceC1256p2, int i, byte[] bArr, int i2, int i3, I1 i1, Q0 q0) throws IOException {
        int iD = d(interfaceC1256p2, bArr, i2, i3, q0);
        i1.add(q0.c);
        while (iD < i3) {
            int i4 = i(bArr, iD, q0);
            if (i != q0.a) {
                break;
            }
            iD = d(interfaceC1256p2, bArr, i4, i3, q0);
            i1.add(q0.c);
        }
        return iD;
    }

    static int f(byte[] bArr, int i, I1 i1, Q0 q0) throws IOException {
        E1 e1 = (E1) i1;
        int i2 = i(bArr, i, q0);
        int i3 = q0.a + i2;
        while (i2 < i3) {
            i2 = i(bArr, i2, q0);
            e1.h(q0.a);
        }
        if (i2 == i3) {
            return i2;
        }
        throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int g(byte[] bArr, int i, Q0 q0) throws zzfq {
        int i2;
        int i3 = i(bArr, i, q0);
        int i4 = q0.a;
        if (i4 < 0) {
            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i4 == 0) {
            q0.c = "";
            return i3;
        }
        int i9 = L2.a;
        int length = bArr.length;
        if ((((length - i3) - i4) | i3 | i4) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        int i10 = i3 + i4;
        char[] cArr = new char[i4];
        int i11 = 0;
        while (i3 < i10) {
            byte b2 = bArr[i3];
            if (!J2.d(b2)) {
                break;
            }
            i3++;
            cArr[i11] = (char) b2;
            i11++;
        }
        int i12 = i11;
        while (i3 < i10) {
            int i13 = i3 + 1;
            byte b3 = bArr[i3];
            if (J2.d(b3)) {
                cArr[i12] = (char) b3;
                i12++;
                i3 = i13;
                while (i3 < i10) {
                    byte b4 = bArr[i3];
                    if (!J2.d(b4)) {
                        break;
                    }
                    i3++;
                    cArr[i12] = (char) b4;
                    i12++;
                }
            } else {
                if (b3 < -32) {
                    if (i13 >= i10) {
                        throw new zzfq("Protocol message had invalid UTF-8.");
                    }
                    i2 = i12 + 1;
                    i3 += 2;
                    J2.c(b3, bArr[i13], cArr, i12);
                } else if (b3 < -16) {
                    if (i13 >= i10 - 1) {
                        throw new zzfq("Protocol message had invalid UTF-8.");
                    }
                    i2 = i12 + 1;
                    int i14 = i3 + 2;
                    i3 += 3;
                    J2.b(b3, bArr[i13], bArr[i14], cArr, i12);
                } else {
                    if (i13 >= i10 - 2) {
                        throw new zzfq("Protocol message had invalid UTF-8.");
                    }
                    byte b9 = bArr[i13];
                    int i15 = i3 + 3;
                    byte b10 = bArr[i3 + 2];
                    i3 += 4;
                    J2.a(b3, b9, b10, bArr[i15], cArr, i12);
                    i12 += 2;
                }
                i12 = i2;
            }
        }
        q0.c = new String(cArr, 0, i12);
        return i10;
    }

    static int h(int i, byte[] bArr, int i2, int i3, C2 c2, Q0 q0) throws zzfq {
        if ((i >>> 3) == 0) {
            throw new zzfq("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iL = l(bArr, i2, q0);
            c2.j(i, Long.valueOf(q0.b));
            return iL;
        }
        if (i4 == 1) {
            c2.j(i, Long.valueOf(o(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int i9 = i(bArr, i2, q0);
            int i10 = q0.a;
            if (i10 < 0) {
                throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i10 > bArr.length - i9) {
                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i10 == 0) {
                c2.j(i, AbstractC1195d1.b);
            } else {
                c2.j(i, AbstractC1195d1.r(bArr, i9, i10));
            }
            return i9 + i10;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzfq("Protocol message contained an invalid tag (zero).");
            }
            c2.j(i, Integer.valueOf(b(bArr, i2)));
            return i2 + 4;
        }
        int i11 = (i & (-8)) | 4;
        C2 c2F = C2.f();
        int i12 = q0.e + 1;
        q0.e = i12;
        p(i12);
        int i13 = 0;
        while (i2 < i3) {
            int i14 = i(bArr, i2, q0);
            int i15 = q0.a;
            if (i15 == i11) {
                i13 = i15;
                i2 = i14;
                break;
            }
            i2 = h(i15, bArr, i14, i3, c2F, q0);
            i13 = i15;
        }
        q0.e--;
        if (i2 > i3 || i13 != i11) {
            throw new zzfq("Failed to parse the message.");
        }
        c2.j(i, c2F);
        return i2;
    }

    static int i(byte[] bArr, int i, Q0 q0) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return j(b2, bArr, i2, q0);
        }
        q0.a = b2;
        return i2;
    }

    static int j(int i, byte[] bArr, int i2, Q0 q0) {
        byte b2 = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b2 >= 0) {
            q0.a = i4 | (b2 << 7);
            return i3;
        }
        int i9 = i4 | ((b2 & 127) << 7);
        int i10 = i2 + 2;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            q0.a = i9 | (b3 << 14);
            return i10;
        }
        int i11 = i9 | ((b3 & 127) << 14);
        int i12 = i2 + 3;
        byte b4 = bArr[i10];
        if (b4 >= 0) {
            q0.a = i11 | (b4 << 21);
            return i12;
        }
        int i13 = i11 | ((b4 & 127) << 21);
        int i14 = i2 + 4;
        byte b9 = bArr[i12];
        if (b9 >= 0) {
            q0.a = i13 | (b9 << 28);
            return i14;
        }
        int i15 = i13 | ((b9 & 127) << 28);
        while (true) {
            int i16 = i14 + 1;
            if (bArr[i14] >= 0) {
                q0.a = i15;
                return i16;
            }
            i14 = i16;
        }
    }

    static int k(int i, byte[] bArr, int i2, int i3, I1 i1, Q0 q0) {
        E1 e1 = (E1) i1;
        int i4 = i(bArr, i2, q0);
        e1.h(q0.a);
        while (i4 < i3) {
            int i9 = i(bArr, i4, q0);
            if (i != q0.a) {
                break;
            }
            i4 = i(bArr, i9, q0);
            e1.h(q0.a);
        }
        return i4;
    }

    static int l(byte[] bArr, int i, Q0 q0) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            q0.b = j;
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
        q0.b = j2;
        return i3;
    }

    static int m(Object obj, InterfaceC1256p2 interfaceC1256p2, byte[] bArr, int i, int i2, int i3, Q0 q0) throws IOException {
        int i4 = q0.e + 1;
        q0.e = i4;
        p(i4);
        int iY = ((C1221i2) interfaceC1256p2).y(obj, bArr, i, i2, i3, q0);
        q0.e--;
        q0.c = obj;
        return iY;
    }

    static int n(Object obj, InterfaceC1256p2 interfaceC1256p2, byte[] bArr, int i, int i2, Q0 q0) throws IOException {
        int iJ = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iJ = j(i3, bArr, iJ, q0);
            i3 = q0.a;
        }
        int i4 = iJ;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i9 = q0.e + 1;
        q0.e = i9;
        p(i9);
        int i10 = i4 + i3;
        interfaceC1256p2.i(obj, bArr, i4, i10, q0);
        q0.e--;
        q0.c = obj;
        return i10;
    }

    static long o(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    private static void p(int i) throws zzfq {
        if (i >= a) {
            throw new zzfq("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
