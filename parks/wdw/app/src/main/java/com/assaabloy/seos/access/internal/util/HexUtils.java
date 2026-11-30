package com.assaabloy.seos.access.internal.util;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes13.dex */
public final class HexUtils {
    private static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private static final byte[][] EMPTY_ARRAY_OF_BYTE_ARRAYS = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 0, 0);
    private static final String[] EMPTY_STRING_ARRAY = new String[0];

    private HexUtils() {
    }

    private static String deleteWhitespace(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (!Character.isWhitespace(str.charAt(i2))) {
                cArr[i] = str.charAt(i2);
                i++;
            }
        }
        return i == length ? str : new String(cArr, 0, i);
    }

    public static byte[] toBytes(String str) {
        if (str == null || str.isEmpty()) {
            return ArrayUtils.copy(EMPTY_BYTE_ARRAY);
        }
        char[] charArray = deleteWhitespace(str).toCharArray();
        int length = charArray.length;
        if ((length & 1) != 0) {
            throw new IllegalArgumentException("Odd number of characters.");
        }
        byte[] bArr = new byte[length >> 1];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            int digit = (toDigit(charArray[i], i) << 4) | toDigit(charArray[i3], i3);
            i += 2;
            bArr[i2] = (byte) digit;
            i2++;
        }
        return bArr;
    }

    private static int toDigit(char c, int i) {
        int iDigit = Character.digit(c, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        StringBuilder sb = new StringBuilder("Illegal hexadecimal character ");
        sb.append(c);
        sb.append(" at index ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static String toHex(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = DIGITS;
            cArr[i] = cArr2[(b & 240) >>> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static String toHex(byte b) {
        return toHex(new byte[]{b});
    }

    public static String[] toHex(byte[][] bArr) {
        if (bArr != null && bArr.length != 0) {
            String[] strArr = new String[bArr.length];
            for (int i = 0; i < bArr.length; i++) {
                strArr[i] = toHex(bArr[i]);
            }
            return strArr;
        }
        return EMPTY_STRING_ARRAY;
    }

    public static byte[][] toBytes(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            byte[][] bArr = new byte[strArr.length][];
            for (int i = 0; i < strArr.length; i++) {
                bArr[i] = toBytes(strArr[i]);
            }
            return bArr;
        }
        return ArrayUtils.copy(EMPTY_ARRAY_OF_BYTE_ARRAYS);
    }
}
