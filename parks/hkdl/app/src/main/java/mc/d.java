package mc;

import java.text.StringCharacterIterator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class d {
    private static String a(char c) {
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
        if (c != '&') {
            return c != '\'' ? String.valueOf(c) : "&#39;";
        }
        return "&amp;";
    }

    private static String b(String str) {
        StringBuilder sb2 = new StringBuilder();
        StringCharacterIterator stringCharacterIterator = new StringCharacterIterator(str);
        for (char cCurrent = stringCharacterIterator.current(); cCurrent != 65535; cCurrent = stringCharacterIterator.next()) {
            sb2.append(a(cCurrent));
        }
        return sb2.toString();
    }

    public static String c(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<additionalParameters>");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && value != null) {
                sb2.append(d(value, key));
            }
        }
        sb2.append("</additionalParameters>");
        return sb2.toString();
    }

    private static String d(Object obj, String str) {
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
        return "<param name=\"" + b(str) + "\" value=\"" + b(string) + "\"/>";
    }
}
