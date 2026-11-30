package com.disney.wdpro.commons.utils;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CollectionsUtils {
    private CollectionsUtils() {
    }

    public static <K, V> void addToMapBuilderIfNotNull(ImmutableMap.Builder<K, V> builder, K k, V v) {
        Preconditions.checkNotNull(builder, "map builder == null");
        if (k == null || v == null) {
            return;
        }
        builder.put(k, v);
    }

    public static <E> void addToSetBuilderIfNotNull(ImmutableSet.Builder<E> builder, E e) {
        Preconditions.checkNotNull(builder, "set builder == null");
        if (e != null) {
            builder.add((Object) e);
        }
    }

    public static <T> Collection<T> checkNotNullOrEmpty(Collection<T> collection, String str) {
        if (isNullOrEmpty((Collection<?>) collection)) {
            throw new NullPointerException(String.valueOf(str));
        }
        return collection;
    }

    public static boolean equals(List<?> list, List<?> list2) {
        if (isNullOrEmpty(list) && isNullOrEmpty(list2)) {
            return true;
        }
        return list != null ? list.equals(list2) : list2.equals(list);
    }

    public static boolean isNullOrEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean isNullOrEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }
}
