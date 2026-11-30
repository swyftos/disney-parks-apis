package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
abstract class m<R, C, V> implements c3<R, C, V> {
    private transient Set<c3.a<R, C, V>> a;

    class a extends AbstractSet<c3.a<R, C, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            m.this.g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof c3.a) {
                c3.a aVar = (c3.a) obj;
                Map map = (Map) t1.E(m.this.b(), aVar.b());
                if (map != null && u.d(map.entrySet(), t1.m(aVar.a(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<c3.a<R, C, V>> iterator() {
            return m.this.f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof c3.a) {
                c3.a aVar = (c3.a) obj;
                Map map = (Map) t1.E(m.this.b(), aVar.b());
                if (map != null && u.e(map.entrySet(), t1.m(aVar.a(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m.this.size();
        }
    }

    m() {
    }

    @Override // com.google.common.collect.c3
    public boolean c(Object obj, Object obj2) {
        Map map = (Map) t1.E(b(), obj);
        return map != null && t1.D(map, obj2);
    }

    @Override // com.google.common.collect.c3
    public Set<c3.a<R, C, V>> d() {
        Set<c3.a<R, C, V>> set = this.a;
        if (set != null) {
            return set;
        }
        Set<c3.a<R, C, V>> setH = h();
        this.a = setH;
        return setH;
    }

    public boolean equals(Object obj) {
        return d3.a(this, obj);
    }

    abstract Iterator<c3.a<R, C, V>> f();

    public abstract void g();

    @Override // com.google.common.collect.c3
    public V get(Object obj, Object obj2) {
        Map map = (Map) t1.E(b(), obj);
        if (map == null) {
            return null;
        }
        return (V) t1.E(map, obj2);
    }

    Set<c3.a<R, C, V>> h() {
        return new a();
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return b().toString();
    }
}
