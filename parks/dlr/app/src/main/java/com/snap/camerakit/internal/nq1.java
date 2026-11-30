package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nq1 extends lg1 {
    @Override // com.snap.camerakit.internal.lg1
    public final int a(int i, int i2, String str, byte[] bArr) {
        int i3;
        int i4;
        char cCharAt;
        int length = str.length();
        int i5 = i2 + i;
        int i6 = 0;
        while (i6 < length && (i4 = i6 + i) < i5 && (cCharAt = str.charAt(i6)) < 128) {
            bArr[i4] = (byte) cCharAt;
            i6++;
        }
        if (i6 == length) {
            return i + length;
        }
        int i7 = i + i6;
        while (i6 < length) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 < 128 && i7 < i5) {
                bArr[i7] = (byte) cCharAt2;
                i7++;
            } else if (cCharAt2 < 2048 && i7 <= i5 - 2) {
                int i8 = i7 + 1;
                bArr[i7] = (byte) ((cCharAt2 >>> 6) | 960);
                i7 += 2;
                bArr[i8] = (byte) ((cCharAt2 & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i7 > i5 - 3) {
                    if (i7 > i5 - 4) {
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i6 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i3)))) {
                            throw new o02(i6, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i7);
                    }
                    int i9 = i6 + 1;
                    if (i9 != str.length()) {
                        char cCharAt3 = str.charAt(i9);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i7] = (byte) ((codePoint >>> 18) | n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER);
                            bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                            int i10 = i7 + 3;
                            bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                            i7 += 4;
                            bArr[i10] = (byte) ((codePoint & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                            i6 = i9;
                        } else {
                            i6 = i9;
                        }
                    }
                    throw new o02(i6 - 1, length);
                }
                bArr[i7] = (byte) ((cCharAt2 >>> '\f') | n36.REGISTER_WITH_USERNAME_PASSWORD_ATTEMPT_FIELD_NUMBER);
                int i11 = i7 + 2;
                bArr[i7 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                i7 += 3;
                bArr[i11] = (byte) ((cCharAt2 & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            }
            i6++;
        }
        return i7;
    }

    @Override // com.snap.camerakit.internal.lg1
    public final String b(byte[] bArr, int i, int i2) throws hr1 {
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte b = bArr[i];
            if (b < 0) {
                break;
            }
            i++;
            cArr[i4] = (char) b;
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                cArr[i4] = (char) b2;
                i4++;
                i = i5;
                while (i < i3) {
                    byte b3 = bArr[i];
                    if (b3 < 0) {
                        break;
                    }
                    i++;
                    cArr[i4] = (char) b3;
                    i4++;
                }
            } else if (b2 < -32) {
                if (i5 >= i3) {
                    throw new hr1("Protocol message had invalid UTF-8.");
                }
                i += 2;
                byte b4 = bArr[i5];
                int i6 = i4 + 1;
                if (b2 < -62 || m61.a(b4)) {
                    throw new hr1("Protocol message had invalid UTF-8.");
                }
                cArr[i4] = (char) ((b4 & 63) | ((b2 & 31) << 6));
                i4 = i6;
            } else {
                if (b2 >= -16) {
                    if (i5 >= i3 - 2) {
                        throw new hr1("Protocol message had invalid UTF-8.");
                    }
                    byte b5 = bArr[i5];
                    int i7 = i + 3;
                    byte b6 = bArr[i + 2];
                    i += 4;
                    byte b7 = bArr[i7];
                    int i8 = i4 + 1;
                    if (!m61.a(b5)) {
                        if ((((b5 + 112) + (b2 << 28)) >> 30) == 0 && !m61.a(b6) && !m61.a(b7)) {
                            int i9 = ((b5 & 63) << 12) | ((b2 & 7) << 18) | ((b6 & 63) << 6) | (b7 & 63);
                            cArr[i4] = (char) ((i9 >>> 10) + 55232);
                            cArr[i8] = (char) ((i9 & 1023) + 56320);
                            i4 += 2;
                        }
                    }
                    throw new hr1("Protocol message had invalid UTF-8.");
                }
                if (i5 >= i3 - 1) {
                    throw new hr1("Protocol message had invalid UTF-8.");
                }
                int i10 = i + 2;
                byte b8 = bArr[i5];
                i += 3;
                byte b9 = bArr[i10];
                int i11 = i4 + 1;
                if (m61.a(b8) || ((b2 == -32 && b8 < -96) || ((b2 == -19 && b8 >= -96) || m61.a(b9)))) {
                    throw new hr1("Protocol message had invalid UTF-8.");
                }
                cArr[i4] = (char) (((b8 & 63) << 6) | ((b2 & 15) << 12) | (b9 & 63));
                i4 = i11;
            }
        }
        return new String(cArr, 0, i4);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0098 A[RETURN] */
    @Override // com.snap.camerakit.internal.lg1
    public final int c(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return 0;
        }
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
                if (b < -16) {
                    if (i3 >= i2 - 1) {
                        int i4 = i2 - i3;
                        if (i4 == 0) {
                            if (b > -12) {
                                return -1;
                            }
                            return b;
                        }
                        if (i4 == 1) {
                            return pk2.a(b, bArr[i3]);
                        }
                        if (i4 == 2) {
                            return pk2.b(b, bArr[i3], bArr[i + 2]);
                        }
                        throw new AssertionError();
                    }
                    int i5 = i + 2;
                    byte b2 = bArr[i3];
                    if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                        i += 3;
                        if (bArr[i5] > -65) {
                        }
                    }
                    return -1;
                }
                if (i3 >= i2 - 2) {
                    int i6 = i2 - i3;
                    if (i6 == 0) {
                        if (b > -12) {
                            return -1;
                        }
                        return b;
                    }
                    if (i6 == 1) {
                        return pk2.a(b, bArr[i3]);
                    }
                    if (i6 == 2) {
                        return pk2.b(b, bArr[i3], bArr[i + 2]);
                    }
                    throw new AssertionError();
                }
                int i7 = i + 2;
                byte b3 = bArr[i3];
                if (b3 <= -65) {
                    if ((((b3 + 112) + (b << 28)) >> 30) == 0) {
                        int i8 = i + 3;
                        if (bArr[i7] <= -65) {
                            i += 4;
                            if (bArr[i8] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i = i3;
        }
        return 0;
    }
}
