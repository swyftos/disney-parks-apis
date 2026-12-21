package p267u5;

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

/* JADX INFO: renamed from: u5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5174u<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Map.Entry<?, ?>[] f55230d = new Map.Entry[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @RetainedWith
    private transient AbstractC5175v<Map.Entry<K, V>> f55231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @RetainedWith
    private transient AbstractC5175v<K> f55232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @RetainedWith
    private transient r<V> f55233c;

    /* JADX INFO: renamed from: u5.u$a */
    /* JADX INFO: compiled from: ImmutableMap.java */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Comparator<? super V> f55234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f55235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f55236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f55237d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        C0512a f55238e;

        /* JADX INFO: renamed from: u5.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImmutableMap.java */
        static final class C0512a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f55239a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f55240b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f55241c;

            C0512a(Object obj, Object obj2, Object obj3) {
                this.f55239a = obj;
                this.f55240b = obj2;
                this.f55241c = obj3;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f55239a + "=" + this.f55240b + " and " + this.f55239a + "=" + this.f55241c);
            }
        }

        public a() {
            this(4);
        }

        private AbstractC5174u<K, V> b(boolean z10) {
            Object[] objArrE;
            C0512a c0512a;
            C0512a c0512a2;
            if (z10 && (c0512a2 = this.f55238e) != null) {
                throw c0512a2.a();
            }
            int length = this.f55236c;
            if (this.f55234a == null) {
                objArrE = this.f55235b;
            } else {
                if (this.f55237d) {
                    this.f55235b = Arrays.copyOf(this.f55235b, length * 2);
                }
                objArrE = this.f55235b;
                if (!z10) {
                    objArrE = e(objArrE, this.f55236c);
                    if (objArrE.length < this.f55235b.length) {
                        length = objArrE.length >>> 1;
                    }
                }
                i(objArrE, length, this.f55234a);
            }
            this.f55237d = true;
            O oQ = O.q(length, objArrE, this);
            if (!z10 || (c0512a = this.f55238e) == null) {
                return oQ;
            }
            throw c0512a.a();
        }

        private void d(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f55235b;
            if (i11 > objArr.length) {
                this.f55235b = Arrays.copyOf(objArr, r.b.c(objArr.length, i11));
                this.f55237d = false;
            }
        }

        private Object[] e(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        static <V> void i(Object[] objArr, int i10, Comparator<? super V> comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, L.b(comparator).d(D.j()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        public AbstractC5174u<K, V> a() {
            return c();
        }

        public AbstractC5174u<K, V> c() {
            return b(true);
        }

        public a<K, V> f(K k10, V v10) {
            d(this.f55236c + 1);
            C5162h.a(k10, v10);
            Object[] objArr = this.f55235b;
            int i10 = this.f55236c;
            objArr[i10 * 2] = k10;
            objArr[(i10 * 2) + 1] = v10;
            this.f55236c = i10 + 1;
            return this;
        }

        public a<K, V> g(Map.Entry<? extends K, ? extends V> entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a<K, V> h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                d(this.f55236c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
            return this;
        }

        a(int i10) {
            this.f55235b = new Object[i10 * 2];
            this.f55236c = 0;
            this.f55237d = false;
        }
    }

    AbstractC5174u() {
    }

    public static <K, V> a<K, V> a() {
        return new a<>();
    }

    public static <K, V> a<K, V> b(int i10) {
        C5162h.b(i10, "expectedSize");
        return new a<>(i10);
    }

    public static <K, V> AbstractC5174u<K, V> c(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.h(iterable);
        return aVar.a();
    }

    public static <K, V> AbstractC5174u<K, V> d(Map<? extends K, ? extends V> map) {
        if ((map instanceof AbstractC5174u) && !(map instanceof SortedMap)) {
            AbstractC5174u<K, V> abstractC5174u = (AbstractC5174u) map;
            if (!abstractC5174u.i()) {
                return abstractC5174u;
            }
        }
        return c(map.entrySet());
    }

    public static <K, V> AbstractC5174u<K, V> k() {
        return (AbstractC5174u<K, V>) O.f55109h;
    }

    public static <K, V> AbstractC5174u<K, V> l(K k10, V v10) {
        C5162h.a(k10, v10);
        return O.p(1, new Object[]{k10, v10});
    }

    public static <K, V> AbstractC5174u<K, V> m(K k10, V v10, K k11, V v11) {
        C5162h.a(k10, v10);
        C5162h.a(k11, v11);
        return O.p(2, new Object[]{k10, v10, k11, v11});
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

    abstract AbstractC5175v<Map.Entry<K, V>> e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return D.c(this, obj);
    }

    abstract AbstractC5175v<K> f();

    abstract r<V> g();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v10) {
        V v11 = get(obj);
        return v11 != null ? v11 : v10;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC5175v<Map.Entry<K, V>> entrySet() {
        AbstractC5175v<Map.Entry<K, V>> abstractC5175v = this.f55231a;
        if (abstractC5175v != null) {
            return abstractC5175v;
        }
        AbstractC5175v<Map.Entry<K, V>> abstractC5175vE = e();
        this.f55231a = abstractC5175vE;
        return abstractC5175vE;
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
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC5175v<K> keySet() {
        AbstractC5175v<K> abstractC5175v = this.f55232b;
        if (abstractC5175v != null) {
            return abstractC5175v;
        }
        AbstractC5175v<K> abstractC5175vF = f();
        this.f55232b = abstractC5175vF;
        return abstractC5175vF;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public r<V> values() {
        r<V> rVar = this.f55233c;
        if (rVar != null) {
            return rVar;
        }
        r<V> rVarG = g();
        this.f55233c = rVarG;
        return rVarG;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v10) {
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
