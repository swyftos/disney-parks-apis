package com.google.protobuf;

import com.looksery.sdk.touch.Gestures;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class d3 {
    private static final b a;

    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws n0 {
            if (m(b2) || (((b << 28) + (b2 + 112)) >> 30) != 0 || m(b3) || m(b4)) {
                throw n0.d();
            }
            int iR = ((b & 7) << 18) | (r(b2) << 12) | (r(b3) << 6) | r(b4);
            cArr[i] = l(iR);
            cArr[i + 1] = q(iR);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void i(byte b, char[] cArr, int i) {
            cArr[i] = (char) b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte b, byte b2, byte b3, char[] cArr, int i) throws n0 {
            if (m(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || m(b3)))) {
                throw n0.d();
            }
            cArr[i] = (char) (((b & 15) << 12) | (r(b2) << 6) | r(b3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b, byte b2, char[] cArr, int i) throws n0 {
            if (b < -62 || m(b2)) {
                throw n0.d();
            }
            cArr[i] = (char) (((b & 31) << 6) | r(b2));
        }

        private static char l(int i) {
            return (char) ((i >>> 10) + 55232);
        }

        private static boolean m(byte b) {
            return b > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte b) {
            return b >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean o(byte b) {
            return b < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean p(byte b) {
            return b < -32;
        }

        private static char q(int i) {
            return (char) ((i & 1023) + 56320);
        }

        private static int r(byte b) {
            return b & 63;
        }
    }

    static abstract class b {
        b() {
        }

        private static int j(ByteBuffer byteBuffer, int i, int i2) {
            int iL = i + d3.l(byteBuffer, i, i2);
            while (iL < i2) {
                int i3 = iL + 1;
                byte b = byteBuffer.get(iL);
                if (b >= 0) {
                    iL = i3;
                } else if (b < -32) {
                    if (i3 >= i2) {
                        return b;
                    }
                    if (b < -62 || byteBuffer.get(i3) > -65) {
                        return -1;
                    }
                    iL += 2;
                } else {
                    if (b >= -16) {
                        if (i3 >= i2 - 2) {
                            return d3.p(byteBuffer, b, i3, i2 - i3);
                        }
                        int i4 = iL + 2;
                        byte b2 = byteBuffer.get(i3);
                        if (b2 <= -65 && (((b << 28) + (b2 + 112)) >> 30) == 0) {
                            int i5 = iL + 3;
                            if (byteBuffer.get(i4) <= -65) {
                                iL += 4;
                                if (byteBuffer.get(i5) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i3 >= i2 - 1) {
                        return d3.p(byteBuffer, b, i3, i2 - i3);
                    }
                    int i6 = iL + 2;
                    byte b3 = byteBuffer.get(i3);
                    if (b3 > -65 || ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || byteBuffer.get(i6) > -65))) {
                        return -1;
                    }
                    iL += 3;
                }
            }
            return 0;
        }

        final String a(ByteBuffer byteBuffer, int i, int i2) throws n0 {
            if (byteBuffer.hasArray()) {
                return b(byteBuffer.array(), byteBuffer.arrayOffset() + i, i2);
            }
            return byteBuffer.isDirect() ? d(byteBuffer, i, i2) : c(byteBuffer, i, i2);
        }

        abstract String b(byte[] bArr, int i, int i2) throws n0;

        final String c(ByteBuffer byteBuffer, int i, int i2) throws n0 {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = byteBuffer.get(i);
                if (!a.n(b)) {
                    break;
                }
                i++;
                a.i(b, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = byteBuffer.get(i);
                if (a.n(b2)) {
                    int i7 = i5 + 1;
                    a.i(b2, cArr, i5);
                    int i8 = i6;
                    while (i8 < i3) {
                        byte b3 = byteBuffer.get(i8);
                        if (!a.n(b3)) {
                            break;
                        }
                        i8++;
                        a.i(b3, cArr, i7);
                        i7++;
                    }
                    i5 = i7;
                    i = i8;
                } else if (a.p(b2)) {
                    if (i6 >= i3) {
                        throw n0.d();
                    }
                    i += 2;
                    a.k(b2, byteBuffer.get(i6), cArr, i5);
                    i5++;
                } else if (a.o(b2)) {
                    if (i6 >= i3 - 1) {
                        throw n0.d();
                    }
                    int i9 = i + 2;
                    i += 3;
                    a.j(b2, byteBuffer.get(i6), byteBuffer.get(i9), cArr, i5);
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw n0.d();
                    }
                    byte b4 = byteBuffer.get(i6);
                    int i10 = i + 3;
                    byte b5 = byteBuffer.get(i + 2);
                    i += 4;
                    a.h(b2, b4, b5, byteBuffer.get(i10), cArr, i5);
                    i5 += 2;
                }
            }
            return new String(cArr, 0, i5);
        }

        abstract String d(ByteBuffer byteBuffer, int i, int i2) throws n0;

        abstract int e(CharSequence charSequence, byte[] bArr, int i, int i2);

        final boolean f(ByteBuffer byteBuffer, int i, int i2) {
            return h(0, byteBuffer, i, i2) == 0;
        }

        final boolean g(byte[] bArr, int i, int i2) {
            return i(0, bArr, i, i2) == 0;
        }

        final int h(int i, ByteBuffer byteBuffer, int i2, int i3) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? l(i, byteBuffer, i2, i3) : k(i, byteBuffer, i2, i3);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return i(i, byteBuffer.array(), i2 + iArrayOffset, iArrayOffset + i3);
        }

        abstract int i(int i, byte[] bArr, int i2, int i3);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r7.get(r8) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r7.get(r8) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r7.get(r6) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        final int k(int i, ByteBuffer byteBuffer, int i2, int i3) {
            byte b;
            int i4;
            int i5;
            if (i != 0) {
                if (i2 >= i3) {
                    return i;
                }
                byte b2 = (byte) i;
                if (b2 < -32) {
                    if (b2 >= -62) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                if (b2 < -16) {
                    byte b3 = (byte) (~(i >> 8));
                    if (b3 == 0) {
                        int i6 = i2 + 1;
                        byte b4 = byteBuffer.get(i2);
                        if (i6 >= i3) {
                            return d3.n(b2, b4);
                        }
                        i2 = i6;
                        b3 = b4;
                    }
                    if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                byte b5 = (byte) (~(i >> 8));
                if (b5 == 0) {
                    i4 = i2 + 1;
                    b5 = byteBuffer.get(i2);
                    if (i4 >= i3) {
                        return d3.n(b2, b5);
                    }
                    b = 0;
                } else {
                    b = (byte) (i >> 16);
                    i4 = i2;
                }
                if (b == 0) {
                    int i7 = i4 + 1;
                    byte b6 = byteBuffer.get(i4);
                    if (i7 >= i3) {
                        return d3.o(b2, b5, b6);
                    }
                    b = b6;
                    i4 = i7;
                }
                if (b5 <= -65 && (((b2 << 28) + (b5 + 112)) >> 30) == 0 && b <= -65) {
                    i2 = i4 + 1;
                }
                return -1;
                i2 = i5;
            }
            return j(byteBuffer, i2, i3);
        }

        abstract int l(int i, ByteBuffer byteBuffer, int i2, int i3);
    }

    static final class c extends b {
        c() {
        }

        private static int m(byte[] bArr, int i, int i2) {
            while (i < i2 && bArr[i] >= 0) {
                i++;
            }
            if (i >= i2) {
                return 0;
            }
            return n(bArr, i, i2);
        }

        private static int n(byte[] bArr, int i, int i2) {
            while (i < i2) {
                int i3 = i + 1;
                byte b = bArr[i];
                if (b < 0) {
                    if (b < -32) {
                        if (i3 >= i2) {
                            return b;
                        }
                        if (b >= -62) {
                            i += 2;
                            if (bArr[i3] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b >= -16) {
                        if (i3 >= i2 - 2) {
                            return d3.q(bArr, i3, i2);
                        }
                        int i4 = i + 2;
                        byte b2 = bArr[i3];
                        if (b2 <= -65 && (((b << 28) + (b2 + 112)) >> 30) == 0) {
                            int i5 = i + 3;
                            if (bArr[i4] <= -65) {
                                i += 4;
                                if (bArr[i5] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i3 >= i2 - 1) {
                        return d3.q(bArr, i3, i2);
                    }
                    int i6 = i + 2;
                    byte b3 = bArr[i3];
                    if (b3 <= -65 && ((b != -32 || b3 >= -96) && (b != -19 || b3 < -96))) {
                        i += 3;
                        if (bArr[i6] > -65) {
                        }
                    }
                    return -1;
                }
                i = i3;
            }
            return 0;
        }

        @Override // com.google.protobuf.d3.b
        String b(byte[] bArr, int i, int i2) throws n0 {
            if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = bArr[i];
                if (!a.n(b)) {
                    break;
                }
                i++;
                a.i(b, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = bArr[i];
                if (a.n(b2)) {
                    int i7 = i5 + 1;
                    a.i(b2, cArr, i5);
                    int i8 = i6;
                    while (i8 < i3) {
                        byte b3 = bArr[i8];
                        if (!a.n(b3)) {
                            break;
                        }
                        i8++;
                        a.i(b3, cArr, i7);
                        i7++;
                    }
                    i5 = i7;
                    i = i8;
                } else if (a.p(b2)) {
                    if (i6 >= i3) {
                        throw n0.d();
                    }
                    i += 2;
                    a.k(b2, bArr[i6], cArr, i5);
                    i5++;
                } else if (a.o(b2)) {
                    if (i6 >= i3 - 1) {
                        throw n0.d();
                    }
                    int i9 = i + 2;
                    i += 3;
                    a.j(b2, bArr[i6], bArr[i9], cArr, i5);
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw n0.d();
                    }
                    byte b4 = bArr[i6];
                    int i10 = i + 3;
                    byte b5 = bArr[i + 2];
                    i += 4;
                    a.h(b2, b4, b5, bArr[i10], cArr, i5);
                    i5 += 2;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // com.google.protobuf.d3.b
        String d(ByteBuffer byteBuffer, int i, int i2) throws n0 {
            return c(byteBuffer, i, i2);
        }

        @Override // com.google.protobuf.d3.b
        int e(CharSequence charSequence, byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            char cCharAt;
            int length = charSequence.length();
            int i5 = i2 + i;
            int i6 = 0;
            while (i6 < length && (i4 = i6 + i) < i5 && (cCharAt = charSequence.charAt(i6)) < 128) {
                bArr[i4] = (byte) cCharAt;
                i6++;
            }
            if (i6 == length) {
                return i + length;
            }
            int i7 = i + i6;
            while (i6 < length) {
                char cCharAt2 = charSequence.charAt(i6);
                if (cCharAt2 < 128 && i7 < i5) {
                    bArr[i7] = (byte) cCharAt2;
                    i7++;
                } else if (cCharAt2 < 2048 && i7 <= i5 - 2) {
                    int i8 = i7 + 1;
                    bArr[i7] = (byte) ((cCharAt2 >>> 6) | 960);
                    i7 += 2;
                    bArr[i8] = (byte) ((cCharAt2 & '?') | Gestures.TYPE_LONG_PRESS);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i7 > i5 - 3) {
                        if (i7 > i5 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i6 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                throw new d(i6, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i7);
                        }
                        int i9 = i6 + 1;
                        if (i9 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i9);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i7] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | Gestures.TYPE_LONG_PRESS);
                                int i10 = i7 + 3;
                                bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | Gestures.TYPE_LONG_PRESS);
                                i7 += 4;
                                bArr[i10] = (byte) ((codePoint & 63) | Gestures.TYPE_LONG_PRESS);
                                i6 = i9;
                            } else {
                                i6 = i9;
                            }
                        }
                        throw new d(i6 - 1, length);
                    }
                    bArr[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i11 = i7 + 2;
                    bArr[i7 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | Gestures.TYPE_LONG_PRESS);
                    i7 += 3;
                    bArr[i11] = (byte) ((cCharAt2 & '?') | Gestures.TYPE_LONG_PRESS);
                }
                i6++;
            }
            return i7;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r7[r8] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r7[r8] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r7[r6] > (-65)) goto L53;
         */
        @Override // com.google.protobuf.d3.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int i(int i, byte[] bArr, int i2, int i3) {
            byte b;
            int i4;
            int i5;
            if (i != 0) {
                if (i2 >= i3) {
                    return i;
                }
                byte b2 = (byte) i;
                if (b2 < -32) {
                    if (b2 >= -62) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                if (b2 < -16) {
                    byte b3 = (byte) (~(i >> 8));
                    if (b3 == 0) {
                        int i6 = i2 + 1;
                        byte b4 = bArr[i2];
                        if (i6 >= i3) {
                            return d3.n(b2, b4);
                        }
                        i2 = i6;
                        b3 = b4;
                    }
                    if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                byte b5 = (byte) (~(i >> 8));
                if (b5 == 0) {
                    i4 = i2 + 1;
                    b5 = bArr[i2];
                    if (i4 >= i3) {
                        return d3.n(b2, b5);
                    }
                    b = 0;
                } else {
                    b = (byte) (i >> 16);
                    i4 = i2;
                }
                if (b == 0) {
                    int i7 = i4 + 1;
                    byte b6 = bArr[i4];
                    if (i7 >= i3) {
                        return d3.o(b2, b5, b6);
                    }
                    b = b6;
                    i4 = i7;
                }
                if (b5 <= -65 && (((b2 << 28) + (b5 + 112)) >> 30) == 0 && b <= -65) {
                    i2 = i4 + 1;
                }
                return -1;
                i2 = i5;
            }
            return m(bArr, i2, i3);
        }

        @Override // com.google.protobuf.d3.b
        int l(int i, ByteBuffer byteBuffer, int i2, int i3) {
            return k(i, byteBuffer, i2, i3);
        }
    }

    static class d extends IllegalArgumentException {
        d(int i, int i2) {
            super("Unpaired surrogate at index " + i + " of " + i2);
        }
    }

    static final class e extends b {
        e() {
        }

        static boolean m() {
            return c3.J() && c3.K();
        }

        private static int n(long j, int i) {
            int iP = p(j, i);
            long j2 = j + ((long) iP);
            int i2 = i - iP;
            while (true) {
                byte bW = 0;
                while (i2 > 0) {
                    long j3 = j2 + 1;
                    bW = c3.w(j2);
                    if (bW < 0) {
                        j2 = j3;
                        break;
                    }
                    i2--;
                    j2 = j3;
                }
                if (i2 == 0) {
                    return 0;
                }
                int i3 = i2 - 1;
                if (bW < -32) {
                    if (i3 == 0) {
                        return bW;
                    }
                    i2 -= 2;
                    if (bW >= -62) {
                        long j4 = 1 + j2;
                        if (c3.w(j2) <= -65) {
                            j2 = j4;
                        }
                    }
                    return -1;
                }
                if (bW >= -16) {
                    if (i3 < 3) {
                        return r(j2, bW, i3);
                    }
                    i2 -= 4;
                    long j5 = 1 + j2;
                    byte bW2 = c3.w(j2);
                    if (bW2 <= -65 && (((bW << 28) + (bW2 + 112)) >> 30) == 0) {
                        long j6 = 2 + j2;
                        if (c3.w(j5) <= -65) {
                            j2 += 3;
                            if (c3.w(j6) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i3 < 2) {
                    return r(j2, bW, i3);
                }
                i2 -= 3;
                long j7 = 1 + j2;
                byte bW3 = c3.w(j2);
                if (bW3 <= -65 && ((bW != -32 || bW3 >= -96) && (bW != -19 || bW3 < -96))) {
                    j2 += 2;
                    if (c3.w(j7) > -65) {
                    }
                }
                return -1;
            }
        }

        private static int o(byte[] bArr, long j, int i) {
            int iQ = q(bArr, j, i);
            int i2 = i - iQ;
            long j2 = j + ((long) iQ);
            while (true) {
                byte bX = 0;
                while (i2 > 0) {
                    long j3 = j2 + 1;
                    bX = c3.x(bArr, j2);
                    if (bX < 0) {
                        j2 = j3;
                        break;
                    }
                    i2--;
                    j2 = j3;
                }
                if (i2 == 0) {
                    return 0;
                }
                int i3 = i2 - 1;
                if (bX < -32) {
                    if (i3 == 0) {
                        return bX;
                    }
                    i2 -= 2;
                    if (bX >= -62) {
                        long j4 = 1 + j2;
                        if (c3.x(bArr, j2) <= -65) {
                            j2 = j4;
                        }
                    }
                    return -1;
                }
                if (bX >= -16) {
                    if (i3 < 3) {
                        return s(bArr, bX, j2, i3);
                    }
                    i2 -= 4;
                    long j5 = 1 + j2;
                    byte bX2 = c3.x(bArr, j2);
                    if (bX2 <= -65 && (((bX << 28) + (bX2 + 112)) >> 30) == 0) {
                        long j6 = 2 + j2;
                        if (c3.x(bArr, j5) <= -65) {
                            j2 += 3;
                            if (c3.x(bArr, j6) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i3 < 2) {
                    return s(bArr, bX, j2, i3);
                }
                i2 -= 3;
                long j7 = 1 + j2;
                byte bX3 = c3.x(bArr, j2);
                if (bX3 <= -65 && ((bX != -32 || bX3 >= -96) && (bX != -19 || bX3 < -96))) {
                    j2 += 2;
                    if (c3.x(bArr, j7) > -65) {
                    }
                }
                return -1;
            }
        }

        private static int p(long j, int i) {
            if (i < 16) {
                return 0;
            }
            int i2 = (int) ((-j) & 7);
            int i3 = i2;
            while (i3 > 0) {
                long j2 = 1 + j;
                if (c3.w(j) < 0) {
                    return i2 - i3;
                }
                i3--;
                j = j2;
            }
            int i4 = i - i2;
            while (i4 >= 8 && (c3.D(j) & (-9187201950435737472L)) == 0) {
                j += 8;
                i4 -= 8;
            }
            return i - i4;
        }

        private static int q(byte[] bArr, long j, int i) {
            int i2 = 0;
            if (i < 16) {
                return 0;
            }
            int i3 = 8 - (((int) j) & 7);
            while (i2 < i3) {
                long j2 = 1 + j;
                if (c3.x(bArr, j) < 0) {
                    return i2;
                }
                i2++;
                j = j2;
            }
            while (true) {
                int i4 = i2 + 8;
                if (i4 > i || (c3.E(bArr, c3.h + j) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j += 8;
                i2 = i4;
            }
            while (i2 < i) {
                long j3 = j + 1;
                if (c3.x(bArr, j) < 0) {
                    return i2;
                }
                i2++;
                j = j3;
            }
            return i;
        }

        private static int r(long j, int i, int i2) {
            if (i2 == 0) {
                return d3.m(i);
            }
            if (i2 == 1) {
                return d3.n(i, c3.w(j));
            }
            if (i2 == 2) {
                return d3.o(i, c3.w(j), c3.w(j + 1));
            }
            throw new AssertionError();
        }

        private static int s(byte[] bArr, int i, long j, int i2) {
            if (i2 == 0) {
                return d3.m(i);
            }
            if (i2 == 1) {
                return d3.n(i, c3.x(bArr, j));
            }
            if (i2 == 2) {
                return d3.o(i, c3.x(bArr, j), c3.x(bArr, j + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.protobuf.d3.b
        String b(byte[] bArr, int i, int i2) throws n0 {
            Charset charset = m0.b;
            String str = new String(bArr, i, i2, charset);
            if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                throw n0.d();
            }
            return str;
        }

        @Override // com.google.protobuf.d3.b
        String d(ByteBuffer byteBuffer, int i, int i2) throws n0 {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            long jK = c3.k(byteBuffer) + ((long) i);
            long j = ((long) i2) + jK;
            char[] cArr = new char[i2];
            int i3 = 0;
            while (jK < j) {
                byte bW = c3.w(jK);
                if (!a.n(bW)) {
                    break;
                }
                jK++;
                a.i(bW, cArr, i3);
                i3++;
            }
            int i4 = i3;
            while (jK < j) {
                long j2 = jK + 1;
                byte bW2 = c3.w(jK);
                if (a.n(bW2)) {
                    int i5 = i4 + 1;
                    a.i(bW2, cArr, i4);
                    long j3 = j2;
                    while (j3 < j) {
                        byte bW3 = c3.w(j3);
                        if (!a.n(bW3)) {
                            break;
                        }
                        j3++;
                        a.i(bW3, cArr, i5);
                        i5++;
                    }
                    i4 = i5;
                    jK = j3;
                } else if (a.p(bW2)) {
                    if (j2 >= j) {
                        throw n0.d();
                    }
                    jK += 2;
                    a.k(bW2, c3.w(j2), cArr, i4);
                    i4++;
                } else if (a.o(bW2)) {
                    if (j2 >= j - 1) {
                        throw n0.d();
                    }
                    long j4 = 2 + jK;
                    jK += 3;
                    a.j(bW2, c3.w(j2), c3.w(j4), cArr, i4);
                    i4++;
                } else {
                    if (j2 >= j - 2) {
                        throw n0.d();
                    }
                    byte bW4 = c3.w(j2);
                    long j5 = jK + 3;
                    byte bW5 = c3.w(2 + jK);
                    jK += 4;
                    a.h(bW2, bW4, bW5, c3.w(j5), cArr, i4);
                    i4 += 2;
                }
            }
            return new String(cArr, 0, i4);
        }

        @Override // com.google.protobuf.d3.b
        int e(CharSequence charSequence, byte[] bArr, int i, int i2) {
            long j;
            long j2;
            long j3;
            int i3;
            char cCharAt;
            long j4 = i;
            long j5 = ((long) i2) + j4;
            int length = charSequence.length();
            if (length > i2 || bArr.length - i2 < i) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i + i2));
            }
            int i4 = 0;
            while (true) {
                j = 1;
                if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                    break;
                }
                c3.Q(bArr, j4, (byte) cCharAt);
                i4++;
                j4 = 1 + j4;
            }
            if (i4 == length) {
                return (int) j4;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 < 128 && j4 < j5) {
                    c3.Q(bArr, j4, (byte) cCharAt2);
                    j3 = j5;
                    j2 = j;
                    j4 += j;
                } else if (cCharAt2 >= 2048 || j4 > j5 - 2) {
                    j2 = j;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j4 > j5 - 3) {
                        j3 = j5;
                        if (j4 > j3 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                throw new d(i4, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j4);
                        }
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char cCharAt3 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                c3.Q(bArr, j4, (byte) ((codePoint >>> 18) | 240));
                                c3.Q(bArr, j4 + j2, (byte) (((codePoint >>> 12) & 63) | Gestures.TYPE_LONG_PRESS));
                                long j6 = j4 + 3;
                                c3.Q(bArr, j4 + 2, (byte) (((codePoint >>> 6) & 63) | Gestures.TYPE_LONG_PRESS));
                                j4 += 4;
                                c3.Q(bArr, j6, (byte) ((codePoint & 63) | Gestures.TYPE_LONG_PRESS));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new d(i4 - 1, length);
                    }
                    c3.Q(bArr, j4, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j7 = j4 + 2;
                    j3 = j5;
                    c3.Q(bArr, j4 + j2, (byte) (((cCharAt2 >>> 6) & 63) | Gestures.TYPE_LONG_PRESS));
                    j4 += 3;
                    c3.Q(bArr, j7, (byte) ((cCharAt2 & '?') | Gestures.TYPE_LONG_PRESS));
                } else {
                    j2 = j;
                    long j8 = j4 + j2;
                    c3.Q(bArr, j4, (byte) ((cCharAt2 >>> 6) | 960));
                    j4 += 2;
                    c3.Q(bArr, j8, (byte) ((cCharAt2 & '?') | Gestures.TYPE_LONG_PRESS));
                    j3 = j5;
                }
                i4++;
                j = j2;
                j5 = j3;
            }
            return (int) j4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (com.google.protobuf.c3.x(r11, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.protobuf.c3.x(r11, r0) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.d3.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int i(int i, byte[] bArr, int i2, int i3) {
            byte bX;
            long j;
            if ((i2 | i3 | (bArr.length - i3)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            long j2 = i2;
            long j3 = i3;
            if (i != 0) {
                if (j2 >= j3) {
                    return i;
                }
                byte b = (byte) i;
                if (b < -32) {
                    if (b >= -62) {
                        long j4 = 1 + j2;
                        if (c3.x(bArr, j2) <= -65) {
                            j2 = j4;
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    byte bX2 = (byte) (~(i >> 8));
                    if (bX2 == 0) {
                        long j5 = j2 + 1;
                        bX2 = c3.x(bArr, j2);
                        if (j5 >= j3) {
                            return d3.n(b, bX2);
                        }
                        j2 = j5;
                    }
                    if (bX2 <= -65 && ((b != -32 || bX2 >= -96) && (b != -19 || bX2 < -96))) {
                        j = j2 + 1;
                    }
                    return -1;
                }
                byte bX3 = (byte) (~(i >> 8));
                if (bX3 == 0) {
                    long j6 = j2 + 1;
                    bX3 = c3.x(bArr, j2);
                    if (j6 >= j3) {
                        return d3.n(b, bX3);
                    }
                    bX = 0;
                    j2 = j6;
                } else {
                    bX = (byte) (i >> 16);
                }
                if (bX == 0) {
                    long j7 = j2 + 1;
                    bX = c3.x(bArr, j2);
                    if (j7 >= j3) {
                        return d3.o(b, bX3, bX);
                    }
                    j2 = j7;
                }
                if (bX3 <= -65 && (((b << 28) + (bX3 + 112)) >> 30) == 0 && bX <= -65) {
                    j = j2 + 1;
                }
                return -1;
                j2 = j;
            }
            return o(bArr, j2, (int) (j3 - j2));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
        
            if (com.google.protobuf.c3.w(r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00a8, code lost:
        
            if (com.google.protobuf.c3.w(r0) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.d3.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int l(int i, ByteBuffer byteBuffer, int i2, int i3) {
            byte bW;
            long j;
            if ((i2 | i3 | (byteBuffer.limit() - i3)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            long jK = c3.k(byteBuffer) + ((long) i2);
            long j2 = ((long) (i3 - i2)) + jK;
            if (i != 0) {
                if (jK >= j2) {
                    return i;
                }
                byte b = (byte) i;
                if (b < -32) {
                    if (b >= -62) {
                        long j3 = 1 + jK;
                        if (c3.w(jK) <= -65) {
                            jK = j3;
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    byte bW2 = (byte) (~(i >> 8));
                    if (bW2 == 0) {
                        long j4 = jK + 1;
                        bW2 = c3.w(jK);
                        if (j4 >= j2) {
                            return d3.n(b, bW2);
                        }
                        jK = j4;
                    }
                    if (bW2 <= -65 && ((b != -32 || bW2 >= -96) && (b != -19 || bW2 < -96))) {
                        j = jK + 1;
                    }
                    return -1;
                }
                byte bW3 = (byte) (~(i >> 8));
                if (bW3 == 0) {
                    long j5 = jK + 1;
                    bW3 = c3.w(jK);
                    if (j5 >= j2) {
                        return d3.n(b, bW3);
                    }
                    bW = 0;
                    jK = j5;
                } else {
                    bW = (byte) (i >> 16);
                }
                if (bW == 0) {
                    long j6 = jK + 1;
                    bW = c3.w(jK);
                    if (j6 >= j2) {
                        return d3.o(b, bW3, bW);
                    }
                    jK = j6;
                }
                if (bW3 <= -65 && (((b << 28) + (bW3 + 112)) >> 30) == 0 && bW <= -65) {
                    j = jK + 1;
                }
                return -1;
                jK = j;
            }
            return n(jK, (int) (j2 - jK));
        }
    }

    static {
        a = (!e.m() || com.google.protobuf.e.c()) ? new c() : new e();
    }

    static String g(ByteBuffer byteBuffer, int i, int i2) throws n0 {
        return a.a(byteBuffer, i, i2);
    }

    static String h(byte[] bArr, int i, int i2) throws n0 {
        return a.b(bArr, i, i2);
    }

    static int i(CharSequence charSequence, byte[] bArr, int i, int i2) {
        return a.e(charSequence, bArr, i, i2);
    }

    static int j(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < 128) {
            i++;
        }
        int iK = length;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt >= 2048) {
                iK += k(charSequence, i);
                break;
            }
            iK += (127 - cCharAt) >>> 31;
            i++;
        }
        if (iK >= length) {
            return iK;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iK) + 4294967296L));
    }

    private static int k(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i) < 65536) {
                        throw new d(i, length);
                    }
                    i++;
                }
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i2 - 7;
        int i4 = i;
        while (i4 < i3 && (byteBuffer.getLong(i4) & (-9187201950435737472L)) == 0) {
            i4 += 8;
        }
        return i4 - i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(int i) {
        if (i > -12) {
            return -1;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int o(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int p(ByteBuffer byteBuffer, int i, int i2, int i3) {
        if (i3 == 0) {
            return m(i);
        }
        if (i3 == 1) {
            return n(i, byteBuffer.get(i2));
        }
        if (i3 == 2) {
            return o(i, byteBuffer.get(i2), byteBuffer.get(i2 + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int q(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            return m(b2);
        }
        if (i3 == 1) {
            return n(b2, bArr[i]);
        }
        if (i3 == 2) {
            return o(b2, bArr[i], bArr[i + 1]);
        }
        throw new AssertionError();
    }

    static boolean r(ByteBuffer byteBuffer) {
        return a.f(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    static boolean s(byte[] bArr) {
        return a.g(bArr, 0, bArr.length);
    }

    static boolean t(byte[] bArr, int i, int i2) {
        return a.g(bArr, i, i2);
    }

    static int u(int i, ByteBuffer byteBuffer, int i2, int i3) {
        return a.h(i, byteBuffer, i2, i3);
    }

    static int v(int i, byte[] bArr, int i2, int i3) {
        return a.i(i, bArr, i2, i3);
    }
}
