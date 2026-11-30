package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class a0<K, V> extends b0 implements Map.Entry<K, V> {
    protected a0() {
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        return i().equals(obj);
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return i().getKey();
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return i().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return i().hashCode();
    }

    protected abstract Map.Entry<K, V> i();

    protected boolean j(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (com.google.common.base.l.a(getKey(), entry.getKey()) && com.google.common.base.l.a(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        return i().setValue(v);
    }
}
