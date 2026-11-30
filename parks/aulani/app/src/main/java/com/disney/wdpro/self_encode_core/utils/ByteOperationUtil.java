package com.disney.wdpro.self_encode_core.utils;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ByteOperationUtil {
    private static final int EIGHT_BITS = 8;
    private static final int SIXTEEN_DATA_BYTES = 16;

    public static String toHexString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            stringBuffer.append(cArr[(bArr[i] & 240) >> 4]);
            stringBuffer.append(cArr[bArr[i] & 15]);
        }
        return stringBuffer.toString();
    }

    public static byte[] hexStringToByteArray(String str) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException(NewRelicUtils.NULL_STRING);
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int iDigit = Character.digit(str.charAt(i2), 16);
            int iDigit2 = Character.digit(str.charAt(i2 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                throw new IllegalArgumentException("Invalid character.");
            }
            bArr[i] = (byte) ((iDigit << 4) + iDigit2);
        }
        return bArr;
    }

    public static byte[] concatBytes(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    private static int getBit(byte[] bArr, int i) {
        return (bArr[i / 8] >> (8 - ((i % 8) + 1))) & 1;
    }

    private static void setBit(byte[] bArr, int i, int i2) {
        int i3 = i / 8;
        int i4 = i % 8;
        bArr[i3] = (byte) ((i2 << (8 - (i4 + 1))) | ((byte) (bArr[i3] & (65407 >> i4) & ApduCommand.APDU_DATA_MAX_LENGTH)));
    }

    public static byte[] rotateLeft(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[((i - 1) / 8) + 1];
        for (int i3 = 0; i3 < i; i3++) {
            setBit(bArr2, i3, getBit(bArr, (i3 + i2) % i));
        }
        return bArr2;
    }

    public static byte[] rotateLeft16Bytes(byte[] bArr) {
        return rotateLeft(bArr, 128, 8);
    }
}
