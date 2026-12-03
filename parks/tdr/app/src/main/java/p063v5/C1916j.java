package p063v5;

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
import p059u5.k;
import p059u5.m;

/* JADX INFO: renamed from: v5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompactHashMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class C1916j<K, V> extends AbstractMap<K, V> implements Serializable {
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

    /* JADX INFO: renamed from: v5.j$a */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class a extends C1916j<K, V>.e<K> {
        a() {
            super(C1916j.this, null);
        }

        @Override // p063v5.C1916j.e
        K b(int i) {
            return (K) C1916j.this.H(i);
        }
    }

    /* JADX INFO: renamed from: v5.j$b */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class b extends C1916j<K, V>.e<Map.Entry<K, V>> {
        b() {
            super(C1916j.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063v5.C1916j.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> b(int i) {
            return new g(i);
        }
    }

    /* JADX INFO: renamed from: v5.j$c */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class c extends C1916j<K, V>.e<V> {
        c() {
            super(C1916j.this, null);
        }

        @Override // p063v5.C1916j.e
        V b(int i) {
            return (V) C1916j.this.X(i);
        }
    }

    /* JADX INFO: renamed from: v5.j$d */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class d extends AbstractSet<Map.Entry<K, V>> {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1916j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapX = C1916j.this.x();
            if (mapX != null) {
                return mapX.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iE = C1916j.this.E(entry.getKey());
                if (iE != -1 && k.a(C1916j.this.X(iE), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C1916j.this.z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iC;
            int iF;
            Map<K, V> mapX = C1916j.this.x();
            if (mapX != null) {
                return mapX.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C1916j.this.K() || (iF = C1917k.f(entry.getKey(), entry.getValue(), (iC = C1916j.this.C()), C1916j.this.O(), C1916j.this.M(), C1916j.this.N(), C1916j.this.P())) == -1) {
                return false;
            }
            C1916j.this.J(iF, iC);
            C1916j.e(C1916j.this);
            C1916j.this.D();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1916j.this.size();
        }
    }

    /* JADX INFO: renamed from: v5.j$f */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class f extends AbstractSet<K> {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1916j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C1916j.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C1916j.this.I();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapX = C1916j.this.x();
            if (mapX != null) {
                return mapX.keySet().remove(obj);
            }
            return C1916j.this.L(obj) != C1916j.j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1916j.this.size();
        }
    }

    /* JADX INFO: renamed from: v5.j$g */
    /* JADX INFO: compiled from: CompactHashMap.java */
    final class g extends AbstractC1911e<K, V> {
        private final K a;
        private int b;

        g(int i) {
            this.a = (K) C1916j.this.H(i);
            this.b = i;
        }

        private void a() {
            int i = this.b;
            if (i == -1 || i >= C1916j.this.size() || !k.a(this.a, C1916j.this.H(this.b))) {
                this.b = C1916j.this.E(this.a);
            }
        }

        @Override // p063v5.AbstractC1911e, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // p063v5.AbstractC1911e, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapX = C1916j.this.x();
            if (mapX != null) {
                return (V) J.a(mapX.get(this.a));
            }
            a();
            int i = this.b;
            return i == -1 ? (V) J.b() : (V) C1916j.this.X(i);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            Map<K, V> mapX = C1916j.this.x();
            if (mapX != null) {
                return (V) J.a(mapX.put(this.a, v));
            }
            a();
            int i = this.b;
            if (i == -1) {
                C1916j.this.put(this.a, v);
                return (V) J.b();
            }
            V v2 = (V) C1916j.this.X(i);
            C1916j.this.W(this.b, v);
            return v2;
        }
    }

    /* JADX INFO: renamed from: v5.j$h */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class h extends AbstractCollection<V> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C1916j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C1916j.this.Y();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C1916j.this.size();
        }
    }

    C1916j(int i) {
        F(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C() {
        return (1 << (this.e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int E(Object obj) {
        if (K()) {
            return -1;
        }
        int iC = C1923q.c(obj);
        int iC2 = C();
        int iH = C1917k.h(O(), iC & iC2);
        if (iH == 0) {
            return -1;
        }
        int iB = C1917k.b(iC, iC2);
        do {
            int i = iH - 1;
            int iY = y(i);
            if (C1917k.b(iY, iC2) == iB && k.a(obj, H(i))) {
                return i;
            }
            iH = C1917k.c(iY, iC2);
        } while (iH != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K H(int i) {
        return (K) N()[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object L(Object obj) {
        if (K()) {
            return j;
        }
        int iC = C();
        int iF = C1917k.f(obj, null, iC, O(), M(), N(), null);
        if (iF == -1) {
            return j;
        }
        V vX = X(iF);
        J(iF, iC);
        this.f--;
        D();
        return vX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] M() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] N() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object O() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] P() {
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void R(int i) {
        int iMin;
        int length = M().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        Q(iMin);
    }

    private int S(int i, int i2, int i3, int i4) {
        Object objA = C1917k.a(i2);
        int i9 = i2 - 1;
        if (i4 != 0) {
            C1917k.i(objA, i3 & i9, i4 + 1);
        }
        Object objO = O();
        int[] iArrM = M();
        for (int i10 = 0; i10 <= i; i10++) {
            int iH = C1917k.h(objO, i10);
            while (iH != 0) {
                int i11 = iH - 1;
                int i12 = iArrM[i11];
                int iB = C1917k.b(i12, i) | i10;
                int i13 = iB & i9;
                int iH2 = C1917k.h(objA, i13);
                C1917k.i(objA, i13, iH);
                iArrM[i11] = C1917k.d(iB, iH2, i9);
                iH = C1917k.c(i12, i);
            }
        }
        this.a = objA;
        U(i9);
        return i9;
    }

    private void T(int i, int i2) {
        M()[i] = i2;
    }

    private void U(int i) {
        this.e = C1917k.d(this.e, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    private void V(int i, K k) {
        N()[i] = k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(int i, V v) {
        P()[i] = v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V X(int i) {
        return (V) P()[i];
    }

    static /* synthetic */ int e(C1916j c1916j) {
        int i = c1916j.f;
        c1916j.f = i - 1;
        return i;
    }

    public static <K, V> C1916j<K, V> w(int i) {
        return new C1916j<>(i);
    }

    private int y(int i) {
        return M()[i];
    }

    int A() {
        return isEmpty() ? -1 : 0;
    }

    int B(int i) {
        int i2 = i + 1;
        if (i2 < this.f) {
            return i2;
        }
        return -1;
    }

    void D() {
        this.e += 32;
    }

    void F(int i) {
        m.e(i >= 0, "Expected size must be >= 0");
        this.e = p075y5.f.f(i, 1, 1073741823);
    }

    void G(int i, K k, V v, int i2, int i3) {
        T(i, C1917k.d(i2, 0, i3));
        V(i, k);
        W(i, v);
    }

    Iterator<K> I() {
        Map<K, V> mapX = x();
        return mapX != null ? mapX.keySet().iterator() : new a();
    }

    void J(int i, int i2) {
        Object objO = O();
        int[] iArrM = M();
        Object[] objArrN = N();
        Object[] objArrP = P();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrN[i] = null;
            objArrP[i] = null;
            iArrM[i] = 0;
            return;
        }
        Object obj = objArrN[i3];
        objArrN[i] = obj;
        objArrP[i] = objArrP[i3];
        objArrN[i3] = null;
        objArrP[i3] = null;
        iArrM[i] = iArrM[i3];
        iArrM[i3] = 0;
        int iC = C1923q.c(obj) & i2;
        int iH = C1917k.h(objO, iC);
        if (iH == size) {
            C1917k.i(objO, iC, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i9 = iArrM[i4];
            int iC2 = C1917k.c(i9, i2);
            if (iC2 == size) {
                iArrM[i4] = C1917k.d(i9, i + 1, i2);
                return;
            }
            iH = iC2;
        }
    }

    boolean K() {
        return this.a == null;
    }

    void Q(int i) {
        this.b = Arrays.copyOf(M(), i);
        this.c = Arrays.copyOf(N(), i);
        this.d = Arrays.copyOf(P(), i);
    }

    Iterator<V> Y() {
        Map<K, V> mapX = x();
        return mapX != null ? mapX.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (K()) {
            return;
        }
        D();
        Map<K, V> mapX = x();
        if (mapX != null) {
            this.e = p075y5.f.f(size(), 3, 1073741823);
            mapX.clear();
            this.a = null;
            this.f = 0;
            return;
        }
        Arrays.fill(N(), 0, this.f, (Object) null);
        Arrays.fill(P(), 0, this.f, (Object) null);
        C1917k.g(O());
        Arrays.fill(M(), 0, this.f, 0);
        this.f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapX = x();
        if (mapX != null) {
            return mapX.containsKey(obj);
        }
        return E(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapX = x();
        if (mapX != null) {
            return mapX.containsValue(obj);
        }
        for (int i = 0; i < this.f; i++) {
            if (k.a(obj, X(i))) {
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
        Set<Map.Entry<K, V>> setS = s();
        this.h = setS;
        return setS;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapX = x();
        if (mapX != null) {
            return mapX.get(obj);
        }
        int iE = E(obj);
        if (iE == -1) {
            return null;
        }
        o(iE);
        return X(iE);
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
        Set<K> setU = u();
        this.g = setU;
        return setU;
    }

    int p(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (K()) {
            q();
        }
        Map<K, V> mapX = x();
        if (mapX != null) {
            return mapX.put(k, v);
        }
        int[] iArrM = M();
        Object[] objArrN = N();
        Object[] objArrP = P();
        int i = this.f;
        int i2 = i + 1;
        int iC = C1923q.c(k);
        int iC2 = C();
        int i3 = iC & iC2;
        int iH = C1917k.h(O(), i3);
        if (iH != 0) {
            int iB = C1917k.b(iC, iC2);
            int i4 = 0;
            while (true) {
                int i9 = iH - 1;
                int i10 = iArrM[i9];
                if (C1917k.b(i10, iC2) == iB && k.a(k, objArrN[i9])) {
                    V v2 = (V) objArrP[i9];
                    objArrP[i9] = v;
                    o(i9);
                    return v2;
                }
                int iC3 = C1917k.c(i10, iC2);
                i4++;
                if (iC3 == 0) {
                    if (i4 < 9) {
                        if (i2 <= iC2) {
                            iArrM[i9] = C1917k.d(i10, i2, iC2);
                            break;
                        }
                        iC2 = S(iC2, C1917k.e(iC2), iC, i);
                        break;
                    }
                    return r().put(k, v);
                }
                iH = iC3;
            }
        } else if (i2 > iC2) {
            iC2 = S(iC2, C1917k.e(iC2), iC, i);
        } else {
            C1917k.i(O(), i3, i2);
        }
        int i11 = iC2;
        R(i2);
        G(i, k, v, iC, i11);
        this.f = i2;
        D();
        return null;
    }

    int q() {
        m.p(K(), "Arrays already allocated");
        int i = this.e;
        int iJ = C1917k.j(i);
        this.a = C1917k.a(iJ);
        U(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        this.d = new Object[i];
        return i;
    }

    Map<K, V> r() {
        Map<K, V> mapT = t(C() + 1);
        int iA = A();
        while (iA >= 0) {
            mapT.put(H(iA), X(iA));
            iA = B(iA);
        }
        this.a = mapT;
        this.b = null;
        this.c = null;
        this.d = null;
        D();
        return mapT;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapX = x();
        if (mapX != null) {
            return mapX.remove(obj);
        }
        V v = (V) L(obj);
        if (v == j) {
            return null;
        }
        return v;
    }

    Set<Map.Entry<K, V>> s() {
        return new d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapX = x();
        return mapX != null ? mapX.size() : this.f;
    }

    Map<K, V> t(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    Set<K> u() {
        return new f();
    }

    Collection<V> v() {
        return new h();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.i;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionV = v();
        this.i = collectionV;
        return collectionV;
    }

    Map<K, V> x() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    Iterator<Map.Entry<K, V>> z() {
        Map<K, V> mapX = x();
        return mapX != null ? mapX.entrySet().iterator() : new b();
    }

    /* JADX INFO: renamed from: v5.j$e */
    /* JADX INFO: compiled from: CompactHashMap.java */
    private abstract class e<T> implements Iterator<T> {
        int a;
        int b;
        int c;

        private e() {
            this.a = C1916j.this.e;
            this.b = C1916j.this.A();
            this.c = -1;
        }

        private void a() {
            if (C1916j.this.e != this.a) {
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
            this.b = C1916j.this.B(this.b);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            C1914h.c(this.c >= 0);
            c();
            C1916j c1916j = C1916j.this;
            c1916j.remove(c1916j.H(this.c));
            this.b = C1916j.this.p(this.b, this.c);
            this.c = -1;
        }

        /* synthetic */ e(C1916j c1916j, a aVar) {
            this();
        }
    }

    void o(int i) {
    }
}
