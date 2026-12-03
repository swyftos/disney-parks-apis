package p063v5;

import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;

/* JADX INFO: renamed from: v5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1926u<K, V> implements Map<K, V>, Serializable {
    static final Map.Entry<?, ?>[] d = new Map.Entry[0];

    @RetainedWith
    private transient AbstractC1927v<Map.Entry<K, V>> a;

    @RetainedWith
    private transient AbstractC1927v<K> b;

    @RetainedWith
    private transient r<V> c;

    /* JADX INFO: renamed from: v5.u$a */
    /* JADX INFO: compiled from: ImmutableMap.java */
    public static class a<K, V> {
        Comparator<? super V> a;
        Object[] b;
        int c;
        boolean d;
        C0117a e;

        /* JADX INFO: renamed from: v5.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImmutableMap.java */
        static final class C0117a {
            private final Object a;
            private final Object b;
            private final Object c;

            C0117a(Object obj, Object obj2, Object obj3) {
                this.a = obj;
                this.b = obj2;
                this.c = obj3;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.a + "=" + this.b + " and " + this.a + "=" + this.c);
            }
        }

        public a() {
            this(4);
        }

        private AbstractC1926u<K, V> b(boolean z) {
            Object[] objArrE;
            C0117a c0117a;
            C0117a c0117a2;
            if (z && (c0117a2 = this.e) != null) {
                throw c0117a2.a();
            }
            int length = this.c;
            if (this.a == null) {
                objArrE = this.b;
            } else {
                if (this.d) {
                    this.b = Arrays.copyOf(this.b, length * 2);
                }
                objArrE = this.b;
                if (!z) {
                    objArrE = e(objArrE, this.c);
                    if (objArrE.length < this.b.length) {
                        length = objArrE.length >>> 1;
                    }
                }
                i(objArrE, length, this.a);
            }
            this.d = true;
            O oQ = O.q(length, objArrE, this);
            if (!z || (c0117a = this.e) == null) {
                return oQ;
            }
            throw c0117a.a();
        }

        private void d(int i) {
            int i2 = i * 2;
            Object[] objArr = this.b;
            if (i2 > objArr.length) {
                this.b = Arrays.copyOf(objArr, r.b.c(objArr.length, i2));
                this.d = false;
            }
        }

        private Object[] e(Object[] objArr, int i) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i2 = i - 1; i2 >= 0; i2--) {
                Object obj = objArr[i2 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i2);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i - bitSet.cardinality()) * 2];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i * 2) {
                if (bitSet.get(i3 >>> 1)) {
                    i3 += 2;
                } else {
                    int i9 = i4 + 1;
                    int i10 = i3 + 1;
                    Object obj2 = objArr[i3];
                    Objects.requireNonNull(obj2);
                    objArr2[i4] = obj2;
                    i4 += 2;
                    i3 += 2;
                    Object obj3 = objArr[i10];
                    Objects.requireNonNull(obj3);
                    objArr2[i9] = obj3;
                }
            }
            return objArr2;
        }

        static <V> void i(Object[] objArr, int i, Comparator<? super V> comparator) {
            Map.Entry[] entryArr = new Map.Entry[i];
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = i2 * 2;
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i3 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i2] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i, L.b(comparator).d(D.j()));
            for (int i4 = 0; i4 < i; i4++) {
                int i9 = i4 * 2;
                objArr[i9] = entryArr[i4].getKey();
                objArr[i9 + 1] = entryArr[i4].getValue();
            }
        }

        public AbstractC1926u<K, V> a() {
            return c();
        }

        public AbstractC1926u<K, V> c() {
            return b(true);
        }

        public a<K, V> f(K k, V v) {
            d(this.c + 1);
            C1914h.a(k, v);
            Object[] objArr = this.b;
            int i = this.c;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.c = i + 1;
            return this;
        }

        public a<K, V> g(Map.Entry<? extends K, ? extends V> entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a<K, V> h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                d(this.c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
            return this;
        }

        a(int i) {
            this.b = new Object[i * 2];
            this.c = 0;
            this.d = false;
        }
    }

    AbstractC1926u() {
    }

    public static <K, V> a<K, V> a() {
        return new a<>();
    }

    public static <K, V> a<K, V> b(int i) {
        C1914h.b(i, "expectedSize");
        return new a<>(i);
    }

    public static <K, V> AbstractC1926u<K, V> c(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.h(iterable);
        return aVar.a();
    }

    public static <K, V> AbstractC1926u<K, V> d(Map<? extends K, ? extends V> map) {
        if ((map instanceof AbstractC1926u) && !(map instanceof SortedMap)) {
            AbstractC1926u<K, V> abstractC1926u = (AbstractC1926u) map;
            if (!abstractC1926u.i()) {
                return abstractC1926u;
            }
        }
        return c(map.entrySet());
    }

    public static <K, V> AbstractC1926u<K, V> l() {
        return (AbstractC1926u<K, V>) O.h;
    }

    public static <K, V> AbstractC1926u<K, V> m(K k, V v) {
        C1914h.a(k, v);
        return O.p(1, new Object[]{k, v});
    }

    public static <K, V> AbstractC1926u<K, V> n(K k, V v, K k2, V v2) {
        C1914h.a(k, v);
        C1914h.a(k2, v2);
        return O.p(2, new Object[]{k, v, k2, v2});
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract AbstractC1927v<Map.Entry<K, V>> e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return D.c(this, obj);
    }

    abstract AbstractC1927v<K> f();

    abstract r<V> g();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC1927v<Map.Entry<K, V>> entrySet() {
        AbstractC1927v<Map.Entry<K, V>> abstractC1927v = this.a;
        if (abstractC1927v != null) {
            return abstractC1927v;
        }
        AbstractC1927v<Map.Entry<K, V>> abstractC1927vE = e();
        this.a = abstractC1927vE;
        return abstractC1927vE;
    }

    @Override // java.util.Map
    public int hashCode() {
        return U.d(entrySet());
    }

    abstract boolean i();

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC1927v<K> keySet() {
        AbstractC1927v<K> abstractC1927v = this.b;
        if (abstractC1927v != null) {
            return abstractC1927v;
        }
        AbstractC1927v<K> abstractC1927vF = f();
        this.b = abstractC1927vF;
        return abstractC1927vF;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public r<V> values() {
        r<V> rVar = this.c;
        if (rVar != null) {
            return rVar;
        }
        r<V> rVarG = g();
        this.c = rVarG;
        return rVarG;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return D.i(this);
    }
}
