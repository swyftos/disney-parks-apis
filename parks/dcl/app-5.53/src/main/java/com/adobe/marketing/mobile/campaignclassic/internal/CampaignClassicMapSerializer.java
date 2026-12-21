package com.adobe.marketing.mobile.campaignclassic.internal;

import java.text.StringCharacterIterator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
            return "&quot;";
        }
        if (c == '<') {
            return "&lt;";
        }
        if (c == '>') {
            return "&gt;";
        }
        if (c == '&') {
            return "&amp;";
        }
        if (c == '\'') {
            return "&#39;";
        }
        return String.valueOf(c);
    }
}
