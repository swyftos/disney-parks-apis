package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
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
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class x0<K, V> implements Map<K, V>, Serializable {
    static final Map.Entry<?, ?>[] d = new Map.Entry[0];
    private static final long serialVersionUID = 912559;
    private transient e1<Map.Entry<K, V>> a;
    private transient e1<K> b;
    private transient s0<V> c;

    class a extends d3<K> {
        final /* synthetic */ d3 a;
        final /* synthetic */ x0 b;

        a(x0 x0Var, d3 d3Var) {
            this.a = d3Var;
            this.b = x0Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public K next() {
            return (K) ((Map.Entry) this.a.next()).getKey();
        }
    }

    public static class b<K, V> {
        Comparator<? super V> a;
        Object[] b;
        int c;
        boolean d;
        a e;

        static final class a {
            private final Object a;
            private final Object b;
            private final Object c;

            a(Object obj, Object obj2, Object obj3) {
                this.a = obj;
                this.b = obj2;
                this.c = obj3;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.a + "=" + this.b + " and " + this.a + "=" + this.c);
            }
        }

        public b() {
            this(4);
        }

        private x0<K, V> b(boolean z) {
            Object[] objArrF;
            a aVar;
            a aVar2;
            if (z && (aVar2 = this.e) != null) {
                throw aVar2.a();
            }
            int length = this.c;
            if (this.a == null) {
                objArrF = this.b;
            } else {
                if (this.d) {
                    this.b = Arrays.copyOf(this.b, length * 2);
                }
                objArrF = this.b;
                if (!z) {
                    objArrF = f(objArrF, this.c);
                    if (objArrF.length < this.b.length) {
                        length = objArrF.length >>> 1;
                    }
                }
                k(objArrF, length, this.a);
            }
            this.d = true;
            k2 k2VarY = k2.y(length, objArrF, this);
            if (!z || (aVar = this.e) == null) {
                return k2VarY;
            }
            throw aVar.a();
        }

        private void e(int i) {
            int i2 = i * 2;
            Object[] objArr = this.b;
            if (i2 > objArr.length) {
                this.b = Arrays.copyOf(objArr, s0.b.d(objArr.length, i2));
                this.d = false;
            }
        }

        private Object[] f(Object[] objArr, int i) {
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
                    int i5 = i4 + 1;
                    int i6 = i3 + 1;
                    Object obj2 = objArr[i3];
                    Objects.requireNonNull(obj2);
                    objArr2[i4] = obj2;
                    i4 += 2;
                    i3 += 2;
                    Object obj3 = objArr[i6];
                    Objects.requireNonNull(obj3);
                    objArr2[i5] = obj3;
                }
            }
            return objArr2;
        }

        static <V> void k(Object[] objArr, int i, Comparator<? super V> comparator) {
            Map.Entry[] entryArr = new Map.Entry[i];
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = i2 * 2;
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i3 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i2] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i, d2.from(comparator).onResultOf(q1.O()));
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 * 2;
                objArr[i5] = entryArr[i4].getKey();
                objArr[i5 + 1] = entryArr[i4].getValue();
            }
        }

        public x0<K, V> a() {
            return d();
        }

        public x0<K, V> c() {
            return b(false);
        }

        public x0<K, V> d() {
            return b(true);
        }

        public b<K, V> g(K k, V v) {
            e(this.c + 1);
            r.a(k, v);
            Object[] objArr = this.b;
            int i = this.c;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.c = i + 1;
            return this;
        }

        public b<K, V> h(Map.Entry<? extends K, ? extends V> entry) {
            return g(entry.getKey(), entry.getValue());
        }

        public b<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                e(this.c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                h(it.next());
            }
            return this;
        }

        public b<K, V> j(Map<? extends K, ? extends V> map) {
            return i(map.entrySet());
        }

        b(int i) {
            this.b = new Object[i * 2];
            this.c = 0;
            this.d = false;
        }
    }

    static abstract class c<K, V> extends x0<K, V> {

        class a extends y0<K, V> {
            a() {
            }

            @Override // com.google.common.collect.y0
            x0<K, V> G() {
                return c.this;
            }

            @Override // com.google.common.collect.e1, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            /* JADX INFO: renamed from: j */
            public d3<Map.Entry<K, V>> iterator() {
                return c.this.x();
            }

            @Override // com.google.common.collect.y0, com.google.common.collect.e1, com.google.common.collect.s0
            Object writeReplace() {
                return super.writeReplace();
            }
        }

        c() {
        }

        @Override // com.google.common.collect.x0, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.x0
        e1<Map.Entry<K, V>> h() {
            return new a();
        }

        @Override // com.google.common.collect.x0
        e1<K> i() {
            return new z0(this);
        }

        @Override // com.google.common.collect.x0
        s0<V> j() {
            return new a1(this);
        }

        @Override // com.google.common.collect.x0, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.x0, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }

        @Override // com.google.common.collect.x0
        Object writeReplace() {
            return super.writeReplace();
        }

        abstract d3<Map.Entry<K, V>> x();
    }

    static class d<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Object a;
        private final Object b;

        d(x0<K, V> x0Var) {
            Object[] objArr = new Object[x0Var.size()];
            Object[] objArr2 = new Object[x0Var.size()];
            d3<Map.Entry<K, V>> it = x0Var.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                objArr[i] = next.getKey();
                objArr2[i] = next.getValue();
                i++;
            }
            this.a = objArr;
            this.b = objArr2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        final Object a() {
            Object[] objArr = (Object[]) this.a;
            Object[] objArr2 = (Object[]) this.b;
            b<K, V> bVarB = b(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                bVarB.g(objArr[i], objArr2[i]);
            }
            return bVarB.d();
        }

        b<K, V> b(int i) {
            return new b<>(i);
        }

        final Object readResolve() {
            Object obj = this.a;
            if (!(obj instanceof e1)) {
                return a();
            }
            e1 e1Var = (e1) obj;
            s0 s0Var = (s0) this.b;
            b<K, V> bVarB = b(e1Var.size());
            d3 it = e1Var.iterator();
            d3 it2 = s0Var.iterator();
            while (it.hasNext()) {
                bVarB.g(it.next(), it2.next());
            }
            return bVarB.d();
        }
    }

    x0() {
    }

    public static <K, V> b<K, V> b() {
        return new b<>();
    }

    public static <K, V> b<K, V> c(int i) {
        r.b(i, "expectedSize");
        return new b<>(i);
    }

    public static <K, V> x0<K, V> d(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        b bVar = new b(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        bVar.i(iterable);
        return bVar.a();
    }

    public static <K, V> x0<K, V> e(Map<? extends K, ? extends V> map) {
        if ((map instanceof x0) && !(map instanceof SortedMap)) {
            x0<K, V> x0Var = (x0) map;
            if (!x0Var.m()) {
                return x0Var;
            }
        }
        return d(map.entrySet());
    }

    public static <K, V> x0<K, V> p() {
        return (x0<K, V>) k2.h;
    }

    public static <K, V> x0<K, V> q(K k, V v) {
        r.a(k, v);
        return k2.x(1, new Object[]{k, v});
    }

    public static <K, V> x0<K, V> r(K k, V v, K k2, V v2) {
        r.a(k, v);
        r.a(k2, v2);
        return k2.x(2, new Object[]{k, v, k2, v2});
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <K, V> x0<K, V> s(K k, V v, K k2, V v2, K k3, V v3) {
        r.a(k, v);
        r.a(k2, v2);
        r.a(k3, v3);
        return k2.x(3, new Object[]{k, v, k2, v2, k3, v3});
    }

    public static <K, V> x0<K, V> t(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        r.a(k, v);
        r.a(k2, v2);
        r.a(k3, v3);
        r.a(k4, v4);
        return k2.x(4, new Object[]{k, v, k2, v2, k3, v3, k4, v4});
    }

    public static <K, V> x0<K, V> v(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        r.a(k, v);
        r.a(k2, v2);
        r.a(k3, v3);
        r.a(k4, v4);
        r.a(k5, v5);
        return k2.x(5, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5});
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

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return q1.i(this, obj);
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    abstract e1<Map.Entry<K, V>> h();

    @Override // java.util.Map
    public int hashCode() {
        return t2.d(entrySet());
    }

    abstract e1<K> i();

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    abstract s0<V> j();

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public e1<Map.Entry<K, V>> entrySet() {
        e1<Map.Entry<K, V>> e1Var = this.a;
        if (e1Var != null) {
            return e1Var;
        }
        e1<Map.Entry<K, V>> e1VarH = h();
        this.a = e1VarH;
        return e1VarH;
    }

    boolean l() {
        return false;
    }

    abstract boolean m();

    d3<K> n() {
        return new a(this, entrySet().iterator());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e1<K> keySet() {
        e1<K> e1Var = this.b;
        if (e1Var != null) {
            return e1Var;
        }
        e1<K> e1VarI = i();
        this.b = e1VarI;
        return e1VarI;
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
        return q1.F(this);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public s0<V> values() {
        s0<V> s0Var = this.c;
        if (s0Var != null) {
            return s0Var;
        }
        s0<V> s0VarJ = j();
        this.c = s0VarJ;
        return s0VarJ;
    }

    Object writeReplace() {
        return new d(this);
    }
}
