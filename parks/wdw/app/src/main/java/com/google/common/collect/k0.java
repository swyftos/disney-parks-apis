package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public abstract class k0<K, V> extends m0 implements Map<K, V> {
    protected k0() {
    }

    @Override // java.util.Map
    public void clear() {
        j().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return j().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return j().containsValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m0
    /* JADX INFO: renamed from: delegate */
    public abstract Map<K, V> j();

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return j().entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return obj == this || j().equals(obj);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return j().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return j().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return j().isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return j().keySet();
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        return j().put(k, v);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        j().putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        return j().remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return j().size();
    }

    protected void standardClear() {
        l1.d(entrySet().iterator());
    }

    protected boolean standardContainsKey(Object obj) {
        return t1.g(this, obj);
    }

    protected boolean standardContainsValue(Object obj) {
        return t1.h(this, obj);
    }

    protected boolean standardEquals(Object obj) {
        return t1.i(this, obj);
    }

    protected int standardHashCode() {
        return w2.d(entrySet());
    }

    protected boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    protected void standardPutAll(Map<? extends K, ? extends V> map) {
        t1.C(this, map);
    }

    protected V standardRemove(Object obj) {
        Iterator<Map.Entry<K, V>> it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (com.google.common.base.o.a(next.getKey(), obj)) {
                V value = next.getValue();
                it.remove();
                return value;
            }
        }
        return null;
    }

    protected String standardToString() {
        return t1.G(this);
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return j().values();
    }
}
