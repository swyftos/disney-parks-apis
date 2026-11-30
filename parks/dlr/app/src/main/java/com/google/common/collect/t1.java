package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class t1 {

    private static class a<K, V> extends com.google.common.collect.c<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.z<? extends List<V>> h;

        a(Map<K, Collection<V>> map, com.google.common.base.z<? extends List<V>> zVar) {
            super(map);
            this.h = (com.google.common.base.z) com.google.common.base.s.s(zVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.h = (com.google.common.base.z) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            F((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.h);
            objectOutputStream.writeObject(x());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.d
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public List<V> y() {
            return this.h.get();
        }

        @Override // com.google.common.collect.d, com.google.common.collect.g
        Map<K, Collection<V>> h() {
            return A();
        }

        @Override // com.google.common.collect.d, com.google.common.collect.g
        Set<K> j() {
            return B();
        }
    }

    static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        b() {
        }

        abstract r1<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a().f(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    static class c<K, V> extends h<K> {
        final r1<K, V> c;

        class a extends b3<Map.Entry<K, Collection<V>>, v1.a<K>> {

            /* JADX INFO: renamed from: com.google.common.collect.t1$c$a$a, reason: collision with other inner class name */
            class C0013a extends w1.a<K> {
                final /* synthetic */ Map.Entry a;
                final /* synthetic */ a b;

                C0013a(a aVar, Map.Entry entry) {
                    this.a = entry;
                    this.b = aVar;
                }

                @Override // com.google.common.collect.v1.a
                public int getCount() {
                    return ((Collection) this.a.getValue()).size();
                }

                @Override // com.google.common.collect.v1.a
                public K getElement() {
                    return (K) this.a.getKey();
                }
            }

            a(Iterator it) {
                super(it);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.b3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public v1.a<K> a(Map.Entry<K, Collection<V>> entry) {
                return new C0013a(this, entry);
            }
        }

        c(r1<K, V> r1Var) {
            this.c = r1Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.c.clear();
        }

        @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.v1
        public boolean contains(Object obj) {
            return this.c.containsKey(obj);
        }

        @Override // com.google.common.collect.v1
        public int count(Object obj) {
            Collection collection = (Collection) q1.D(this.c.e(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.h
        int e() {
            return this.c.e().size();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.v1
        public Set<K> elementSet() {
            return this.c.keySet();
        }

        @Override // com.google.common.collect.h
        Iterator<K> g() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.h
        Iterator<v1.a<K>> h() {
            return new a(this.c.e().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return q1.q(this.c.a().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.v1
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.v1
        public int y1(Object obj, int i) {
            r.b(i, "occurrences");
            if (i == 0) {
                return count(obj);
            }
            Collection collection = (Collection) q1.D(this.c.e(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i >= size) {
                collection.clear();
                return size;
            }
            Iterator it = collection.iterator();
            for (int i2 = 0; i2 < i; i2++) {
                it.next();
                it.remove();
            }
            return size;
        }
    }

    private static final class d<K, V1, V2> extends e<K, V1, V2> implements m1<K, V2> {
        d(m1<K, V1> m1Var, q1.n<? super K, ? super V1, V2> nVar) {
            super(m1Var, nVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.r1
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<V2> d(Object obj) {
            return q(obj, this.f.d(obj));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.t1.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public List<V2> q(K k, Collection<V1> collection) {
            return n1.o((List) collection, q1.e(this.g, k));
        }

        @Override // com.google.common.collect.t1.e, com.google.common.collect.r1
        public List<V2> get(K k) {
            return q(k, this.f.get(k));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class e<K, V1, V2> extends g<K, V2> {
        final r1<K, V1> f;
        final q1.n<? super K, ? super V1, V2> g;

        e(r1<K, V1> r1Var, q1.n<? super K, ? super V1, V2> nVar) {
            this.f = (r1) com.google.common.base.s.s(r1Var);
            this.g = (q1.n) com.google.common.base.s.s(nVar);
        }

        @Override // com.google.common.collect.g, com.google.common.collect.r1
        public boolean c(K k, Iterable<? extends V2> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.r1
        public void clear() {
            this.f.clear();
        }

        @Override // com.google.common.collect.r1
        public boolean containsKey(Object obj) {
            return this.f.containsKey(obj);
        }

        @Override // com.google.common.collect.r1
        public Collection<V2> get(K k) {
            throw null;
        }

        @Override // com.google.common.collect.g
        Map<K, Collection<V2>> h() {
            return q1.G(this.f.e(), new q1.n() { // from class: com.google.common.collect.u1
                @Override // com.google.common.collect.q1.n
                public final Object a(Object obj, Object obj2) {
                    return this.a.q(obj, (Collection) obj2);
                }
            });
        }

        @Override // com.google.common.collect.g
        Collection<Map.Entry<K, V2>> i() {
            return new g.a();
        }

        @Override // com.google.common.collect.g, com.google.common.collect.r1
        public boolean isEmpty() {
            return this.f.isEmpty();
        }

        @Override // com.google.common.collect.g
        Set<K> j() {
            return this.f.keySet();
        }

        @Override // com.google.common.collect.g
        v1<K> k() {
            return this.f.b();
        }

        @Override // com.google.common.collect.g
        Collection<V2> l() {
            return s.f(this.f.a(), q1.b(this.g));
        }

        @Override // com.google.common.collect.g
        Iterator<Map.Entry<K, V2>> m() {
            return i1.A(this.f.a().iterator(), q1.a(this.g));
        }

        @Override // com.google.common.collect.g, com.google.common.collect.r1
        public boolean put(K k, V2 v2) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Collection<V2> q(K k, Collection<V1> collection) {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.g, com.google.common.collect.r1
        public boolean remove(Object obj, Object obj2) {
            return get(obj).remove(obj2);
        }

        @Override // com.google.common.collect.r1
        public int size() {
            return this.f.size();
        }
    }

    static boolean a(r1<?, ?> r1Var, Object obj) {
        if (obj == r1Var) {
            return true;
        }
        if (obj instanceof r1) {
            return r1Var.e().equals(((r1) obj).e());
        }
        return false;
    }

    public static <K, V> w0<K, V> b(Iterable<V> iterable, com.google.common.base.k<? super V, K> kVar) {
        return c(iterable.iterator(), kVar);
    }

    public static <K, V> w0<K, V> c(Iterator<V> it, com.google.common.base.k<? super V, K> kVar) {
        com.google.common.base.s.s(kVar);
        w0.a aVarE = w0.E();
        while (it.hasNext()) {
            V next = it.next();
            com.google.common.base.s.t(next, it);
            aVarE.f(kVar.apply(next), next);
        }
        return aVarE.e();
    }

    public static <K, V> m1<K, V> d(Map<K, Collection<V>> map, com.google.common.base.z<? extends List<V>> zVar) {
        return new a(map, zVar);
    }

    public static <K, V1, V2> m1<K, V2> e(m1<K, V1> m1Var, q1.n<? super K, ? super V1, V2> nVar) {
        return new d(m1Var, nVar);
    }

    public static <K, V1, V2> m1<K, V2> f(m1<K, V1> m1Var, com.google.common.base.k<? super V1, V2> kVar) {
        com.google.common.base.s.s(kVar);
        return e(m1Var, q1.c(kVar));
    }
}
