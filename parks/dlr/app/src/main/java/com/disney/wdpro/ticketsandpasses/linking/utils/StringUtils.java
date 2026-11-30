package com.disney.wdpro.ticketsandpasses.linking.utils;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class StringUtils {
    public static final String DEEP_LINK_REGEX = "^(dlr|mdx)://(\\w+)";
    public static final String LABEL_SEPARATOR = ", ";
    public static final String STRING_SPACE = " ";

    public static String formatUrlForEnvironment(String str, String str2, String str3) {
        if (str == null) {
            return null;
        }
        return str.split(str3)[0] + str2;
    }

    public static String getTextWithIndividualDigits(String str) {
        if (str == null) {
            return str;
        }
        if (str.length() <= 1) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.charAt(0));
        for (int i = 1; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                sb.append(STRING_SPACE + str.charAt(i));
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString() + LABEL_SEPARATOR;
    }

    public static boolean isDeepLinkValid(String str) {
        return Pattern.compile(DEEP_LINK_REGEX).matcher(str).find();
    }
}
