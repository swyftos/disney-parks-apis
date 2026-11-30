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

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e0<K, V> extends AbstractMap<K, V> implements n<K, V>, Serializable {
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
    private transient n<V, K> p;

    final class a extends com.google.common.collect.f<K, V> {
        final K a;
        int b;

        a(int i) {
            this.a = (K) d1.a(e0.this.a[i]);
            this.b = i;
        }

        void a() {
            int i = this.b;
            if (i != -1) {
                e0 e0Var = e0.this;
                if (i <= e0Var.c && com.google.common.base.l.a(e0Var.a[i], this.a)) {
                    return;
                }
            }
            this.b = e0.this.r(this.a);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V getValue() {
            a();
            int i = this.b;
            return i == -1 ? (V) d1.b() : (V) d1.a(e0.this.b[i]);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V setValue(V v) {
            a();
            int i = this.b;
            if (i == -1) {
                e0.this.put(this.a, v);
                return (V) d1.b();
            }
            V v2 = (V) d1.a(e0.this.b[i]);
            if (com.google.common.base.l.a(v2, v)) {
                return v;
            }
            e0.this.I(this.b, v, false);
            return v2;
        }
    }

    static final class b<K, V> extends com.google.common.collect.f<V, K> {
        final e0<K, V> a;
        final V b;
        int c;

        b(e0<K, V> e0Var, int i) {
            this.a = e0Var;
            this.b = (V) d1.a(e0Var.b[i]);
            this.c = i;
        }

        private void a() {
            int i = this.c;
            if (i != -1) {
                e0<K, V> e0Var = this.a;
                if (i <= e0Var.c && com.google.common.base.l.a(this.b, e0Var.b[i])) {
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
            a();
            int i = this.c;
            return i == -1 ? (K) d1.b() : (K) d1.a(this.a.a[i]);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K setValue(K k) {
            a();
            int i = this.c;
            if (i == -1) {
                this.a.B(this.b, k, false);
                return (K) d1.b();
            }
            K k2 = (K) d1.a(this.a.a[i]);
            if (com.google.common.base.l.a(k2, k)) {
                return k;
            }
            this.a.H(this.c, k, false);
            return k2;
        }
    }

    final class c extends h<K, V, Map.Entry<K, V>> {
        c() {
            super(e0.this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.e0.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(int i) {
            return new a(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iR = e0.this.r(key);
                if (iR != -1 && com.google.common.base.l.a(value, e0.this.b[iR])) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iC = f0.c(key);
            int iS = e0.this.s(key, iC);
            if (iS == -1 || !com.google.common.base.l.a(value, e0.this.b[iS])) {
                return false;
            }
            e0.this.E(iS, iC);
            return true;
        }
    }

    static class d<K, V> extends AbstractMap<V, K> implements n<V, K>, Serializable {
        private final e0<K, V> a;
        private transient Set<Map.Entry<V, K>> b;

        d(e0<K, V> e0Var) {
            this.a = e0Var;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            ((e0) this.a).p = this;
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

        @Override // com.google.common.collect.n
        public n<K, V> g() {
            return this.a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K get(Object obj) {
            return this.a.v(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.a.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K put(V v, K k) {
            return this.a.B(v, k, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K remove(Object obj) {
            return this.a.G(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.c;
        }
    }

    static class e<K, V> extends h<K, V, Map.Entry<V, K>> {
        e(e0<K, V> e0Var) {
            super(e0Var);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.e0.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<V, K> a(int i) {
            return new b(this.a, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iT = this.a.t(key);
                if (iT != -1 && com.google.common.base.l.a(this.a.a[iT], value)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iC = f0.c(key);
            int iU = this.a.u(key, iC);
            if (iU == -1 || !com.google.common.base.l.a(this.a.a[iU], value)) {
                return false;
            }
            this.a.F(iU, iC);
            return true;
        }
    }

    final class f extends h<K, V, K> {
        f() {
            super(e0.this);
        }

        @Override // com.google.common.collect.e0.h
        K a(int i) {
            return (K) d1.a(e0.this.a[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return e0.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iC = f0.c(obj);
            int iS = e0.this.s(obj, iC);
            if (iS == -1) {
                return false;
            }
            e0.this.E(iS, iC);
            return true;
        }
    }

    final class g extends h<K, V, V> {
        g() {
            super(e0.this);
        }

        @Override // com.google.common.collect.e0.h
        V a(int i) {
            return (V) d1.a(e0.this.b[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return e0.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iC = f0.c(obj);
            int iU = e0.this.u(obj, iC);
            if (iU == -1) {
                return false;
            }
            e0.this.F(iU, iC);
            return true;
        }
    }

    static abstract class h<K, V, T> extends AbstractSet<T> {
        final e0<K, V> a;

        class a implements Iterator<T> {
            private int a;
            private int b = -1;
            private int c;
            private int d;

            a() {
                this.a = ((e0) h.this.a).i;
                e0<K, V> e0Var = h.this.a;
                this.c = e0Var.d;
                this.d = e0Var.c;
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
                T t = (T) h.this.a(this.a);
                this.b = this.a;
                this.a = ((e0) h.this.a).l[this.a];
                this.d--;
                return t;
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                p.d(this.b != -1);
                h.this.a.C(this.b);
                int i = this.a;
                e0<K, V> e0Var = h.this.a;
                if (i == e0Var.c) {
                    this.a = this.b;
                }
                this.b = -1;
                this.c = e0Var.d;
            }
        }

        h(e0<K, V> e0Var) {
            this.a = e0Var;
        }

        abstract T a(int i);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<T> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.c;
        }
    }

    private e0(int i) {
        w(i);
    }

    private void D(int i, int i2, int i3) {
        com.google.common.base.p.d(i != -1);
        m(i, i2);
        n(i, i3);
        J(this.k[i], this.l[i]);
        z(this.c - 1, i);
        K[] kArr = this.a;
        int i4 = this.c;
        kArr[i4 - 1] = null;
        this.b[i4 - 1] = null;
        this.c = i4 - 1;
        this.d++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(int i, K k, boolean z) {
        int i2;
        com.google.common.base.p.d(i != -1);
        int iC = f0.c(k);
        int iS = s(k, iC);
        int i3 = this.j;
        if (iS == -1) {
            i2 = -2;
        } else {
            if (!z) {
                throw new IllegalArgumentException("Key already present in map: " + k);
            }
            i3 = this.k[iS];
            i2 = this.l[iS];
            E(iS, iC);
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
        J(this.k[i], this.l[i]);
        m(i, f0.c(this.a[i]));
        this.a[i] = k;
        x(i, f0.c(k));
        J(i3, i);
        J(i, iS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(int i, V v, boolean z) {
        com.google.common.base.p.d(i != -1);
        int iC = f0.c(v);
        int iU = u(v, iC);
        if (iU != -1) {
            if (!z) {
                throw new IllegalArgumentException("Value already present in map: " + v);
            }
            F(iU, iC);
            if (i == this.c) {
                i = iU;
            }
        }
        n(i, f0.c(this.b[i]));
        this.b[i] = v;
        y(i, iC);
    }

    private void J(int i, int i2) {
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

    public static <K, V> e0<K, V> j() {
        return k(16);
    }

    public static <K, V> e0<K, V> k(int i) {
        return new e0<>(i);
    }

    private static int[] l(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void m(int i, int i2) {
        com.google.common.base.p.d(i != -1);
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
        com.google.common.base.p.d(i != -1);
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
            int iD = h0.b.d(iArr.length, i);
            this.a = (K[]) Arrays.copyOf(this.a, iD);
            this.b = (V[]) Arrays.copyOf(this.b, iD);
            this.g = p(this.g, iD);
            this.h = p(this.h, iD);
            this.k = p(this.k, iD);
            this.l = p(this.l, iD);
        }
        if (this.e.length < i) {
            int iA = f0.a(i, 1.0d);
            this.e = l(iA);
            this.f = l(iA);
            for (int i2 = 0; i2 < this.c; i2++) {
                int i3 = i(f0.c(this.a[i2]));
                int[] iArr2 = this.g;
                int[] iArr3 = this.e;
                iArr2[i2] = iArr3[i3];
                iArr3[i3] = i2;
                int i4 = i(f0.c(this.b[i2]));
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
        int iE = s1.e(objectInputStream);
        w(16);
        s1.b(this, objectInputStream, iE);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        s1.f(this, objectOutputStream);
    }

    private void x(int i, int i2) {
        com.google.common.base.p.d(i != -1);
        int i3 = i(i2);
        int[] iArr = this.g;
        int[] iArr2 = this.e;
        iArr[i] = iArr2[i3];
        iArr2[i3] = i;
    }

    private void y(int i, int i2) {
        com.google.common.base.p.d(i != -1);
        int i3 = i(i2);
        int[] iArr = this.h;
        int[] iArr2 = this.f;
        iArr[i] = iArr2[i3];
        iArr2[i3] = i;
    }

    private void z(int i, int i2) {
        int i3;
        int i4;
        if (i == i2) {
            return;
        }
        int i5 = this.k[i];
        int i6 = this.l[i];
        J(i5, i2);
        J(i2, i6);
        K[] kArr = this.a;
        K k = kArr[i];
        V[] vArr = this.b;
        V v = vArr[i];
        kArr[i2] = k;
        vArr[i2] = v;
        int i7 = i(f0.c(k));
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
        int i10 = i(f0.c(v));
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

    V A(K k, V v, boolean z) {
        int iC = f0.c(k);
        int iS = s(k, iC);
        if (iS != -1) {
            V v2 = this.b[iS];
            if (com.google.common.base.l.a(v2, v)) {
                return v;
            }
            I(iS, v, z);
            return v2;
        }
        int iC2 = f0.c(v);
        int iU = u(v, iC2);
        if (!z) {
            com.google.common.base.p.l(iU == -1, "Value already present: %s", v);
        } else if (iU != -1) {
            F(iU, iC2);
        }
        o(this.c + 1);
        K[] kArr = this.a;
        int i = this.c;
        kArr[i] = k;
        this.b[i] = v;
        x(i, iC);
        y(this.c, iC2);
        J(this.j, this.c);
        J(this.c, -2);
        this.c++;
        this.d++;
        return null;
    }

    K B(V v, K k, boolean z) {
        int iC = f0.c(v);
        int iU = u(v, iC);
        if (iU != -1) {
            K k2 = this.a[iU];
            if (com.google.common.base.l.a(k2, k)) {
                return k;
            }
            H(iU, k, z);
            return k2;
        }
        int i = this.j;
        int iC2 = f0.c(k);
        int iS = s(k, iC2);
        if (!z) {
            com.google.common.base.p.l(iS == -1, "Key already present: %s", k);
        } else if (iS != -1) {
            i = this.k[iS];
            E(iS, iC2);
        }
        o(this.c + 1);
        K[] kArr = this.a;
        int i2 = this.c;
        kArr[i2] = k;
        this.b[i2] = v;
        x(i2, iC2);
        y(this.c, iC);
        int i3 = i == -2 ? this.i : this.l[i];
        J(i, this.c);
        J(this.c, i3);
        this.c++;
        this.d++;
        return null;
    }

    void C(int i) {
        E(i, f0.c(this.a[i]));
    }

    void E(int i, int i2) {
        D(i, i2, f0.c(this.b[i]));
    }

    void F(int i, int i2) {
        D(i, f0.c(this.a[i]), i2);
    }

    K G(Object obj) {
        int iC = f0.c(obj);
        int iU = u(obj, iC);
        if (iU == -1) {
            return null;
        }
        K k = this.a[iU];
        F(iU, iC);
        return k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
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

    @Override // com.google.common.collect.n
    public n<V, K> g() {
        n<V, K> nVar = this.p;
        if (nVar != null) {
            return nVar;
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
        return A(k, v, false);
    }

    int q(Object obj, int i, int[] iArr, int[] iArr2, Object[] objArr) {
        int i2 = iArr[i(i)];
        while (i2 != -1) {
            if (com.google.common.base.l.a(objArr[i2], obj)) {
                return i2;
            }
            i2 = iArr2[i2];
        }
        return -1;
    }

    int r(Object obj) {
        return s(obj, f0.c(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        int iC = f0.c(obj);
        int iS = s(obj, iC);
        if (iS == -1) {
            return null;
        }
        V v = this.b[iS];
        E(iS, iC);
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
        return u(obj, f0.c(obj));
    }

    int u(Object obj, int i) {
        return q(obj, i, this.f, this.h, this.b);
    }

    K v(Object obj) {
        int iT = t(obj);
        if (iT == -1) {
            return null;
        }
        return this.a[iT];
    }

    void w(int i) {
        p.b(i, "expectedSize");
        int iA = f0.a(i, 1.0d);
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
