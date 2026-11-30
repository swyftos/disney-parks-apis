package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class k<R, C, V> implements y2<R, C, V> {
    private transient Set<y2.a<R, C, V>> a;

    class a extends AbstractSet<y2.a<R, C, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            k.this.g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof y2.a) {
                y2.a aVar = (y2.a) obj;
                Map map = (Map) q1.D(k.this.b(), aVar.b());
                if (map != null && s.d(map.entrySet(), q1.m(aVar.a(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<y2.a<R, C, V>> iterator() {
            return k.this.f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof y2.a) {
                y2.a aVar = (y2.a) obj;
                Map map = (Map) q1.D(k.this.b(), aVar.b());
                if (map != null && s.e(map.entrySet(), q1.m(aVar.a(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return k.this.size();
        }
    }

    k() {
    }

    @Override // com.google.common.collect.y2
    public boolean c(Object obj, Object obj2) {
        Map map = (Map) q1.D(b(), obj);
        return map != null && q1.C(map, obj2);
    }

    @Override // com.google.common.collect.y2
    public Set<y2.a<R, C, V>> d() {
        Set<y2.a<R, C, V>> set = this.a;
        if (set != null) {
            return set;
        }
        Set<y2.a<R, C, V>> setH = h();
        this.a = setH;
        return setH;
    }

    public boolean equals(Object obj) {
        return z2.a(this, obj);
    }

    abstract Iterator<y2.a<R, C, V>> f();

    public abstract void g();

    @Override // com.google.common.collect.y2
    public V get(Object obj, Object obj2) {
        Map map = (Map) q1.D(b(), obj);
        if (map == null) {
            return null;
        }
        return (V) q1.D(map, obj2);
    }

    Set<y2.a<R, C, V>> h() {
        return new a();
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return b().toString();
    }
}
