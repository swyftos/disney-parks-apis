package p190o6;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: LinkedTreeMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class g<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<Comparable> f49488h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Comparator<? super K> f49489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e<K, V> f49490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f49491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f49492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final e<K, V> f49493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g<K, V>.b f49494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g<K, V>.c f49495g;

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    class b extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: compiled from: LinkedTreeMap.java */
        class a extends g<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && g.this.c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarC;
            if (!(obj instanceof Map.Entry) || (eVarC = g.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            g.this.f(eVarC, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return g.this.f49491c;
        }
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    final class c extends AbstractSet<K> {

        /* JADX INFO: compiled from: LinkedTreeMap.java */
        class a extends g<K, V>.d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f49509f;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return g.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return g.this.g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return g.this.f49491c;
        }
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    private abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e<K, V> f49500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e<K, V> f49501b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f49502c;

        d() {
            this.f49500a = g.this.f49493e.f49507d;
            this.f49502c = g.this.f49492d;
        }

        final e<K, V> a() {
            e<K, V> eVar = this.f49500a;
            g gVar = g.this;
            if (eVar == gVar.f49493e) {
                throw new NoSuchElementException();
            }
            if (gVar.f49492d != this.f49502c) {
                throw new ConcurrentModificationException();
            }
            this.f49500a = eVar.f49507d;
            this.f49501b = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f49500a != g.this.f49493e;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f49501b;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            g.this.f(eVar, true);
            this.f49501b = null;
            this.f49502c = g.this.f49492d;
        }
    }

    public g() {
        this(f49488h);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void e(e<K, V> eVar, boolean z10) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f49505b;
            e<K, V> eVar3 = eVar.f49506c;
            int i10 = eVar2 != null ? eVar2.f49511h : 0;
            int i11 = eVar3 != null ? eVar3.f49511h : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                e<K, V> eVar4 = eVar3.f49505b;
                e<K, V> eVar5 = eVar3.f49506c;
                int i13 = (eVar4 != null ? eVar4.f49511h : 0) - (eVar5 != null ? eVar5.f49511h : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    i(eVar);
                } else {
                    j(eVar3);
                    i(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                e<K, V> eVar6 = eVar2.f49505b;
                e<K, V> eVar7 = eVar2.f49506c;
                int i14 = (eVar6 != null ? eVar6.f49511h : 0) - (eVar7 != null ? eVar7.f49511h : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    j(eVar);
                } else {
                    i(eVar2);
                    j(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                eVar.f49511h = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                eVar.f49511h = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            eVar = eVar.f49504a;
        }
    }

    private void h(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f49504a;
        eVar.f49504a = null;
        if (eVar2 != null) {
            eVar2.f49504a = eVar3;
        }
        if (eVar3 == null) {
            this.f49490b = eVar2;
        } else if (eVar3.f49505b == eVar) {
            eVar3.f49505b = eVar2;
        } else {
            eVar3.f49506c = eVar2;
        }
    }

    private void i(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f49505b;
        e<K, V> eVar3 = eVar.f49506c;
        e<K, V> eVar4 = eVar3.f49505b;
        e<K, V> eVar5 = eVar3.f49506c;
        eVar.f49506c = eVar4;
        if (eVar4 != null) {
            eVar4.f49504a = eVar;
        }
        h(eVar, eVar3);
        eVar3.f49505b = eVar;
        eVar.f49504a = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f49511h : 0, eVar4 != null ? eVar4.f49511h : 0) + 1;
        eVar.f49511h = iMax;
        eVar3.f49511h = Math.max(iMax, eVar5 != null ? eVar5.f49511h : 0) + 1;
    }

    private void j(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f49505b;
        e<K, V> eVar3 = eVar.f49506c;
        e<K, V> eVar4 = eVar2.f49505b;
        e<K, V> eVar5 = eVar2.f49506c;
        eVar.f49505b = eVar5;
        if (eVar5 != null) {
            eVar5.f49504a = eVar;
        }
        h(eVar, eVar2);
        eVar2.f49506c = eVar;
        eVar.f49504a = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f49511h : 0, eVar5 != null ? eVar5.f49511h : 0) + 1;
        eVar.f49511h = iMax;
        eVar2.f49511h = Math.max(iMax, eVar4 != null ? eVar4.f49511h : 0) + 1;
    }

    e<K, V> b(K k10, boolean z10) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f49489a;
        e<K, V> eVar2 = this.f49490b;
        if (eVar2 != null) {
            Comparable comparable = comparator == f49488h ? (Comparable) k10 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f49509f) : comparator.compare(k10, eVar2.f49509f);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f49505b : eVar2.f49506c;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z10) {
            return null;
        }
        e<K, V> eVar4 = this.f49493e;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k10, eVar4, eVar4.f49508e);
            if (iCompareTo < 0) {
                eVar2.f49505b = eVar;
            } else {
                eVar2.f49506c = eVar;
            }
            e(eVar2, true);
        } else {
            if (comparator == f49488h && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(eVar2, k10, eVar4, eVar4.f49508e);
            this.f49490b = eVar;
        }
        this.f49491c++;
        this.f49492d++;
        return eVar;
    }

    e<K, V> c(Map.Entry<?, ?> entry) {
        e<K, V> eVarD = d(entry.getKey());
        if (eVarD == null || !a(eVarD.f49510g, entry.getValue())) {
            return null;
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f49490b = null;
        this.f49491c = 0;
        this.f49492d++;
        e<K, V> eVar = this.f49493e;
        eVar.f49508e = eVar;
        eVar.f49507d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> d(Object obj) {
        if (obj != 0) {
            try {
                return b(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V>.b bVar = this.f49494f;
        if (bVar != null) {
            return bVar;
        }
        g<K, V>.b bVar2 = new b();
        this.f49494f = bVar2;
        return bVar2;
    }

    void f(e<K, V> eVar, boolean z10) {
        int i10;
        if (z10) {
            e<K, V> eVar2 = eVar.f49508e;
            eVar2.f49507d = eVar.f49507d;
            eVar.f49507d.f49508e = eVar2;
        }
        e<K, V> eVar3 = eVar.f49505b;
        e<K, V> eVar4 = eVar.f49506c;
        e<K, V> eVar5 = eVar.f49504a;
        int i11 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                h(eVar, eVar3);
                eVar.f49505b = null;
            } else if (eVar4 != null) {
                h(eVar, eVar4);
                eVar.f49506c = null;
            } else {
                h(eVar, null);
            }
            e(eVar5, false);
            this.f49491c--;
            this.f49492d++;
            return;
        }
        e<K, V> eVarB = eVar3.f49511h > eVar4.f49511h ? eVar3.b() : eVar4.a();
        f(eVarB, false);
        e<K, V> eVar6 = eVar.f49505b;
        if (eVar6 != null) {
            i10 = eVar6.f49511h;
            eVarB.f49505b = eVar6;
            eVar6.f49504a = eVarB;
            eVar.f49505b = null;
        } else {
            i10 = 0;
        }
        e<K, V> eVar7 = eVar.f49506c;
        if (eVar7 != null) {
            i11 = eVar7.f49511h;
            eVarB.f49506c = eVar7;
            eVar7.f49504a = eVarB;
            eVar.f49506c = null;
        }
        eVarB.f49511h = Math.max(i10, i11) + 1;
        h(eVar, eVarB);
    }

    e<K, V> g(Object obj) {
        e<K, V> eVarD = d(obj);
        if (eVarD != null) {
            f(eVarD, true);
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> eVarD = d(obj);
        if (eVarD != null) {
            return eVarD.f49510g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        g<K, V>.c cVar = this.f49495g;
        if (cVar != null) {
            return cVar;
        }
        g<K, V>.c cVar2 = new c();
        this.f49495g = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        e<K, V> eVarB = b(k10, true);
        V v11 = eVarB.f49510g;
        eVarB.f49510g = v10;
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarG = g(obj);
        if (eVarG != null) {
            return eVarG.f49510g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f49491c;
    }

    public g(Comparator<? super K> comparator) {
        this.f49491c = 0;
        this.f49492d = 0;
        this.f49493e = new e<>();
        this.f49489a = comparator == null ? f49488h : comparator;
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    static final class e<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e<K, V> f49504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e<K, V> f49505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e<K, V> f49506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        e<K, V> f49507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e<K, V> f49508e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f49509f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        V f49510g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f49511h;

        e() {
            this.f49509f = null;
            this.f49508e = this;
            this.f49507d = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this.f49505b;
            while (true) {
                e<K, V> eVar2 = eVar;
                e<K, V> eVar3 = this;
                this = eVar2;
                if (this == null) {
                    return eVar3;
                }
                eVar = this.f49505b;
            }
        }

        public e<K, V> b() {
            e<K, V> eVar = this.f49506c;
            while (true) {
                e<K, V> eVar2 = eVar;
                e<K, V> eVar3 = this;
                this = eVar2;
                if (this == null) {
                    return eVar3;
                }
                eVar = this.f49506c;
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k10 = this.f49509f;
                if (k10 != null ? k10.equals(entry.getKey()) : entry.getKey() == null) {
                    V v10 = this.f49510g;
                    if (v10 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v10.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f49509f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f49510g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f49509f;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f49510g;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            V v11 = this.f49510g;
            this.f49510g = v10;
            return v11;
        }

        public String toString() {
            return this.f49509f + "=" + this.f49510g;
        }

        e(e<K, V> eVar, K k10, e<K, V> eVar2, e<K, V> eVar3) {
            this.f49504a = eVar;
            this.f49509f = k10;
            this.f49511h = 1;
            this.f49507d = eVar2;
            this.f49508e = eVar3;
            eVar3.f49507d = this;
            eVar2.f49508e = this;
        }
    }
}
