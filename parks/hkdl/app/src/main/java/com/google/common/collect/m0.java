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

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class m0<K, V> extends m<K, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final transient l0<K, ? extends h0<V>> f;
    final transient int g;

    class a extends b2<Map.Entry<K, V>> {
        final Iterator<? extends Map.Entry<K, ? extends h0<V>>> a;
        K b = null;
        Iterator<V> c = s0.j();

        a() {
            this.a = m0.this.f.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!this.c.hasNext()) {
                Map.Entry<K, ? extends h0<V>> next = this.a.next();
                this.b = next.getKey();
                this.c = next.getValue().iterator();
            }
            K k = this.b;
            Objects.requireNonNull(k);
            return v0.k(k, this.c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c.hasNext() || this.a.hasNext();
        }
    }

    class b extends b2<V> {
        Iterator<? extends h0<V>> a;
        Iterator<V> b = s0.j();

        b() {
            this.a = m0.this.f.values().iterator();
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
        Map<K, h0.b<V>> a;
        Comparator<? super K> b;
        Comparator<? super V> c;
        int d = 4;

        public m0<K, V> a() {
            Map<K, h0.b<V>> map = this.a;
            if (map == null) {
                return k0.I();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.b;
            if (comparator != null) {
                collectionEntrySet = i1.b(comparator).g().c(collectionEntrySet);
            }
            return k0.F(collectionEntrySet, this.c);
        }

        Map<K, h0.b<V>> b() {
            Map<K, h0.b<V>> map = this.a;
            if (map != null) {
                return map;
            }
            Map<K, h0.b<V>> mapD = j1.d();
            this.a = mapD;
            return mapD;
        }

        h0.b<V> c(int i) {
            return j0.n(i);
        }

        public c<K, V> d(K k, V v) {
            p.a(k, v);
            h0.b<V> bVarC = b().get(k);
            if (bVarC == null) {
                bVarC = c(this.d);
                b().put(k, bVarC);
            }
            bVarC.a(v);
            return this;
        }
    }

    private static class d<K, V> extends h0<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;
        final m0<K, V> b;

        d(m0<K, V> m0Var) {
            this.b = m0Var;
        }

        @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.b.f(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: h */
        public b2<Map.Entry<K, V>> iterator() {
            return this.b.m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.b.size();
        }

        @Override // com.google.common.collect.h0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    static class e {
        static final s1.b<? super m0<?, ?>> a = s1.a(m0.class, "map");
        static final s1.b<? super m0<?, ?>> b = s1.a(m0.class, "size");
    }

    class f extends n0<K> {
        f() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use KeysSerializedForm");
        }

        @Override // com.google.common.collect.a1
        public int U1(Object obj) {
            h0<V> h0Var = m0.this.f.get(obj);
            if (h0Var == null) {
                return 0;
            }
            return h0Var.size();
        }

        @Override // com.google.common.collect.n0, com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return m0.this.containsKey(obj);
        }

        @Override // com.google.common.collect.h0
        boolean g() {
            return true;
        }

        @Override // com.google.common.collect.n0, com.google.common.collect.a1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public p0<K> C1() {
            return m0.this.keySet();
        }

        @Override // com.google.common.collect.n0
        a1.a<K> o(int i) {
            Map.Entry<K, ? extends h0<V>> entry = m0.this.f.entrySet().a().get(i);
            return b1.f(entry.getKey(), entry.getValue().size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.a1
        public int size() {
            return m0.this.size();
        }

        @Override // com.google.common.collect.n0, com.google.common.collect.h0
        Object writeReplace() {
            return new g(m0.this);
        }
    }

    private static final class g implements Serializable {
        final m0<?, ?> a;

        g(m0<?, ?> m0Var) {
            this.a = m0Var;
        }

        Object readResolve() {
            return this.a.b();
        }
    }

    private static final class h<K, V> extends h0<V> {
        private static final long serialVersionUID = 0;
        private final transient m0<K, V> b;

        h(m0<K, V> m0Var) {
            this.b = m0Var;
        }

        @Override // com.google.common.collect.h0
        int c(Object[] objArr, int i) {
            b2<? extends h0<V>> it = this.b.f.values().iterator();
            while (it.hasNext()) {
                i = it.next().c(objArr, i);
            }
            return i;
        }

        @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.b.g(obj);
        }

        @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: h */
        public b2<V> iterator() {
            return this.b.o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.b.size();
        }

        @Override // com.google.common.collect.h0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    m0(l0<K, ? extends h0<V>> l0Var, int i) {
        this.f = l0Var;
        this.g = i;
    }

    public static <K, V> m0<K, V> q(w0<? extends K, ? extends V> w0Var) {
        if (w0Var instanceof m0) {
            m0<K, V> m0Var = (m0) w0Var;
            if (!m0Var.x()) {
                return m0Var;
            }
        }
        return k0.E(w0Var);
    }

    @Override // com.google.common.collect.w0
    @Deprecated
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public h0<V> d(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b2<V> o() {
        return new b();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.w0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public h0<V> values() {
        return (h0) super.values();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.w0
    @Deprecated
    public final boolean c(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.w0
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.w0
    public boolean containsKey(Object obj) {
        return this.f.containsKey(obj);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.w0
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

    @Override // com.google.common.collect.g, com.google.common.collect.w0
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.g
    Set<K> j() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.g, com.google.common.collect.w0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public l0<K, Collection<V>> e() {
        return this.f;
    }

    @Override // com.google.common.collect.g, com.google.common.collect.w0
    @Deprecated
    public final boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public h0<Map.Entry<K, V>> i() {
        return new d(this);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.w0
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public n0<K> k() {
        return new f();
    }

    @Override // com.google.common.collect.w0
    public int size() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public h0<V> l() {
        return new h(this);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.w0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public h0<Map.Entry<K, V>> a() {
        return (h0) super.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public b2<Map.Entry<K, V>> m() {
        return new a();
    }

    @Override // com.google.common.collect.w0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public abstract h0<V> get(K k);

    boolean x() {
        return this.f.l();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.w0
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public p0<K> keySet() {
        return this.f.keySet();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.w0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public n0<K> b() {
        return (n0) super.b();
    }
}
