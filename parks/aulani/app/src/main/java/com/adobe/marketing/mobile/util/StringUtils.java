package com.adobe.marketing.mobile.util;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class StringUtils {
    private StringUtils() {
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}
