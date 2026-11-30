package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public abstract class l0<K, V> extends m0 implements Map.Entry<K, V> {
    protected l0() {
    }

    public boolean equals(Object obj) {
        return j().equals(obj);
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return j().getKey();
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return j().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return j().hashCode();
    }

    protected abstract Map.Entry<K, V> j();

    public V setValue(V v) {
        return j().setValue(v);
    }

    protected boolean standardEquals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (com.google.common.base.o.a(getKey(), entry.getKey()) && com.google.common.base.o.a(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }
}
