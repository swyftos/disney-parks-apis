package p267u5;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: u5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMultimap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC5160f<K, V> implements E<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Collection<Map.Entry<K, V>> f55180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set<K> f55181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Collection<V> f55182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Map<K, Collection<V>> f55183d;

    /* JADX INFO: renamed from: u5.f$a */
    /* JADX INFO: compiled from: AbstractMultimap.java */
    class a extends G.b<K, V> {
        a() {
        }

        @Override // u5.G.b
        E<K, V> a() {
            return AbstractC5160f.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return AbstractC5160f.this.i();
        }
    }

    /* JADX INFO: renamed from: u5.f$b */
    /* JADX INFO: compiled from: AbstractMultimap.java */
    class b extends AbstractCollection<V> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC5160f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC5160f.this.d(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractC5160f.this.k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC5160f.this.size();
        }
    }

    AbstractC5160f() {
    }

    @Override // p267u5.E
    public Collection<Map.Entry<K, V>> a() {
        Collection<Map.Entry<K, V>> collection = this.f55180a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionF = f();
        this.f55180a = collectionF;
        return collectionF;
    }

    @Override // p267u5.E
    public Map<K, Collection<V>> b() {
        Map<K, Collection<V>> map = this.f55183d;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapE = e();
        this.f55183d = mapE;
        return mapE;
    }

    @Override // p267u5.E
    public boolean c(Object obj, Object obj2) {
        Collection<V> collection = b().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean d(Object obj) {
        Iterator<Collection<V>> it = b().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    abstract Map<K, Collection<V>> e();

    public boolean equals(Object obj) {
        return G.a(this, obj);
    }

    abstract Collection<Map.Entry<K, V>> f();

    abstract Set<K> g();

    abstract Collection<V> h();

    public int hashCode() {
        return b().hashCode();
    }

    abstract Iterator<Map.Entry<K, V>> i();

    public Set<K> j() {
        Set<K> set = this.f55181b;
        if (set != null) {
            return set;
        }
        Set<K> setG = g();
        this.f55181b = setG;
        return setG;
    }

    abstract Iterator<V> k();

    @Override // p267u5.E
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = b().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return b().toString();
    }

    @Override // p267u5.E
    public Collection<V> values() {
        Collection<V> collection = this.f55182c;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionH = h();
        this.f55182c = collectionH;
        return collectionH;
    }
}
