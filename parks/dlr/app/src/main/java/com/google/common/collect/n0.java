package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class n0<K, V> extends AbstractMap<K, V> implements p<K, V>, Serializable {
    transient K[] a;
    transient V[] b;
    transient int c;
    transient int d;
    private transient int[] e;
    private transient int[] f;
    private transient int[] g;
    private transient int[] h;
    private transient int i;
    private transient int j;
    private transient int[] k;
    private transient int[] l;
    private transient Set<K> m;
    private transient Set<V> n;
    private transient Set<Map.Entry<K, V>> o;
    private transient p<V, K> p;

    final class a extends com.google.common.collect.f<K, V> {
        final K a;
        int b;

        a(int i) {
            this.a = (K) y1.a(n0.this.a[i]);
            this.b = i;
        }

        void b() {
            int i = this.b;
            if (i != -1) {
                n0 n0Var = n0.this;
                if (i <= n0Var.c && com.google.common.base.o.a(n0Var.a[i], this.a)) {
                    return;
                }
            }
            this.b = n0.this.r(this.a);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V getValue() {
            b();
            int i = this.b;
            return i == -1 ? (V) y1.b() : (V) y1.a(n0.this.b[i]);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V setValue(V v) {
            b();
            int i = this.b;
            if (i == -1) {
                n0.this.put(this.a, v);
                return (V) y1.b();
            }
            V v2 = (V) y1.a(n0.this.b[i]);
            if (com.google.common.base.o.a(v2, v)) {
                return v;
            }
            n0.this.J(this.b, v, false);
            return v2;
        }
    }

    static final class b<K, V> extends com.google.common.collect.f<V, K> {
        final n0<K, V> a;
        final V b;
        int c;

        b(n0<K, V> n0Var, int i) {
            this.a = n0Var;
            this.b = (V) y1.a(n0Var.b[i]);
            this.c = i;
        }

        private void b() {
            int i = this.c;
            if (i != -1) {
                n0<K, V> n0Var = this.a;
                if (i <= n0Var.c && com.google.common.base.o.a(this.b, n0Var.b[i])) {
                    return;
                }
            }
            this.c = this.a.t(this.b);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V getKey() {
            return this.b;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K getValue() {
            b();
            int i = this.c;
            return i == -1 ? (K) y1.b() : (K) y1.a(this.a.a[i]);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K setValue(K k) {
            b();
            int i = this.c;
            if (i == -1) {
                this.a.C(this.b, k, false);
                return (K) y1.b();
            }
            K k2 = (K) y1.a(this.a.a[i]);
            if (com.google.common.base.o.a(k2, k)) {
                return k;
            }
            this.a.I(this.c, k, false);
            return k2;
        }
    }

    final class c extends h<K, V, Map.Entry<K, V>> {
        c() {
            super(n0.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iR = n0.this.r(key);
                if (iR != -1 && com.google.common.base.o.a(value, n0.this.b[iR])) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.n0.h
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> d(int i) {
            return new a(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = q0.d(key);
            int iS = n0.this.s(key, iD);
            if (iS == -1 || !com.google.common.base.o.a(value, n0.this.b[iS])) {
                return false;
            }
            n0.this.F(iS, iD);
            return true;
        }
    }

    static class d<K, V> extends AbstractMap<V, K> implements p<V, K>, Serializable {
        private final n0<K, V> a;
        private transient Set<Map.Entry<V, K>> b;

        d(n0<K, V> n0Var) {
            this.a = n0Var;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            ((n0) this.a).p = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Set<K> values() {
            return this.a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.a.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.b;
            if (set != null) {
                return set;
            }
            e eVar = new e(this.a);
            this.b = eVar;
            return eVar;
        }

        @Override // com.google.common.collect.p
        public p<K, V> g() {
            return this.a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K get(Object obj) {
            return this.a.w(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.a.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K put(V v, K k) {
            return this.a.C(v, k, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K remove(Object obj) {
            return this.a.H(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.c;
        }
    }

    static class e<K, V> extends h<K, V, Map.Entry<V, K>> {
        e(n0<K, V> n0Var) {
            super(n0Var);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iT = this.a.t(key);
                if (iT != -1 && com.google.common.base.o.a(this.a.a[iT], value)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.n0.h
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<V, K> d(int i) {
            return new b(this.a, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = q0.d(key);
            int iV = this.a.v(key, iD);
            if (iV == -1 || !com.google.common.base.o.a(this.a.a[iV], value)) {
                return false;
            }
            this.a.G(iV, iD);
            return true;
        }
    }

    final class f extends h<K, V, K> {
        f() {
            super(n0.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return n0.this.containsKey(obj);
        }

        @Override // com.google.common.collect.n0.h
        K d(int i) {
            return (K) y1.a(n0.this.a[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD = q0.d(obj);
            int iS = n0.this.s(obj, iD);
            if (iS == -1) {
                return false;
            }
            n0.this.F(iS, iD);
            return true;
        }
    }

    final class g extends h<K, V, V> {
        g() {
            super(n0.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return n0.this.containsValue(obj);
        }

        @Override // com.google.common.collect.n0.h
        V d(int i) {
            return (V) y1.a(n0.this.b[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD = q0.d(obj);
            int iV = n0.this.v(obj, iD);
            if (iV == -1) {
                return false;
            }
            n0.this.G(iV, iD);
            return true;
        }
    }

    static abstract class h<K, V, T> extends AbstractSet<T> {
        final n0<K, V> a;

        class a implements Iterator<T> {
            private int a;
            private int b = -1;
            private int c;
            private int d;

            a() {
                this.a = ((n0) h.this.a).i;
                n0<K, V> n0Var = h.this.a;
                this.c = n0Var.d;
                this.d = n0Var.c;
            }

            private void a() {
                if (h.this.a.d != this.c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                a();
                return this.a != -2 && this.d > 0;
            }

            @Override // java.util.Iterator
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T t = (T) h.this.d(this.a);
                this.b = this.a;
                this.a = ((n0) h.this.a).l[this.a];
                this.d--;
                return t;
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                r.d(this.b != -1);
                h.this.a.D(this.b);
                int i = this.a;
                n0<K, V> n0Var = h.this.a;
                if (i == n0Var.c) {
                    this.a = this.b;
                }
                this.b = -1;
                this.c = n0Var.d;
            }
        }

        h(n0<K, V> n0Var) {
            this.a = n0Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        abstract T d(int i);

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<T> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.c;
        }
    }

    private n0(int i) {
        x(i);
    }

    private void A(int i, int i2) {
        int i3;
        int i4;
        if (i == i2) {
            return;
        }
        int i5 = this.k[i];
        int i6 = this.l[i];
        L(i5, i2);
        L(i2, i6);
        K[] kArr = this.a;
        K k = kArr[i];
        V[] vArr = this.b;
        V v = vArr[i];
        kArr[i2] = k;
        vArr[i2] = v;
        int i7 = i(q0.d(k));
        int[] iArr = this.e;
        int i8 = iArr[i7];
        if (i8 == i) {
            iArr[i7] = i2;
        } else {
            int i9 = this.g[i8];
            while (true) {
                i3 = i8;
                i8 = i9;
                if (i8 == i) {
                    break;
                } else {
                    i9 = this.g[i8];
                }
            }
            this.g[i3] = i2;
        }
        int[] iArr2 = this.g;
        iArr2[i2] = iArr2[i];
        iArr2[i] = -1;
        int i10 = i(q0.d(v));
        int[] iArr3 = this.f;
        int i11 = iArr3[i10];
        if (i11 == i) {
            iArr3[i10] = i2;
        } else {
            int i12 = this.h[i11];
            while (true) {
                i4 = i11;
                i11 = i12;
                if (i11 == i) {
                    break;
                } else {
                    i12 = this.h[i11];
                }
            }
            this.h[i4] = i2;
        }
        int[] iArr4 = this.h;
        iArr4[i2] = iArr4[i];
        iArr4[i] = -1;
    }

    private void E(int i, int i2, int i3) {
        com.google.common.base.s.d(i != -1);
        m(i, i2);
        n(i, i3);
        L(this.k[i], this.l[i]);
        A(this.c - 1, i);
        K[] kArr = this.a;
        int i4 = this.c;
        kArr[i4 - 1] = null;
        this.b[i4 - 1] = null;
        this.c = i4 - 1;
        this.d++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(int i, K k, boolean z) {
        int i2;
        com.google.common.base.s.d(i != -1);
        int iD = q0.d(k);
        int iS = s(k, iD);
        int i3 = this.j;
        if (iS == -1) {
            i2 = -2;
        } else {
            if (!z) {
                throw new IllegalArgumentException("Key already present in map: " + k);
            }
            i3 = this.k[iS];
            i2 = this.l[iS];
            F(iS, iD);
            if (i == this.c) {
                i = iS;
            }
        }
        if (i3 == i) {
            i3 = this.k[i];
        } else if (i3 == this.c) {
            i3 = iS;
        }
        if (i2 == i) {
            iS = this.l[i];
        } else if (i2 != this.c) {
            iS = i2;
        }
        L(this.k[i], this.l[i]);
        m(i, q0.d(this.a[i]));
        this.a[i] = k;
        y(i, q0.d(k));
        L(i3, i);
        L(i, iS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(int i, V v, boolean z) {
        com.google.common.base.s.d(i != -1);
        int iD = q0.d(v);
        int iV = v(v, iD);
        if (iV != -1) {
            if (!z) {
                throw new IllegalArgumentException("Value already present in map: " + v);
            }
            G(iV, iD);
            if (i == this.c) {
                i = iV;
            }
        }
        n(i, q0.d(this.b[i]));
        this.b[i] = v;
        z(i, iD);
    }

    private void L(int i, int i2) {
        if (i == -2) {
            this.i = i2;
        } else {
            this.l[i] = i2;
        }
        if (i2 == -2) {
            this.j = i;
        } else {
            this.k[i2] = i;
        }
    }

    private int i(int i) {
        return (this.e.length - 1) & i;
    }

    public static <K, V> n0<K, V> j() {
        return k(16);
    }

    public static <K, V> n0<K, V> k(int i) {
        return new n0<>(i);
    }

    private static int[] l(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void m(int i, int i2) {
        com.google.common.base.s.d(i != -1);
        int i3 = i(i2);
        int[] iArr = this.e;
        int i4 = iArr[i3];
        if (i4 == i) {
            int[] iArr2 = this.g;
            iArr[i3] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i5 = this.g[i4];
        while (true) {
            int i6 = i4;
            i4 = i5;
            if (i4 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.a[i]);
            }
            if (i4 == i) {
                int[] iArr3 = this.g;
                iArr3[i6] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i5 = this.g[i4];
        }
    }

    private void n(int i, int i2) {
        com.google.common.base.s.d(i != -1);
        int i3 = i(i2);
        int[] iArr = this.f;
        int i4 = iArr[i3];
        if (i4 == i) {
            int[] iArr2 = this.h;
            iArr[i3] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i5 = this.h[i4];
        while (true) {
            int i6 = i4;
            i4 = i5;
            if (i4 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.b[i]);
            }
            if (i4 == i) {
                int[] iArr3 = this.h;
                iArr3[i6] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i5 = this.h[i4];
        }
    }

    private void o(int i) {
        int[] iArr = this.g;
        if (iArr.length < i) {
            int iD = s0.b.d(iArr.length, i);
            this.a = (K[]) Arrays.copyOf(this.a, iD);
            this.b = (V[]) Arrays.copyOf(this.b, iD);
            this.g = p(this.g, iD);
            this.h = p(this.h, iD);
            this.k = p(this.k, iD);
            this.l = p(this.l, iD);
        }
        if (this.e.length < i) {
            int iA = q0.a(i, 1.0d);
            this.e = l(iA);
            this.f = l(iA);
            for (int i2 = 0; i2 < this.c; i2++) {
                int i3 = i(q0.d(this.a[i2]));
                int[] iArr2 = this.g;
                int[] iArr3 = this.e;
                iArr2[i2] = iArr3[i3];
                iArr3[i3] = i2;
                int i4 = i(q0.d(this.b[i2]));
                int[] iArr4 = this.h;
                int[] iArr5 = this.f;
                iArr4[i2] = iArr5[i4];
                iArr5[i4] = i2;
            }
        }
    }

    private static int[] p(int[] iArr, int i) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        Arrays.fill(iArrCopyOf, length, i, -1);
        return iArrCopyOf;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iE = q2.e(objectInputStream);
        x(16);
        q2.b(this, objectInputStream, iE);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        q2.f(this, objectOutputStream);
    }

    private void y(int i, int i2) {
        com.google.common.base.s.d(i != -1);
        int i3 = i(i2);
        int[] iArr = this.g;
        int[] iArr2 = this.e;
        iArr[i] = iArr2[i3];
        iArr2[i3] = i;
    }

    private void z(int i, int i2) {
        com.google.common.base.s.d(i != -1);
        int i3 = i(i2);
        int[] iArr = this.h;
        int[] iArr2 = this.f;
        iArr[i] = iArr2[i3];
        iArr2[i3] = i;
    }

    V B(K k, V v, boolean z) {
        int iD = q0.d(k);
        int iS = s(k, iD);
        if (iS != -1) {
            V v2 = this.b[iS];
            if (com.google.common.base.o.a(v2, v)) {
                return v;
            }
            J(iS, v, z);
            return v2;
        }
        int iD2 = q0.d(v);
        int iV = v(v, iD2);
        if (!z) {
            com.google.common.base.s.l(iV == -1, "Value already present: %s", v);
        } else if (iV != -1) {
            G(iV, iD2);
        }
        o(this.c + 1);
        K[] kArr = this.a;
        int i = this.c;
        kArr[i] = k;
        this.b[i] = v;
        y(i, iD);
        z(this.c, iD2);
        L(this.j, this.c);
        L(this.c, -2);
        this.c++;
        this.d++;
        return null;
    }

    K C(V v, K k, boolean z) {
        int iD = q0.d(v);
        int iV = v(v, iD);
        if (iV != -1) {
            K k2 = this.a[iV];
            if (com.google.common.base.o.a(k2, k)) {
                return k;
            }
            I(iV, k, z);
            return k2;
        }
        int i = this.j;
        int iD2 = q0.d(k);
        int iS = s(k, iD2);
        if (!z) {
            com.google.common.base.s.l(iS == -1, "Key already present: %s", k);
        } else if (iS != -1) {
            i = this.k[iS];
            F(iS, iD2);
        }
        o(this.c + 1);
        K[] kArr = this.a;
        int i2 = this.c;
        kArr[i2] = k;
        this.b[i2] = v;
        y(i2, iD2);
        z(this.c, iD);
        int i3 = i == -2 ? this.i : this.l[i];
        L(i, this.c);
        L(this.c, i3);
        this.c++;
        this.d++;
        return null;
    }

    void D(int i) {
        F(i, q0.d(this.a[i]));
    }

    void F(int i, int i2) {
        E(i, i2, q0.d(this.b[i]));
    }

    void G(int i, int i2) {
        E(i, q0.d(this.a[i]), i2);
    }

    K H(Object obj) {
        int iD = q0.d(obj);
        int iV = v(obj, iD);
        if (iV == -1) {
            return null;
        }
        K k = this.a[iV];
        G(iV, iD);
        return k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public Set<V> values() {
        Set<V> set = this.n;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.n = gVar;
        return gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.a, 0, this.c, (Object) null);
        Arrays.fill(this.b, 0, this.c, (Object) null);
        Arrays.fill(this.e, -1);
        Arrays.fill(this.f, -1);
        Arrays.fill(this.g, 0, this.c, -1);
        Arrays.fill(this.h, 0, this.c, -1);
        Arrays.fill(this.k, 0, this.c, -1);
        Arrays.fill(this.l, 0, this.c, -1);
        this.c = 0;
        this.i = -2;
        this.j = -2;
        this.d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return r(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        return t(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.o;
        if (set != null) {
            return set;
        }
        c cVar = new c();
        this.o = cVar;
        return cVar;
    }

    @Override // com.google.common.collect.p
    public p<V, K> g() {
        p<V, K> pVar = this.p;
        if (pVar != null) {
            return pVar;
        }
        d dVar = new d(this);
        this.p = dVar;
        return dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int iR = r(obj);
        if (iR == -1) {
            return null;
        }
        return this.b[iR];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.m;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.m = fVar;
        return fVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        return B(k, v, false);
    }

    int q(Object obj, int i, int[] iArr, int[] iArr2, Object[] objArr) {
        int i2 = iArr[i(i)];
        while (i2 != -1) {
            if (com.google.common.base.o.a(objArr[i2], obj)) {
                return i2;
            }
            i2 = iArr2[i2];
        }
        return -1;
    }

    int r(Object obj) {
        return s(obj, q0.d(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        int iD = q0.d(obj);
        int iS = s(obj, iD);
        if (iS == -1) {
            return null;
        }
        V v = this.b[iS];
        F(iS, iD);
        return v;
    }

    int s(Object obj, int i) {
        return q(obj, i, this.e, this.g, this.a);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.c;
    }

    int t(Object obj) {
        return v(obj, q0.d(obj));
    }

    int v(Object obj, int i) {
        return q(obj, i, this.f, this.h, this.b);
    }

    K w(Object obj) {
        int iT = t(obj);
        if (iT == -1) {
            return null;
        }
        return this.a[iT];
    }

    void x(int i) {
        r.b(i, "expectedSize");
        int iA = q0.a(i, 1.0d);
        this.c = 0;
        this.a = (K[]) new Object[i];
        this.b = (V[]) new Object[i];
        this.e = l(iA);
        this.f = l(iA);
        this.g = l(i);
        this.h = l(i);
        this.i = -2;
        this.j = -2;
        this.k = l(i);
        this.l = l(i);
    }
}
