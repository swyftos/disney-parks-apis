package com.adobe.marketing.mobile.campaignclassic.internal;

import java.text.StringCharacterIterator;
import java.util.HashMap;
import java.util.Map;
import org.jivesoftware.smack.util.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
class CampaignClassicMapSerializer {
    private CampaignClassicMapSerializer() {
    }

    public static String serializeMap(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("<additionalParameters>");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && value != null) {
                sb.append(serializeObject(value, key));
            }
        }
        sb.append("</additionalParameters>");
        return sb.toString();
    }

    private static String serializeObject(Object obj, String str) {
        String string;
        if (obj instanceof String) {
            string = (String) obj;
        } else if (obj instanceof Integer) {
            string = String.valueOf((Integer) obj);
        } else if (obj instanceof Float) {
            string = String.valueOf((Float) obj);
        } else if (obj instanceof Double) {
            string = String.valueOf((Double) obj);
        } else if (obj instanceof Long) {
            string = String.valueOf((Long) obj);
        } else if (obj instanceof Byte) {
            string = String.valueOf(Integer.valueOf(((Byte) obj).byteValue()));
        } else if (obj instanceof Character) {
            string = String.valueOf(Integer.valueOf(((Character) obj).charValue()));
        } else if (obj instanceof Short) {
            string = String.valueOf((Short) obj);
        } else if (obj instanceof Boolean) {
            string = ((Boolean) obj).booleanValue() ? "true" : "false";
        } else {
            string = obj.toString();
        }
        return "<param name=\"" + escapeXMLAttrString(str) + "\" value=\"" + escapeXMLAttrString(string) + "\"/>";
    }

    private static String escapeXMLAttrString(String str) {
        StringBuilder sb = new StringBuilder();
        StringCharacterIterator stringCharacterIterator = new StringCharacterIterator(str);
        for (char cCurrent = stringCharacterIterator.current(); cCurrent != 65535; cCurrent = stringCharacterIterator.next()) {
            sb.append(escapeXMLAttrChar(cCurrent));
        }
        return sb.toString();
    }

    private static String escapeXMLAttrChar(char c) {
        if (c == '\n' || c == '\r') {
            return "";
        }
        if (c == '\"') {
            return StringUtils.QUOTE_ENCODE;
        }
        if (c == '<') {
            return StringUtils.LT_ENCODE;
        }
        if (c == '>') {
            return StringUtils.GT_ENCODE;
        }
        if (c == '&') {
            return StringUtils.AMP_ENCODE;
        }
        if (c == '\'') {
            return "&#39;";
        }
        return String.valueOf(c);
    }
}
