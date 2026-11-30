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

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
class t<K, V> extends AbstractMap<K, V> implements Serializable {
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

    class a extends t<K, V>.e<K> {
        a() {
            super(t.this, null);
        }

        @Override // com.google.common.collect.t.e
        K b(int i) {
            return (K) t.this.M(i);
        }
    }

    class b extends t<K, V>.e<Map.Entry<K, V>> {
        b() {
            super(t.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.t.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> b(int i) {
            return new g(i);
        }
    }

    class c extends t<K, V>.e<V> {
        c() {
            super(t.this, null);
        }

        @Override // com.google.common.collect.t.e
        V b(int i) {
            return (V) t.this.g0(i);
        }
    }

    class d extends AbstractSet<Map.Entry<K, V>> {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            t.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapB = t.this.B();
            if (mapB != null) {
                return mapB.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int I = t.this.I(entry.getKey());
                if (I != -1 && com.google.common.base.o.a(t.this.g0(I), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return t.this.D();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iG;
            int iF;
            Map<K, V> mapB = t.this.B();
            if (mapB != null) {
                return mapB.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (t.this.R() || (iF = v.f(entry.getKey(), entry.getValue(), (iG = t.this.G()), t.this.V(), t.this.T(), t.this.U(), t.this.W())) == -1) {
                return false;
            }
            t.this.O(iF, iG);
            t.h(t.this);
            t.this.H();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return t.this.size();
        }
    }

    class f extends AbstractSet<K> {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            t.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return t.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return t.this.N();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapB = t.this.B();
            if (mapB != null) {
                return mapB.keySet().remove(obj);
            }
            return t.this.S(obj) != t.j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return t.this.size();
        }
    }

    final class g extends com.google.common.collect.f<K, V> {
        private final K a;
        private int b;

        g(int i) {
            this.a = (K) t.this.M(i);
            this.b = i;
        }

        private void b() {
            int i = this.b;
            if (i == -1 || i >= t.this.size() || !com.google.common.base.o.a(this.a, t.this.M(this.b))) {
                this.b = t.this.I(this.a);
            }
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapB = t.this.B();
            if (mapB != null) {
                return (V) y1.a(mapB.get(this.a));
            }
            b();
            int i = this.b;
            return i == -1 ? (V) y1.b() : (V) t.this.g0(i);
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V setValue(V v) {
            Map<K, V> mapB = t.this.B();
            if (mapB != null) {
                return (V) y1.a(mapB.put(this.a, v));
            }
            b();
            int i = this.b;
            if (i == -1) {
                t.this.put(this.a, v);
                return (V) y1.b();
            }
            V v2 = (V) t.this.g0(i);
            t.this.f0(this.b, v);
            return v2;
        }
    }

    class h extends AbstractCollection<V> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            t.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return t.this.h0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return t.this.size();
        }
    }

    t() {
        J(3);
    }

    public static <K, V> t<K, V> A(int i) {
        return new t<>(i);
    }

    private int C(int i) {
        return T()[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int G() {
        return (1 << (this.e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int I(Object obj) {
        if (R()) {
            return -1;
        }
        int iD = q0.d(obj);
        int iG = G();
        int iH = v.h(V(), iD & iG);
        if (iH == 0) {
            return -1;
        }
        int iB = v.b(iD, iG);
        do {
            int i = iH - 1;
            int iC = C(i);
            if (v.b(iC, iG) == iB && com.google.common.base.o.a(obj, M(i))) {
                return i;
            }
            iH = v.c(iC, iG);
        } while (iH != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K M(int i) {
        return (K) U()[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object S(Object obj) {
        int iG;
        int iF;
        if (!R() && (iF = v.f(obj, null, (iG = G()), V(), T(), U(), null)) != -1) {
            V vG0 = g0(iF);
            O(iF, iG);
            this.f--;
            H();
            return vG0;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] T() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] U() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object V() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] W() {
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void Z(int i) {
        int iMin;
        int length = T().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        X(iMin);
    }

    private int a0(int i, int i2, int i3, int i4) {
        Object objA = v.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            v.i(objA, i3 & i5, i4 + 1);
        }
        Object objV = V();
        int[] iArrT = T();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = v.h(objV, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrT[i7];
                int iB = v.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = v.h(objA, i9);
                v.i(objA, i9, iH);
                iArrT[i7] = v.d(iB, iH2, i5);
                iH = v.c(i8, i);
            }
        }
        this.a = objA;
        c0(i5);
        return i5;
    }

    private void b0(int i, int i2) {
        T()[i] = i2;
    }

    private void c0(int i) {
        this.e = v.d(this.e, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    private void e0(int i, K k) {
        U()[i] = k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(int i, V v) {
        W()[i] = v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V g0(int i) {
        return (V) W()[i];
    }

    static /* synthetic */ int h(t tVar) {
        int i = tVar.f;
        tVar.f = i - 1;
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid size: " + i);
        }
        J(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static <K, V> t<K, V> v() {
        return new t<>();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itD = D();
        while (itD.hasNext()) {
            Map.Entry<K, V> next = itD.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    Map<K, V> B() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    Iterator<Map.Entry<K, V>> D() {
        Map<K, V> mapB = B();
        return mapB != null ? mapB.entrySet().iterator() : new b();
    }

    int E() {
        return isEmpty() ? -1 : 0;
    }

    int F(int i) {
        int i2 = i + 1;
        if (i2 < this.f) {
            return i2;
        }
        return -1;
    }

    void H() {
        this.e += 32;
    }

    void J(int i) {
        com.google.common.base.s.e(i >= 0, "Expected size must be >= 0");
        this.e = com.google.common.primitives.g.h(i, 1, 1073741823);
    }

    void L(int i, K k, V v, int i2, int i3) {
        b0(i, v.d(i2, 0, i3));
        e0(i, k);
        f0(i, v);
    }

    Iterator<K> N() {
        Map<K, V> mapB = B();
        return mapB != null ? mapB.keySet().iterator() : new a();
    }

    void O(int i, int i2) {
        Object objV = V();
        int[] iArrT = T();
        Object[] objArrU = U();
        Object[] objArrW = W();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrU[i] = null;
            objArrW[i] = null;
            iArrT[i] = 0;
            return;
        }
        Object obj = objArrU[i3];
        objArrU[i] = obj;
        objArrW[i] = objArrW[i3];
        objArrU[i3] = null;
        objArrW[i3] = null;
        iArrT[i] = iArrT[i3];
        iArrT[i3] = 0;
        int iD = q0.d(obj) & i2;
        int iH = v.h(objV, iD);
        if (iH == size) {
            v.i(objV, iD, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrT[i4];
            int iC = v.c(i5, i2);
            if (iC == size) {
                iArrT[i4] = v.d(i5, i + 1, i2);
                return;
            }
            iH = iC;
        }
    }

    boolean R() {
        return this.a == null;
    }

    void X(int i) {
        this.b = Arrays.copyOf(T(), i);
        this.c = Arrays.copyOf(U(), i);
        this.d = Arrays.copyOf(W(), i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (R()) {
            return;
        }
        H();
        Map<K, V> mapB = B();
        if (mapB != null) {
            this.e = com.google.common.primitives.g.h(size(), 3, 1073741823);
            mapB.clear();
            this.a = null;
            this.f = 0;
            return;
        }
        Arrays.fill(U(), 0, this.f, (Object) null);
        Arrays.fill(W(), 0, this.f, (Object) null);
        v.g(V());
        Arrays.fill(T(), 0, this.f, 0);
        this.f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.containsKey(obj);
        }
        return I(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.containsValue(obj);
        }
        for (int i = 0; i < this.f; i++) {
            if (com.google.common.base.o.a(obj, g0(i))) {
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
        Set<Map.Entry<K, V>> setW = w();
        this.h = setW;
        return setW;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.get(obj);
        }
        int I = I(obj);
        if (I == -1) {
            return null;
        }
        q(I);
        return g0(I);
    }

    Iterator<V> h0() {
        Map<K, V> mapB = B();
        return mapB != null ? mapB.values().iterator() : new c();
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
        Set<K> setY = y();
        this.g = setY;
        return setY;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (R()) {
            s();
        }
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.put(k, v);
        }
        int[] iArrT = T();
        Object[] objArrU = U();
        Object[] objArrW = W();
        int i = this.f;
        int i2 = i + 1;
        int iD = q0.d(k);
        int iG = G();
        int i3 = iD & iG;
        int iH = v.h(V(), i3);
        if (iH != 0) {
            int iB = v.b(iD, iG);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrT[i5];
                if (v.b(i6, iG) == iB && com.google.common.base.o.a(k, objArrU[i5])) {
                    V v2 = (V) objArrW[i5];
                    objArrW[i5] = v;
                    q(i5);
                    return v2;
                }
                int iC = v.c(i6, iG);
                i4++;
                if (iC == 0) {
                    if (i4 < 9) {
                        if (i2 <= iG) {
                            iArrT[i5] = v.d(i6, i2, iG);
                            break;
                        }
                        iG = a0(iG, v.e(iG), iD, i);
                        break;
                    }
                    return t().put(k, v);
                }
                iH = iC;
            }
        } else if (i2 > iG) {
            iG = a0(iG, v.e(iG), iD, i);
        } else {
            v.i(V(), i3, i2);
        }
        int i7 = iG;
        Z(i2);
        L(i, k, v, iD, i7);
        this.f = i2;
        H();
        return null;
    }

    void q(int i) {
    }

    int r(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.remove(obj);
        }
        V v = (V) S(obj);
        if (v == j) {
            return null;
        }
        return v;
    }

    int s() {
        com.google.common.base.s.z(R(), "Arrays already allocated");
        int i = this.e;
        int iJ = v.j(i);
        this.a = v.a(iJ);
        c0(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        this.d = new Object[i];
        return i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapB = B();
        return mapB != null ? mapB.size() : this.f;
    }

    Map<K, V> t() {
        Map<K, V> mapX = x(G() + 1);
        int iE = E();
        while (iE >= 0) {
            mapX.put(M(iE), g0(iE));
            iE = F(iE);
        }
        this.a = mapX;
        this.b = null;
        this.c = null;
        this.d = null;
        H();
        return mapX;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.i;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionZ = z();
        this.i = collectionZ;
        return collectionZ;
    }

    Set<Map.Entry<K, V>> w() {
        return new d();
    }

    Map<K, V> x(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    Set<K> y() {
        return new f();
    }

    Collection<V> z() {
        return new h();
    }

    t(int i) {
        J(i);
    }

    private abstract class e<T> implements Iterator<T> {
        int a;
        int b;
        int c;

        private e() {
            this.a = t.this.e;
            this.b = t.this.E();
            this.c = -1;
        }

        private void a() {
            if (t.this.e != this.a) {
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
            this.b = t.this.F(this.b);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            r.d(this.c >= 0);
            c();
            t tVar = t.this;
            tVar.remove(tVar.M(this.c));
            this.b = t.this.r(this.b, this.c);
            this.c = -1;
        }

        /* synthetic */ e(t tVar, a aVar) {
            this();
        }
    }
}
