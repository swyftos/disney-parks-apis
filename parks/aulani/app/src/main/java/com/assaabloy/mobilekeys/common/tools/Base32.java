package com.assaabloy.mobilekeys.common.tools;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.id.android.tracker.CircularEventTrackingQueue;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Base32 {
    private static final String base32Chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";
    private static final int[] base32Lookup = {ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, 26, 27, 28, 29, 30, 31, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH};

    public static byte[] decode(String str) {
        int i;
        int length = (str.length() * 5) / 8;
        byte[] bArr = new byte[length];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            int iCharAt = str.charAt(i4) - '0';
            if (iCharAt >= 0) {
                int[] iArr = base32Lookup;
                if (iCharAt < iArr.length && (i = iArr[iCharAt]) != 255) {
                    if (i2 <= 3) {
                        i2 = (i2 + 5) % 8;
                        if (i2 == 0) {
                            bArr[i3] = (byte) (i | bArr[i3]);
                            i3++;
                            if (i3 >= length) {
                                break;
                            }
                        } else {
                            bArr[i3] = (byte) ((i << (8 - i2)) | bArr[i3]);
                        }
                    } else {
                        i2 = (i2 + 5) % 8;
                        bArr[i3] = (byte) (bArr[i3] | (i >>> i2));
                        i3++;
                        if (i3 >= length) {
                            break;
                        }
                        bArr[i3] = (byte) ((i << (8 - i2)) | bArr[i3]);
                    }
                }
            }
        }
        return bArr;
    }

    public static String encode(byte[] bArr) {
        int i;
        String str;
        int i2;
        int i3;
        int length = bArr.length;
        if (length == 1) {
            i = 6;
        } else if (length == 2) {
            i = 4;
        } else if (length != 3) {
            i = length != 4 ? 0 : 1;
        } else {
            i = 3;
        }
        StringBuffer stringBuffer = new StringBuffer((((bArr.length + 7) * 8) / 5) + i);
        int i4 = 0;
        int i5 = 0;
        while (i4 < bArr.length) {
            int i6 = bArr[i4];
            if (i6 < 0) {
                i6 += CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS;
            }
            if (i5 > 3) {
                i4++;
                if (i4 < bArr.length) {
                    i3 = bArr[i4];
                    if (i3 < 0) {
                        i3 += CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS;
                    }
                } else {
                    i3 = 0;
                }
                int i7 = i6 & (ApduCommand.APDU_DATA_MAX_LENGTH >> i5);
                i5 = (i5 + 5) % 8;
                i2 = (i7 << i5) | (i3 >> (8 - i5));
            } else {
                int i8 = i5 + 5;
                i2 = (i6 >> (8 - i8)) & 31;
                i5 = i8 % 8;
                if (i5 == 0) {
                    i4++;
                }
            }
            stringBuffer.append(base32Chars.charAt(i2));
        }
        int length2 = bArr.length;
        if (length2 == 1) {
            str = "======";
        } else if (length2 == 2) {
            str = "====";
        } else {
            if (length2 != 3) {
                if (length2 == 4) {
                    str = "=";
                }
                return stringBuffer.toString();
            }
            str = "===";
        }
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
