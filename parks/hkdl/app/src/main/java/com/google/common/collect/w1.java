package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class w1<R, C, V> extends j<R, C, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> b;
    final com.google.common.base.w<? extends Map<C, V>> c;
    private transient Map<R, Map<C, V>> d;

    private class b implements Iterator<x1.a<R, C, V>> {
        final Iterator<Map.Entry<R, Map<C, V>>> a;
        Map.Entry<R, Map<C, V>> b;
        Iterator<Map.Entry<C, V>> c;

        private b() {
            this.a = w1.this.b.entrySet().iterator();
            this.c = s0.l();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public x1.a<R, C, V> next() {
            if (!this.c.hasNext()) {
                Map.Entry<R, Map<C, V>> next = this.a.next();
                this.b = next;
                this.c = next.getValue().entrySet().iterator();
            }
            Objects.requireNonNull(this.b);
            Map.Entry<C, V> next2 = this.c.next();
            return y1.b(this.b.getKey(), next2.getKey(), next2.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext() || this.c.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.c.remove();
            Map.Entry<R, Map<C, V>> entry = this.b;
            Objects.requireNonNull(entry);
            if (entry.getValue().isEmpty()) {
                this.a.remove();
                this.b = null;
            }
        }
    }

    class c extends v0.o<C, V> {
        final R a;
        Map<C, V> b;

        class a implements Iterator<Map.Entry<C, V>> {
            final /* synthetic */ Iterator a;
            final /* synthetic */ c b;

            a(c cVar, Iterator it) {
                this.a = it;
                this.b = cVar;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<C, V> next() {
                return this.b.h((Map.Entry) this.a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
                this.b.d();
            }
        }

        class b extends a0<C, V> {
            final /* synthetic */ Map.Entry a;
            final /* synthetic */ c b;

            b(c cVar, Map.Entry entry) {
                this.a = entry;
                this.b = cVar;
            }

            @Override // com.google.common.collect.a0, java.util.Map.Entry
            public boolean equals(Object obj) {
                return j(obj);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.b0
            public Map.Entry<C, V> i() {
                return this.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.a0, java.util.Map.Entry
            public V setValue(V v) {
                return (V) super.setValue(com.google.common.base.p.s(v));
            }
        }

        c(R r) {
            this.a = (R) com.google.common.base.p.s(r);
        }

        @Override // com.google.common.collect.v0.o
        Iterator<Map.Entry<C, V>> b() {
            f();
            Map<C, V> map = this.b;
            return map == null ? s0.l() : new a(this, map.entrySet().iterator());
        }

        Map<C, V> c() {
            return w1.this.b.get(this.a);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            f();
            Map<C, V> map = this.b;
            if (map != null) {
                map.clear();
            }
            d();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            Map<C, V> map;
            f();
            return (obj == null || (map = this.b) == null || !v0.t(map, obj)) ? false : true;
        }

        void d() {
            f();
            Map<C, V> map = this.b;
            if (map == null || !map.isEmpty()) {
                return;
            }
            w1.this.b.remove(this.a);
            this.b = null;
        }

        final void f() {
            Map<C, V> map = this.b;
            if (map == null || (map.isEmpty() && w1.this.b.containsKey(this.a))) {
                this.b = c();
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            Map<C, V> map;
            f();
            if (obj == null || (map = this.b) == null) {
                return null;
            }
            return (V) v0.u(map, obj);
        }

        Map.Entry<C, V> h(Map.Entry<C, V> entry) {
            return new b(this, entry);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(C c, V v) {
            com.google.common.base.p.s(c);
            com.google.common.base.p.s(v);
            Map<C, V> map = this.b;
            return (map == null || map.isEmpty()) ? (V) w1.this.a(this.a, c, v) : this.b.put(c, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            f();
            Map<C, V> map = this.b;
            if (map == null) {
                return null;
            }
            V v = (V) v0.v(map, obj);
            d();
            return v;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            f();
            Map<C, V> map = this.b;
            if (map == null) {
                return 0;
            }
            return map.size();
        }
    }

    class d extends v0.s<R, Map<C, V>> {

        private final class a extends w1<R, C, V>.e<Map.Entry<R, Map<C, V>>> {

            /* JADX INFO: renamed from: com.google.common.collect.w1$d$a$a, reason: collision with other inner class name */
            class C0016a implements com.google.common.base.h<R, Map<C, V>> {
                C0016a() {
                }

                @Override // com.google.common.base.h
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map<C, V> apply(R r) {
                    return w1.this.e(r);
                }
            }

            private a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && q.d(w1.this.b.entrySet(), entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, Map<C, V>>> iterator() {
                return v0.d(w1.this.b.keySet(), new C0016a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && w1.this.b.entrySet().remove(entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return w1.this.b.size();
            }
        }

        d() {
        }

        @Override // com.google.common.collect.v0.s
        protected Set<Map.Entry<R, Map<C, V>>> b() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return w1.this.i(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map<C, V> get(Object obj) {
            if (!w1.this.i(obj)) {
                return null;
            }
            w1 w1Var = w1.this;
            Objects.requireNonNull(obj);
            return w1Var.e(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map<C, V> remove(Object obj) {
            if (obj == null) {
                return null;
            }
            return w1.this.b.remove(obj);
        }
    }

    private abstract class e<T> extends u1.d<T> {
        private e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            w1.this.b.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return w1.this.b.isEmpty();
        }
    }

    w1(Map<R, Map<C, V>> map, com.google.common.base.w<? extends Map<C, V>> wVar) {
        this.b = map;
        this.c = wVar;
    }

    private Map<C, V> k(R r) {
        Map<C, V> map = this.b.get(r);
        if (map != null) {
            return map;
        }
        Map<C, V> map2 = this.c.get();
        this.b.put(r, map2);
        return map2;
    }

    @Override // com.google.common.collect.x1
    public V a(R r, C c2, V v) {
        com.google.common.base.p.s(r);
        com.google.common.base.p.s(c2);
        com.google.common.base.p.s(v);
        return k(r).put(c2, v);
    }

    @Override // com.google.common.collect.x1
    public Map<R, Map<C, V>> b() {
        Map<R, Map<C, V>> map = this.d;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapJ = j();
        this.d = mapJ;
        return mapJ;
    }

    @Override // com.google.common.collect.j, com.google.common.collect.x1
    public boolean c(Object obj, Object obj2) {
        return (obj == null || obj2 == null || !super.c(obj, obj2)) ? false : true;
    }

    @Override // com.google.common.collect.j, com.google.common.collect.x1
    public Set<x1.a<R, C, V>> d() {
        return super.d();
    }

    @Override // com.google.common.collect.x1
    public Map<C, V> e(R r) {
        return new c(r);
    }

    @Override // com.google.common.collect.j
    Iterator<x1.a<R, C, V>> f() {
        return new b();
    }

    @Override // com.google.common.collect.j
    public void g() {
        this.b.clear();
    }

    @Override // com.google.common.collect.j, com.google.common.collect.x1
    public V get(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return (V) super.get(obj, obj2);
    }

    public boolean i(Object obj) {
        return obj != null && v0.t(this.b, obj);
    }

    Map<R, Map<C, V>> j() {
        return new d();
    }

    @Override // com.google.common.collect.x1
    public V remove(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) v0.u(this.b, obj)) == null) {
            return null;
        }
        V v = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.b.remove(obj);
        }
        return v;
    }

    @Override // com.google.common.collect.x1
    public int size() {
        Iterator<Map<C, V>> it = this.b.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }
}
