package com.amazonaws.transform;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class MapEntry<K, V> implements Map.Entry<K, V> {
    private Object key;
    private Object value;

    @Override // java.util.Map.Entry
    public K getKey() {
        return (K) this.key;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return (V) this.value;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        this.value = v;
        return v;
    }

    public K setKey(K k) {
        this.key = k;
        return k;
    }
}
