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

/* JADX INFO: loaded from: classes34.dex */
class v<K, V> extends AbstractMap<K, V> implements Serializable {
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

    class a extends v<K, V>.e<K> {
        a() {
            super(v.this, null);
        }

        @Override // com.google.common.collect.v.e
        K b(int i) {
            return (K) v.this.K(i);
        }
    }

    class b extends v<K, V>.e<Map.Entry<K, V>> {
        b() {
            super(v.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.v.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> b(int i) {
            return new g(i);
        }
    }

    class c extends v<K, V>.e<V> {
        c() {
            super(v.this, null);
        }

        @Override // com.google.common.collect.v.e
        V b(int i) {
            return (V) v.this.b0(i);
        }
    }

    class d extends AbstractSet<Map.Entry<K, V>> {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            v.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapA = v.this.A();
            if (mapA != null) {
                return mapA.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iH = v.this.H(entry.getKey());
                if (iH != -1 && com.google.common.base.o.a(v.this.b0(iH), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return v.this.C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iF;
            int iF2;
            Map<K, V> mapA = v.this.A();
            if (mapA != null) {
                return mapA.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (v.this.O() || (iF2 = x.f(entry.getKey(), entry.getValue(), (iF = v.this.F()), v.this.S(), v.this.Q(), v.this.R(), v.this.T())) == -1) {
                return false;
            }
            v.this.N(iF2, iF);
            v.h(v.this);
            v.this.G();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return v.this.size();
        }
    }

    class f extends AbstractSet<K> {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            v.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return v.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return v.this.L();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapA = v.this.A();
            if (mapA != null) {
                return mapA.keySet().remove(obj);
            }
            return v.this.P(obj) != v.j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return v.this.size();
        }
    }

    final class g extends com.google.common.collect.f<K, V> {
        private final K a;
        private int b;

        g(int i) {
            this.a = (K) v.this.K(i);
            this.b = i;
        }

        private void b() {
            int i = this.b;
            if (i == -1 || i >= v.this.size() || !com.google.common.base.o.a(this.a, v.this.K(this.b))) {
                this.b = v.this.H(this.a);
            }
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapA = v.this.A();
            if (mapA != null) {
                return (V) b2.a(mapA.get(this.a));
            }
            b();
            int i = this.b;
            return i == -1 ? (V) b2.b() : (V) v.this.b0(i);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V setValue(V v) {
            Map<K, V> mapA = v.this.A();
            if (mapA != null) {
                return (V) b2.a(mapA.put(this.a, v));
            }
            b();
            int i = this.b;
            if (i == -1) {
                v.this.put(this.a, v);
                return (V) b2.b();
            }
            V v2 = (V) v.this.b0(i);
            v.this.a0(this.b, v);
            return v2;
        }
    }

    class h extends AbstractCollection<V> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            v.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return v.this.c0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return v.this.size();
        }
    }

    v() {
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
        if (O()) {
            return -1;
        }
        int iD = t0.d(obj);
        int iF = F();
        int iH = x.h(S(), iD & iF);
        if (iH == 0) {
            return -1;
        }
        int iB = x.b(iD, iF);
        do {
            int i = iH - 1;
            int iB2 = B(i);
            if (x.b(iB2, iF) == iB && com.google.common.base.o.a(obj, K(i))) {
                return i;
            }
            iH = x.c(iB2, iF);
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
        if (!O() && (iF2 = x.f(obj, null, (iF = F()), S(), Q(), R(), null)) != -1) {
            V vB0 = b0(iF2);
            N(iF2, iF);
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
        Object objA = x.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            x.i(objA, i3 & i5, i4 + 1);
        }
        Object objS = S();
        int[] iArrQ = Q();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = x.h(objS, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrQ[i7];
                int iB = x.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = x.h(objA, i9);
                x.i(objA, i9, iH);
                iArrQ[i7] = x.d(iB, iH2, i5);
                iH = x.c(i8, i);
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
        this.e = x.d(this.e, 32 - Integer.numberOfLeadingZeros(i), 31);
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

    static /* synthetic */ int h(v vVar) {
        int i = vVar.f;
        vVar.f = i - 1;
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

    public static <K, V> v<K, V> u() {
        return new v<>();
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

    public static <K, V> v<K, V> z(int i) {
        return new v<>(i);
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
        com.google.common.base.s.e(i >= 0, "Expected size must be >= 0");
        this.e = com.google.common.primitives.g.h(i, 1, 1073741823);
    }

    void J(int i, K k, V v, int i2, int i3) {
        X(i, x.d(i2, 0, i3));
        Z(i, k);
        a0(i, v);
    }

    Iterator<K> L() {
        Map<K, V> mapA = A();
        return mapA != null ? mapA.keySet().iterator() : new a();
    }

    void N(int i, int i2) {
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
        int iD = t0.d(obj) & i2;
        int iH = x.h(objS, iD);
        if (iH == size) {
            x.i(objS, iD, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrQ[i4];
            int iC = x.c(i5, i2);
            if (iC == size) {
                iArrQ[i4] = x.d(i5, i + 1, i2);
                return;
            }
            iH = iC;
        }
    }

    boolean O() {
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
        if (O()) {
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
        x.g(S());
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
            if (com.google.common.base.o.a(obj, b0(i))) {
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
        if (O()) {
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
        int iD = t0.d(k);
        int iF = F();
        int i3 = iD & iF;
        int iH = x.h(S(), i3);
        if (iH != 0) {
            int iB = x.b(iD, iF);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrQ[i5];
                if (x.b(i6, iF) == iB && com.google.common.base.o.a(k, objArrR[i5])) {
                    V v2 = (V) objArrT[i5];
                    objArrT[i5] = v;
                    q(i5);
                    return v2;
                }
                int iC = x.c(i6, iF);
                i4++;
                if (iC == 0) {
                    if (i4 < 9) {
                        if (i2 <= iF) {
                            iArrQ[i5] = x.d(i6, i2, iF);
                            break;
                        }
                        iF = W(iF, x.e(iF), iD, i);
                        break;
                    }
                    return t().put(k, v);
                }
                iH = iC;
            }
        } else if (i2 > iF) {
            iF = W(iF, x.e(iF), iD, i);
        } else {
            x.i(S(), i3, i2);
        }
        int i7 = iF;
        V(i2);
        J(i, k, v, iD, i7);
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
        com.google.common.base.s.z(O(), "Arrays already allocated");
        int i = this.e;
        int iJ = x.j(i);
        this.a = x.a(iJ);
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

    v(int i) {
        I(i);
    }

    private abstract class e<T> implements Iterator<T> {
        int a;
        int b;
        int c;

        private e() {
            this.a = v.this.e;
            this.b = v.this.D();
            this.c = -1;
        }

        private void a() {
            if (v.this.e != this.a) {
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
            this.b = v.this.E(this.b);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            t.d(this.c >= 0);
            c();
            v vVar = v.this;
            vVar.remove(vVar.K(this.c));
            this.b = v.this.r(this.b, this.c);
            this.c = -1;
        }

        /* synthetic */ e(v vVar, a aVar) {
            this();
        }
    }
}
