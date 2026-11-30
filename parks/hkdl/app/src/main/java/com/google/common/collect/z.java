package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class z<K, V> extends b0 implements Map<K, V> {
    protected z() {
    }

    @Override // java.util.Map
    public void clear() {
        i().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return i().containsKey(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return i().entrySet();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return i().get(obj);
    }

    protected abstract Map<K, V> i();

    @Override // java.util.Map
    public boolean isEmpty() {
        return i().isEmpty();
    }

    protected boolean j(Object obj) {
        return v0.g(this, obj);
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return i().keySet();
    }

    protected boolean m(Object obj) {
        return v0.h(this, obj);
    }

    protected int n() {
        return u1.d(entrySet());
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        return i().put(k, v);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        i().putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        return i().remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return i().size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return i().values();
    }
}
