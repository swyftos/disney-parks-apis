package com.apptentive.android.sdk.util;

import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public final class StringUtils {
    public static String format(String str, Object... objArr) {
        if (str != null && objArr != null && objArr.length > 0) {
            try {
                return String.format(str, objArr);
            } catch (Exception e) {
                Log.e(LogTags.UTIL, "Error while formatting String: " + e.getMessage(), e);
            }
        }
        return str;
    }

    public static String toString(Object obj) {
        return obj != null ? obj.toString() : "null";
    }

    public static String toString(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("'");
            sb.append(entry.getKey());
            sb.append("':'");
            sb.append(entry.getValue());
            sb.append("'");
        }
        return sb.toString();
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean equal(String str, String str2) {
        return (str == null || str2 == null || !str.equals(str2)) ? false : true;
    }

    public static byte[] hexToBytes(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public static String table(Object[][] objArr) {
        return table(objArr, null);
    }

    public static String table(Object[][] objArr, String str) {
        int length = objArr[0].length;
        int[] iArr = new int[length];
        for (Object[] objArr2 : objArr) {
            for (int i = 0; i < objArr2.length; i++) {
                iArr[i] = Math.max(iArr[i], toString(objArr2[i]).length());
            }
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i2 += iArr[i3];
        }
        int i4 = i2 + (length > 0 ? (length - 1) * 3 : 0);
        while (true) {
            int i5 = i4 - 1;
            if (i4 <= 0) {
                break;
            }
            sb.append('-');
            i4 = i5;
        }
        StringBuilder sb2 = new StringBuilder(sb);
        for (Object[] objArr3 : objArr) {
            sb2.append("\n");
            for (int i6 = 0; i6 < objArr3.length; i6++) {
                if (i6 > 0) {
                    sb2.append(" | ");
                }
                sb2.append(String.format("%-" + iArr[i6] + "s", objArr3[i6]));
            }
        }
        sb2.append("\n");
        sb2.append((CharSequence) sb);
        return sb2.toString();
    }
}
