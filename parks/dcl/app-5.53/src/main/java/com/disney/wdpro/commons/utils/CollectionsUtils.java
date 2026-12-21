package com.disney.wdpro.commons.utils;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CollectionsUtils {
    private CollectionsUtils() {
    }

    public static boolean isNullOrEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean isNullOrEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static boolean equals(List<?> list, List<?> list2) {
        if (isNullOrEmpty(list) && isNullOrEmpty(list2)) {
            return true;
        }
        if (list != null) {
            return list.equals(list2);
        }
        return false;
    }
}
