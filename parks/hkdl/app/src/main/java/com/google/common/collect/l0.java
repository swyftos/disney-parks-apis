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
import java.util.SortedMap;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class l0<K, V> implements Map<K, V>, Serializable {
    static final Map.Entry<?, ?>[] d = new Map.Entry[0];
    private static final long serialVersionUID = 912559;
    private transient p0<Map.Entry<K, V>> a;
    private transient p0<K> b;
    private transient h0<V> c;

    public static class a<K, V> {
        Comparator<? super V> a;
        Object[] b;
        int c;
        boolean d;
        C0010a e;

        /* JADX INFO: renamed from: com.google.common.collect.l0$a$a, reason: collision with other inner class name */
        static final class C0010a {
            private final Object a;
            private final Object b;
            private final Object c;

            C0010a(Object obj, Object obj2, Object obj3) {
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

        private l0<K, V> b(boolean z) {
            Object[] objArrF;
            C0010a c0010a;
            C0010a c0010a2;
            if (z && (c0010a2 = this.e) != null) {
                throw c0010a2.a();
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
            n1 n1VarV = n1.v(length, objArrF, this);
            if (!z || (c0010a = this.e) == null) {
                return n1VarV;
            }
            throw c0010a.a();
        }

        private void e(int i) {
            int i2 = i * 2;
            Object[] objArr = this.b;
            if (i2 > objArr.length) {
                this.b = Arrays.copyOf(objArr, h0.b.d(objArr.length, i2));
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
            Arrays.sort(entryArr, 0, i, i1.b(comparator).h(v0.D()));
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 * 2;
                objArr[i5] = entryArr[i4].getKey();
                objArr[i5 + 1] = entryArr[i4].getValue();
            }
        }

        public l0<K, V> a() {
            return d();
        }

        public l0<K, V> c() {
            return b(false);
        }

        public l0<K, V> d() {
            return b(true);
        }

        public a<K, V> g(K k, V v) {
            e(this.c + 1);
            p.a(k, v);
            Object[] objArr = this.b;
            int i = this.c;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.c = i + 1;
            return this;
        }

        public a<K, V> h(Map.Entry<? extends K, ? extends V> entry) {
            return g(entry.getKey(), entry.getValue());
        }

        public a<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                e(this.c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                h(it.next());
            }
            return this;
        }

        public a<K, V> j(Map<? extends K, ? extends V> map) {
            return i(map.entrySet());
        }

        a(int i) {
            this.b = new Object[i * 2];
            this.c = 0;
            this.d = false;
        }
    }

    static class b<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Object a;
        private final Object b;

        b(l0<K, V> l0Var) {
            Object[] objArr = new Object[l0Var.size()];
            Object[] objArr2 = new Object[l0Var.size()];
            b2<Map.Entry<K, V>> it = l0Var.entrySet().iterator();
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
            a<K, V> aVarB = b(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                aVarB.g(objArr[i], objArr2[i]);
            }
            return aVarB.d();
        }

        a<K, V> b(int i) {
            return new a<>(i);
        }

        final Object readResolve() {
            Object obj = this.a;
            if (!(obj instanceof p0)) {
                return a();
            }
            p0 p0Var = (p0) obj;
            h0 h0Var = (h0) this.b;
            a<K, V> aVarB = b(p0Var.size());
            b2 it = p0Var.iterator();
            b2 it2 = h0Var.iterator();
            while (it.hasNext()) {
                aVarB.g(it.next(), it2.next());
            }
            return aVarB.d();
        }
    }

    l0() {
    }

    public static <K, V> a<K, V> b() {
        return new a<>();
    }

    public static <K, V> a<K, V> c(int i) {
        p.b(i, "expectedSize");
        return new a<>(i);
    }

    public static <K, V> l0<K, V> d(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.i(iterable);
        return aVar.a();
    }

    public static <K, V> l0<K, V> f(Map<? extends K, ? extends V> map) {
        if ((map instanceof l0) && !(map instanceof SortedMap)) {
            l0<K, V> l0Var = (l0) map;
            if (!l0Var.l()) {
                return l0Var;
            }
        }
        return d(map.entrySet());
    }

    public static <K, V> l0<K, V> n() {
        return (l0<K, V>) n1.h;
    }

    public static <K, V> l0<K, V> o(K k, V v) {
        p.a(k, v);
        return n1.u(1, new Object[]{k, v});
    }

    public static <K, V> l0<K, V> p(K k, V v, K k2, V v2) {
        p.a(k, v);
        p.a(k2, v2);
        return n1.u(2, new Object[]{k, v, k2, v2});
    }

    public static <K, V> l0<K, V> q(K k, V v, K k2, V v2, K k3, V v3) {
        p.a(k, v);
        p.a(k2, v2);
        p.a(k3, v3);
        return n1.u(3, new Object[]{k, v, k2, v2, k3, v3});
    }

    public static <K, V> l0<K, V> r(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        p.a(k, v);
        p.a(k2, v2);
        p.a(k3, v3);
        p.a(k4, v4);
        return n1.u(4, new Object[]{k, v, k2, v2, k3, v3, k4, v4});
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <K, V> l0<K, V> s(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        p.a(k, v);
        p.a(k2, v2);
        p.a(k3, v3);
        p.a(k4, v4);
        p.a(k5, v5);
        return n1.u(5, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5});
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
        return v0.h(this, obj);
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    abstract p0<Map.Entry<K, V>> h();

    @Override // java.util.Map
    public int hashCode() {
        return u1.d(entrySet());
    }

    abstract p0<K> i();

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    abstract h0<V> j();

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public p0<Map.Entry<K, V>> entrySet() {
        p0<Map.Entry<K, V>> p0Var = this.a;
        if (p0Var != null) {
            return p0Var;
        }
        p0<Map.Entry<K, V>> p0VarH = h();
        this.a = p0VarH;
        return p0VarH;
    }

    abstract boolean l();

    @Override // java.util.Map
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public p0<K> keySet() {
        p0<K> p0Var = this.b;
        if (p0Var != null) {
            return p0Var;
        }
        p0<K> p0VarI = i();
        this.b = p0VarI;
        return p0VarI;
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

    @Override // java.util.Map
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public h0<V> values() {
        h0<V> h0Var = this.c;
        if (h0Var != null) {
            return h0Var;
        }
        h0<V> h0VarJ = j();
        this.c = h0VarJ;
        return h0VarJ;
    }

    public String toString() {
        return v0.w(this);
    }

    Object writeReplace() {
        return new b(this);
    }
}
