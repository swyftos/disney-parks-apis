package com.launchdarkly.sdk;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.google.gson.annotations.JsonAdapter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@JsonAdapter(AttributeRefTypeAdapter.class)
public final class AttributeRef implements com.launchdarkly.sdk.json.c, Comparable<AttributeRef> {
    private static final Map<String, AttributeRef> COMMON_LITERALS = g("kind", "key", "name", "anonymous", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "firstName", "lastName", "country", "ip", "avatar");
    private final String[] components;
    private final String error;
    private final String rawPath;
    private final String singlePathComponent;

    private AttributeRef(String str, String str2, String[] strArr) {
        this.error = null;
        this.rawPath = str == null ? "" : str;
        this.singlePathComponent = str2;
        this.components = strArr;
    }

    public static AttributeRef c(String str) {
        if (str == null || str.isEmpty()) {
            return new AttributeRef("attribute reference cannot be empty", "");
        }
        if (str.charAt(0) != '/') {
            AttributeRef attributeRef = COMMON_LITERALS.get(str);
            return attributeRef == null ? new AttributeRef(str, str, null) : attributeRef;
        }
        return new AttributeRef("/" + str.replace("~", "~0").replace("/", "~1"), str, null);
    }

    public static AttributeRef d(String str) {
        if (str == null || str.isEmpty() || str.equals("/")) {
            return new AttributeRef("attribute reference cannot be empty", str);
        }
        if (str.charAt(0) != '/') {
            return new AttributeRef(str, str, null);
        }
        if (str.indexOf(47, 1) < 0) {
            String strH = h(str.substring(1));
            return strH == null ? new AttributeRef("attribute reference contained an escape character (~) that was not followed by 0 or 1", str) : new AttributeRef(str, strH, null);
        }
        if (str.endsWith("/")) {
            return new AttributeRef("attribute reference contained a double slash or a trailing slash", str);
        }
        String[] strArrSplit = str.substring(1).split("/");
        for (int i = 0; i < strArrSplit.length; i++) {
            String str2 = strArrSplit[i];
            if (str2.isEmpty()) {
                return new AttributeRef("attribute reference contained a double slash or a trailing slash", str);
            }
            String strH2 = h(str2);
            if (strH2 == null) {
                return new AttributeRef("attribute reference contained an escape character (~) that was not followed by 0 or 1", str);
            }
            strArrSplit[i] = strH2;
        }
        return new AttributeRef(str, null, strArrSplit);
    }

    private static Map<String, AttributeRef> g(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, new AttributeRef(str, str, null));
        }
        return map;
    }

    private static String h(String str) {
        if (str.indexOf(126) < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(100);
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '~') {
                sb.append(cCharAt);
            } else {
                i++;
                if (i >= str.length()) {
                    return null;
                }
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == '0') {
                    sb.append('~');
                } else {
                    if (cCharAt2 != '1') {
                        return null;
                    }
                    sb.append('/');
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AttributeRef attributeRef) {
        return this.rawPath.compareTo(attributeRef.rawPath);
    }

    public String e(int i) {
        String[] strArr = this.components;
        if (strArr == null) {
            if (i == 0) {
                return this.singlePathComponent;
            }
            return null;
        }
        if (i < 0 || i >= strArr.length) {
            return null;
        }
        return strArr[i];
    }

    public boolean equals(Object obj) {
        if (obj instanceof AttributeRef) {
            return this.rawPath.equals(((AttributeRef) obj).rawPath);
        }
        return false;
    }

    public int f() {
        if (this.error != null) {
            return 0;
        }
        String[] strArr = this.components;
        if (strArr == null) {
            return 1;
        }
        return strArr.length;
    }

    public int hashCode() {
        return this.rawPath.hashCode();
    }

    public String toString() {
        return this.rawPath;
    }

    private AttributeRef(String str, String str2) {
        this.error = str;
        this.rawPath = str2 == null ? "" : str2;
        this.singlePathComponent = null;
        this.components = null;
    }
}
