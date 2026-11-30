package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
abstract class g<K, V> implements u1<K, V> {
    private transient Collection<Map.Entry<K, V>> a;
    private transient Set<K> b;
    private transient y1<K> c;
    private transient Collection<V> d;
    private transient Map<K, Collection<V>> e;

    class a extends w1.b<K, V> {
        a() {
        }

        @Override // com.google.common.collect.w1.b
        u1<K, V> a() {
            return g.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return g.this.m();
        }
    }

    class b extends g<K, V>.a implements Set<Map.Entry<K, V>> {
        b() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return w2.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return w2.d(this);
        }
    }

    class c extends AbstractCollection<V> {
        c() {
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

    @Override // com.google.common.collect.u1
    public Collection<Map.Entry<K, V>> a() {
        Collection<Map.Entry<K, V>> collection = this.a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionI = i();
        this.a = collectionI;
        return collectionI;
    }

    @Override // com.google.common.collect.u1
    public y1<K> b() {
        y1<K> y1Var = this.c;
        if (y1Var != null) {
            return y1Var;
        }
        y1<K> y1VarK = k();
        this.c = y1VarK;
        return y1VarK;
    }

    @Override // com.google.common.collect.u1
    public boolean c(K k, Iterable<? extends V> iterable) {
        com.google.common.base.s.s(iterable);
        if (iterable instanceof Collection) {
            Collection<? extends V> collection = (Collection) iterable;
            return !collection.isEmpty() && get(k).addAll(collection);
        }
        Iterator<? extends V> it = iterable.iterator();
        return it.hasNext() && l1.a(get(k), it);
    }

    @Override // com.google.common.collect.u1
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
        return w1.a(this, obj);
    }

    @Override // com.google.common.collect.u1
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

    @Override // com.google.common.collect.u1
    public boolean isEmpty() {
        return size() == 0;
    }

    abstract Set<K> j();

    abstract y1<K> k();

    @Override // com.google.common.collect.u1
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

    public boolean n(u1<? extends K, ? extends V> u1Var) {
        boolean zPut = false;
        for (Map.Entry<? extends K, ? extends V> entry : u1Var.a()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }

    Iterator<V> o() {
        return t1.Q(a().iterator());
    }

    @Override // com.google.common.collect.u1
    public abstract boolean put(K k, V v);

    @Override // com.google.common.collect.u1
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = e().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return e().toString();
    }

    @Override // com.google.common.collect.u1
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
