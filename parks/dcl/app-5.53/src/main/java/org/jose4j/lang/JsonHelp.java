package org.jose4j.lang;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JsonHelp {
    public static String getString(Map<String, Object> map, String str) {
        return (String) map.get(str);
    }

    public static String getStringChecked(Map<String, Object> map, String str) throws JoseException {
        Object obj = map.get(str);
        try {
            return (String) obj;
        } catch (ClassCastException unused) {
            throw new JoseException("'" + str + "' parameter was " + jsonTypeName(obj) + " type but is required to be a String.");
        }
    }

    public static List<String> getStringArray(Map<String, Object> map, String str) {
        return (List) map.get(str);
    }

    public static Long getLong(Map<String, ?> map, String str) {
        Object obj = map.get(str);
        if (obj != null) {
            return Long.valueOf(((Number) obj).longValue());
        }
        return null;
    }

    public static String jsonTypeName(Object obj) {
        if (obj instanceof Number) {
            return "Number";
        }
        if (obj instanceof Boolean) {
            return "Boolean";
        }
        if (obj instanceof List) {
            return "Array";
        }
        if (obj instanceof Map) {
            return "Object";
        }
        if (obj instanceof String) {
            return "String";
        }
        return "unknown";
    }
}
