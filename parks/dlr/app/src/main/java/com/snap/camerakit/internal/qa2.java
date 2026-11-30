package com.snap.camerakit.internal;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qa2 extends lg1 {
    public static int d(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            lg1 lg1Var = pk2.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return pk2.a(i, ca2.c.l(bArr, ca2.f + j));
        }
        if (i2 != 2) {
            throw new AssertionError();
        }
        zz1 zz1Var = ca2.c;
        long j2 = ca2.f;
        return pk2.b(i, zz1Var.l(bArr, j2 + j), zz1Var.l(bArr, j + 1 + j2));
    }

    @Override // com.snap.camerakit.internal.lg1
    public final int a(int i, int i2, String str, byte[] bArr) {
        long j;
        char c;
        long j2;
        long j3;
        int i3;
        char c2;
        char cCharAt;
        String str2 = str;
        long j4 = i;
        long j5 = ((long) i2) + j4;
        int length = str2.length();
        if (length > i2 || bArr.length - i2 < i) {
            throw new ArrayIndexOutOfBoundsException("Failed writing " + str2.charAt(length - 1) + " at index " + (i + i2));
        }
        int i4 = 0;
        while (true) {
            j = 1;
            c = 128;
            if (i4 >= length || (cCharAt = str2.charAt(i4)) >= 128) {
                break;
            }
            ca2.c.d(bArr, ca2.f + j4, (byte) cCharAt);
            i4++;
            j4 = 1 + j4;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char cCharAt2 = str2.charAt(i4);
            if (cCharAt2 >= c || j4 >= j5) {
                j2 = j;
                if (cCharAt2 < 2048 && j4 <= j5 - 2) {
                    long j6 = j4 + j2;
                    zz1 zz1Var = ca2.c;
                    long j7 = ca2.f;
                    zz1Var.d(bArr, j7 + j4, (byte) ((cCharAt2 >>> 6) | 960));
                    j4 += 2;
                    zz1Var.d(bArr, j7 + j6, (byte) ((cCharAt2 & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                    j5 = j5;
                    c2 = 128;
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j4 > j5 - 3) {
                        j5 = j5;
                        if (j4 > j5 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt2, str.charAt(i3)))) {
                                throw new o02(i4, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j4);
                        }
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            str = str;
                            char cCharAt3 = str.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                byte b = (byte) ((codePoint >>> 18) | n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER);
                                zz1 zz1Var2 = ca2.c;
                                long j8 = ca2.f;
                                zz1Var2.d(bArr, j8 + j4, b);
                                c2 = 128;
                                zz1Var2.d(bArr, j8 + j4 + j2, (byte) (((codePoint >>> 12) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                                long j9 = j4 + 3;
                                zz1Var2.d(bArr, j8 + j4 + 2, (byte) (((codePoint >>> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                                j4 += 4;
                                zz1Var2.d(bArr, j8 + j9, (byte) ((codePoint & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new o02(i4 - 1, length);
                    }
                    byte b2 = (byte) ((cCharAt2 >>> '\f') | n36.REGISTER_WITH_USERNAME_PASSWORD_ATTEMPT_FIELD_NUMBER);
                    zz1 zz1Var3 = ca2.c;
                    long j10 = ca2.f;
                    zz1Var3.d(bArr, j10 + j4, b2);
                    zz1Var3.d(bArr, j10 + j4 + j2, (byte) (((cCharAt2 >>> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                    zz1Var3.d(bArr, j10 + j4 + 2, (byte) ((cCharAt2 & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
                    j3 = j4 + 3;
                }
                i4++;
                str2 = str;
                c = c2;
                j5 = j5;
                j = j2;
            } else {
                j3 = j4 + j;
                j2 = j;
                ca2.c.d(bArr, ca2.f + j4, (byte) cCharAt2);
            }
            j4 = j3;
            c2 = 128;
            i4++;
            str2 = str;
            c = c2;
            j5 = j5;
            j = j2;
        }
        return (int) j4;
    }

    @Override // com.snap.camerakit.internal.lg1
    public final String b(byte[] bArr, int i, int i2) throws hr1 {
        Charset charset = bh5.a;
        String str = new String(bArr, i, i2, charset);
        if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
            throw new hr1("Protocol message had invalid UTF-8.");
        }
        return str;
    }

    @Override // com.snap.camerakit.internal.lg1
    public final int c(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        if ((i | i2 | (bArr.length - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        long j2 = i;
        int i4 = (int) (((long) i2) - j2);
        byte b = 0;
        long j3 = 1;
        if (i4 >= 16) {
            int i5 = 8 - (((int) j2) & 7);
            long j4 = j2;
            i3 = 0;
            while (true) {
                if (i3 >= i5) {
                    while (true) {
                        int i6 = i3 + 8;
                        if (i6 > i4) {
                            break;
                        }
                        if ((ca2.c.r(bArr, ca2.f + j4) & (-9187201950435737472L)) != 0) {
                            break;
                        }
                        j4 += 8;
                        i3 = i6;
                    }
                    while (true) {
                        if (i3 >= i4) {
                            i3 = i4;
                            break;
                        }
                        long j5 = j4 + 1;
                        if (ca2.c.l(bArr, ca2.f + j4) < 0) {
                            break;
                        }
                        i3++;
                        j4 = j5;
                    }
                } else {
                    long j6 = j4 + 1;
                    if (ca2.c.l(bArr, ca2.f + j4) < 0) {
                        break;
                    }
                    i3++;
                    j4 = j6;
                }
            }
        } else {
            i3 = 0;
        }
        int i7 = i4 - i3;
        long j7 = j2 + ((long) i3);
        while (true) {
            byte bL = b;
            while (i7 > 0) {
                long j8 = j7 + j3;
                bL = ca2.c.l(bArr, ca2.f + j7);
                if (bL < 0) {
                    j7 = j8;
                    break;
                }
                i7--;
                j7 = j8;
            }
            if (i7 == 0) {
                return b;
            }
            int i8 = i7 - 1;
            if (bL >= -32) {
                if (bL >= -16) {
                    j = j3;
                    if (i8 < 3) {
                        return d(j7, bArr, bL, i8);
                    }
                    i7 -= 4;
                    long j9 = j7 + j;
                    zz1 zz1Var = ca2.c;
                    long j10 = ca2.f;
                    byte bL2 = zz1Var.l(bArr, j10 + j7);
                    if (bL2 > -65) {
                        return -1;
                    }
                    if ((((bL2 + 112) + (bL << 28)) >> 30) != 0) {
                        return -1;
                    }
                    long j11 = 2 + j7;
                    if (zz1Var.l(bArr, j9 + j10) > -65) {
                        return -1;
                    }
                    j7 += 3;
                    if (zz1Var.l(bArr, j10 + j11) > -65) {
                        return -1;
                    }
                } else {
                    if (i8 < 2) {
                        return d(j7, bArr, bL, i8);
                    }
                    i7 -= 3;
                    long j12 = j7 + j3;
                    zz1 zz1Var2 = ca2.c;
                    long j13 = ca2.f;
                    j = j3;
                    byte bL3 = zz1Var2.l(bArr, j13 + j7);
                    if (bL3 > -65) {
                        return -1;
                    }
                    if (bL == -32 && bL3 < -96) {
                        return -1;
                    }
                    if (bL == -19 && bL3 >= -96) {
                        return -1;
                    }
                    j7 += 2;
                    if (zz1Var2.l(bArr, j13 + j12) > -65) {
                        return -1;
                    }
                }
                j3 = j;
                b = 0;
            } else {
                if (i8 == 0) {
                    return bL;
                }
                i7 -= 2;
                if (bL < -62) {
                    return -1;
                }
                long j14 = j7 + j3;
                if (ca2.c.l(bArr, ca2.f + j7) > -65) {
                    return -1;
                }
                j7 = j14;
            }
        }
    }
}
