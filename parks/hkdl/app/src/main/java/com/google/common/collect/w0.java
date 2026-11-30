package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface w0<K, V> {
    Collection<Map.Entry<K, V>> a();

    a1<K> b();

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
