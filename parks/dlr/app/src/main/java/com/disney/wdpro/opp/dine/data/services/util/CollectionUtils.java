package com.disney.wdpro.opp.dine.data.services.util;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class CollectionUtils {
    public static <T1, T2> boolean checkIfEqualSafely(AbstractMap<T1, T2> abstractMap, AbstractMap<T1, T2> abstractMap2) {
        if (abstractMap == null) {
            return abstractMap2 == null;
        }
        return abstractMap.equals(abstractMap2);
    }

    public static String getFirstItemIfPresent(List<String> list) {
        if (isNullOrEmpty(list)) {
            return null;
        }
        return list.get(0);
    }

    public static boolean isNullOrEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean isNullOrEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }
}
