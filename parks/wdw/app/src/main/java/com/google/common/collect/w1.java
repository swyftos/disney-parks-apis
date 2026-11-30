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

/* JADX INFO: loaded from: classes34.dex */
public final class w1 {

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
            E((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.h);
            objectOutputStream.writeObject(w());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.d
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public List<V> x() {
            return this.h.get();
        }

        @Override // com.google.common.collect.d, com.google.common.collect.g
        Map<K, Collection<V>> h() {
            return z();
        }

        @Override // com.google.common.collect.d, com.google.common.collect.g
        Set<K> j() {
            return A();
        }
    }

    static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        b() {
        }

        abstract u1<K, V> a();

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
        final u1<K, V> c;

        class a extends f3<Map.Entry<K, Collection<V>>, y1.a<K>> {

            /* JADX INFO: renamed from: com.google.common.collect.w1$c$a$a, reason: collision with other inner class name */
            class C0019a extends z1.a<K> {
                final /* synthetic */ Map.Entry a;
                final /* synthetic */ a b;

                C0019a(a aVar, Map.Entry entry) {
                    this.a = entry;
                    this.b = aVar;
                }

                @Override // com.google.common.collect.y1.a
                public int getCount() {
                    return ((Collection) this.a.getValue()).size();
                }

                @Override // com.google.common.collect.y1.a
                public K getElement() {
                    return (K) this.a.getKey();
                }
            }

            a(Iterator it) {
                super(it);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.f3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public y1.a<K> a(Map.Entry<K, Collection<V>> entry) {
                return new C0019a(this, entry);
            }
        }

        c(u1<K, V> u1Var) {
            this.c = u1Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.c.clear();
        }

        @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y1
        public boolean contains(Object obj) {
            return this.c.containsKey(obj);
        }

        @Override // com.google.common.collect.y1
        public int count(Object obj) {
            Collection collection = (Collection) t1.E(this.c.e(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.h
        int e() {
            return this.c.e().size();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.y1
        public Set<K> elementSet() {
            return this.c.keySet();
        }

        @Override // com.google.common.collect.h
        Iterator<K> g() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.h
        Iterator<y1.a<K>> h() {
            return new a(this.c.e().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return t1.q(this.c.a().iterator());
        }

        @Override // com.google.common.collect.h, com.google.common.collect.y1
        public int s1(Object obj, int i) {
            t.b(i, "occurrences");
            if (i == 0) {
                return count(obj);
            }
            Collection collection = (Collection) t1.E(this.c.e(), obj);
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

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y1
        public int size() {
            return this.c.size();
        }
    }

    private static final class d<K, V1, V2> extends e<K, V1, V2> implements p1<K, V2> {
        d(p1<K, V1> p1Var, t1.n<? super K, ? super V1, V2> nVar) {
            super(p1Var, nVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.u1
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<V2> d(Object obj) {
            return q(obj, this.f.d(obj));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.w1.e
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public List<V2> q(K k, Collection<V1> collection) {
            return q1.o((List) collection, t1.e(this.g, k));
        }

        @Override // com.google.common.collect.w1.e, com.google.common.collect.u1
        public List<V2> get(K k) {
            return q(k, this.f.get(k));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class e<K, V1, V2> extends g<K, V2> {
        final u1<K, V1> f;
        final t1.n<? super K, ? super V1, V2> g;

        e(u1<K, V1> u1Var, t1.n<? super K, ? super V1, V2> nVar) {
            this.f = (u1) com.google.common.base.s.s(u1Var);
            this.g = (t1.n) com.google.common.base.s.s(nVar);
        }

        @Override // com.google.common.collect.g, com.google.common.collect.u1
        public boolean c(K k, Iterable<? extends V2> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u1
        public void clear() {
            this.f.clear();
        }

        @Override // com.google.common.collect.u1
        public boolean containsKey(Object obj) {
            return this.f.containsKey(obj);
        }

        @Override // com.google.common.collect.u1
        public Collection<V2> get(K k) {
            throw null;
        }

        @Override // com.google.common.collect.g
        Map<K, Collection<V2>> h() {
            return t1.H(this.f.e(), new t1.n() { // from class: com.google.common.collect.x1
                @Override // com.google.common.collect.t1.n
                public final Object a(Object obj, Object obj2) {
                    return this.a.q(obj, (Collection) obj2);
                }
            });
        }

        @Override // com.google.common.collect.g
        Collection<Map.Entry<K, V2>> i() {
            return new g.a();
        }

        @Override // com.google.common.collect.g, com.google.common.collect.u1
        public boolean isEmpty() {
            return this.f.isEmpty();
        }

        @Override // com.google.common.collect.g
        Set<K> j() {
            return this.f.keySet();
        }

        @Override // com.google.common.collect.g
        y1<K> k() {
            return this.f.b();
        }

        @Override // com.google.common.collect.g
        Collection<V2> l() {
            return u.f(this.f.a(), t1.b(this.g));
        }

        @Override // com.google.common.collect.g
        Iterator<Map.Entry<K, V2>> m() {
            return l1.A(this.f.a().iterator(), t1.a(this.g));
        }

        @Override // com.google.common.collect.g, com.google.common.collect.u1
        public boolean put(K k, V2 v2) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Collection<V2> q(K k, Collection<V1> collection) {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.g, com.google.common.collect.u1
        public boolean remove(Object obj, Object obj2) {
            return get(obj).remove(obj2);
        }

        @Override // com.google.common.collect.u1
        public int size() {
            return this.f.size();
        }
    }

    static boolean a(u1<?, ?> u1Var, Object obj) {
        if (obj == u1Var) {
            return true;
        }
        if (obj instanceof u1) {
            return u1Var.e().equals(((u1) obj).e());
        }
        return false;
    }

    public static <K, V> z0<K, V> b(Iterable<V> iterable, com.google.common.base.k<? super V, K> kVar) {
        return c(iterable.iterator(), kVar);
    }

    public static <K, V> z0<K, V> c(Iterator<V> it, com.google.common.base.k<? super V, K> kVar) {
        com.google.common.base.s.s(kVar);
        z0.a aVarD = z0.D();
        while (it.hasNext()) {
            V next = it.next();
            com.google.common.base.s.t(next, it);
            aVarD.f(kVar.apply(next), next);
        }
        return aVarD.e();
    }

    public static <K, V> p1<K, V> d(Map<K, Collection<V>> map, com.google.common.base.z<? extends List<V>> zVar) {
        return new a(map, zVar);
    }

    public static <K, V1, V2> p1<K, V2> e(p1<K, V1> p1Var, t1.n<? super K, ? super V1, V2> nVar) {
        return new d(p1Var, nVar);
    }

    public static <K, V1, V2> p1<K, V2> f(p1<K, V1> p1Var, com.google.common.base.k<? super V1, V2> kVar) {
        com.google.common.base.s.s(kVar);
        return e(p1Var, t1.c(kVar));
    }
}
