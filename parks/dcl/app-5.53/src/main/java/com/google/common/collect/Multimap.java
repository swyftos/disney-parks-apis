package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
