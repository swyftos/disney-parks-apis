package p267u5;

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
import p254t5.k;
import p254t5.m;

/* JADX INFO: renamed from: u5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompactHashMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C5164j<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f55190j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f55191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f55192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object[] f55193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient Object[] f55194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f55195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f55196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient Set<K> f55197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient Set<Map.Entry<K, V>> f55198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient Collection<V> f55199i;

    /* JADX INFO: renamed from: u5.j$a */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class a extends C5164j<K, V>.e<K> {
        a() {
            super(C5164j.this, null);
        }

        @Override // p267u5.C5164j.e
        K b(int i10) {
            return (K) C5164j.this.H(i10);
        }
    }

    /* JADX INFO: renamed from: u5.j$b */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class b extends C5164j<K, V>.e<Map.Entry<K, V>> {
        b() {
            super(C5164j.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p267u5.C5164j.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> b(int i10) {
            return new g(i10);
        }
    }

    /* JADX INFO: renamed from: u5.j$c */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class c extends C5164j<K, V>.e<V> {
        c() {
            super(C5164j.this, null);
        }

        @Override // p267u5.C5164j.e
        V b(int i10) {
            return (V) C5164j.this.X(i10);
        }
    }

    /* JADX INFO: renamed from: u5.j$d */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class d extends AbstractSet<Map.Entry<K, V>> {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C5164j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapX = C5164j.this.x();
            if (mapX != null) {
                return mapX.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iE = C5164j.this.E(entry.getKey());
                if (iE != -1 && k.a(C5164j.this.X(iE), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C5164j.this.z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iC;
            int iF;
            Map<K, V> mapX = C5164j.this.x();
            if (mapX != null) {
                return mapX.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C5164j.this.K() || (iF = C5165k.f(entry.getKey(), entry.getValue(), (iC = C5164j.this.C()), C5164j.this.O(), C5164j.this.M(), C5164j.this.N(), C5164j.this.P())) == -1) {
                return false;
            }
            C5164j.this.J(iF, iC);
            C5164j.e(C5164j.this);
            C5164j.this.D();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C5164j.this.size();
        }
    }

    /* JADX INFO: renamed from: u5.j$f */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class f extends AbstractSet<K> {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C5164j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C5164j.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C5164j.this.I();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapX = C5164j.this.x();
            if (mapX != null) {
                return mapX.keySet().remove(obj);
            }
            return C5164j.this.L(obj) != C5164j.f55190j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C5164j.this.size();
        }
    }

    /* JADX INFO: renamed from: u5.j$g */
    /* JADX INFO: compiled from: CompactHashMap.java */
    final class g extends AbstractC5159e<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f55209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f55210b;

        g(int i10) {
            this.f55209a = (K) C5164j.this.H(i10);
            this.f55210b = i10;
        }

        private void a() {
            int i10 = this.f55210b;
            if (i10 == -1 || i10 >= C5164j.this.size() || !k.a(this.f55209a, C5164j.this.H(this.f55210b))) {
                this.f55210b = C5164j.this.E(this.f55209a);
            }
        }

        @Override // p267u5.AbstractC5159e, java.util.Map.Entry
        public K getKey() {
            return this.f55209a;
        }

        @Override // p267u5.AbstractC5159e, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapX = C5164j.this.x();
            if (mapX != null) {
                return (V) J.a(mapX.get(this.f55209a));
            }
            a();
            int i10 = this.f55210b;
            return i10 == -1 ? (V) J.b() : (V) C5164j.this.X(i10);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            Map<K, V> mapX = C5164j.this.x();
            if (mapX != null) {
                return (V) J.a(mapX.put(this.f55209a, v10));
            }
            a();
            int i10 = this.f55210b;
            if (i10 == -1) {
                C5164j.this.put(this.f55209a, v10);
                return (V) J.b();
            }
            V v11 = (V) C5164j.this.X(i10);
            C5164j.this.W(this.f55210b, v10);
            return v11;
        }
    }

    /* JADX INFO: renamed from: u5.j$h */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class h extends AbstractCollection<V> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C5164j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C5164j.this.Y();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C5164j.this.size();
        }
    }

    C5164j(int i10) {
        F(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C() {
        return (1 << (this.f55195e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int E(Object obj) {
        if (K()) {
            return -1;
        }
        int iC = C5171q.c(obj);
        int iC2 = C();
        int iH = C5165k.h(O(), iC & iC2);
        if (iH == 0) {
            return -1;
        }
        int iB = C5165k.b(iC, iC2);
        do {
            int i10 = iH - 1;
            int iY = y(i10);
            if (C5165k.b(iY, iC2) == iB && k.a(obj, H(i10))) {
                return i10;
            }
            iH = C5165k.c(iY, iC2);
        } while (iH != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K H(int i10) {
        return (K) N()[i10];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object L(Object obj) {
        if (K()) {
            return f55190j;
        }
        int iC = C();
        int iF = C5165k.f(obj, null, iC, O(), M(), N(), null);
        if (iF == -1) {
            return f55190j;
        }
        V vX = X(iF);
        J(iF, iC);
        this.f55196f--;
        D();
        return vX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] M() {
        int[] iArr = this.f55192b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] N() {
        Object[] objArr = this.f55193c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object O() {
        Object obj = this.f55191a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] P() {
        Object[] objArr = this.f55194d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void R(int i10) {
        int iMin;
        int length = M().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        Q(iMin);
    }

    private int S(int i10, int i11, int i12, int i13) {
        Object objA = C5165k.a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            C5165k.i(objA, i12 & i14, i13 + 1);
        }
        Object objO = O();
        int[] iArrM = M();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iH = C5165k.h(objO, i15);
            while (iH != 0) {
                int i16 = iH - 1;
                int i17 = iArrM[i16];
                int iB = C5165k.b(i17, i10) | i15;
                int i18 = iB & i14;
                int iH2 = C5165k.h(objA, i18);
                C5165k.i(objA, i18, iH);
                iArrM[i16] = C5165k.d(iB, iH2, i14);
                iH = C5165k.c(i17, i10);
            }
        }
        this.f55191a = objA;
        U(i14);
        return i14;
    }

    private void T(int i10, int i11) {
        M()[i10] = i11;
    }

    private void U(int i10) {
        this.f55195e = C5165k.d(this.f55195e, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    private void V(int i10, K k10) {
        N()[i10] = k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(int i10, V v10) {
        P()[i10] = v10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V X(int i10) {
        return (V) P()[i10];
    }

    static /* synthetic */ int e(C5164j c5164j) {
        int i10 = c5164j.f55196f;
        c5164j.f55196f = i10 - 1;
        return i10;
    }

    public static <K, V> C5164j<K, V> w(int i10) {
        return new C5164j<>(i10);
    }

    private int y(int i10) {
        return M()[i10];
    }

    int A() {
        return isEmpty() ? -1 : 0;
    }

    int B(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f55196f) {
            return i11;
        }
        return -1;
    }

    void D() {
        this.f55195e += 32;
    }

    void F(int i10) {
        m.e(i10 >= 0, "Expected size must be >= 0");
        this.f55195e = p306x5.f.f(i10, 1, 1073741823);
    }

    void G(int i10, K k10, V v10, int i11, int i12) {
        T(i10, C5165k.d(i11, 0, i12));
        V(i10, k10);
        W(i10, v10);
    }

    Iterator<K> I() {
        Map<K, V> mapX = x();
        return mapX != null ? mapX.keySet().iterator() : new a();
    }

    void J(int i10, int i11) {
        Object objO = O();
        int[] iArrM = M();
        Object[] objArrN = N();
        Object[] objArrP = P();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrN[i10] = null;
            objArrP[i10] = null;
            iArrM[i10] = 0;
            return;
        }
        Object obj = objArrN[i12];
        objArrN[i10] = obj;
        objArrP[i10] = objArrP[i12];
        objArrN[i12] = null;
        objArrP[i12] = null;
        iArrM[i10] = iArrM[i12];
        iArrM[i12] = 0;
        int iC = C5171q.c(obj) & i11;
        int iH = C5165k.h(objO, iC);
        if (iH == size) {
            C5165k.i(objO, iC, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iH - 1;
            int i14 = iArrM[i13];
            int iC2 = C5165k.c(i14, i11);
            if (iC2 == size) {
                iArrM[i13] = C5165k.d(i14, i10 + 1, i11);
                return;
            }
            iH = iC2;
        }
    }

    boolean K() {
        return this.f55191a == null;
    }

    void Q(int i10) {
        this.f55192b = Arrays.copyOf(M(), i10);
        this.f55193c = Arrays.copyOf(N(), i10);
        this.f55194d = Arrays.copyOf(P(), i10);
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
            this.f55195e = p306x5.f.f(size(), 3, 1073741823);
            mapX.clear();
            this.f55191a = null;
            this.f55196f = 0;
            return;
        }
        Arrays.fill(N(), 0, this.f55196f, (Object) null);
        Arrays.fill(P(), 0, this.f55196f, (Object) null);
        C5165k.g(O());
        Arrays.fill(M(), 0, this.f55196f, 0);
        this.f55196f = 0;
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
        for (int i10 = 0; i10 < this.f55196f; i10++) {
            if (k.a(obj, X(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f55198h;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setS = s();
        this.f55198h = setS;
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
        Set<K> set = this.f55197g;
        if (set != null) {
            return set;
        }
        Set<K> setU = u();
        this.f55197g = setU;
        return setU;
    }

    int p(int i10, int i11) {
        return i10 - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        if (K()) {
            q();
        }
        Map<K, V> mapX = x();
        if (mapX != null) {
            return mapX.put(k10, v10);
        }
        int[] iArrM = M();
        Object[] objArrN = N();
        Object[] objArrP = P();
        int i10 = this.f55196f;
        int i11 = i10 + 1;
        int iC = C5171q.c(k10);
        int iC2 = C();
        int i12 = iC & iC2;
        int iH = C5165k.h(O(), i12);
        if (iH != 0) {
            int iB = C5165k.b(iC, iC2);
            int i13 = 0;
            while (true) {
                int i14 = iH - 1;
                int i15 = iArrM[i14];
                if (C5165k.b(i15, iC2) == iB && k.a(k10, objArrN[i14])) {
                    V v11 = (V) objArrP[i14];
                    objArrP[i14] = v10;
                    o(i14);
                    return v11;
                }
                int iC3 = C5165k.c(i15, iC2);
                i13++;
                if (iC3 == 0) {
                    if (i13 < 9) {
                        if (i11 <= iC2) {
                            iArrM[i14] = C5165k.d(i15, i11, iC2);
                            break;
                        }
                        iC2 = S(iC2, C5165k.e(iC2), iC, i10);
                        break;
                    }
                    return r().put(k10, v10);
                }
                iH = iC3;
            }
        } else if (i11 > iC2) {
            iC2 = S(iC2, C5165k.e(iC2), iC, i10);
        } else {
            C5165k.i(O(), i12, i11);
        }
        int i16 = iC2;
        R(i11);
        G(i10, k10, v10, iC, i16);
        this.f55196f = i11;
        D();
        return null;
    }

    int q() {
        m.p(K(), "Arrays already allocated");
        int i10 = this.f55195e;
        int iJ = C5165k.j(i10);
        this.f55191a = C5165k.a(iJ);
        U(iJ - 1);
        this.f55192b = new int[i10];
        this.f55193c = new Object[i10];
        this.f55194d = new Object[i10];
        return i10;
    }

    Map<K, V> r() {
        Map<K, V> mapT = t(C() + 1);
        int iA = A();
        while (iA >= 0) {
            mapT.put(H(iA), X(iA));
            iA = B(iA);
        }
        this.f55191a = mapT;
        this.f55192b = null;
        this.f55193c = null;
        this.f55194d = null;
        D();
        return mapT;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapX = x();
        if (mapX != null) {
            return mapX.remove(obj);
        }
        V v10 = (V) L(obj);
        if (v10 == f55190j) {
            return null;
        }
        return v10;
    }

    Set<Map.Entry<K, V>> s() {
        return new d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapX = x();
        return mapX != null ? mapX.size() : this.f55196f;
    }

    Map<K, V> t(int i10) {
        return new LinkedHashMap(i10, 1.0f);
    }

    Set<K> u() {
        return new f();
    }

    Collection<V> v() {
        return new h();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f55199i;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionV = v();
        this.f55199i = collectionV;
        return collectionV;
    }

    Map<K, V> x() {
        Object obj = this.f55191a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    Iterator<Map.Entry<K, V>> z() {
        Map<K, V> mapX = x();
        return mapX != null ? mapX.entrySet().iterator() : new b();
    }

    /* JADX INFO: renamed from: u5.j$e */
    /* JADX INFO: compiled from: CompactHashMap.java */
    private abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f55205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f55206c;

        private e() {
            this.f55204a = C5164j.this.f55195e;
            this.f55205b = C5164j.this.A();
            this.f55206c = -1;
        }

        private void a() {
            if (C5164j.this.f55195e != this.f55204a) {
                throw new ConcurrentModificationException();
            }
        }

        abstract T b(int i10);

        void c() {
            this.f55204a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f55205b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f55205b;
            this.f55206c = i10;
            T tB = b(i10);
            this.f55205b = C5164j.this.B(this.f55205b);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            C5162h.c(this.f55206c >= 0);
            c();
            C5164j c5164j = C5164j.this;
            c5164j.remove(c5164j.H(this.f55206c));
            this.f55205b = C5164j.this.p(this.f55205b, this.f55206c);
            this.f55206c = -1;
        }

        /* synthetic */ e(C5164j c5164j, a aVar) {
            this();
        }
    }

    void o(int i10) {
    }
}
