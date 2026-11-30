package com.apptentive.android.sdk.util;

import java.util.Map;
import ya.d;
import ya.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class StringUtils {
    public static boolean equal(String str, String str2) {
        return (str == null || str2 == null || !str.equals(str2)) ? false : true;
    }

    public static String format(String str, Object... objArr) {
        if (str != null && objArr != null && objArr.length > 0) {
            try {
                return String.format(str, objArr);
            } catch (Exception e) {
                d.e(g.UTIL, "Error while formatting String: " + e.getMessage(), e);
            }
        }
        return str;
    }

    public static byte[] hexToBytes(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public static String table(Object[][] objArr) {
        return table(objArr, null);
    }

    public static String toString(Object obj) {
        return obj != null ? obj.toString() : "null";
    }

    public static String table(Object[][] objArr, String str) {
        int length = objArr[0].length;
        int[] iArr = new int[length];
        for (Object[] objArr2 : objArr) {
            for (int i = 0; i < objArr2.length; i++) {
                iArr[i] = Math.max(iArr[i], toString(objArr2[i]).length());
            }
        }
        StringBuilder sb2 = new StringBuilder();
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
            sb2.append('-');
            i4 = i5;
        }
        StringBuilder sb3 = new StringBuilder(sb2);
        for (Object[] objArr3 : objArr) {
            sb3.append("\n");
            for (int i6 = 0; i6 < objArr3.length; i6++) {
                if (i6 > 0) {
                    sb3.append(" | ");
                }
                sb3.append(String.format("%-" + iArr[i6] + "s", objArr3[i6]));
            }
        }
        sb3.append("\n");
        sb3.append((CharSequence) sb2);
        return sb3.toString();
    }

    public static String toString(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append("'");
            sb2.append(entry.getKey());
            sb2.append("':'");
            sb2.append(entry.getValue());
            sb2.append("'");
        }
        return sb2.toString();
    }
}
