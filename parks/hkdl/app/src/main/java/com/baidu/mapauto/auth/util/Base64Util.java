package com.baidu.mapauto.auth.util;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class Base64Util {
    private static final byte[] MAP = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    private Base64Util() {
    }

    public static byte[] decode(byte[] bArr) {
        return decode(bArr, bArr.length);
    }

    public static String encode(byte[] bArr, String str) throws UnsupportedEncodingException {
        int length = (bArr.length * 4) / 3;
        byte[] bArr2 = new byte[(length / 76) + 3 + length];
        int length2 = bArr.length - (bArr.length % 3);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length2; i3 += 3) {
            byte[] bArr3 = MAP;
            bArr2[i] = bArr3[(bArr[i3] & 255) >> 2];
            int i4 = i3 + 1;
            bArr2[i + 1] = bArr3[((bArr[i3] & 3) << 4) | ((bArr[i4] & 255) >> 4)];
            int i5 = i3 + 2;
            bArr2[i + 2] = bArr3[((bArr[i4] & 15) << 2) | ((bArr[i5] & 255) >> 6)];
            int i10 = i + 4;
            bArr2[i + 3] = bArr3[bArr[i5] & 63];
            if ((i10 - i2) % 76 != 0 || i10 == 0) {
                i = i10;
            } else {
                i += 5;
                bArr2[i10] = 10;
                i2++;
            }
        }
        int length3 = bArr.length % 3;
        if (length3 == 1) {
            byte[] bArr4 = MAP;
            bArr2[i] = bArr4[(bArr[length2] & 255) >> 2];
            bArr2[i + 1] = bArr4[(bArr[length2] & 3) << 4];
            int i11 = i + 3;
            bArr2[i + 2] = 61;
            i += 4;
            bArr2[i11] = 61;
        } else if (length3 == 2) {
            byte[] bArr5 = MAP;
            bArr2[i] = bArr5[(bArr[length2] & 255) >> 2];
            int i12 = (bArr[length2] & 3) << 4;
            int i13 = length2 + 1;
            bArr2[i + 1] = bArr5[((bArr[i13] & 255) >> 4) | i12];
            int i14 = i + 3;
            bArr2[i + 2] = bArr5[(bArr[i13] & 15) << 2];
            i += 4;
            bArr2[i14] = 61;
        }
        return new String(bArr2, 0, i, str);
    }

    public static String encodeWithoutLineFeed(byte[] bArr, String str) throws UnsupportedEncodingException {
        int length = (bArr.length * 4) / 3;
        byte[] bArr2 = new byte[(length / 76) + 3 + length];
        int length2 = bArr.length - (bArr.length % 3);
        int i = 0;
        for (int i2 = 0; i2 < length2; i2 += 3) {
            byte[] bArr3 = MAP;
            bArr2[i] = bArr3[(bArr[i2] & 255) >> 2];
            int i3 = i2 + 1;
            bArr2[i + 1] = bArr3[((bArr[i2] & 3) << 4) | ((bArr[i3] & 255) >> 4)];
            int i4 = i + 3;
            int i5 = i2 + 2;
            bArr2[i + 2] = bArr3[((bArr[i3] & 15) << 2) | ((bArr[i5] & 255) >> 6)];
            i += 4;
            bArr2[i4] = bArr3[bArr[i5] & 63];
        }
        int length3 = bArr.length % 3;
        if (length3 == 1) {
            byte[] bArr4 = MAP;
            bArr2[i] = bArr4[(bArr[length2] & 255) >> 2];
            bArr2[i + 1] = bArr4[(bArr[length2] & 3) << 4];
            int i10 = i + 3;
            bArr2[i + 2] = 61;
            i += 4;
            bArr2[i10] = 61;
        } else if (length3 == 2) {
            byte[] bArr5 = MAP;
            bArr2[i] = bArr5[(bArr[length2] & 255) >> 2];
            int i11 = (bArr[length2] & 3) << 4;
            int i12 = length2 + 1;
            bArr2[i + 1] = bArr5[((bArr[i12] & 255) >> 4) | i11];
            int i13 = i + 3;
            bArr2[i + 2] = bArr5[(bArr[i12] & 15) << 2];
            i += 4;
            bArr2[i13] = 61;
        }
        return new String(bArr2, 0, i, str);
    }

    public static byte[] decode(byte[] bArr, int i) {
        byte b;
        int i2;
        int i3 = (i / 4) * 3;
        if (i3 == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i3];
        int i4 = i;
        int i5 = 0;
        while (true) {
            byte b2 = bArr[i4 - 1];
            b = 10;
            if (b2 != 10 && b2 != 13 && b2 != 32 && b2 != 9) {
                if (b2 != 61) {
                    break;
                }
                i5++;
            }
            i4--;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 < i4) {
            byte b3 = bArr[i10];
            if (b3 != b && b3 != 13 && b3 != 32 && b3 != 9) {
                if (b3 >= 65 && b3 <= 90) {
                    i2 = b3 - 65;
                } else if (b3 >= 97 && b3 <= 122) {
                    i2 = b3 - 71;
                } else if (b3 >= 48 && b3 <= 57) {
                    i2 = b3 + 4;
                } else if (b3 == 43) {
                    i2 = 62;
                } else {
                    if (b3 != 47) {
                        return null;
                    }
                    i2 = 63;
                }
                i12 = ((byte) i2) | (i12 << 6);
                if (i13 % 4 == 3) {
                    bArr2[i11] = (byte) ((16711680 & i12) >> 16);
                    int i14 = i11 + 2;
                    bArr2[i11 + 1] = (byte) ((65280 & i12) >> 8);
                    i11 += 3;
                    bArr2[i14] = (byte) (i12 & 255);
                }
                i13++;
            }
            i10++;
            b = 10;
        }
        if (i5 > 0) {
            int i15 = i12 << (i5 * 6);
            int i16 = i11 + 1;
            bArr2[i11] = (byte) ((i15 & 16711680) >> 16);
            if (i5 == 1) {
                i11 += 2;
                bArr2[i16] = (byte) ((i15 & 65280) >> 8);
            } else {
                i11 = i16;
            }
        }
        byte[] bArr3 = new byte[i11];
        System.arraycopy(bArr2, 0, bArr3, 0, i11);
        return bArr3;
    }
}
