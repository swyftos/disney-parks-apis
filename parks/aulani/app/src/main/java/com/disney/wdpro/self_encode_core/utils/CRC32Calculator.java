package com.disney.wdpro.self_encode_core.utils;

import com.assaabloy.seos.access.apdu.ApduCommand;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class CRC32Calculator {
    private static final String ZERO_NIBBLE = "0";

    public static byte[] determineCRC32(byte[] bArr) {
        int i = -1;
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = (b ^ i) & ApduCommand.APDU_DATA_MAX_LENGTH;
            for (int i4 = 0; i4 < 8; i4++) {
                i3 = (i3 & 1) == 1 ? (i3 >>> 1) ^ (-306674912) : i3 >>> 1;
            }
            i = (i >>> 8) ^ i3;
        }
        String hexString = Integer.toHexString(i);
        if (hexString == null || hexString.length() <= 0) {
            return null;
        }
        if (hexString.length() % 2 != 0) {
            StringBuilder sb = new StringBuilder(hexString.length() + "0".length());
            sb.append("0").append(hexString.trim());
            hexString = sb.toString().trim();
        }
        byte[] bArrHexStringToByteArray = ByteOperationUtil.hexStringToByteArray(hexString);
        byte[] bArr2 = new byte[bArrHexStringToByteArray.length];
        int length = bArrHexStringToByteArray.length - 1;
        while (length >= 0) {
            bArr2[i2] = bArrHexStringToByteArray[length];
            length--;
            i2++;
        }
        return bArr2;
    }
}
