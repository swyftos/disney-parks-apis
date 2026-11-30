package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class g<K, V> implements w0<K, V> {
    private transient Collection<Map.Entry<K, V>> a;
    private transient Set<K> b;
    private transient a1<K> c;
    private transient Collection<V> d;
    private transient Map<K, Collection<V>> e;

    class a extends y0.b<K, V> {
        a() {
        }

        @Override // com.google.common.collect.y0.b
        w0<K, V> a() {
            return g.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return g.this.m();
        }
    }

    class b extends AbstractCollection<V> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return g.this.g(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return g.this.o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return g.this.size();
        }
    }

    g() {
    }

    @Override // com.google.common.collect.w0
    public Collection<Map.Entry<K, V>> a() {
        Collection<Map.Entry<K, V>> collection = this.a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionI = i();
        this.a = collectionI;
        return collectionI;
    }

    @Override // com.google.common.collect.w0
    public a1<K> b() {
        a1<K> a1Var = this.c;
        if (a1Var != null) {
            return a1Var;
        }
        a1<K> a1VarK = k();
        this.c = a1VarK;
        return a1VarK;
    }

    @Override // com.google.common.collect.w0
    public boolean c(K k, Iterable<? extends V> iterable) {
        com.google.common.base.p.s(iterable);
        if (iterable instanceof Collection) {
            Collection<? extends V> collection = (Collection) iterable;
            return !collection.isEmpty() && get(k).addAll(collection);
        }
        Iterator<? extends V> it = iterable.iterator();
        return it.hasNext() && s0.a(get(k), it);
    }

    @Override // com.google.common.collect.w0
    public Map<K, Collection<V>> e() {
        Map<K, Collection<V>> map = this.e;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapH = h();
        this.e = mapH;
        return mapH;
    }

    public boolean equals(Object obj) {
        return y0.a(this, obj);
    }

    @Override // com.google.common.collect.w0
    public boolean f(Object obj, Object obj2) {
        Collection<V> collection = e().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean g(Object obj) {
        Iterator<Collection<V>> it = e().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    abstract Map<K, Collection<V>> h();

    public int hashCode() {
        return e().hashCode();
    }

    abstract Collection<Map.Entry<K, V>> i();

    @Override // com.google.common.collect.w0
    public boolean isEmpty() {
        return size() == 0;
    }

    abstract Set<K> j();

    abstract a1<K> k();

    @Override // com.google.common.collect.w0
    public Set<K> keySet() {
        Set<K> set = this.b;
        if (set != null) {
            return set;
        }
        Set<K> setJ = j();
        this.b = setJ;
        return setJ;
    }

    abstract Collection<V> l();

    abstract Iterator<Map.Entry<K, V>> m();

    public boolean n(w0<? extends K, ? extends V> w0Var) {
        boolean zPut = false;
        for (Map.Entry<? extends K, ? extends V> entry : w0Var.a()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }

    Iterator<V> o() {
        return v0.E(a().iterator());
    }

    @Override // com.google.common.collect.w0
    public abstract boolean put(K k, V v);

    @Override // com.google.common.collect.w0
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = e().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return e().toString();
    }

    @Override // com.google.common.collect.w0
    public Collection<V> values() {
        Collection<V> collection = this.d;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionL = l();
        this.d = collectionL;
        return collectionL;
    }
}
