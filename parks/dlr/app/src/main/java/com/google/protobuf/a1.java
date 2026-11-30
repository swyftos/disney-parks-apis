package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class a1<K, V> extends c1 implements r1 {
    private volatile boolean a;
    private volatile d b;
    private c<K, V> c;
    private List<h1> d;
    private final a<K, V> e;

    private interface a<K, V> {
        h1 a(K k, V v);

        h1 b();

        void c(h1 h1Var, Map<K, V> map);
    }

    private static class b<K, V> implements a<K, V> {
        private final y0<K, V> a;

        public b(y0<K, V> y0Var) {
            this.a = y0Var;
        }

        @Override // com.google.protobuf.a1.a
        public h1 a(K k, V v) {
            return this.a.newBuilderForType().A(k).C(v).buildPartial();
        }

        @Override // com.google.protobuf.a1.a
        public h1 b() {
            return this.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.a1.a
        public void c(h1 h1Var, Map<K, V> map) {
            y0 y0Var = (y0) h1Var;
            map.put(y0Var.n(), y0Var.p());
        }
    }

    static class c<K, V> implements Map<K, V> {
        private final r1 a;
        private final Map<K, V> b;

        private static class a<E> implements Collection<E> {
            private final r1 a;
            private final Collection<E> b;

            a(r1 r1Var, Collection<E> collection) {
                this.a = r1Var;
                this.b = collection;
            }

            @Override // java.util.Collection
            public boolean add(E e) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public boolean addAll(Collection<? extends E> collection) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public void clear() {
                this.a.a();
                this.b.clear();
            }

            @Override // java.util.Collection
            public boolean contains(Object obj) {
                return this.b.contains(obj);
            }

            @Override // java.util.Collection
            public boolean containsAll(Collection<?> collection) {
                return this.b.containsAll(collection);
            }

            @Override // java.util.Collection
            public boolean equals(Object obj) {
                return this.b.equals(obj);
            }

            @Override // java.util.Collection
            public int hashCode() {
                return this.b.hashCode();
            }

            @Override // java.util.Collection
            public boolean isEmpty() {
                return this.b.isEmpty();
            }

            @Override // java.util.Collection, java.lang.Iterable
            public Iterator<E> iterator() {
                return new b(this.a, this.b.iterator());
            }

            @Override // java.util.Collection
            public boolean remove(Object obj) {
                this.a.a();
                return this.b.remove(obj);
            }

            @Override // java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                this.a.a();
                return this.b.removeAll(collection);
            }

            @Override // java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                this.a.a();
                return this.b.retainAll(collection);
            }

            @Override // java.util.Collection
            public int size() {
                return this.b.size();
            }

            @Override // java.util.Collection
            public Object[] toArray() {
                return this.b.toArray();
            }

            public String toString() {
                return this.b.toString();
            }

            @Override // java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                return (T[]) this.b.toArray(tArr);
            }
        }

        private static class b<E> implements Iterator<E> {
            private final r1 a;
            private final Iterator<E> b;

            b(r1 r1Var, Iterator<E> it) {
                this.a = r1Var;
                this.b = it;
            }

            public boolean equals(Object obj) {
                return this.b.equals(obj);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b.hasNext();
            }

            public int hashCode() {
                return this.b.hashCode();
            }

            @Override // java.util.Iterator
            public E next() {
                return this.b.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.a();
                this.b.remove();
            }

            public String toString() {
                return this.b.toString();
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.a1$c$c, reason: collision with other inner class name */
        private static class C0007c<E> implements Set<E> {
            private final r1 a;
            private final Set<E> b;

            C0007c(r1 r1Var, Set<E> set) {
                this.a = r1Var;
                this.b = set;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(E e) {
                this.a.a();
                return this.b.add(e);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(Collection<? extends E> collection) {
                this.a.a();
                return this.b.addAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.a.a();
                this.b.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object obj) {
                return this.b.contains(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(Collection<?> collection) {
                return this.b.containsAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean equals(Object obj) {
                return this.b.equals(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public int hashCode() {
                return this.b.hashCode();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.b.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public Iterator<E> iterator() {
                return new b(this.a, this.b.iterator());
            }

            @Override // java.util.Set, java.util.Collection
            public boolean remove(Object obj) {
                this.a.a();
                return this.b.remove(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                this.a.a();
                return this.b.removeAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                this.a.a();
                return this.b.retainAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public int size() {
                return this.b.size();
            }

            @Override // java.util.Set, java.util.Collection
            public Object[] toArray() {
                return this.b.toArray();
            }

            public String toString() {
                return this.b.toString();
            }

            @Override // java.util.Set, java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                return (T[]) this.b.toArray(tArr);
            }
        }

        c(r1 r1Var, Map<K, V> map) {
            this.a = r1Var;
            this.b = map;
        }

        @Override // java.util.Map
        public void clear() {
            this.a.a();
            this.b.clear();
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return this.b.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return this.b.containsValue(obj);
        }

        @Override // java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new C0007c(this.a, this.b.entrySet());
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return this.b.equals(obj);
        }

        @Override // java.util.Map
        public V get(Object obj) {
            return this.b.get(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return this.b.hashCode();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.b.isEmpty();
        }

        @Override // java.util.Map
        public Set<K> keySet() {
            return new C0007c(this.a, this.b.keySet());
        }

        @Override // java.util.Map
        public V put(K k, V v) {
            this.a.a();
            m0.a(k);
            m0.a(v);
            return this.b.put(k, v);
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            this.a.a();
            for (K k : map.keySet()) {
                m0.a(k);
                m0.a(map.get(k));
            }
            this.b.putAll(map);
        }

        @Override // java.util.Map
        public V remove(Object obj) {
            this.a.a();
            return this.b.remove(obj);
        }

        @Override // java.util.Map
        public int size() {
            return this.b.size();
        }

        public String toString() {
            return this.b.toString();
        }

        @Override // java.util.Map
        public Collection<V> values() {
            return new a(this.a, this.b.values());
        }
    }

    private enum d {
        MAP,
        LIST,
        BOTH
    }

    private a1(a<K, V> aVar, d dVar, Map<K, V> map) {
        this.e = aVar;
        this.a = true;
        this.b = dVar;
        this.c = new c<>(this, map);
        this.d = null;
    }

    private h1 f(K k, V v) {
        return this.e.a(k, v);
    }

    private c<K, V> g(List<h1> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<h1> it = list.iterator();
        while (it.hasNext()) {
            i(it.next(), linkedHashMap);
        }
        return new c<>(this, linkedHashMap);
    }

    private List<h1> h(c<K, V> cVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<K, V> entry : cVar.entrySet()) {
            arrayList.add(f(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    private void i(h1 h1Var, Map<K, V> map) {
        this.e.c(h1Var, map);
    }

    public static <K, V> a1<K, V> k(y0<K, V> y0Var) {
        return new a1<>(y0Var, d.MAP, Collections.EMPTY_MAP);
    }

    public static <K, V> a1<K, V> q(y0<K, V> y0Var) {
        return new a1<>(y0Var, d.MAP, new LinkedHashMap());
    }

    @Override // com.google.protobuf.r1
    public void a() {
        if (!n()) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.c1
    List<h1> b() {
        d dVar = this.b;
        d dVar2 = d.MAP;
        if (dVar == dVar2) {
            synchronized (this) {
                try {
                    if (this.b == dVar2) {
                        this.d = h(this.c);
                        this.b = d.BOTH;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableList(this.d);
    }

    @Override // com.google.protobuf.c1
    h1 c() {
        return this.e.b();
    }

    @Override // com.google.protobuf.c1
    List<h1> d() {
        d dVar = this.b;
        d dVar2 = d.LIST;
        if (dVar != dVar2) {
            if (this.b == d.MAP) {
                this.d = h(this.c);
            }
            this.c = null;
            this.b = dVar2;
        }
        return this.d;
    }

    public void e() {
        this.c = new c<>(this, new LinkedHashMap());
        this.b = d.MAP;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a1) {
            return b1.l(l(), ((a1) obj).l());
        }
        return false;
    }

    public int hashCode() {
        return b1.b(l());
    }

    public a1<K, V> j() {
        return new a1<>(this.e, d.MAP, b1.h(l()));
    }

    public Map<K, V> l() {
        d dVar = this.b;
        d dVar2 = d.LIST;
        if (dVar == dVar2) {
            synchronized (this) {
                try {
                    if (this.b == dVar2) {
                        this.c = g(this.d);
                        this.b = d.BOTH;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableMap(this.c);
    }

    public Map<K, V> m() {
        d dVar = this.b;
        d dVar2 = d.MAP;
        if (dVar != dVar2) {
            if (this.b == d.LIST) {
                this.c = g(this.d);
            }
            this.d = null;
            this.b = dVar2;
        }
        return this.c;
    }

    public boolean n() {
        return this.a;
    }

    public void o() {
        this.a = false;
    }

    public void p(a1<K, V> a1Var) {
        m().putAll(b1.h(a1Var.l()));
    }

    private a1(y0<K, V> y0Var, d dVar, Map<K, V> map) {
        this(new b(y0Var), dVar, map);
    }
}
