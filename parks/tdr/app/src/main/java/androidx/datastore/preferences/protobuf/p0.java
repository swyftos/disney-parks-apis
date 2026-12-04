package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: Utf8.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f8868a;

    /* JADX INFO: compiled from: Utf8.java */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte b5, byte b6, byte b7, byte b8, char[] cArr, int i5) throws InvalidProtocolBufferException {
            if (m(b6) || (((b5 << 28) + (b6 + 112)) >> 30) != 0 || m(b7) || m(b8)) {
                throw InvalidProtocolBufferException.d();
            }
            int iR = ((b5 & 7) << 18) | (r(b6) << 12) | (r(b7) << 6) | r(b8);
            cArr[i5] = l(iR);
            cArr[i5 + 1] = q(iR);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void i(byte b5, char[] cArr, int i5) {
            cArr[i5] = (char) b5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte b5, byte b6, byte b7, char[] cArr, int i5) throws InvalidProtocolBufferException {
            if (m(b6) || ((b5 == -32 && b6 < -96) || ((b5 == -19 && b6 >= -96) || m(b7)))) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i5] = (char) (((b5 & 15) << 12) | (r(b6) << 6) | r(b7));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b5, byte b6, char[] cArr, int i5) throws InvalidProtocolBufferException {
            if (b5 < -62 || m(b6)) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i5] = (char) (((b5 & 31) << 6) | r(b6));
        }

        private static char l(int i5) {
            return (char) ((i5 >>> 10) + 55232);
        }

        private static boolean m(byte b5) {
            return b5 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte b5) {
            return b5 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean o(byte b5) {
            return b5 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean p(byte b5) {
            return b5 < -32;
        }

        private static char q(int i5) {
            return (char) ((i5 & 1023) + 56320);
        }

        private static int r(byte b5) {
            return b5 & 63;
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static abstract class b {
        b() {
        }

        abstract String a(byte[] bArr, int i5, int i6) throws InvalidProtocolBufferException;

        abstract int b(String str, byte[] bArr, int i5, int i6);
    }

    /* JADX INFO: compiled from: Utf8.java */
    static final class c extends b {
        c() {
        }

        @Override // androidx.datastore.preferences.protobuf.p0.b
        String a(byte[] bArr, int i5, int i6) throws InvalidProtocolBufferException {
            if ((i5 | i6 | ((bArr.length - i5) - i6)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i5), Integer.valueOf(i6)));
            }
            int i7 = i5 + i6;
            char[] cArr = new char[i6];
            int i8 = 0;
            while (i5 < i7) {
                byte b5 = bArr[i5];
                if (!a.n(b5)) {
                    break;
                }
                i5++;
                a.i(b5, cArr, i8);
                i8++;
            }
            int i9 = i8;
            while (i5 < i7) {
                int i10 = i5 + 1;
                byte b6 = bArr[i5];
                if (a.n(b6)) {
                    int i11 = i9 + 1;
                    a.i(b6, cArr, i9);
                    int i12 = i10;
                    while (i12 < i7) {
                        byte b7 = bArr[i12];
                        if (!a.n(b7)) {
                            break;
                        }
                        i12++;
                        a.i(b7, cArr, i11);
                        i11++;
                    }
                    i9 = i11;
                    i5 = i12;
                } else if (a.p(b6)) {
                    if (i10 >= i7) {
                        throw InvalidProtocolBufferException.d();
                    }
                    i5 += 2;
                    a.k(b6, bArr[i10], cArr, i9);
                    i9++;
                } else if (a.o(b6)) {
                    if (i10 >= i7 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int i13 = i5 + 2;
                    i5 += 3;
                    a.j(b6, bArr[i10], bArr[i13], cArr, i9);
                    i9++;
                } else {
                    if (i10 >= i7 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte b8 = bArr[i10];
                    int i14 = i5 + 3;
                    byte b9 = bArr[i5 + 2];
                    i5 += 4;
                    a.h(b6, b8, b9, bArr[i14], cArr, i9);
                    i9 += 2;
                }
            }
            return new String(cArr, 0, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.b
        int b(String str, byte[] bArr, int i5, int i6) {
            int i7;
            int i8;
            char cCharAt;
            int length = str.length();
            int i9 = i6 + i5;
            int i10 = 0;
            while (i10 < length && (i8 = i10 + i5) < i9 && (cCharAt = str.charAt(i10)) < 128) {
                bArr[i8] = (byte) cCharAt;
                i10++;
            }
            if (i10 == length) {
                return i5 + length;
            }
            int i11 = i5 + i10;
            while (i10 < length) {
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 < 128 && i11 < i9) {
                    bArr[i11] = (byte) cCharAt2;
                    i11++;
                } else if (cCharAt2 < 2048 && i11 <= i9 - 2) {
                    int i12 = i11 + 1;
                    bArr[i11] = (byte) ((cCharAt2 >>> 6) | 960);
                    i11 += 2;
                    bArr[i12] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i11 > i9 - 3) {
                        if (i11 > i9 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i7 = i10 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i7)))) {
                                throw new d(i10, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i11);
                        }
                        int i13 = i10 + 1;
                        if (i13 != str.length()) {
                            char cCharAt3 = str.charAt(i13);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i11] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i11 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i14 = i11 + 3;
                                bArr[i11 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i11 += 4;
                                bArr[i14] = (byte) ((codePoint & 63) | 128);
                                i10 = i13;
                            } else {
                                i10 = i13;
                            }
                        }
                        throw new d(i10 - 1, length);
                    }
                    bArr[i11] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i15 = i11 + 2;
                    bArr[i11 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i11 += 3;
                    bArr[i15] = (byte) ((cCharAt2 & '?') | 128);
                }
                i10++;
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static class d extends IllegalArgumentException {
        d(int i5, int i6) {
            super("Unpaired surrogate at index " + i5 + " of " + i6);
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static final class e extends b {
        e() {
        }

        static boolean c() {
            return o0.B() && o0.C();
        }

        @Override // androidx.datastore.preferences.protobuf.p0.b
        String a(byte[] bArr, int i5, int i6) throws InvalidProtocolBufferException {
            Charset charset = C0827y.f9008b;
            String str = new String(bArr, i5, i6, charset);
            if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i5, i6 + i5))) {
                throw InvalidProtocolBufferException.d();
            }
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.p0.b
        int b(String str, byte[] bArr, int i5, int i6) {
            long j5;
            long j6;
            long j7;
            int i7;
            char cCharAt;
            long j8 = i5;
            long j9 = ((long) i6) + j8;
            int length = str.length();
            if (length > i6 || bArr.length - i6 < i5) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + (i5 + i6));
            }
            int i8 = 0;
            while (true) {
                j5 = 1;
                if (i8 >= length || (cCharAt = str.charAt(i8)) >= 128) {
                    break;
                }
                o0.H(bArr, j8, (byte) cCharAt);
                i8++;
                j8 = 1 + j8;
            }
            if (i8 == length) {
                return (int) j8;
            }
            while (i8 < length) {
                char cCharAt2 = str.charAt(i8);
                if (cCharAt2 < 128 && j8 < j9) {
                    o0.H(bArr, j8, (byte) cCharAt2);
                    j7 = j9;
                    j6 = j5;
                    j8 += j5;
                } else if (cCharAt2 >= 2048 || j8 > j9 - 2) {
                    j6 = j5;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j8 > j9 - 3) {
                        j7 = j9;
                        if (j8 > j7 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i7 = i8 + 1) == length || !Character.isSurrogatePair(cCharAt2, str.charAt(i7)))) {
                                throw new d(i8, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j8);
                        }
                        int i9 = i8 + 1;
                        if (i9 != length) {
                            char cCharAt3 = str.charAt(i9);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                o0.H(bArr, j8, (byte) ((codePoint >>> 18) | 240));
                                o0.H(bArr, j8 + j6, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j10 = j8 + 3;
                                o0.H(bArr, j8 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j8 += 4;
                                o0.H(bArr, j10, (byte) ((codePoint & 63) | 128));
                                i8 = i9;
                            } else {
                                i8 = i9;
                            }
                        }
                        throw new d(i8 - 1, length);
                    }
                    o0.H(bArr, j8, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j11 = j8 + 2;
                    j7 = j9;
                    o0.H(bArr, j8 + j6, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j8 += 3;
                    o0.H(bArr, j11, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j6 = j5;
                    long j12 = j8 + j6;
                    o0.H(bArr, j8, (byte) ((cCharAt2 >>> 6) | 960));
                    j8 += 2;
                    o0.H(bArr, j12, (byte) ((cCharAt2 & '?') | 128));
                    j7 = j9;
                }
                i8++;
                j5 = j6;
                j9 = j7;
            }
            return (int) j8;
        }
    }

    static {
        f8868a = (!e.c() || C0807d.c()) ? new c() : new e();
    }

    static String a(byte[] bArr, int i5, int i6) throws InvalidProtocolBufferException {
        return f8868a.a(bArr, i5, i6);
    }

    static int b(String str, byte[] bArr, int i5, int i6) {
        return f8868a.b(str, bArr, i5, i6);
    }

    static int c(String str) {
        int length = str.length();
        int i5 = 0;
        while (i5 < length && str.charAt(i5) < 128) {
            i5++;
        }
        int iD = length;
        while (i5 < length) {
            char cCharAt = str.charAt(i5);
            if (cCharAt >= 2048) {
                iD += d(str, i5);
                break;
            }
            iD += (127 - cCharAt) >>> 31;
            i5++;
        }
        if (iD >= length) {
            return iD;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iD) + 4294967296L));
    }

    private static int d(String str, int i5) {
        int length = str.length();
        int i6 = 0;
        while (i5 < length) {
            char cCharAt = str.charAt(i5);
            if (cCharAt < 2048) {
                i6 += (127 - cCharAt) >>> 31;
            } else {
                i6 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(str, i5) < 65536) {
                        throw new d(i5, length);
                    }
                    i5++;
                }
            }
            i5++;
        }
        return i6;
    }
}
