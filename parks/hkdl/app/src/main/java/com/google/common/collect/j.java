package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class j<R, C, V> implements x1<R, C, V> {
    private transient Set<x1.a<R, C, V>> a;

    class a extends AbstractSet<x1.a<R, C, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            j.this.g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof x1.a) {
                x1.a aVar = (x1.a) obj;
                Map map = (Map) v0.u(j.this.b(), aVar.b());
                if (map != null && q.d(map.entrySet(), v0.k(aVar.a(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<x1.a<R, C, V>> iterator() {
            return j.this.f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof x1.a) {
                x1.a aVar = (x1.a) obj;
                Map map = (Map) v0.u(j.this.b(), aVar.b());
                if (map != null && q.e(map.entrySet(), v0.k(aVar.a(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return j.this.size();
        }
    }

    j() {
    }

    @Override // com.google.common.collect.x1
    public boolean c(Object obj, Object obj2) {
        Map map = (Map) v0.u(b(), obj);
        return map != null && v0.t(map, obj2);
    }

    @Override // com.google.common.collect.x1
    public Set<x1.a<R, C, V>> d() {
        Set<x1.a<R, C, V>> set = this.a;
        if (set != null) {
            return set;
        }
        Set<x1.a<R, C, V>> setH = h();
        this.a = setH;
        return setH;
    }

    public boolean equals(Object obj) {
        return y1.a(this, obj);
    }

    abstract Iterator<x1.a<R, C, V>> f();

    public abstract void g();

    @Override // com.google.common.collect.x1
    public V get(Object obj, Object obj2) {
        Map map = (Map) v0.u(b(), obj);
        if (map == null) {
            return null;
        }
        return (V) v0.u(map, obj2);
    }

    Set<x1.a<R, C, V>> h() {
        return new a();
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return b().toString();
    }
}
