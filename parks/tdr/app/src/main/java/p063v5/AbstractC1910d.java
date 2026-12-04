package p063v5;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import p059u5.m;

/* JADX INFO: renamed from: v5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class AbstractC1910d<K, V> extends AbstractC1912f<K, V> implements Serializable {
    private transient Map<K, Collection<V>> e;
    private transient int f;

    /* JADX INFO: renamed from: v5.d$b */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class b extends AbstractC1910d<K, V>.AbstractC0116d<Map.Entry<K, V>> {
        b(AbstractC1910d abstractC1910d) {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063v5.AbstractC1910d.AbstractC0116d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(K k, V v) {
            return D.d(k, v);
        }
    }

    /* JADX INFO: renamed from: v5.d$c */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class c extends D.f<K, Collection<V>> {
        final transient Map<K, Collection<V>> c;

        /* JADX INFO: renamed from: v5.d$c$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a extends D.c<K, Collection<V>> {
            a() {
            }

            @Override // v5.D.c
            Map<K, Collection<V>> a() {
                return c.this;
            }

            @Override // v5.D.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C1915i.c(c.this.c.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC1910d.this.x(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: v5.d$c$b */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class b implements Iterator<Map.Entry<K, Collection<V>>> {
            final Iterator<Map.Entry<K, Collection<V>>> a;
            Collection<V> b;

            b() {
                this.a = c.this.c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.a.next();
                this.b = next.getValue();
                return c.this.e(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                m.p(this.b != null, "no calls to next() since the last call to remove()");
                this.a.remove();
                AbstractC1910d.q(AbstractC1910d.this, this.b.size());
                this.b.clear();
                this.b = null;
            }
        }

        c(Map<K, Collection<V>> map) {
            this.c = map;
        }

        @Override // v5.D.f
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) D.g(this.c, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC1910d.this.z(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.c == AbstractC1910d.this.e) {
                AbstractC1910d.this.clear();
            } else {
                C1929x.c(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return D.f(this.c, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            Collection<V> collectionRemove = this.c.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionS = AbstractC1910d.this.s();
            collectionS.addAll(collectionRemove);
            AbstractC1910d.q(AbstractC1910d.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionS;
        }

        Map.Entry<K, Collection<V>> e(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return D.d(key, AbstractC1910d.this.z(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC1910d.this.j();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.c.toString();
        }
    }

    /* JADX INFO: renamed from: v5.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private abstract class AbstractC0116d<T> implements Iterator<T> {
        final Iterator<Map.Entry<K, Collection<V>>> a;
        K b = null;
        Collection<V> c = null;
        Iterator<V> d = C1929x.f();

        AbstractC0116d() {
            this.a = AbstractC1910d.this.e.entrySet().iterator();
        }

        abstract T a(K k, V v);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext() || this.d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.a.next();
                this.b = next.getKey();
                Collection<V> value = next.getValue();
                this.c = value;
                this.d = value.iterator();
            }
            return a(J.a(this.b), this.d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.d.remove();
            Collection<V> collection = this.c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.a.remove();
            }
            AbstractC1910d.o(AbstractC1910d.this);
        }
    }

    /* JADX INFO: renamed from: v5.d$e */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class e extends D.d<K, Collection<V>> {

        /* JADX INFO: renamed from: v5.d$e$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a implements Iterator<K> {
            Map.Entry<K, Collection<V>> a;
            final /* synthetic */ Iterator b;

            a(Iterator it) {
                this.b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.b.next();
                this.a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                m.p(this.a != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.a.getValue();
                this.b.remove();
                AbstractC1910d.q(AbstractC1910d.this, value.size());
                value.clear();
                this.a = null;
            }
        }

        e(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1929x.c(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return a().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || a().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return a().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection<V> collectionRemove = a().remove(obj);
            if (collectionRemove != null) {
                size = collectionRemove.size();
                collectionRemove.clear();
                AbstractC1910d.q(AbstractC1910d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: v5.d$f */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private final class f extends AbstractC1910d<K, V>.i implements NavigableMap<K, Collection<V>> {
        f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = h().ceilingEntry(k);
            if (entryCeilingEntry == null) {
                return null;
            }
            return e(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return h().ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(h().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = h().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return e(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k) {
            Map.Entry<K, Collection<V>> entryFloorEntry = h().floorEntry(k);
            if (entryFloorEntry == null) {
                return null;
            }
            return e(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return h().floorKey(k);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k) {
            Map.Entry<K, Collection<V>> entryHigherEntry = h().higherEntry(k);
            if (entryHigherEntry == null) {
                return null;
            }
            return e(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return h().higherKey(k);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063v5.AbstractC1910d.i
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> f() {
            return new g(h());
        }

        @Override // p063v5.AbstractC1910d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> headMap(K k) {
            return headMap(k, false);
        }

        @Override // p063v5.AbstractC1910d.i, p063v5.AbstractC1910d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = h().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return e(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k) {
            Map.Entry<K, Collection<V>> entryLowerEntry = h().lowerEntry(k);
            if (entryLowerEntry == null) {
                return null;
            }
            return e(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return h().lowerKey(k);
        }

        Map.Entry<K, Collection<V>> m(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> collectionS = AbstractC1910d.this.s();
            collectionS.addAll(next.getValue());
            it.remove();
            return D.d(next.getKey(), AbstractC1910d.this.y(collectionS));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063v5.AbstractC1910d.i
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> h() {
            return (NavigableMap) super.h();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return g();
        }

        @Override // p063v5.AbstractC1910d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }

        @Override // p063v5.AbstractC1910d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> tailMap(K k) {
            return tailMap(k, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return m(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k, boolean z) {
            return new f(h().headMap(k, z));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k, boolean z, K k2, boolean z2) {
            return new f(h().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k, boolean z) {
            return new f(h().tailMap(k, z));
        }
    }

    /* JADX INFO: renamed from: v5.d$g */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private final class g extends AbstractC1910d<K, V>.j implements NavigableSet<K> {
        g(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k) {
            return d().ceilingKey(k);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(d().descendingMap());
        }

        @Override // java.util.NavigableSet
        public K floor(K k) {
            return d().floorKey(k);
        }

        @Override // p063v5.AbstractC1910d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> headSet(K k) {
            return headSet(k, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063v5.AbstractC1910d.j
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> d() {
            return (NavigableMap) super.d();
        }

        @Override // java.util.NavigableSet
        public K higher(K k) {
            return d().higherKey(k);
        }

        @Override // p063v5.AbstractC1910d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> subSet(K k, K k2) {
            return subSet(k, true, k2, false);
        }

        @Override // p063v5.AbstractC1910d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> tailSet(K k) {
            return tailSet(k, true);
        }

        @Override // java.util.NavigableSet
        public K lower(K k) {
            return d().lowerKey(k);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) C1929x.m(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) C1929x.m(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k, boolean z) {
            return new g(d().headMap(k, z));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k, boolean z, K k2, boolean z2) {
            return new g(d().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k, boolean z) {
            return new g(d().tailMap(k, z));
        }
    }

    /* JADX INFO: renamed from: v5.d$h */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class h extends AbstractC1910d<K, V>.l implements RandomAccess {
        h(AbstractC1910d abstractC1910d, K k, List<V> list, AbstractC1910d<K, V>.k kVar) {
            super(k, list, kVar);
        }
    }

    /* JADX INFO: renamed from: v5.d$i */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class i extends AbstractC1910d<K, V>.c implements SortedMap<K, Collection<V>> {
        SortedSet<K> e;

        i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return h().comparator();
        }

        SortedSet<K> f() {
            return new j(h());
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return h().firstKey();
        }

        @Override // p063v5.AbstractC1910d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: g */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.e;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetF = f();
            this.e = sortedSetF;
            return sortedSetF;
        }

        SortedMap<K, Collection<V>> h() {
            return (SortedMap) this.c;
        }

        public SortedMap<K, Collection<V>> headMap(K k) {
            return new i(h().headMap(k));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return h().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k, K k2) {
            return new i(h().subMap(k, k2));
        }

        public SortedMap<K, Collection<V>> tailMap(K k) {
            return new i(h().tailMap(k));
        }
    }

    /* JADX INFO: renamed from: v5.d$j */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class j extends AbstractC1910d<K, V>.e implements SortedSet<K> {
        j(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return d().comparator();
        }

        SortedMap<K, Collection<V>> d() {
            return (SortedMap) super.a();
        }

        @Override // java.util.SortedSet
        public K first() {
            return d().firstKey();
        }

        public SortedSet<K> headSet(K k) {
            return new j(d().headMap(k));
        }

        @Override // java.util.SortedSet
        public K last() {
            return d().lastKey();
        }

        public SortedSet<K> subSet(K k, K k2) {
            return new j(d().subMap(k, k2));
        }

        public SortedSet<K> tailSet(K k) {
            return new j(d().tailMap(k));
        }
    }

    protected AbstractC1910d(Map<K, Collection<V>> map) {
        m.d(map.isEmpty());
        this.e = map;
    }

    static /* synthetic */ int n(AbstractC1910d abstractC1910d) {
        int i2 = abstractC1910d.f;
        abstractC1910d.f = i2 + 1;
        return i2;
    }

    static /* synthetic */ int o(AbstractC1910d abstractC1910d) {
        int i2 = abstractC1910d.f;
        abstractC1910d.f = i2 - 1;
        return i2;
    }

    static /* synthetic */ int p(AbstractC1910d abstractC1910d, int i2) {
        int i3 = abstractC1910d.f + i2;
        abstractC1910d.f = i3;
        return i3;
    }

    static /* synthetic */ int q(AbstractC1910d abstractC1910d, int i2) {
        int i3 = abstractC1910d.f - i2;
        abstractC1910d.f = i3;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> w(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Object obj) {
        Collection collection = (Collection) D.h(this.e, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f -= size;
        }
    }

    final List<V> A(K k2, List<V> list, AbstractC1910d<K, V>.k kVar) {
        return list instanceof RandomAccess ? new h(this, k2, list, kVar) : new l(k2, list, kVar);
    }

    @Override // p063v5.AbstractC1912f, p063v5.E
    public Collection<Map.Entry<K, V>> a() {
        return super.a();
    }

    @Override // p063v5.E
    public void clear() {
        Iterator<Collection<V>> it = this.e.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.e.clear();
        this.f = 0;
    }

    @Override // p063v5.AbstractC1912f
    Collection<Map.Entry<K, V>> f() {
        return new AbstractC1912f.a();
    }

    @Override // p063v5.E
    public Collection<V> get(K k2) {
        Collection<V> collectionT = this.e.get(k2);
        if (collectionT == null) {
            collectionT = t(k2);
        }
        return z(k2, collectionT);
    }

    @Override // p063v5.AbstractC1912f
    Collection<V> h() {
        return new AbstractC1912f.b();
    }

    @Override // p063v5.AbstractC1912f
    Iterator<Map.Entry<K, V>> i() {
        return new b(this);
    }

    @Override // p063v5.AbstractC1912f
    Iterator<V> k() {
        return new a(this);
    }

    @Override // p063v5.E
    public boolean put(K k2, V v) {
        Collection<V> collection = this.e.get(k2);
        if (collection != null) {
            if (!collection.add(v)) {
                return false;
            }
            this.f++;
            return true;
        }
        Collection<V> collectionT = t(k2);
        if (!collectionT.add(v)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f++;
        this.e.put(k2, collectionT);
        return true;
    }

    abstract Collection<V> s();

    @Override // p063v5.E
    public int size() {
        return this.f;
    }

    Collection<V> t(K k2) {
        return s();
    }

    final Map<K, Collection<V>> u() {
        Map<K, Collection<V>> map = this.e;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.e);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.e) : new c(this.e);
    }

    final Set<K> v() {
        Map<K, Collection<V>> map = this.e;
        if (map instanceof NavigableMap) {
            return new g((NavigableMap) this.e);
        }
        return map instanceof SortedMap ? new j((SortedMap) this.e) : new e(this.e);
    }

    @Override // p063v5.AbstractC1912f, p063v5.E
    public Collection<V> values() {
        return super.values();
    }

    abstract <E> Collection<E> y(Collection<E> collection);

    abstract Collection<V> z(K k2, Collection<V> collection);

    /* JADX INFO: renamed from: v5.d$k */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class k extends AbstractCollection<V> {
        final K a;
        Collection<V> b;
        final AbstractC1910d<K, V>.k c;
        final Collection<V> d;

        k(K k, Collection<V> collection, AbstractC1910d<K, V>.k kVar) {
            this.a = k;
            this.b = collection;
            this.c = kVar;
            this.d = kVar == null ? null : kVar.g();
        }

        void a() {
            AbstractC1910d<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.a();
            } else {
                AbstractC1910d.this.e.put(this.a, this.b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v) {
            i();
            boolean zIsEmpty = this.b.isEmpty();
            boolean zAdd = this.b.add(v);
            if (zAdd) {
                AbstractC1910d.n(AbstractC1910d.this);
                if (zIsEmpty) {
                    a();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.b.addAll(collection);
            if (zAddAll) {
                AbstractC1910d.p(AbstractC1910d.this, this.b.size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.b.clear();
            AbstractC1910d.q(AbstractC1910d.this, size);
            j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            i();
            return this.b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            i();
            return this.b.containsAll(collection);
        }

        AbstractC1910d<K, V>.k d() {
            return this.c;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            i();
            return this.b.equals(obj);
        }

        Collection<V> g() {
            return this.b;
        }

        K h() {
            return this.a;
        }

        @Override // java.util.Collection
        public int hashCode() {
            i();
            return this.b.hashCode();
        }

        void i() {
            Collection<V> collection;
            AbstractC1910d<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.i();
                if (this.c.g() != this.d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.b.isEmpty() || (collection = (Collection) AbstractC1910d.this.e.get(this.a)) == null) {
                    return;
                }
                this.b = collection;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            i();
            return new a();
        }

        void j() {
            AbstractC1910d<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.j();
            } else if (this.b.isEmpty()) {
                AbstractC1910d.this.e.remove(this.a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            i();
            boolean zRemove = this.b.remove(obj);
            if (zRemove) {
                AbstractC1910d.o(AbstractC1910d.this);
                j();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.b.removeAll(collection);
            if (zRemoveAll) {
                AbstractC1910d.p(AbstractC1910d.this, this.b.size() - size);
                j();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            m.j(collection);
            int size = size();
            boolean zRetainAll = this.b.retainAll(collection);
            if (zRetainAll) {
                AbstractC1910d.p(AbstractC1910d.this, this.b.size() - size);
                j();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            i();
            return this.b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            i();
            return this.b.toString();
        }

        /* JADX INFO: renamed from: v5.d$k$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a implements Iterator<V> {
            final Iterator<V> a;
            final Collection<V> b;

            a() {
                Collection<V> collection = k.this.b;
                this.b = collection;
                this.a = AbstractC1910d.w(collection);
            }

            Iterator<V> a() {
                b();
                return this.a;
            }

            void b() {
                k.this.i();
                if (k.this.b != this.b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                b();
                return this.a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
                AbstractC1910d.o(AbstractC1910d.this);
                k.this.j();
            }

            a(Iterator<V> it) {
                this.b = k.this.b;
                this.a = it;
            }
        }
    }

    /* JADX INFO: renamed from: v5.d$l */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class l extends AbstractC1910d<K, V>.k implements List<V> {

        /* JADX INFO: renamed from: v5.d$l$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        private class a extends AbstractC1910d<K, V>.k.a implements ListIterator<V> {
            a() {
                super();
            }

            private ListIterator<V> c() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(V v) {
                boolean zIsEmpty = l.this.isEmpty();
                c().add(v);
                AbstractC1910d.n(AbstractC1910d.this);
                if (zIsEmpty) {
                    l.this.a();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return c().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v) {
                c().set(v);
            }

            public a(int i) {
                super(l.this.k().listIterator(i));
            }
        }

        l(K k, List<V> list, AbstractC1910d<K, V>.k kVar) {
            super(k, list, kVar);
        }

        @Override // java.util.List
        public void add(int i, V v) {
            i();
            boolean zIsEmpty = g().isEmpty();
            k().add(i, v);
            AbstractC1910d.n(AbstractC1910d.this);
            if (zIsEmpty) {
                a();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = k().addAll(i, collection);
            if (zAddAll) {
                AbstractC1910d.p(AbstractC1910d.this, g().size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public V get(int i) {
            i();
            return k().get(i);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            i();
            return k().indexOf(obj);
        }

        List<V> k() {
            return (List) g();
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            i();
            return k().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            i();
            return new a();
        }

        @Override // java.util.List
        public V remove(int i) {
            i();
            V vRemove = k().remove(i);
            AbstractC1910d.o(AbstractC1910d.this);
            j();
            return vRemove;
        }

        @Override // java.util.List
        public V set(int i, V v) {
            i();
            return k().set(i, v);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [v5.d] */
        /* JADX WARN: Type inference failed for: r3v1, types: [v5.d$k] */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.List
        public List<V> subList(int i, int i2) {
            i();
            ?? r0 = AbstractC1910d.this;
            Object objH = h();
            List<V> listSubList = k().subList(i, i2);
            AbstractC1910d<K, V>.k kVarD = d();
            ?? D = this;
            if (kVarD != null) {
                D = d();
            }
            return r0.A(objH, listSubList, D);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i) {
            i();
            return new a(i);
        }
    }

    /* JADX INFO: renamed from: v5.d$a */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class a extends AbstractC1910d<K, V>.AbstractC0116d<V> {
        a(AbstractC1910d abstractC1910d) {
            super();
        }

        @Override // p063v5.AbstractC1910d.AbstractC0116d
        V a(K k, V v) {
            return v;
        }
    }
}
