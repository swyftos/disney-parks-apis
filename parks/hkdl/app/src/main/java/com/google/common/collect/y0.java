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

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class y0 {

    private static class a<K, V> extends com.google.common.collect.c<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.w<? extends List<V>> h;

        a(Map<K, Collection<V>> map, com.google.common.base.w<? extends List<V>> wVar) {
            super(map);
            this.h = (com.google.common.base.w) com.google.common.base.p.s(wVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.h = (com.google.common.base.w) object;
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
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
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

        abstract w0<K, V> a();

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
        final w0<K, V> c;

        class a extends z1<Map.Entry<K, Collection<V>>, a1.a<K>> {

            /* JADX INFO: renamed from: com.google.common.collect.y0$c$a$a, reason: collision with other inner class name */
            class C0017a extends b1.a<K> {
                final /* synthetic */ Map.Entry a;
                final /* synthetic */ a b;

                C0017a(a aVar, Map.Entry entry) {
                    this.a = entry;
                    this.b = aVar;
                }

                @Override // com.google.common.collect.a1.a
                public int getCount() {
                    return ((Collection) this.a.getValue()).size();
                }

                @Override // com.google.common.collect.a1.a
                public K getElement() {
                    return (K) this.a.getKey();
                }
            }

            a(Iterator it) {
                super(it);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.z1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a1.a<K> a(Map.Entry<K, Collection<V>> entry) {
                return new C0017a(this, entry);
            }
        }

        c(w0<K, V> w0Var) {
            this.c = w0Var;
        }

        @Override // com.google.common.collect.h, com.google.common.collect.a1
        public Set<K> C1() {
            return this.c.keySet();
        }

        @Override // com.google.common.collect.a1
        public int U1(Object obj) {
            Collection collection = (Collection) v0.u(this.c.e(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.c.clear();
        }

        @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.a1
        public boolean contains(Object obj) {
            return this.c.containsKey(obj);
        }

        @Override // com.google.common.collect.h
        int d() {
            return this.c.e().size();
        }

        @Override // com.google.common.collect.h
        Iterator<K> e() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.h
        Iterator<a1.a<K>> f() {
            return new a(this.c.e().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return v0.m(this.c.a().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.a1
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.a1
        public int y1(Object obj, int i) {
            p.b(i, "occurrences");
            if (i == 0) {
                return U1(obj);
            }
            Collection collection = (Collection) v0.u(this.c.e(), obj);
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

    private static final class d<K, V1, V2> extends e<K, V1, V2> implements t0<K, V2> {
        d(t0<K, V1> t0Var, v0.l<? super K, ? super V1, V2> lVar) {
            super(t0Var, lVar);
        }

        @Override // com.google.common.collect.y0.e, com.google.common.collect.w0
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<V2> get(K k) {
            return q(k, this.f.get(k));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.w0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public List<V2> d(Object obj) {
            return q(obj, this.f.d(obj));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.y0.e
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public List<V2> q(K k, Collection<V1> collection) {
            return u0.n((List) collection, v0.e(this.g, k));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class e<K, V1, V2> extends g<K, V2> {
        final w0<K, V1> f;
        final v0.l<? super K, ? super V1, V2> g;

        e(w0<K, V1> w0Var, v0.l<? super K, ? super V1, V2> lVar) {
            this.f = (w0) com.google.common.base.p.s(w0Var);
            this.g = (v0.l) com.google.common.base.p.s(lVar);
        }

        @Override // com.google.common.collect.g, com.google.common.collect.w0
        public boolean c(K k, Iterable<? extends V2> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.w0
        public void clear() {
            this.f.clear();
        }

        @Override // com.google.common.collect.w0
        public boolean containsKey(Object obj) {
            return this.f.containsKey(obj);
        }

        @Override // com.google.common.collect.w0
        public Collection<V2> get(K k) {
            throw null;
        }

        @Override // com.google.common.collect.g
        Map<K, Collection<V2>> h() {
            return v0.x(this.f.e(), new v0.l() { // from class: com.google.common.collect.z0
                @Override // com.google.common.collect.v0.l
                public final Object a(Object obj, Object obj2) {
                    return this.a.q(obj, (Collection) obj2);
                }
            });
        }

        @Override // com.google.common.collect.g
        Collection<Map.Entry<K, V2>> i() {
            return new g.a();
        }

        @Override // com.google.common.collect.g, com.google.common.collect.w0
        public boolean isEmpty() {
            return this.f.isEmpty();
        }

        @Override // com.google.common.collect.g
        Set<K> j() {
            return this.f.keySet();
        }

        @Override // com.google.common.collect.g
        a1<K> k() {
            return this.f.b();
        }

        @Override // com.google.common.collect.g
        Collection<V2> l() {
            return q.f(this.f.a(), v0.b(this.g));
        }

        @Override // com.google.common.collect.g
        Iterator<Map.Entry<K, V2>> m() {
            return s0.A(this.f.a().iterator(), v0.a(this.g));
        }

        @Override // com.google.common.collect.g, com.google.common.collect.w0
        public boolean put(K k, V2 v2) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Collection<V2> q(K k, Collection<V1> collection) {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.g, com.google.common.collect.w0
        public boolean remove(Object obj, Object obj2) {
            return get(obj).remove(obj2);
        }

        @Override // com.google.common.collect.w0
        public int size() {
            return this.f.size();
        }
    }

    static boolean a(w0<?, ?> w0Var, Object obj) {
        if (obj == w0Var) {
            return true;
        }
        if (obj instanceof w0) {
            return w0Var.e().equals(((w0) obj).e());
        }
        return false;
    }

    public static <K, V> k0<K, V> b(Iterable<V> iterable, com.google.common.base.h<? super V, K> hVar) {
        return c(iterable.iterator(), hVar);
    }

    public static <K, V> k0<K, V> c(Iterator<V> it, com.google.common.base.h<? super V, K> hVar) {
        com.google.common.base.p.s(hVar);
        k0.a aVarD = k0.D();
        while (it.hasNext()) {
            V next = it.next();
            com.google.common.base.p.t(next, it);
            aVarD.f(hVar.apply(next), next);
        }
        return aVarD.e();
    }

    public static <K, V> t0<K, V> d(Map<K, Collection<V>> map, com.google.common.base.w<? extends List<V>> wVar) {
        return new a(map, wVar);
    }

    public static <K, V1, V2> t0<K, V2> e(t0<K, V1> t0Var, v0.l<? super K, ? super V1, V2> lVar) {
        return new d(t0Var, lVar);
    }

    public static <K, V1, V2> t0<K, V2> f(t0<K, V1> t0Var, com.google.common.base.h<? super V1, V2> hVar) {
        com.google.common.base.p.s(hVar);
        return e(t0Var, v0.c(hVar));
    }
}
