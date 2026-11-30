package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface Multimap<K, V> {
    Map<K, Collection<V>> asMap();

    void clear();

    boolean containsEntry(Object key, Object value);

    Collection<V> get(K key);

    boolean put(K key, V value);

    boolean remove(Object key, Object value);

    Collection<V> removeAll(Object key);

    int size();

    Collection<V> values();
}
