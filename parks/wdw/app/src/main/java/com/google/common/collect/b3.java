package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
class b3<R, C, V> extends m<R, C, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> b;
    final com.google.common.base.z<? extends Map<C, V>> c;
    private transient Map<R, Map<C, V>> d;

    private class b implements Iterator<c3.a<R, C, V>> {
        final Iterator<Map.Entry<R, Map<C, V>>> a;
        Map.Entry<R, Map<C, V>> b;
        Iterator<Map.Entry<C, V>> c;

        private b() {
            this.a = b3.this.b.entrySet().iterator();
            this.c = l1.l();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c3.a<R, C, V> next() {
            if (!this.c.hasNext()) {
                Map.Entry<R, Map<C, V>> next = this.a.next();
                this.b = next;
                this.c = next.getValue().entrySet().iterator();
            }
            Objects.requireNonNull(this.b);
            Map.Entry<C, V> next2 = this.c.next();
            return d3.b(this.b.getKey(), next2.getKey(), next2.getValue());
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

    class c extends t1.q<C, V> {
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

        class b extends l0<C, V> {
            final /* synthetic */ Map.Entry a;
            final /* synthetic */ c b;

            b(c cVar, Map.Entry entry) {
                this.a = entry;
                this.b = cVar;
            }

            @Override // com.google.common.collect.l0, java.util.Map.Entry
            public boolean equals(Object obj) {
                return standardEquals(obj);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.m0
            /* JADX INFO: renamed from: j */
            public Map.Entry<C, V> delegate() {
                return this.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.l0, java.util.Map.Entry
            public V setValue(V v) {
                return (V) super.setValue(com.google.common.base.s.s(v));
            }
        }

        c(R r) {
            this.a = (R) com.google.common.base.s.s(r);
        }

        @Override // com.google.common.collect.t1.q
        Iterator<Map.Entry<C, V>> b() {
            e();
            Map<C, V> map = this.b;
            return map == null ? l1.l() : new a(this, map.entrySet().iterator());
        }

        Map<C, V> c() {
            return b3.this.b.get(this.a);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            e();
            Map<C, V> map = this.b;
            if (map != null) {
                map.clear();
            }
            d();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            Map<C, V> map;
            e();
            return (obj == null || (map = this.b) == null || !t1.D(map, obj)) ? false : true;
        }

        void d() {
            e();
            Map<C, V> map = this.b;
            if (map == null || !map.isEmpty()) {
                return;
            }
            b3.this.b.remove(this.a);
            this.b = null;
        }

        final void e() {
            Map<C, V> map = this.b;
            if (map == null || (map.isEmpty() && b3.this.b.containsKey(this.a))) {
                this.b = c();
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            Map<C, V> map;
            e();
            if (obj == null || (map = this.b) == null) {
                return null;
            }
            return (V) t1.E(map, obj);
        }

        Map.Entry<C, V> h(Map.Entry<C, V> entry) {
            return new b(this, entry);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(C c, V v) {
            com.google.common.base.s.s(c);
            com.google.common.base.s.s(v);
            Map<C, V> map = this.b;
            return (map == null || map.isEmpty()) ? (V) b3.this.a(this.a, c, v) : this.b.put(c, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            e();
            Map<C, V> map = this.b;
            if (map == null) {
                return null;
            }
            V v = (V) t1.F(map, obj);
            d();
            return v;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            e();
            Map<C, V> map = this.b;
            if (map == null) {
                return 0;
            }
            return map.size();
        }
    }

    class d extends t1.u<R, Map<C, V>> {

        private final class a extends b3<R, C, V>.e<Map.Entry<R, Map<C, V>>> {

            /* JADX INFO: renamed from: com.google.common.collect.b3$d$a$a, reason: collision with other inner class name */
            class C0014a implements com.google.common.base.k<R, Map<C, V>> {
                C0014a() {
                }

                @Override // com.google.common.base.k
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map<C, V> apply(R r) {
                    return b3.this.e(r);
                }
            }

            private a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && u.d(b3.this.b.entrySet(), entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, Map<C, V>>> iterator() {
                return t1.d(b3.this.b.keySet(), new C0014a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && b3.this.b.entrySet().remove(entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return b3.this.b.size();
            }
        }

        d() {
        }

        @Override // com.google.common.collect.t1.u
        protected Set<Map.Entry<R, Map<C, V>>> b() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return b3.this.i(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map<C, V> get(Object obj) {
            if (!b3.this.i(obj)) {
                return null;
            }
            b3 b3Var = b3.this;
            Objects.requireNonNull(obj);
            return b3Var.e(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map<C, V> remove(Object obj) {
            if (obj == null) {
                return null;
            }
            return b3.this.b.remove(obj);
        }
    }

    private abstract class e<T> extends w2.d<T> {
        private e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            b3.this.b.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return b3.this.b.isEmpty();
        }
    }

    b3(Map<R, Map<C, V>> map, com.google.common.base.z<? extends Map<C, V>> zVar) {
        this.b = map;
        this.c = zVar;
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

    @Override // com.google.common.collect.c3
    public V a(R r, C c2, V v) {
        com.google.common.base.s.s(r);
        com.google.common.base.s.s(c2);
        com.google.common.base.s.s(v);
        return k(r).put(c2, v);
    }

    @Override // com.google.common.collect.c3
    public Map<R, Map<C, V>> b() {
        Map<R, Map<C, V>> map = this.d;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapJ = j();
        this.d = mapJ;
        return mapJ;
    }

    @Override // com.google.common.collect.m, com.google.common.collect.c3
    public boolean c(Object obj, Object obj2) {
        return (obj == null || obj2 == null || !super.c(obj, obj2)) ? false : true;
    }

    @Override // com.google.common.collect.m, com.google.common.collect.c3
    public Set<c3.a<R, C, V>> d() {
        return super.d();
    }

    @Override // com.google.common.collect.c3
    public Map<C, V> e(R r) {
        return new c(r);
    }

    @Override // com.google.common.collect.m
    Iterator<c3.a<R, C, V>> f() {
        return new b();
    }

    @Override // com.google.common.collect.m
    public void g() {
        this.b.clear();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.c3
    public V get(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return (V) super.get(obj, obj2);
    }

    public boolean i(Object obj) {
        return obj != null && t1.D(this.b, obj);
    }

    Map<R, Map<C, V>> j() {
        return new d();
    }

    @Override // com.google.common.collect.c3
    public V remove(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) t1.E(this.b, obj)) == null) {
            return null;
        }
        V v = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.b.remove(obj);
        }
        return v;
    }

    @Override // com.google.common.collect.c3
    public int size() {
        Iterator<Map<C, V>> it = this.b.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }
}
