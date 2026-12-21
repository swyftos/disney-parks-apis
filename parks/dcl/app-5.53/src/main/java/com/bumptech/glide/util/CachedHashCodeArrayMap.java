package com.bumptech.glide.util;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {
    private int hashCode;

    public void clear() {
        this.hashCode = 0;
        super/*androidx.collection.SimpleArrayMap*/.clear();
    }

    public V setValueAt(int i, V v) {
        this.hashCode = 0;
        return (V) super/*androidx.collection.SimpleArrayMap*/.setValueAt(i, v);
    }

    public V put(K k, V v) {
        this.hashCode = 0;
        return (V) super/*androidx.collection.SimpleArrayMap*/.put(k, v);
    }

    public void putAll(SimpleArrayMap<? extends K, ? extends V> simpleArrayMap) {
        this.hashCode = 0;
        super/*androidx.collection.SimpleArrayMap*/.putAll(simpleArrayMap);
    }

    public V removeAt(int i) {
        this.hashCode = 0;
        return (V) super/*androidx.collection.SimpleArrayMap*/.removeAt(i);
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = super/*androidx.collection.SimpleArrayMap*/.hashCode();
        }
        return this.hashCode;
    }
}
