package com.disney.wdpro.httpclient;

import com.google.common.primitives.UnsignedBytes;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class CodeVerifyUtil {
    private static final char[] ALLOWED_CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._~".toCharArray();
    private static final SecureRandom secureRandom = new SecureRandom();

    public static String bytesToHexString(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & UnsignedBytes.MAX_VALUE);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String getHashVerifierString(String str) {
        return bytesToHexString(hash(str));
    }

    public static String getRandomString(int i, int i2) {
        int iNextInt = secureRandom.nextInt((i2 - i) + 1) + i;
        char[] cArr = new char[iNextInt];
        for (int i3 = 0; i3 < iNextInt; i3++) {
            SecureRandom secureRandom2 = secureRandom;
            char[] cArr2 = ALLOWED_CHARACTERS;
            cArr[i3] = cArr2[secureRandom2.nextInt(cArr2.length)];
        }
        return new String(cArr);
    }

    public static String getVerifierString(String str, String str2, long j) {
        return "path=" + str + "&codeVerifier=" + str2 + "&timestamp=" + j;
    }

    public static byte[] hash(String str) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(str.getBytes());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
}
