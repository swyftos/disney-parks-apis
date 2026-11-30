package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class j0<K, V> extends k0 implements Map.Entry<K, V> {
    protected j0() {
    }

    @Override // java.util.Map.Entry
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

    @Override // java.util.Map.Entry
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
