package com.snap.camerakit.internal;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class py4 {
    public final ByteBuffer a;

    public py4(byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        this.a = byteBufferWrap;
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int a(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int b(int i, int i2) {
        return n(i) + (i2 >= 0 ? a(i2) : 10);
    }

    public static int c(int i, int i2, Object obj) {
        int iN;
        int iA;
        switch (i2) {
            case 1:
                return n(i) + 8;
            case 2:
                return n(i) + 4;
            case 3:
                return e(i, ((Long) obj).longValue());
            case 4:
                return p(i, ((Long) obj).longValue());
            case 5:
                return b(i, ((Integer) obj).intValue());
            case 6:
                return n(i) + 8;
            case 7:
                return n(i) + 4;
            case 8:
                return n(i) + 1;
            case 9:
                int iN2 = n(i);
                int i3 = i((String) obj);
                return a(i3) + i3 + iN2;
            case 10:
                dx2 dx2Var = (dx2) obj;
                int iN3 = n(i) * 2;
                int iA2 = dx2Var.a();
                dx2Var.a = iA2;
                return iN3 + iA2;
            case 11:
                return f(i, (dx2) obj);
            case 12:
                byte[] bArr = (byte[]) obj;
                iN = n(i);
                iA = a(bArr.length) + bArr.length;
                break;
            case 13:
                return o(i, ((Integer) obj).intValue());
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                iN = n(i);
                iA = a(iIntValue);
                break;
            case 15:
                return n(i) + 4;
            case 16:
                return n(i) + 8;
            case 17:
                int iIntValue2 = ((Integer) obj).intValue();
                iN = n(i);
                iA = a(v(iIntValue2));
                break;
            case 18:
                long jLongValue = ((Long) obj).longValue();
                iN = n(i);
                iA = h(q(jLongValue));
                break;
            default:
                throw new IllegalArgumentException(ue5.a(i2, "Unknown type: "));
        }
        return iA + iN;
    }

    public static int d(int i, int i2, String str, byte[] bArr) {
        int i3;
        char cCharAt;
        int length = str.length();
        int i4 = i2 + i;
        int i5 = 0;
        while (i5 < length && (i3 = i5 + i) < i4 && (cCharAt = str.charAt(i5)) < 128) {
            bArr[i3] = (byte) cCharAt;
            i5++;
        }
        if (i5 == length) {
            return i + length;
        }
        int i6 = i + i5;
        while (i5 < length) {
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 128 && i6 < i4) {
                bArr[i6] = (byte) cCharAt2;
                i6++;
            } else if (cCharAt2 < 2048 && i6 <= i4 - 2) {
                int i7 = i6 + 1;
                bArr[i6] = (byte) ((cCharAt2 >>> 6) | 960);
                i6 += 2;
                bArr[i7] = (byte) ((cCharAt2 & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i6 > i4 - 3) {
                    if (i6 > i4 - 4) {
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i6);
                    }
                    int i8 = i5 + 1;
                    if (i8 != str.length()) {
                        char cCharAt3 = str.charAt(i8);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i6] = (byte) ((codePoint >>> 18) | n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER);
                            bArr[i6 + 1] = (byte) (((codePoint >>> 12) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                            int i9 = i6 + 3;
                            bArr[i6 + 2] = (byte) (((codePoint >>> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                            i6 += 4;
                            bArr[i9] = (byte) ((codePoint & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                            i5 = i8;
                        } else {
                            i5 = i8;
                        }
                    }
                    StringBuilder sb = new StringBuilder("Unpaired surrogate at index ");
                    sb.append(i5 - 1);
                    throw new IllegalArgumentException(sb.toString());
                }
                bArr[i6] = (byte) ((cCharAt2 >>> '\f') | n36.REGISTER_WITH_USERNAME_PASSWORD_ATTEMPT_FIELD_NUMBER);
                int i10 = i6 + 2;
                bArr[i6 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                i6 += 3;
                bArr[i10] = (byte) ((cCharAt2 & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            }
            i5++;
        }
        return i6;
    }

    public static int e(int i, long j) {
        return h(j) + n(i);
    }

    public static int f(int i, dx2 dx2Var) {
        int iN = n(i);
        int iA = dx2Var.a();
        dx2Var.a = iA;
        return a(iA) + iA + iN;
    }

    public static int g(int i, String str) {
        int iN = n(i);
        int i2 = i(str);
        return a(i2) + i2 + iN;
    }

    public static int h(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int i(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i2 < length2) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i += (127 - cCharAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i2) < 65536) {
                                throw new IllegalArgumentException(ue5.a(i2, "Unpaired surrogate at index "));
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
                break;
            }
            i3 += (127 - cCharAt) >>> 31;
            i2++;
        }
        if (i3 >= length) {
            return i3;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i3) + 4294967296L));
    }

    public static int j(byte[] bArr, int i) {
        return a(bArr.length) + bArr.length + n(i);
    }

    public static void l(String str, ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (byteBuffer.hasArray()) {
            try {
                byteBuffer.position(d(byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), str, byteBuffer.array()) - byteBuffer.arrayOffset());
                return;
            } catch (ArrayIndexOutOfBoundsException e) {
                BufferOverflowException bufferOverflowException = new BufferOverflowException();
                bufferOverflowException.initCause(e);
                throw bufferOverflowException;
            }
        }
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                byteBuffer.put((byte) cCharAt);
            } else if (cCharAt < 2048) {
                byteBuffer.put((byte) ((cCharAt >>> 6) | 960));
                byteBuffer.put((byte) ((cCharAt & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
            } else {
                if (cCharAt >= 55296 && 57343 >= cCharAt) {
                    int i2 = i + 1;
                    if (i2 != str.length()) {
                        char cCharAt2 = str.charAt(i2);
                        if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                            int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                            byteBuffer.put((byte) ((codePoint >>> 18) | n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER));
                            byteBuffer.put((byte) (((codePoint >>> 12) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                            byteBuffer.put((byte) (((codePoint >>> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                            byteBuffer.put((byte) ((codePoint & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                            i = i2;
                        } else {
                            i = i2;
                        }
                    }
                    StringBuilder sb = new StringBuilder("Unpaired surrogate at index ");
                    sb.append(i - 1);
                    throw new IllegalArgumentException(sb.toString());
                }
                byteBuffer.put((byte) ((cCharAt >>> '\f') | n36.REGISTER_WITH_USERNAME_PASSWORD_ATTEMPT_FIELD_NUMBER));
                byteBuffer.put((byte) (((cCharAt >>> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                byteBuffer.put((byte) ((cCharAt & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
            }
            i++;
        }
    }

    public static int n(int i) {
        return a(i << 3);
    }

    public static int o(int i, int i2) {
        return a(i2) + n(i);
    }

    public static int p(int i, long j) {
        return h(j) + n(i);
    }

    public static long q(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int v(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public final void A(int i, int i2) {
        w(i, 0);
        F(i2);
    }

    public final void B(int i, long j) throws qo4 {
        w(i, 0);
        C(j);
    }

    public final void C(long j) throws qo4 {
        while (((-128) & j) != 0) {
            D((((int) j) & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            j >>>= 7;
        }
        D((int) j);
    }

    public final void D(int i) throws qo4 {
        byte b = (byte) i;
        if (!this.a.hasRemaining()) {
            throw new qo4(this.a.position(), this.a.limit());
        }
        this.a.put(b);
    }

    public final void E(int i) throws qo4 {
        if (this.a.remaining() < 4) {
            throw new qo4(this.a.position(), this.a.limit());
        }
        this.a.putInt(i);
    }

    public final void F(int i) {
        while ((i & (-128)) != 0) {
            D((i & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            i >>>= 7;
        }
        D(i);
    }

    public final void k(int i, boolean z) throws qo4 {
        w(i, 0);
        D(z ? 1 : 0);
    }

    public final void m(byte[] bArr) {
        int length = bArr.length;
        if (this.a.remaining() < length) {
            throw new qo4(this.a.position(), this.a.limit());
        }
        this.a.put(bArr, 0, length);
    }

    public final void r(int i, int i2, Object obj) throws IOException {
        switch (i2) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                w(i, 1);
                y(Double.doubleToLongBits(dDoubleValue));
                return;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                w(i, 5);
                E(Float.floatToIntBits(fFloatValue));
                return;
            case 3:
                x(i, ((Long) obj).longValue());
                return;
            case 4:
                B(i, ((Long) obj).longValue());
                return;
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                w(i, 0);
                z(iIntValue);
                return;
            case 6:
                long jLongValue = ((Long) obj).longValue();
                w(i, 1);
                y(jLongValue);
                return;
            case 7:
                int iIntValue2 = ((Integer) obj).intValue();
                w(i, 5);
                E(iIntValue2);
                return;
            case 8:
                k(i, ((Boolean) obj).booleanValue());
                return;
            case 9:
                w(i, 2);
                t((String) obj);
                return;
            case 10:
                w(i, 3);
                ((dx2) obj).c(this);
                w(i, 4);
                return;
            case 11:
                s(i, (dx2) obj);
                return;
            case 12:
                u((byte[]) obj, i);
                return;
            case 13:
                A(i, ((Integer) obj).intValue());
                return;
            case 14:
                int iIntValue3 = ((Integer) obj).intValue();
                w(i, 0);
                F(iIntValue3);
                return;
            case 15:
                int iIntValue4 = ((Integer) obj).intValue();
                w(i, 5);
                E(iIntValue4);
                return;
            case 16:
                long jLongValue2 = ((Long) obj).longValue();
                w(i, 1);
                y(jLongValue2);
                return;
            case 17:
                int iIntValue5 = ((Integer) obj).intValue();
                w(i, 0);
                F(v(iIntValue5));
                return;
            case 18:
                long jLongValue3 = ((Long) obj).longValue();
                w(i, 0);
                C(q(jLongValue3));
                return;
            default:
                throw new IOException(ue5.a(i2, "Unknown type: "));
        }
    }

    public final void s(int i, dx2 dx2Var) {
        w(i, 2);
        if (dx2Var.a < 0) {
            dx2Var.a = dx2Var.a();
        }
        F(dx2Var.a);
        dx2Var.c(this);
    }

    public final void t(String str) throws qo4 {
        try {
            int iA = a(str.length());
            if (iA != a(str.length() * 3)) {
                F(i(str));
                l(str, this.a);
                return;
            }
            int iPosition = this.a.position();
            if (this.a.remaining() < iA) {
                throw new qo4(iPosition + iA, this.a.limit());
            }
            this.a.position(iPosition + iA);
            l(str, this.a);
            int iPosition2 = this.a.position();
            this.a.position(iPosition);
            F((iPosition2 - iPosition) - iA);
            this.a.position(iPosition2);
        } catch (BufferOverflowException e) {
            qo4 qo4Var = new qo4(this.a.position(), this.a.limit());
            qo4Var.initCause(e);
            throw qo4Var;
        }
    }

    public final void u(byte[] bArr, int i) {
        w(i, 2);
        F(bArr.length);
        m(bArr);
    }

    public final void w(int i, int i2) {
        F((i << 3) | i2);
    }

    public final void x(int i, long j) throws qo4 {
        w(i, 0);
        C(j);
    }

    public final void y(long j) throws qo4 {
        if (this.a.remaining() < 8) {
            throw new qo4(this.a.position(), this.a.limit());
        }
        this.a.putLong(j);
    }

    public final void z(int i) throws qo4 {
        if (i >= 0) {
            F(i);
        } else {
            C(i);
        }
    }
}
