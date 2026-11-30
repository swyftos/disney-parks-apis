package com.disney.wdpro.self_encode_core.utils;

import android.util.Log;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PICCOperationsUtil {
    public static final byte[] RAND_A_BYTES_DEFAULT = {94, -6, -5, -98, -116, -21, -80, -50, -1, 122, 63, 83, -22, -83, -20, -71};
    private static final String TAG = "PICCOperationsUtil";

    public static String computedRndAndB(String str, String str2) throws Exception {
        byte[] bArrHexStringToByteArray = ByteOperationUtil.hexStringToByteArray(str);
        byte[] bArrHexStringToByteArray2 = ByteOperationUtil.hexStringToByteArray(str2);
        byte[] bArrSymmetricAESEncrypt = new AESEncryptionAndDecryption().symmetricAESEncrypt(ByteOperationUtil.concatBytes(RAND_A_BYTES_DEFAULT, ByteOperationUtil.rotateLeft16Bytes(new AESEncryptionAndDecryption().symmetricDecryptForAES(bArrHexStringToByteArray2, null, bArrHexStringToByteArray))), bArrHexStringToByteArray2, bArrHexStringToByteArray);
        String upperCase = ByteOperationUtil.toHexString(bArrSymmetricAESEncrypt).toUpperCase();
        Log.d(TAG, "ACTUAL SOP  -->  " + bytesToHex(bArrSymmetricAESEncrypt).toUpperCase() + "  VJ   " + ByteOperationUtil.toHexString(bArrSymmetricAESEncrypt).toUpperCase());
        return upperCase;
    }

    public static byte[] getSessionKey(byte[] bArr, byte[] bArr2) {
        return new byte[]{bArr[0], bArr[1], bArr[2], bArr[3], bArr2[0], bArr2[1], bArr2[2], bArr2[3], bArr[12], bArr[13], bArr[14], bArr[15], bArr2[12], bArr2[13], bArr2[14], bArr2[15]};
    }

    public static String bytesToHex(byte[] bArr) {
        return EncodingUtils.INSTANCE.byteArrayToHexString(bArr);
    }

    public static byte[] hexStringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public static byte[] concatBytes(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }
}
