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

/* JADX INFO: loaded from: classes34.dex */
public abstract class e1<K, V> extends q<K, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final transient a1<K, ? extends v0<V>> f;
    final transient int g;

    class a extends i3<Map.Entry<K, V>> {
        final Iterator<? extends Map.Entry<K, ? extends v0<V>>> a;
        K b = null;
        Iterator<V> c = l1.j();

        a() {
            this.a = e1.this.f.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!this.c.hasNext()) {
                Map.Entry<K, ? extends v0<V>> next = this.a.next();
                this.b = next.getKey();
                this.c = next.getValue().iterator();
            }
            K k = this.b;
            Objects.requireNonNull(k);
            return t1.m(k, this.c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c.hasNext() || this.a.hasNext();
        }
    }

    class b extends i3<V> {
        Iterator<? extends v0<V>> a;
        Iterator<V> b = l1.j();

        b() {
            this.a = e1.this.f.values().iterator();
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
        Map<K, v0.b<V>> a;
        Comparator<? super K> b;
        Comparator<? super V> c;
        int d = 4;

        public e1<K, V> a() {
            Map<K, v0.b<V>> map = this.a;
            if (map == null) {
                return z0.I();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.b;
            if (comparator != null) {
                collectionEntrySet = g2.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
            }
            return z0.F(collectionEntrySet, this.c);
        }

        Map<K, v0.b<V>> b() {
            Map<K, v0.b<V>> map = this.a;
            if (map != null) {
                return map;
            }
            Map<K, v0.b<V>> mapG = h2.g();
            this.a = mapG;
            return mapG;
        }

        v0.b<V> c(int i) {
            return y0.p(i);
        }

        public c<K, V> d(K k, V v) {
            t.a(k, v);
            v0.b<V> bVarC = b().get(k);
            if (bVarC == null) {
                bVarC = c(this.d);
                b().put(k, bVarC);
            }
            bVarC.a(v);
            return this;
        }
    }

    private static class d<K, V> extends v0<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;
        final e1<K, V> b;

        d(e1<K, V> e1Var) {
            this.b = e1Var;
        }

        @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.b.f(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: j */
        public i3<Map.Entry<K, V>> iterator() {
            return this.b.m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.b.size();
        }

        @Override // com.google.common.collect.v0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    static class e {
        static final t2.b<? super e1<?, ?>> a = t2.a(e1.class, "map");
        static final t2.b<? super e1<?, ?>> b = t2.a(e1.class, "size");
    }

    class f extends f1<K> {
        f() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use KeysSerializedForm");
        }

        @Override // com.google.common.collect.f1, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return e1.this.containsKey(obj);
        }

        @Override // com.google.common.collect.y1
        public int count(Object obj) {
            v0<V> v0Var = e1.this.f.get(obj);
            if (v0Var == null) {
                return 0;
            }
            return v0Var.size();
        }

        @Override // com.google.common.collect.v0
        boolean i() {
            return true;
        }

        @Override // com.google.common.collect.f1, com.google.common.collect.y1
        /* JADX INFO: renamed from: o */
        public h1<K> elementSet() {
            return e1.this.keySet();
        }

        @Override // com.google.common.collect.f1
        y1.a<K> q(int i) {
            Map.Entry<K, ? extends v0<V>> entry = e1.this.f.entrySet().a().get(i);
            return z1.f(entry.getKey(), entry.getValue().size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y1
        public int size() {
            return e1.this.size();
        }

        @Override // com.google.common.collect.f1, com.google.common.collect.v0
        Object writeReplace() {
            return new g(e1.this);
        }
    }

    private static final class g implements Serializable {
        final e1<?, ?> a;

        g(e1<?, ?> e1Var) {
            this.a = e1Var;
        }

        Object readResolve() {
            return this.a.b();
        }
    }

    private static final class h<K, V> extends v0<V> {
        private static final long serialVersionUID = 0;
        private final transient e1<K, V> b;

        h(e1<K, V> e1Var) {
            this.b = e1Var;
        }

        @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.b.g(obj);
        }

        @Override // com.google.common.collect.v0
        int d(Object[] objArr, int i) {
            i3<? extends v0<V>> it = this.b.f.values().iterator();
            while (it.hasNext()) {
                i = it.next().d(objArr, i);
            }
            return i;
        }

        @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: j */
        public i3<V> iterator() {
            return this.b.o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.b.size();
        }

        @Override // com.google.common.collect.v0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    e1(a1<K, ? extends v0<V>> a1Var, int i) {
        this.f = a1Var;
        this.g = i;
    }

    public static <K, V> e1<K, V> q(u1<? extends K, ? extends V> u1Var) {
        if (u1Var instanceof e1) {
            e1<K, V> e1Var = (e1) u1Var;
            if (!e1Var.x()) {
                return e1Var;
            }
        }
        return z0.E(u1Var);
    }

    @Override // com.google.common.collect.u1
    @Deprecated
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public v0<V> d(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public i3<V> o() {
        return new b();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public v0<V> values() {
        return (v0) super.values();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    @Deprecated
    public final boolean c(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.u1
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.u1
    public boolean containsKey(Object obj) {
        return this.f.containsKey(obj);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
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

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.g
    Set<K> j() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    /* JADX INFO: renamed from: p */
    public a1<K, Collection<V>> e() {
        return this.f;
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    @Deprecated
    public final boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public v0<Map.Entry<K, V>> i() {
        return new d(this);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public f1<K> k() {
        return new f();
    }

    @Override // com.google.common.collect.u1
    public int size() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public v0<V> l() {
        return new h(this);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public v0<Map.Entry<K, V>> a() {
        return (v0) super.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.g
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public i3<Map.Entry<K, V>> m() {
        return new a();
    }

    @Override // com.google.common.collect.u1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public abstract v0<V> get(K k);

    boolean x() {
        return this.f.m();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public h1<K> keySet() {
        return this.f.keySet();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public f1<K> b() {
        return (f1) super.b();
    }
}
