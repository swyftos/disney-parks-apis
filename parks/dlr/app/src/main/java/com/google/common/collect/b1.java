package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class b1<K, V> extends o<K, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final transient x0<K, ? extends s0<V>> f;
    final transient int g;

    class a extends d3<Map.Entry<K, V>> {
        final Iterator<? extends Map.Entry<K, ? extends s0<V>>> a;
        K b = null;
        Iterator<V> c = i1.j();

        a() {
            this.a = b1.this.f.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!this.c.hasNext()) {
                Map.Entry<K, ? extends s0<V>> next = this.a.next();
                this.b = next.getKey();
                this.c = next.getValue().iterator();
            }
            K k = this.b;
            Objects.requireNonNull(k);
            return q1.m(k, this.c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c.hasNext() || this.a.hasNext();
        }
    }

    class b extends d3<V> {
        Iterator<? extends s0<V>> a;
        Iterator<V> b = i1.j();

        b() {
            this.a = b1.this.f.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b.hasNext() || this.a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.b.hasNext()) {
                this.b = this.a.next().iterator();
            }
            return this.b.next();
        }
    }

    public static class c<K, V> {
        Map<K, s0.b<V>> a;
        Comparator<? super K> b;
        Comparator<? super V> c;
        int d = 4;

        public b1<K, V> a() {
            Map<K, s0.b<V>> map = this.a;
            if (map == null) {
                return w0.J();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.b;
            if (comparator != null) {
                collectionEntrySet = d2.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
            }
            return w0.G(collectionEntrySet, this.c);
        }

        Map<K, s0.b<V>> b() {
            Map<K, s0.b<V>> map = this.a;
            if (map != null) {
                return map;
            }
            Map<K, s0.b<V>> mapG = e2.g();
            this.a = mapG;
            return mapG;
        }

        s0.b<V> c(int i) {
            return v0.o(i);
        }

        public c<K, V> d(K k, V v) {
            r.a(k, v);
            s0.b<V> bVarC = b().get(k);
            if (bVarC == null) {
                bVarC = c(this.d);
                b().put(k, bVarC);
            }
            bVarC.a(v);
            return this;
        }
    }

    private static class d<K, V> extends s0<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;
        final b1<K, V> b;

        d(b1<K, V> b1Var) {
            this.b = b1Var;
        }

        @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.b.f(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: j */
        public d3<Map.Entry<K, V>> iterator() {
            return this.b.m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.b.size();
        }

        @Override // com.google.common.collect.s0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    static class e {
        static final q2.b<? super b1<?, ?>> a = q2.a(b1.class, "map");
        static final q2.b<? super b1<?, ?>> b = q2.a(b1.class, "size");
    }

    class f extends c1<K> {
        f() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use KeysSerializedForm");
        }

        @Override // com.google.common.collect.c1, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return b1.this.containsKey(obj);
        }

        @Override // com.google.common.collect.v1
        public int count(Object obj) {
            s0<V> s0Var = b1.this.f.get(obj);
            if (s0Var == null) {
                return 0;
            }
            return s0Var.size();
        }

        @Override // com.google.common.collect.s0
        boolean i() {
            return true;
        }

        @Override // com.google.common.collect.c1, com.google.common.collect.v1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public e1<K> elementSet() {
            return b1.this.keySet();
        }

        @Override // com.google.common.collect.c1
        v1.a<K> p(int i) {
            Map.Entry<K, ? extends s0<V>> entry = b1.this.f.entrySet().a().get(i);
            return w1.f(entry.getKey(), entry.getValue().size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.v1
        public int size() {
            return b1.this.size();
        }

        @Override // com.google.common.collect.c1, com.google.common.collect.s0
        Object writeReplace() {
            return new g(b1.this);
        }
    }

    private static final class g implements Serializable {
        final b1<?, ?> a;

        g(b1<?, ?> b1Var) {
            this.a = b1Var;
        }

        Object readResolve() {
            return this.a.b();
        }
    }

    private static final class h<K, V> extends s0<V> {
        private static final long serialVersionUID = 0;
        private final transient b1<K, V> b;

        h(b1<K, V> b1Var) {
            this.b = b1Var;
        }

        @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.b.g(obj);
        }

        @Override // com.google.common.collect.s0
        int d(Object[] objArr, int i) {
            d3<? extends s0<V>> it = this.b.f.values().iterator();
            while (it.hasNext()) {
                i = it.next().d(objArr, i);
            }
            return i;
        }

        @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: j */
        public d3<V> iterator() {
            return this.b.o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.b.size();
        }

        @Override // com.google.common.collect.s0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    b1(x0<K, ? extends s0<V>> x0Var, int i) {
        this.f = x0Var;
        this.g = i;
    }

    public static <K, V> b1<K, V> q(r1<? extends K, ? extends V> r1Var) {
        if (r1Var instanceof b1) {
            b1<K, V> b1Var = (b1) r1Var;
            if (!b1Var.y()) {
                return b1Var;
            }
        }
        return w0.F(r1Var);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public c1<K> b() {
        return (c1) super.b();
    }

    @Override // com.google.common.collect.r1
    @Deprecated
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public s0<V> d(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public d3<V> o() {
        return new b();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public s0<V> values() {
        return (s0) super.values();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    @Deprecated
    public final boolean c(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.r1
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.r1
    public boolean containsKey(Object obj) {
        return this.f.containsKey(obj);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ boolean f(Object obj, Object obj2) {
        return super.f(obj, obj2);
    }

    @Override // com.google.common.collect.g
    public boolean g(Object obj) {
        return obj != null && super.g(obj);
    }

    @Override // com.google.common.collect.g
    Map<K, Collection<V>> h() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.g
    Set<K> j() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public x0<K, Collection<V>> e() {
        return this.f;
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    @Deprecated
    public final boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public s0<Map.Entry<K, V>> i() {
        return new d(this);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public c1<K> k() {
        return new f();
    }

    @Override // com.google.common.collect.r1
    public int size() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public s0<V> l() {
        return new h(this);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public s0<Map.Entry<K, V>> a() {
        return (s0) super.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public d3<Map.Entry<K, V>> m() {
        return new a();
    }

    @Override // com.google.common.collect.r1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public abstract s0<V> get(K k);

    boolean y() {
        return this.f.m();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public e1<K> keySet() {
        return this.f.keySet();
    }
}
