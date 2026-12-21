package p267u5;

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
import p254t5.m;

/* JADX INFO: renamed from: u5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC5158d<K, V> extends AbstractC5160f<K, V> implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Map<K, Collection<V>> f55148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f55149f;

    /* JADX INFO: renamed from: u5.d$b */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class b extends AbstractC5158d<K, V>.AbstractC0511d<Map.Entry<K, V>> {
        b(AbstractC5158d abstractC5158d) {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p267u5.AbstractC5158d.AbstractC0511d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(K k10, V v10) {
            return D.d(k10, v10);
        }
    }

    /* JADX INFO: renamed from: u5.d$c */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class c extends D.f<K, Collection<V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final transient Map<K, Collection<V>> f55150c;

        /* JADX INFO: renamed from: u5.d$c$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a extends D.c<K, Collection<V>> {
            a() {
            }

            @Override // u5.D.c
            Map<K, Collection<V>> a() {
                return c.this;
            }

            @Override // u5.D.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C5163i.c(c.this.f55150c.entrySet(), obj);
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
                AbstractC5158d.this.x(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: u5.d$c$b */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator<Map.Entry<K, Collection<V>>> f55153a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Collection<V> f55154b;

            b() {
                this.f55153a = c.this.f55150c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f55153a.next();
                this.f55154b = next.getValue();
                return c.this.e(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f55153a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                m.p(this.f55154b != null, "no calls to next() since the last call to remove()");
                this.f55153a.remove();
                AbstractC5158d.q(AbstractC5158d.this, this.f55154b.size());
                this.f55154b.clear();
                this.f55154b = null;
            }
        }

        c(Map<K, Collection<V>> map) {
            this.f55150c = map;
        }

        @Override // u5.D.f
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) D.g(this.f55150c, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC5158d.this.z(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f55150c == AbstractC5158d.this.f55148e) {
                AbstractC5158d.this.clear();
            } else {
                C5177x.c(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return D.f(this.f55150c, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            Collection<V> collectionRemove = this.f55150c.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionS = AbstractC5158d.this.s();
            collectionS.addAll(collectionRemove);
            AbstractC5158d.q(AbstractC5158d.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionS;
        }

        Map.Entry<K, Collection<V>> e(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return D.d(key, AbstractC5158d.this.z(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f55150c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f55150c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC5158d.this.j();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f55150c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f55150c.toString();
        }
    }

    /* JADX INFO: renamed from: u5.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private abstract class AbstractC0511d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<Map.Entry<K, Collection<V>>> f55156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        K f55157b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Collection<V> f55158c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Iterator<V> f55159d = C5177x.f();

        AbstractC0511d() {
            this.f55156a = AbstractC5158d.this.f55148e.entrySet().iterator();
        }

        abstract T a(K k10, V v10);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f55156a.hasNext() || this.f55159d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f55159d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f55156a.next();
                this.f55157b = next.getKey();
                Collection<V> value = next.getValue();
                this.f55158c = value;
                this.f55159d = value.iterator();
            }
            return a(J.a(this.f55157b), this.f55159d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f55159d.remove();
            Collection<V> collection = this.f55158c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f55156a.remove();
            }
            AbstractC5158d.o(AbstractC5158d.this);
        }
    }

    /* JADX INFO: renamed from: u5.d$e */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class e extends D.d<K, Collection<V>> {

        /* JADX INFO: renamed from: u5.d$e$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a implements Iterator<K> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Map.Entry<K, Collection<V>> f55162a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Iterator f55163b;

            a(Iterator it) {
                this.f55163b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f55163b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f55163b.next();
                this.f55162a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                m.p(this.f55162a != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.f55162a.getValue();
                this.f55163b.remove();
                AbstractC5158d.q(AbstractC5158d.this, value.size());
                value.clear();
                this.f55162a = null;
            }
        }

        e(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C5177x.c(iterator());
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
                AbstractC5158d.q(AbstractC5158d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: u5.d$f */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private final class f extends AbstractC5158d<K, V>.i implements NavigableMap<K, Collection<V>> {
        f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k10) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = h().ceilingEntry(k10);
            if (entryCeilingEntry == null) {
                return null;
            }
            return e(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k10) {
            return h().ceilingKey(k10);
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
        public Map.Entry<K, Collection<V>> floorEntry(K k10) {
            Map.Entry<K, Collection<V>> entryFloorEntry = h().floorEntry(k10);
            if (entryFloorEntry == null) {
                return null;
            }
            return e(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k10) {
            return h().floorKey(k10);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k10) {
            Map.Entry<K, Collection<V>> entryHigherEntry = h().higherEntry(k10);
            if (entryHigherEntry == null) {
                return null;
            }
            return e(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k10) {
            return h().higherKey(k10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p267u5.AbstractC5158d.i
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> f() {
            return new g(h());
        }

        @Override // p267u5.AbstractC5158d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> headMap(K k10) {
            return headMap(k10, false);
        }

        @Override // p267u5.AbstractC5158d.i, p267u5.AbstractC5158d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        Map.Entry<K, Collection<V>> l(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> collectionS = AbstractC5158d.this.s();
            collectionS.addAll(next.getValue());
            it.remove();
            return D.d(next.getKey(), AbstractC5158d.this.y(collectionS));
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
        public Map.Entry<K, Collection<V>> lowerEntry(K k10) {
            Map.Entry<K, Collection<V>> entryLowerEntry = h().lowerEntry(k10);
            if (entryLowerEntry == null) {
                return null;
            }
            return e(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k10) {
            return h().lowerKey(k10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p267u5.AbstractC5158d.i
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> h() {
            return (NavigableMap) super.h();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return g();
        }

        @Override // p267u5.AbstractC5158d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> subMap(K k10, K k11) {
            return subMap(k10, true, k11, false);
        }

        @Override // p267u5.AbstractC5158d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> tailMap(K k10) {
            return tailMap(k10, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return l(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return l(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k10, boolean z10) {
            return new f(h().headMap(k10, z10));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k10, boolean z10, K k11, boolean z11) {
            return new f(h().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k10, boolean z10) {
            return new f(h().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: u5.d$g */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private final class g extends AbstractC5158d<K, V>.j implements NavigableSet<K> {
        g(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k10) {
            return d().ceilingKey(k10);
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
        public K floor(K k10) {
            return d().floorKey(k10);
        }

        @Override // p267u5.AbstractC5158d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> headSet(K k10) {
            return headSet(k10, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p267u5.AbstractC5158d.j
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> d() {
            return (NavigableMap) super.d();
        }

        @Override // java.util.NavigableSet
        public K higher(K k10) {
            return d().higherKey(k10);
        }

        @Override // p267u5.AbstractC5158d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> subSet(K k10, K k11) {
            return subSet(k10, true, k11, false);
        }

        @Override // p267u5.AbstractC5158d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> tailSet(K k10) {
            return tailSet(k10, true);
        }

        @Override // java.util.NavigableSet
        public K lower(K k10) {
            return d().lowerKey(k10);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) C5177x.m(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) C5177x.m(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k10, boolean z10) {
            return new g(d().headMap(k10, z10));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k10, boolean z10, K k11, boolean z11) {
            return new g(d().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k10, boolean z10) {
            return new g(d().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: u5.d$h */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class h extends AbstractC5158d<K, V>.l implements RandomAccess {
        h(AbstractC5158d abstractC5158d, K k10, List<V> list, AbstractC5158d<K, V>.k kVar) {
            super(k10, list, kVar);
        }
    }

    /* JADX INFO: renamed from: u5.d$i */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class i extends AbstractC5158d<K, V>.c implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        SortedSet<K> f55167e;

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

        @Override // p267u5.AbstractC5158d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: g */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f55167e;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetF = f();
            this.f55167e = sortedSetF;
            return sortedSetF;
        }

        SortedMap<K, Collection<V>> h() {
            return (SortedMap) this.f55150c;
        }

        public SortedMap<K, Collection<V>> headMap(K k10) {
            return new i(h().headMap(k10));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return h().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k10, K k11) {
            return new i(h().subMap(k10, k11));
        }

        public SortedMap<K, Collection<V>> tailMap(K k10) {
            return new i(h().tailMap(k10));
        }
    }

    /* JADX INFO: renamed from: u5.d$j */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class j extends AbstractC5158d<K, V>.e implements SortedSet<K> {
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

        public SortedSet<K> headSet(K k10) {
            return new j(d().headMap(k10));
        }

        @Override // java.util.SortedSet
        public K last() {
            return d().lastKey();
        }

        public SortedSet<K> subSet(K k10, K k11) {
            return new j(d().subMap(k10, k11));
        }

        public SortedSet<K> tailSet(K k10) {
            return new j(d().tailMap(k10));
        }
    }

    protected AbstractC5158d(Map<K, Collection<V>> map) {
        m.d(map.isEmpty());
        this.f55148e = map;
    }

    static /* synthetic */ int n(AbstractC5158d abstractC5158d) {
        int i10 = abstractC5158d.f55149f;
        abstractC5158d.f55149f = i10 + 1;
        return i10;
    }

    static /* synthetic */ int o(AbstractC5158d abstractC5158d) {
        int i10 = abstractC5158d.f55149f;
        abstractC5158d.f55149f = i10 - 1;
        return i10;
    }

    static /* synthetic */ int p(AbstractC5158d abstractC5158d, int i10) {
        int i11 = abstractC5158d.f55149f + i10;
        abstractC5158d.f55149f = i11;
        return i11;
    }

    static /* synthetic */ int q(AbstractC5158d abstractC5158d, int i10) {
        int i11 = abstractC5158d.f55149f - i10;
        abstractC5158d.f55149f = i11;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> w(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Object obj) {
        Collection collection = (Collection) D.h(this.f55148e, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f55149f -= size;
        }
    }

    final List<V> A(K k10, List<V> list, AbstractC5158d<K, V>.k kVar) {
        return list instanceof RandomAccess ? new h(this, k10, list, kVar) : new l(k10, list, kVar);
    }

    @Override // p267u5.AbstractC5160f, p267u5.E
    public Collection<Map.Entry<K, V>> a() {
        return super.a();
    }

    @Override // p267u5.E
    public void clear() {
        Iterator<Collection<V>> it = this.f55148e.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f55148e.clear();
        this.f55149f = 0;
    }

    @Override // p267u5.AbstractC5160f
    Collection<Map.Entry<K, V>> f() {
        return new AbstractC5160f.a();
    }

    @Override // p267u5.E
    public Collection<V> get(K k10) {
        Collection<V> collectionT = this.f55148e.get(k10);
        if (collectionT == null) {
            collectionT = t(k10);
        }
        return z(k10, collectionT);
    }

    @Override // p267u5.AbstractC5160f
    Collection<V> h() {
        return new AbstractC5160f.b();
    }

    @Override // p267u5.AbstractC5160f
    Iterator<Map.Entry<K, V>> i() {
        return new b(this);
    }

    @Override // p267u5.AbstractC5160f
    Iterator<V> k() {
        return new a(this);
    }

    @Override // p267u5.E
    public boolean put(K k10, V v10) {
        Collection<V> collection = this.f55148e.get(k10);
        if (collection != null) {
            if (!collection.add(v10)) {
                return false;
            }
            this.f55149f++;
            return true;
        }
        Collection<V> collectionT = t(k10);
        if (!collectionT.add(v10)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f55149f++;
        this.f55148e.put(k10, collectionT);
        return true;
    }

    abstract Collection<V> s();

    @Override // p267u5.E
    public int size() {
        return this.f55149f;
    }

    Collection<V> t(K k10) {
        return s();
    }

    final Map<K, Collection<V>> u() {
        Map<K, Collection<V>> map = this.f55148e;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.f55148e);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.f55148e) : new c(this.f55148e);
    }

    final Set<K> v() {
        Map<K, Collection<V>> map = this.f55148e;
        if (map instanceof NavigableMap) {
            return new g((NavigableMap) this.f55148e);
        }
        return map instanceof SortedMap ? new j((SortedMap) this.f55148e) : new e(this.f55148e);
    }

    @Override // p267u5.AbstractC5160f, p267u5.E
    public Collection<V> values() {
        return super.values();
    }

    abstract <E> Collection<E> y(Collection<E> collection);

    abstract Collection<V> z(K k10, Collection<V> collection);

    /* JADX INFO: renamed from: u5.d$k */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class k extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f55170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection<V> f55171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AbstractC5158d<K, V>.k f55172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Collection<V> f55173d;

        k(K k10, Collection<V> collection, AbstractC5158d<K, V>.k kVar) {
            this.f55170a = k10;
            this.f55171b = collection;
            this.f55172c = kVar;
            this.f55173d = kVar == null ? null : kVar.g();
        }

        void a() {
            AbstractC5158d<K, V>.k kVar = this.f55172c;
            if (kVar != null) {
                kVar.a();
            } else {
                AbstractC5158d.this.f55148e.put(this.f55170a, this.f55171b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v10) {
            i();
            boolean zIsEmpty = this.f55171b.isEmpty();
            boolean zAdd = this.f55171b.add(v10);
            if (zAdd) {
                AbstractC5158d.n(AbstractC5158d.this);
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
            boolean zAddAll = this.f55171b.addAll(collection);
            if (zAddAll) {
                AbstractC5158d.p(AbstractC5158d.this, this.f55171b.size() - size);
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
            this.f55171b.clear();
            AbstractC5158d.q(AbstractC5158d.this, size);
            j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            i();
            return this.f55171b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            i();
            return this.f55171b.containsAll(collection);
        }

        AbstractC5158d<K, V>.k d() {
            return this.f55172c;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            i();
            return this.f55171b.equals(obj);
        }

        Collection<V> g() {
            return this.f55171b;
        }

        K h() {
            return this.f55170a;
        }

        @Override // java.util.Collection
        public int hashCode() {
            i();
            return this.f55171b.hashCode();
        }

        void i() {
            Collection<V> collection;
            AbstractC5158d<K, V>.k kVar = this.f55172c;
            if (kVar != null) {
                kVar.i();
                if (this.f55172c.g() != this.f55173d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f55171b.isEmpty() || (collection = (Collection) AbstractC5158d.this.f55148e.get(this.f55170a)) == null) {
                    return;
                }
                this.f55171b = collection;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            i();
            return new a();
        }

        void j() {
            AbstractC5158d<K, V>.k kVar = this.f55172c;
            if (kVar != null) {
                kVar.j();
            } else if (this.f55171b.isEmpty()) {
                AbstractC5158d.this.f55148e.remove(this.f55170a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            i();
            boolean zRemove = this.f55171b.remove(obj);
            if (zRemove) {
                AbstractC5158d.o(AbstractC5158d.this);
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
            boolean zRemoveAll = this.f55171b.removeAll(collection);
            if (zRemoveAll) {
                AbstractC5158d.p(AbstractC5158d.this, this.f55171b.size() - size);
                j();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            m.j(collection);
            int size = size();
            boolean zRetainAll = this.f55171b.retainAll(collection);
            if (zRetainAll) {
                AbstractC5158d.p(AbstractC5158d.this, this.f55171b.size() - size);
                j();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            i();
            return this.f55171b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            i();
            return this.f55171b.toString();
        }

        /* JADX INFO: renamed from: u5.d$k$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a implements Iterator<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator<V> f55175a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final Collection<V> f55176b;

            a() {
                Collection<V> collection = k.this.f55171b;
                this.f55176b = collection;
                this.f55175a = AbstractC5158d.w(collection);
            }

            Iterator<V> a() {
                b();
                return this.f55175a;
            }

            void b() {
                k.this.i();
                if (k.this.f55171b != this.f55176b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.f55175a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                b();
                return this.f55175a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f55175a.remove();
                AbstractC5158d.o(AbstractC5158d.this);
                k.this.j();
            }

            a(Iterator<V> it) {
                this.f55176b = k.this.f55171b;
                this.f55175a = it;
            }
        }
    }

    /* JADX INFO: renamed from: u5.d$l */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class l extends AbstractC5158d<K, V>.k implements List<V> {

        /* JADX INFO: renamed from: u5.d$l$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        private class a extends AbstractC5158d<K, V>.k.a implements ListIterator<V> {
            a() {
                super();
            }

            private ListIterator<V> c() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(V v10) {
                boolean zIsEmpty = l.this.isEmpty();
                c().add(v10);
                AbstractC5158d.n(AbstractC5158d.this);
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
            public void set(V v10) {
                c().set(v10);
            }

            public a(int i10) {
                super(l.this.k().listIterator(i10));
            }
        }

        l(K k10, List<V> list, AbstractC5158d<K, V>.k kVar) {
            super(k10, list, kVar);
        }

        @Override // java.util.List
        public void add(int i10, V v10) {
            i();
            boolean zIsEmpty = g().isEmpty();
            k().add(i10, v10);
            AbstractC5158d.n(AbstractC5158d.this);
            if (zIsEmpty) {
                a();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = k().addAll(i10, collection);
            if (zAddAll) {
                AbstractC5158d.p(AbstractC5158d.this, g().size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public V get(int i10) {
            i();
            return k().get(i10);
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
        public V remove(int i10) {
            i();
            V vRemove = k().remove(i10);
            AbstractC5158d.o(AbstractC5158d.this);
            j();
            return vRemove;
        }

        @Override // java.util.List
        public V set(int i10, V v10) {
            i();
            return k().set(i10, v10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [u5.d] */
        /* JADX WARN: Type inference failed for: r3v1, types: [u5.d$k] */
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
        public List<V> subList(int i10, int i11) {
            i();
            ?? r10 = AbstractC5158d.this;
            Object objH = h();
            List<V> listSubList = k().subList(i10, i11);
            AbstractC5158d<K, V>.k kVarD = d();
            ?? D10 = this;
            if (kVarD != null) {
                D10 = d();
            }
            return r10.A(objH, listSubList, D10);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i10) {
            i();
            return new a(i10);
        }
    }

    /* JADX INFO: renamed from: u5.d$a */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class a extends AbstractC5158d<K, V>.AbstractC0511d<V> {
        a(AbstractC5158d abstractC5158d) {
            super();
        }

        @Override // p267u5.AbstractC5158d.AbstractC0511d
        V a(K k10, V v10) {
            return v10;
        }
    }
}
