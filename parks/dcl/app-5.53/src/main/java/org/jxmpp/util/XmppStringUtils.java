package org.jxmpp.util;

import okhttp3.HttpUrl;
import org.jxmpp.util.cache.LruCache;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class XmppStringUtils {
    private static final LruCache<String, String> LOCALPART_ESCAPE_CACHE = new LruCache<>(100);
    private static final LruCache<String, String> LOCALPART_UNESCAPE_CACHE = new LruCache<>(100);

    public static String parseLocalpart(String str) {
        int iIndexOf = str.indexOf(64);
        if (iIndexOf < 0) {
            return null;
        }
        if (iIndexOf == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        int iIndexOf2 = str.indexOf(47);
        if (iIndexOf2 < 0 || iIndexOf2 >= iIndexOf) {
            return str.substring(0, iIndexOf);
        }
        return null;
    }

    public static String parseDomain(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(64);
        int iIndexOf2 = str.indexOf(47);
        if (iIndexOf2 < 0) {
            return str.substring(iIndexOf + 1);
        }
        if (iIndexOf2 > iIndexOf) {
            return str.substring(iIndexOf + 1, iIndexOf2);
        }
        return str.substring(0, iIndexOf2);
    }

    public static String parseResource(String str) {
        int iIndexOf = str.indexOf(47);
        if (iIndexOf < 0) {
            return null;
        }
        int i = iIndexOf + 1;
        if (i > str.length()) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return str.substring(i);
    }

    public static String escapeLocalpart(String str) {
        if (str == null) {
            return null;
        }
        String strLookup = LOCALPART_ESCAPE_CACHE.lookup(str);
        if (strLookup != null) {
            return strLookup;
        }
        StringBuilder sb = new StringBuilder(str.length() + 8);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("\\22");
            } else if (cCharAt == '/') {
                sb.append("\\2f");
            } else if (cCharAt == ':') {
                sb.append("\\3a");
            } else if (cCharAt == '<') {
                sb.append("\\3c");
            } else if (cCharAt == '>') {
                sb.append("\\3e");
            } else if (cCharAt == '@') {
                sb.append("\\40");
            } else if (cCharAt == '\\') {
                sb.append("\\5c");
            } else if (cCharAt == '&') {
                sb.append("\\26");
            } else if (cCharAt == '\'') {
                sb.append("\\27");
            } else if (Character.isWhitespace(cCharAt)) {
                sb.append("\\20");
            } else {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        LOCALPART_ESCAPE_CACHE.put(str, string);
        return string;
    }

    public static String completeJidFrom(CharSequence charSequence, CharSequence charSequence2) {
        return completeJidFrom(charSequence != null ? charSequence.toString() : null, charSequence2.toString());
    }

    public static String completeJidFrom(String str, String str2) {
        return completeJidFrom(str, str2, null);
    }

    public static String completeJidFrom(String str, String str2, String str3) {
        if (str2 == null) {
            throw new IllegalArgumentException("domainpart must not be null");
        }
        int length = str != null ? str.length() : 0;
        int length2 = str2.length();
        int length3 = str3 != null ? str3.length() : 0;
        StringBuilder sb = new StringBuilder(length2 + length + length3 + 2);
        if (length > 0) {
            sb.append(str);
            sb.append('@');
        }
        sb.append(str2);
        if (length3 > 0) {
            sb.append('/');
            sb.append(str3);
        }
        return sb.toString();
    }

    public static String generateKey(String str, String str2) {
        return str + '\t' + str2;
    }
}
