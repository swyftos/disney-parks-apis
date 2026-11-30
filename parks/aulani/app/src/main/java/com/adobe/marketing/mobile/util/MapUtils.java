package com.adobe.marketing.mobile.util;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
