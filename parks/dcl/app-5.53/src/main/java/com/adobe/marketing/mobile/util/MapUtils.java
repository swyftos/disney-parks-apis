package com.adobe.marketing.mobile.util;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public final class MapUtils {
    private MapUtils() {
    }

    public static boolean isNullOrEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static void putIfNotEmpty(Map<String, Object> map, String str, Object obj) {
        boolean zIsEmpty;
        if (map == null || str == null || obj == null) {
            return;
        }
        if (obj instanceof String) {
            zIsEmpty = ((String) obj).isEmpty();
        } else if (obj instanceof Map) {
            zIsEmpty = ((Map) obj).isEmpty();
        } else {
            zIsEmpty = obj instanceof Collection ? ((Collection) obj).isEmpty() : false;
        }
        if (zIsEmpty) {
            return;
        }
        map.put(str, obj);
    }
}
