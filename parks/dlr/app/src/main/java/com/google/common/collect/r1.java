package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public interface r1<K, V> {
    Collection<Map.Entry<K, V>> a();

    v1<K> b();

    boolean c(K k, Iterable<? extends V> iterable);

    void clear();

    boolean containsKey(Object obj);

    Collection<V> d(Object obj);

    Map<K, Collection<V>> e();

    boolean f(Object obj, Object obj2);

    Collection<V> get(K k);

    boolean isEmpty();

    Set<K> keySet();

    boolean put(K k, V v);

    boolean remove(Object obj, Object obj2);

    int size();

    Collection<V> values();
}
