package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class r<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Object j = new Object();
    private transient Object a;
    transient int[] b;
    transient Object[] c;
    transient Object[] d;
    private transient int e;
    private transient int f;
    private transient Set<K> g;
    private transient Set<Map.Entry<K, V>> h;
    private transient Collection<V> i;

    class a extends r<K, V>.e<K> {
        a() {
            super(r.this, null);
        }

        @Override // com.google.common.collect.r.e
        K b(int i) {
            return (K) r.this.K(i);
        }
    }

    class b extends r<K, V>.e<Map.Entry<K, V>> {
        b() {
            super(r.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.r.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> b(int i) {
            return new g(i);
        }
    }

    class c extends r<K, V>.e<V> {
        c() {
            super(r.this, null);
        }

        @Override // com.google.common.collect.r.e
        V b(int i) {
            return (V) r.this.b0(i);
        }
    }

    class d extends AbstractSet<Map.Entry<K, V>> {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            r.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapA = r.this.A();
            if (mapA != null) {
                return mapA.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iH = r.this.H(entry.getKey());
                if (iH != -1 && com.google.common.base.l.a(r.this.b0(iH), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return r.this.C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iF;
            int iF2;
            Map<K, V> mapA = r.this.A();
            if (mapA != null) {
                return mapA.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (r.this.N() || (iF2 = s.f(entry.getKey(), entry.getValue(), (iF = r.this.F()), r.this.S(), r.this.Q(), r.this.R(), r.this.T())) == -1) {
                return false;
            }
            r.this.M(iF2, iF);
            r.h(r.this);
            r.this.G();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return r.this.size();
        }
    }

    class f extends AbstractSet<K> {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            r.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return r.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return r.this.L();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapA = r.this.A();
            if (mapA != null) {
                return mapA.keySet().remove(obj);
            }
            return r.this.P(obj) != r.j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return r.this.size();
        }
    }

    final class g extends com.google.common.collect.f<K, V> {
        private final K a;
        private int b;

        g(int i) {
            this.a = (K) r.this.K(i);
            this.b = i;
        }

        private void a() {
            int i = this.b;
            if (i == -1 || i >= r.this.size() || !com.google.common.base.l.a(this.a, r.this.K(this.b))) {
                this.b = r.this.H(this.a);
            }
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapA = r.this.A();
            if (mapA != null) {
                return (V) d1.a(mapA.get(this.a));
            }
            a();
            int i = this.b;
            return i == -1 ? (V) d1.b() : (V) r.this.b0(i);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V setValue(V v) {
            Map<K, V> mapA = r.this.A();
            if (mapA != null) {
                return (V) d1.a(mapA.put(this.a, v));
            }
            a();
            int i = this.b;
            if (i == -1) {
                r.this.put(this.a, v);
                return (V) d1.b();
            }
            V v2 = (V) r.this.b0(i);
            r.this.a0(this.b, v);
            return v2;
        }
    }

    class h extends AbstractCollection<V> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            r.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return r.this.c0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return r.this.size();
        }
    }

    r() {
        I(3);
    }

    private int B(int i) {
        return Q()[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F() {
        return (1 << (this.e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int H(Object obj) {
        if (N()) {
            return -1;
        }
        int iC = f0.c(obj);
        int iF = F();
        int iH = s.h(S(), iC & iF);
        if (iH == 0) {
            return -1;
        }
        int iB = s.b(iC, iF);
        do {
            int i = iH - 1;
            int iB2 = B(i);
            if (s.b(iB2, iF) == iB && com.google.common.base.l.a(obj, K(i))) {
                return i;
            }
            iH = s.c(iB2, iF);
        } while (iH != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K K(int i) {
        return (K) R()[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object P(Object obj) {
        int iF;
        int iF2;
        if (!N() && (iF2 = s.f(obj, null, (iF = F()), S(), Q(), R(), null)) != -1) {
            V vB0 = b0(iF2);
            M(iF2, iF);
            this.f--;
            G();
            return vB0;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] Q() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] R() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object S() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] T() {
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void V(int i) {
        int iMin;
        int length = Q().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        U(iMin);
    }

    private int W(int i, int i2, int i3, int i4) {
        Object objA = s.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            s.i(objA, i3 & i5, i4 + 1);
        }
        Object objS = S();
        int[] iArrQ = Q();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = s.h(objS, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrQ[i7];
                int iB = s.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = s.h(objA, i9);
                s.i(objA, i9, iH);
                iArrQ[i7] = s.d(iB, iH2, i5);
                iH = s.c(i8, i);
            }
        }
        this.a = objA;
        Y(i5);
        return i5;
    }

    private void X(int i, int i2) {
        Q()[i] = i2;
    }

    private void Y(int i) {
        this.e = s.d(this.e, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    private void Z(int i, K k) {
        R()[i] = k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(int i, V v) {
        T()[i] = v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V b0(int i) {
        return (V) T()[i];
    }

    static /* synthetic */ int h(r rVar) {
        int i = rVar.f;
        rVar.f = i - 1;
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid size: " + i);
        }
        I(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static <K, V> r<K, V> u() {
        return new r<>();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itC = C();
        while (itC.hasNext()) {
            Map.Entry<K, V> next = itC.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public static <K, V> r<K, V> z(int i) {
        return new r<>(i);
    }

    Map<K, V> A() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    Iterator<Map.Entry<K, V>> C() {
        Map<K, V> mapA = A();
        return mapA != null ? mapA.entrySet().iterator() : new b();
    }

    int D() {
        return isEmpty() ? -1 : 0;
    }

    int E(int i) {
        int i2 = i + 1;
        if (i2 < this.f) {
            return i2;
        }
        return -1;
    }

    void G() {
        this.e += 32;
    }

    void I(int i) {
        com.google.common.base.p.e(i >= 0, "Expected size must be >= 0");
        this.e = com.google.common.primitives.g.h(i, 1, 1073741823);
    }

    void J(int i, K k, V v, int i2, int i3) {
        X(i, s.d(i2, 0, i3));
        Z(i, k);
        a0(i, v);
    }

    Iterator<K> L() {
        Map<K, V> mapA = A();
        return mapA != null ? mapA.keySet().iterator() : new a();
    }

    void M(int i, int i2) {
        Object objS = S();
        int[] iArrQ = Q();
        Object[] objArrR = R();
        Object[] objArrT = T();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrR[i] = null;
            objArrT[i] = null;
            iArrQ[i] = 0;
            return;
        }
        Object obj = objArrR[i3];
        objArrR[i] = obj;
        objArrT[i] = objArrT[i3];
        objArrR[i3] = null;
        objArrT[i3] = null;
        iArrQ[i] = iArrQ[i3];
        iArrQ[i3] = 0;
        int iC = f0.c(obj) & i2;
        int iH = s.h(objS, iC);
        if (iH == size) {
            s.i(objS, iC, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrQ[i4];
            int iC2 = s.c(i5, i2);
            if (iC2 == size) {
                iArrQ[i4] = s.d(i5, i + 1, i2);
                return;
            }
            iH = iC2;
        }
    }

    boolean N() {
        return this.a == null;
    }

    void U(int i) {
        this.b = Arrays.copyOf(Q(), i);
        this.c = Arrays.copyOf(R(), i);
        this.d = Arrays.copyOf(T(), i);
    }

    Iterator<V> c0() {
        Map<K, V> mapA = A();
        return mapA != null ? mapA.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (N()) {
            return;
        }
        G();
        Map<K, V> mapA = A();
        if (mapA != null) {
            this.e = com.google.common.primitives.g.h(size(), 3, 1073741823);
            mapA.clear();
            this.a = null;
            this.f = 0;
            return;
        }
        Arrays.fill(R(), 0, this.f, (Object) null);
        Arrays.fill(T(), 0, this.f, (Object) null);
        s.g(S());
        Arrays.fill(Q(), 0, this.f, 0);
        this.f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapA = A();
        if (mapA != null) {
            return mapA.containsKey(obj);
        }
        return H(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapA = A();
        if (mapA != null) {
            return mapA.containsValue(obj);
        }
        for (int i = 0; i < this.f; i++) {
            if (com.google.common.base.l.a(obj, b0(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.h;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setV = v();
        this.h = setV;
        return setV;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapA = A();
        if (mapA != null) {
            return mapA.get(obj);
        }
        int iH = H(obj);
        if (iH == -1) {
            return null;
        }
        q(iH);
        return b0(iH);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.g;
        if (set != null) {
            return set;
        }
        Set<K> setX = x();
        this.g = setX;
        return setX;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (N()) {
            s();
        }
        Map<K, V> mapA = A();
        if (mapA != null) {
            return mapA.put(k, v);
        }
        int[] iArrQ = Q();
        Object[] objArrR = R();
        Object[] objArrT = T();
        int i = this.f;
        int i2 = i + 1;
        int iC = f0.c(k);
        int iF = F();
        int i3 = iC & iF;
        int iH = s.h(S(), i3);
        if (iH != 0) {
            int iB = s.b(iC, iF);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrQ[i5];
                if (s.b(i6, iF) == iB && com.google.common.base.l.a(k, objArrR[i5])) {
                    V v2 = (V) objArrT[i5];
                    objArrT[i5] = v;
                    q(i5);
                    return v2;
                }
                int iC2 = s.c(i6, iF);
                i4++;
                if (iC2 == 0) {
                    if (i4 < 9) {
                        if (i2 <= iF) {
                            iArrQ[i5] = s.d(i6, i2, iF);
                            break;
                        }
                        iF = W(iF, s.e(iF), iC, i);
                        break;
                    }
                    return t().put(k, v);
                }
                iH = iC2;
            }
        } else if (i2 > iF) {
            iF = W(iF, s.e(iF), iC, i);
        } else {
            s.i(S(), i3, i2);
        }
        int i7 = iF;
        V(i2);
        J(i, k, v, iC, i7);
        this.f = i2;
        G();
        return null;
    }

    void q(int i) {
    }

    int r(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapA = A();
        if (mapA != null) {
            return mapA.remove(obj);
        }
        V v = (V) P(obj);
        if (v == j) {
            return null;
        }
        return v;
    }

    int s() {
        com.google.common.base.p.z(N(), "Arrays already allocated");
        int i = this.e;
        int iJ = s.j(i);
        this.a = s.a(iJ);
        Y(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        this.d = new Object[i];
        return i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapA = A();
        return mapA != null ? mapA.size() : this.f;
    }

    Map<K, V> t() {
        Map<K, V> mapW = w(F() + 1);
        int iD = D();
        while (iD >= 0) {
            mapW.put(K(iD), b0(iD));
            iD = E(iD);
        }
        this.a = mapW;
        this.b = null;
        this.c = null;
        this.d = null;
        G();
        return mapW;
    }

    Set<Map.Entry<K, V>> v() {
        return new d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.i;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionY = y();
        this.i = collectionY;
        return collectionY;
    }

    Map<K, V> w(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    Set<K> x() {
        return new f();
    }

    Collection<V> y() {
        return new h();
    }

    r(int i) {
        I(i);
    }

    private abstract class e<T> implements Iterator<T> {
        int a;
        int b;
        int c;

        private e() {
            this.a = r.this.e;
            this.b = r.this.D();
            this.c = -1;
        }

        private void a() {
            if (r.this.e != this.a) {
                throw new ConcurrentModificationException();
            }
        }

        abstract T b(int i);

        void c() {
            this.a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i = this.b;
            this.c = i;
            T tB = b(i);
            this.b = r.this.E(this.b);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            p.d(this.c >= 0);
            c();
            r rVar = r.this;
            rVar.remove(rVar.K(this.c));
            this.b = r.this.r(this.b, this.c);
            this.c = -1;
        }

        /* synthetic */ e(r rVar, a aVar) {
            this();
        }
    }
}
