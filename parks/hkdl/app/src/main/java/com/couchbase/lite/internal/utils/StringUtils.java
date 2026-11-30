package com.couchbase.lite.internal.utils;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class StringUtils {
    public static final String ALPHA = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String ALPHANUMERIC;
    private static final char[] CHARS;
    public static final String NUMERIC = "0123456789";

    static {
        String str = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ" + ALPHA.toLowerCase(Locale.ROOT);
        ALPHANUMERIC = str;
        CHARS = str.toCharArray();
    }

    private StringUtils() {
    }

    public static String getArrayString(String[] strArr, int i) {
        return (strArr == null || i < 0 || i >= strArr.length) ? C4Constants.LogDomain.DEFAULT : strArr[i];
    }

    public static String getUniqueName(String str, int i) {
        return str + '_' + randomString(i);
    }

    public static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public static String join(CharSequence charSequence, Iterable<?> iterable) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Object obj : iterable) {
            if (z) {
                z = false;
            } else {
                sb.append(charSequence);
            }
            sb.append(obj);
        }
        return sb.toString();
    }

    public static String randomString(int i) {
        char[] cArr = new char[i];
        for (int i2 = 0; i2 < i; i2++) {
            char[] cArr2 = CHARS;
            cArr[i2] = cArr2[MathUtils.RANDOM.get().nextInt(cArr2.length)];
        }
        return new String(cArr);
    }

    public static String toString(Map<?, ?> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            int i = 0;
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                int i2 = i + 1;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(entry.getKey());
                sb.append("=>");
                sb.append(entry.getValue());
                i = i2;
            }
        }
        return sb.toString();
    }
}
