package com.disney.wdpro.commons.utils;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class StringUtil {
    public static String trimCamelCase(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        int length = sb.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char cCharAt = sb.charAt(i);
            if (z) {
                if (Character.isLetter(cCharAt)) {
                    sb.setCharAt(i, Character.toTitleCase(cCharAt));
                    z = false;
                }
            } else if (Character.isLetter(cCharAt)) {
                sb.setCharAt(i, Character.toLowerCase(cCharAt));
            } else {
                z = true;
            }
        }
        return sb.toString().replaceAll(str2, "");
    }
}
