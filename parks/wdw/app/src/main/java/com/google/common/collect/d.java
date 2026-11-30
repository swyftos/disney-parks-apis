package com.google.common.collect;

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

/* JADX INFO: loaded from: classes34.dex */
abstract class d<K, V> extends com.google.common.collect.g<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;
    private transient Map<K, Collection<V>> f;
    private transient int g;

    class a extends d<K, V>.AbstractC0015d<V> {
        a() {
            super();
        }

        @Override // com.google.common.collect.d.AbstractC0015d
        V a(K k, V v) {
            return v;
        }
    }

    class b extends d<K, V>.AbstractC0015d<Map.Entry<K, V>> {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.AbstractC0015d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(K k, V v) {
            return t1.m(k, v);
        }
    }

    private class c extends t1.u<K, Collection<V>> {
        final transient Map<K, Collection<V>> d;

        class a extends t1.m<K, Collection<V>> {
            a() {
            }

            @Override // com.google.common.collect.t1.m, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return u.d(c.this.d.entrySet(), obj);
            }

            @Override // com.google.common.collect.t1.m
            Map<K, Collection<V>> h() {
                return c.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // com.google.common.collect.t1.m, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                d.this.D(entry.getKey());
                return true;
            }
        }

        class b implements Iterator<Map.Entry<K, Collection<V>>> {
            final Iterator<Map.Entry<K, Collection<V>>> a;
            Collection<V> b;

            b() {
                this.a = c.this.d.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.a.next();
                this.b = next.getValue();
                return c.this.i(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                com.google.common.base.s.z(this.b != null, "no calls to next() since the last call to remove()");
                this.a.remove();
                d.u(d.this, this.b.size());
                this.b.clear();
                this.b = null;
            }
        }

        c(Map<K, Collection<V>> map) {
            this.d = map;
        }

        @Override // com.google.common.collect.t1.u
        protected Set<Map.Entry<K, Collection<V>>> b() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.d == d.this.f) {
                d.this.clear();
            } else {
                l1.d(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return t1.D(this.d, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) t1.E(this.d, obj);
            if (collection == null) {
                return null;
            }
            return d.this.G(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.d.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            Collection<V> collectionRemove = this.d.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionX = d.this.x();
            collectionX.addAll(collectionRemove);
            d.u(d.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionX;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.d.hashCode();
        }

        Map.Entry<K, Collection<V>> i(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return t1.m(key, d.this.G(key, entry.getValue()));
        }

        @Override // com.google.common.collect.t1.u, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet */
        public Set<K> k() {
            return d.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.d.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.d.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$d, reason: collision with other inner class name */
    private abstract class AbstractC0015d<T> implements Iterator<T> {
        final Iterator<Map.Entry<K, Collection<V>>> a;
        K b = null;
        Collection<V> c = null;
        Iterator<V> d = l1.l();

        AbstractC0015d() {
            this.a = d.this.f.entrySet().iterator();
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
            return a(b2.a(this.b), this.d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.d.remove();
            Collection<V> collection = this.c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.a.remove();
            }
            d.s(d.this);
        }
    }

    private class e extends t1.r<K, Collection<V>> {

        class a implements Iterator<K> {
            Map.Entry<K, Collection<V>> a;
            final /* synthetic */ Iterator b;
            final /* synthetic */ e c;

            a(e eVar, Iterator it) {
                this.b = it;
                this.c = eVar;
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
                com.google.common.base.s.z(this.a != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.a.getValue();
                this.b.remove();
                d.u(d.this, value.size());
                value.clear();
                this.a = null;
            }
        }

        e(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // com.google.common.collect.t1.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            l1.d(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return h().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || h().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return h().keySet().hashCode();
        }

        @Override // com.google.common.collect.t1.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this, h().entrySet().iterator());
        }

        @Override // com.google.common.collect.t1.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection<V> collectionRemove = h().remove(obj);
            if (collectionRemove != null) {
                size = collectionRemove.size();
                collectionRemove.clear();
                d.u(d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    private final class f extends d<K, V>.i implements NavigableMap<K, Collection<V>> {
        f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = l().ceilingEntry(k);
            if (entryCeilingEntry == null) {
                return null;
            }
            return i(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return l().ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(l().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = l().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return i(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k) {
            Map.Entry<K, Collection<V>> entryFloorEntry = l().floorEntry(k);
            if (entryFloorEntry == null) {
                return null;
            }
            return i(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return l().floorKey(k);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k) {
            Map.Entry<K, Collection<V>> entryHigherEntry = l().higherEntry(k);
            if (entryHigherEntry == null) {
                return null;
            }
            return i(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return l().higherKey(k);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = l().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return i(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k) {
            Map.Entry<K, Collection<V>> entryLowerEntry = l().lowerEntry(k);
            if (entryLowerEntry == null) {
                return null;
            }
            return i(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return l().lowerKey(k);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.i
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> j() {
            return new g(l());
        }

        @Override // com.google.common.collect.d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> headMap(K k) {
            return headMap(k, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return k();
        }

        Map.Entry<K, Collection<V>> o(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> collectionX = d.this.x();
            collectionX.addAll(next.getValue());
            it.remove();
            return t1.m(next.getKey(), d.this.F(collectionX));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.i
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> l() {
            return (NavigableMap) super.l();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return o(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return o(descendingMap().entrySet().iterator());
        }

        @Override // com.google.common.collect.d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }

        @Override // com.google.common.collect.d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> tailMap(K k) {
            return tailMap(k, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k, boolean z) {
            return new f(l().headMap(k, z));
        }

        @Override // com.google.common.collect.d.i, com.google.common.collect.d.c, com.google.common.collect.t1.u, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> k() {
            return (NavigableSet) super.k();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k, boolean z, K k2, boolean z2) {
            return new f(l().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k, boolean z) {
            return new f(l().tailMap(k, z));
        }
    }

    private final class g extends d<K, V>.j implements NavigableSet<K> {
        g(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k) {
            return i().ceilingKey(k);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(i().descendingMap());
        }

        @Override // java.util.NavigableSet
        public K floor(K k) {
            return i().floorKey(k);
        }

        @Override // java.util.NavigableSet
        public K higher(K k) {
            return i().higherKey(k);
        }

        @Override // com.google.common.collect.d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> headSet(K k) {
            return headSet(k, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.j
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> i() {
            return (NavigableMap) super.i();
        }

        @Override // com.google.common.collect.d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> subSet(K k, K k2) {
            return subSet(k, true, k2, false);
        }

        @Override // java.util.NavigableSet
        public K lower(K k) {
            return i().lowerKey(k);
        }

        @Override // com.google.common.collect.d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> tailSet(K k) {
            return tailSet(k, true);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) l1.u(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) l1.u(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k, boolean z) {
            return new g(i().headMap(k, z));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k, boolean z, K k2, boolean z2) {
            return new g(i().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k, boolean z) {
            return new g(i().tailMap(k, z));
        }
    }

    private class h extends d<K, V>.l implements RandomAccess {
        h(K k, List<V> list, d<K, V>.k kVar) {
            super(k, list, kVar);
        }
    }

    private class i extends d<K, V>.c implements SortedMap<K, Collection<V>> {
        SortedSet<K> f;

        i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return l().comparator();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return l().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k) {
            return new i(l().headMap(k));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.t1.u
        public SortedSet<K> j() {
            return new j(l());
        }

        @Override // com.google.common.collect.d.c, com.google.common.collect.t1.u, java.util.AbstractMap, java.util.Map
        public SortedSet<K> k() {
            SortedSet<K> sortedSet = this.f;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetJ = j();
            this.f = sortedSetJ;
            return sortedSetJ;
        }

        SortedMap<K, Collection<V>> l() {
            return (SortedMap) this.d;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return l().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k, K k2) {
            return new i(l().subMap(k, k2));
        }

        public SortedMap<K, Collection<V>> tailMap(K k) {
            return new i(l().tailMap(k));
        }
    }

    private class j extends d<K, V>.e implements SortedSet<K> {
        j(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return i().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return i().firstKey();
        }

        public SortedSet<K> headSet(K k) {
            return new j(i().headMap(k));
        }

        SortedMap<K, Collection<V>> i() {
            return (SortedMap) super.h();
        }

        @Override // java.util.SortedSet
        public K last() {
            return i().lastKey();
        }

        public SortedSet<K> subSet(K k, K k2) {
            return new j(i().subMap(k, k2));
        }

        public SortedSet<K> tailSet(K k) {
            return new j(i().tailMap(k));
        }
    }

    class m extends d<K, V>.o implements NavigableSet<V> {
        m(K k, NavigableSet<V> navigableSet, d<K, V>.k kVar) {
            super(k, navigableSet, kVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.d$k] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        private NavigableSet<V> l(NavigableSet<V> navigableSet) {
            d dVar = d.this;
            K k = this.a;
            d<K, V>.k kVarD = d();
            ?? D = this;
            if (kVarD != null) {
                D = d();
            }
            return new m(k, navigableSet, D);
        }

        @Override // java.util.NavigableSet
        public V ceiling(V v) {
            return j().ceiling(v);
        }

        @Override // java.util.NavigableSet
        public Iterator<V> descendingIterator() {
            return new k.a(j().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> descendingSet() {
            return l(j().descendingSet());
        }

        @Override // java.util.NavigableSet
        public V floor(V v) {
            return j().floor(v);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> headSet(V v, boolean z) {
            return l(j().headSet(v, z));
        }

        @Override // java.util.NavigableSet
        public V higher(V v) {
            return j().higher(v);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.o
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableSet<V> j() {
            return (NavigableSet) super.j();
        }

        @Override // java.util.NavigableSet
        public V lower(V v) {
            return j().lower(v);
        }

        @Override // java.util.NavigableSet
        public V pollFirst() {
            return (V) l1.u(iterator());
        }

        @Override // java.util.NavigableSet
        public V pollLast() {
            return (V) l1.u(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> subSet(V v, boolean z, V v2, boolean z2) {
            return l(j().subSet(v, z, v2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> tailSet(V v, boolean z) {
            return l(j().tailSet(v, z));
        }
    }

    class n extends d<K, V>.k implements Set<V> {
        n(K k, Set<V> set) {
            super(k, set, null);
        }

        @Override // com.google.common.collect.d.k, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zQ = w2.q((Set) this.b, collection);
            if (zQ) {
                d.t(d.this, this.b.size() - size);
                i();
            }
            return zQ;
        }
    }

    class o extends d<K, V>.k implements SortedSet<V> {
        o(K k, SortedSet<V> sortedSet, d<K, V>.k kVar) {
            super(k, sortedSet, kVar);
        }

        @Override // java.util.SortedSet
        public Comparator<? super V> comparator() {
            return j().comparator();
        }

        @Override // java.util.SortedSet
        public V first() {
            h();
            return j().first();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.d$k] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        @Override // java.util.SortedSet
        public SortedSet<V> headSet(V v) {
            h();
            d dVar = d.this;
            Object objG = g();
            SortedSet<V> sortedSetHeadSet = j().headSet(v);
            d<K, V>.k kVarD = d();
            ?? D = this;
            if (kVarD != null) {
                D = d();
            }
            return new o(objG, sortedSetHeadSet, D);
        }

        SortedSet<V> j() {
            return (SortedSet) e();
        }

        @Override // java.util.SortedSet
        public V last() {
            h();
            return j().last();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.d$k] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        @Override // java.util.SortedSet
        public SortedSet<V> subSet(V v, V v2) {
            h();
            d dVar = d.this;
            Object objG = g();
            SortedSet<V> sortedSetSubSet = j().subSet(v, v2);
            d<K, V>.k kVarD = d();
            ?? D = this;
            if (kVarD != null) {
                D = d();
            }
            return new o(objG, sortedSetSubSet, D);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.d$k] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        @Override // java.util.SortedSet
        public SortedSet<V> tailSet(V v) {
            h();
            d dVar = d.this;
            Object objG = g();
            SortedSet<V> sortedSetTailSet = j().tailSet(v);
            d<K, V>.k kVarD = d();
            ?? D = this;
            if (kVarD != null) {
                D = d();
            }
            return new o(objG, sortedSetTailSet, D);
        }
    }

    protected d(Map<K, Collection<V>> map) {
        com.google.common.base.s.d(map.isEmpty());
        this.f = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> C(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Object obj) {
        Collection collection = (Collection) t1.F(this.f, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.g -= size;
        }
    }

    static /* synthetic */ int r(d dVar) {
        int i2 = dVar.g;
        dVar.g = i2 + 1;
        return i2;
    }

    static /* synthetic */ int s(d dVar) {
        int i2 = dVar.g;
        dVar.g = i2 - 1;
        return i2;
    }

    static /* synthetic */ int t(d dVar, int i2) {
        int i3 = dVar.g + i2;
        dVar.g = i3;
        return i3;
    }

    static /* synthetic */ int u(d dVar, int i2) {
        int i3 = dVar.g - i2;
        dVar.g = i3;
        return i3;
    }

    final Set<K> A() {
        Map<K, Collection<V>> map = this.f;
        if (map instanceof NavigableMap) {
            return new g((NavigableMap) this.f);
        }
        return map instanceof SortedMap ? new j((SortedMap) this.f) : new e(this.f);
    }

    abstract Collection<V> B();

    final void E(Map<K, Collection<V>> map) {
        this.f = map;
        this.g = 0;
        for (Collection<V> collection : map.values()) {
            com.google.common.base.s.d(!collection.isEmpty());
            this.g += collection.size();
        }
    }

    abstract <E> Collection<E> F(Collection<E> collection);

    abstract Collection<V> G(K k2, Collection<V> collection);

    final List<V> H(K k2, List<V> list, d<K, V>.k kVar) {
        return list instanceof RandomAccess ? new h(k2, list, kVar) : new l(k2, list, kVar);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public Collection<Map.Entry<K, V>> a() {
        return super.a();
    }

    @Override // com.google.common.collect.u1
    public void clear() {
        Iterator<Collection<V>> it = this.f.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f.clear();
        this.g = 0;
    }

    @Override // com.google.common.collect.u1
    public boolean containsKey(Object obj) {
        return this.f.containsKey(obj);
    }

    @Override // com.google.common.collect.u1
    public Collection<V> d(Object obj) {
        Collection<V> collectionRemove = this.f.remove(obj);
        if (collectionRemove == null) {
            return B();
        }
        Collection collectionX = x();
        collectionX.addAll(collectionRemove);
        this.g -= collectionRemove.size();
        collectionRemove.clear();
        return (Collection<V>) F(collectionX);
    }

    @Override // com.google.common.collect.u1
    public Collection<V> get(K k2) {
        Collection<V> collectionY = this.f.get(k2);
        if (collectionY == null) {
            collectionY = y(k2);
        }
        return G(k2, collectionY);
    }

    @Override // com.google.common.collect.g
    Map<K, Collection<V>> h() {
        return new c(this.f);
    }

    @Override // com.google.common.collect.g
    Collection<Map.Entry<K, V>> i() {
        return this instanceof u2 ? new com.google.common.collect.g.b() : new com.google.common.collect.g.a();
    }

    @Override // com.google.common.collect.g
    Set<K> j() {
        return new e(this.f);
    }

    @Override // com.google.common.collect.g
    y1<K> k() {
        return new w1.c(this);
    }

    @Override // com.google.common.collect.g
    Collection<V> l() {
        return new com.google.common.collect.g.c();
    }

    @Override // com.google.common.collect.g
    Iterator<Map.Entry<K, V>> m() {
        return new b();
    }

    @Override // com.google.common.collect.g
    Iterator<V> o() {
        return new a();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public boolean put(K k2, V v) {
        Collection<V> collection = this.f.get(k2);
        if (collection != null) {
            if (!collection.add(v)) {
                return false;
            }
            this.g++;
            return true;
        }
        Collection<V> collectionY = y(k2);
        if (!collectionY.add(v)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.g++;
        this.f.put(k2, collectionY);
        return true;
    }

    @Override // com.google.common.collect.u1
    public int size() {
        return this.g;
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public Collection<V> values() {
        return super.values();
    }

    Map<K, Collection<V>> w() {
        return this.f;
    }

    abstract Collection<V> x();

    Collection<V> y(K k2) {
        return x();
    }

    final Map<K, Collection<V>> z() {
        Map<K, Collection<V>> map = this.f;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.f);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.f) : new c(this.f);
    }

    class k extends AbstractCollection<V> {
        final K a;
        Collection<V> b;
        final d<K, V>.k c;
        final Collection<V> d;

        k(K k, Collection<V> collection, d<K, V>.k kVar) {
            this.a = k;
            this.b = collection;
            this.c = kVar;
            this.d = kVar == null ? null : kVar.e();
        }

        void a() {
            d<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.a();
            } else {
                d.this.f.put(this.a, this.b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v) {
            h();
            boolean zIsEmpty = this.b.isEmpty();
            boolean zAdd = this.b.add(v);
            if (zAdd) {
                d.r(d.this);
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
                d.t(d.this, this.b.size() - size);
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
            d.u(d.this, size);
            i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            h();
            return this.b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            h();
            return this.b.containsAll(collection);
        }

        d<K, V>.k d() {
            return this.c;
        }

        Collection<V> e() {
            return this.b;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            h();
            return this.b.equals(obj);
        }

        K g() {
            return this.a;
        }

        void h() {
            Collection<V> collection;
            d<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.h();
                if (this.c.e() != this.d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.b.isEmpty() || (collection = (Collection) d.this.f.get(this.a)) == null) {
                    return;
                }
                this.b = collection;
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            h();
            return this.b.hashCode();
        }

        void i() {
            d<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.i();
            } else if (this.b.isEmpty()) {
                d.this.f.remove(this.a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            h();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            h();
            boolean zRemove = this.b.remove(obj);
            if (zRemove) {
                d.s(d.this);
                i();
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
                d.t(d.this, this.b.size() - size);
                i();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            com.google.common.base.s.s(collection);
            int size = size();
            boolean zRetainAll = this.b.retainAll(collection);
            if (zRetainAll) {
                d.t(d.this, this.b.size() - size);
                i();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            h();
            return this.b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            h();
            return this.b.toString();
        }

        class a implements Iterator<V> {
            final Iterator<V> a;
            final Collection<V> b;

            a() {
                Collection<V> collection = k.this.b;
                this.b = collection;
                this.a = d.C(collection);
            }

            Iterator<V> a() {
                b();
                return this.a;
            }

            void b() {
                k.this.h();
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
                d.s(d.this);
                k.this.i();
            }

            a(Iterator<V> it) {
                this.b = k.this.b;
                this.a = it;
            }
        }
    }

    class l extends d<K, V>.k implements List<V> {

        private class a extends d<K, V>.k.a implements ListIterator<V> {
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
                d.r(d.this);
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
                super(l.this.j().listIterator(i));
            }
        }

        l(K k, List<V> list, d<K, V>.k kVar) {
            super(k, list, kVar);
        }

        @Override // java.util.List
        public void add(int i, V v) {
            h();
            boolean zIsEmpty = e().isEmpty();
            j().add(i, v);
            d.r(d.this);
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
            boolean zAddAll = j().addAll(i, collection);
            if (zAddAll) {
                d.t(d.this, e().size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public V get(int i) {
            h();
            return j().get(i);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            h();
            return j().indexOf(obj);
        }

        List<V> j() {
            return (List) e();
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            h();
            return j().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            h();
            return new a();
        }

        @Override // java.util.List
        public V remove(int i) {
            h();
            V vRemove = j().remove(i);
            d.s(d.this);
            i();
            return vRemove;
        }

        @Override // java.util.List
        public V set(int i, V v) {
            h();
            return j().set(i, v);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.common.collect.d] */
        /* JADX WARN: Type inference failed for: r3v1, types: [com.google.common.collect.d$k] */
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
            h();
            ?? r0 = d.this;
            Object objG = g();
            List<V> listSubList = j().subList(i, i2);
            d<K, V>.k kVarD = d();
            ?? D = this;
            if (kVarD != null) {
                D = d();
            }
            return r0.H(objG, listSubList, D);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i) {
            h();
            return new a(i);
        }
    }
}
