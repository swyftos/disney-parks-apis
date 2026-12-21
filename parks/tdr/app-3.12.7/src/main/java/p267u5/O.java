package p267u5;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import p254t5.m;

/* JADX INFO: compiled from: RegularImmutableMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class O<K, V> extends AbstractC5174u<K, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final AbstractC5174u<Object, Object> f55109h = new O(null, new Object[0], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Object f55110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient Object[] f55111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f55112g;

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static class a<K, V> extends AbstractC5175v<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient AbstractC5174u<K, V> f55113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient Object[] f55114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient int f55115e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final transient int f55116f;

        /* JADX INFO: renamed from: u5.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RegularImmutableMap.java */
        class C0508a extends AbstractC5173t<Map.Entry<K, V>> {
            C0508a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i10) {
                m.h(i10, a.this.f55116f);
                int i11 = i10 * 2;
                Object obj = a.this.f55114d[a.this.f55115e + i11];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f55114d[i11 + (a.this.f55115e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // p267u5.r
            public boolean j() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f55116f;
            }
        }

        a(AbstractC5174u<K, V> abstractC5174u, Object[] objArr, int i10, int i11) {
            this.f55113c = abstractC5174u;
            this.f55114d = objArr;
            this.f55115e = i10;
            this.f55116f = i11;
        }

        @Override // p267u5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f55113c.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // p267u5.r
        int d(Object[] objArr, int i10) {
            return a().d(objArr, i10);
        }

        @Override // p267u5.r
        boolean j() {
            return true;
        }

        @Override // p267u5.AbstractC5175v, p267u5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: k */
        public Y<Map.Entry<K, V>> iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f55116f;
        }

        @Override // p267u5.AbstractC5175v
        AbstractC5173t<Map.Entry<K, V>> w() {
            return new C0508a();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class b<K> extends AbstractC5175v<K> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient AbstractC5174u<K, ?> f55118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient AbstractC5173t<K> f55119d;

        b(AbstractC5174u<K, ?> abstractC5174u, AbstractC5173t<K> abstractC5173t) {
            this.f55118c = abstractC5174u;
            this.f55119d = abstractC5173t;
        }

        @Override // p267u5.AbstractC5175v, p267u5.r
        public AbstractC5173t<K> a() {
            return this.f55119d;
        }

        @Override // p267u5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f55118c.get(obj) != null;
        }

        @Override // p267u5.r
        int d(Object[] objArr, int i10) {
            return a().d(objArr, i10);
        }

        @Override // p267u5.r
        boolean j() {
            return true;
        }

        @Override // p267u5.AbstractC5175v, p267u5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: k */
        public Y<K> iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f55118c.size();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class c extends AbstractC5173t<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient Object[] f55120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient int f55121d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient int f55122e;

        c(Object[] objArr, int i10, int i11) {
            this.f55120c = objArr;
            this.f55121d = i10;
            this.f55122e = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            m.h(i10, this.f55122e);
            Object obj = this.f55120c[(i10 * 2) + this.f55121d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // p267u5.r
        boolean j() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f55122e;
        }
    }

    private O(Object obj, Object[] objArr, int i10) {
        this.f55110e = obj;
        this.f55111f = objArr;
        this.f55112g = i10;
    }

    static <K, V> O<K, V> p(int i10, Object[] objArr) {
        return q(i10, objArr, null);
    }

    static <K, V> O<K, V> q(int i10, Object[] objArr, AbstractC5174u.a<K, V> aVar) {
        if (i10 == 0) {
            return (O) f55109h;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            C5162h.a(obj, obj2);
            return new O<>(null, objArr, 1);
        }
        m.l(i10, objArr.length >> 1);
        Object objR = r(objArr, i10, AbstractC5175v.s(i10), 0);
        if (objR instanceof Object[]) {
            Object[] objArr2 = (Object[]) objR;
            AbstractC5174u.a.C0512a c0512a = (AbstractC5174u.a.C0512a) objArr2[2];
            if (aVar == null) {
                throw c0512a.a();
            }
            aVar.f55238e = c0512a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objR = obj3;
            i10 = iIntValue;
        }
        return new O<>(objR, objArr, i10);
    }

    private static Object r(Object[] objArr, int i10, int i11, int i12) {
        int i13;
        AbstractC5174u.a.C0512a c0512a = null;
        int i14 = 1;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            C5162h.a(obj, obj2);
            return null;
        }
        int i15 = i11 - 1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = (i17 * 2) + i12;
                int i19 = (i16 * 2) + i12;
                Object obj3 = objArr[i18];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj4);
                C5162h.a(obj3, obj4);
                int iB = C5171q.b(obj3.hashCode());
                while (true) {
                    int i20 = iB & i15;
                    int i21 = bArr[i20] & 255;
                    if (i21 == 255) {
                        bArr[i20] = (byte) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj3;
                            objArr[i19 ^ 1] = obj4;
                        }
                        i16++;
                        break;
                    }
                    if (obj3.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        Object obj5 = objArr[i22];
                        Objects.requireNonNull(obj5);
                        c0512a = new AbstractC5174u.a.C0512a(obj3, obj4, obj5);
                        objArr[i22] = obj4;
                        break;
                    }
                    iB = i20 + 1;
                }
            }
            return i16 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i16), c0512a};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i23 = 0;
            for (int i24 = 0; i24 < i10; i24++) {
                int i25 = (i24 * 2) + i12;
                int i26 = (i23 * 2) + i12;
                Object obj6 = objArr[i25];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i25 ^ 1];
                Objects.requireNonNull(obj7);
                C5162h.a(obj6, obj7);
                int iB2 = C5171q.b(obj6.hashCode());
                while (true) {
                    int i27 = iB2 & i15;
                    int i28 = sArr[i27] & 65535;
                    if (i28 == 65535) {
                        sArr[i27] = (short) i26;
                        if (i23 < i24) {
                            objArr[i26] = obj6;
                            objArr[i26 ^ 1] = obj7;
                        }
                        i23++;
                        break;
                    }
                    if (obj6.equals(objArr[i28])) {
                        int i29 = i28 ^ 1;
                        Object obj8 = objArr[i29];
                        Objects.requireNonNull(obj8);
                        c0512a = new AbstractC5174u.a.C0512a(obj6, obj7, obj8);
                        objArr[i29] = obj7;
                        break;
                    }
                    iB2 = i27 + 1;
                }
            }
            return i23 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i23), c0512a};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i30 = 0;
        int i31 = 0;
        while (i30 < i10) {
            int i32 = (i30 * 2) + i12;
            int i33 = (i31 * 2) + i12;
            Object obj9 = objArr[i32];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i32 ^ i14];
            Objects.requireNonNull(obj10);
            C5162h.a(obj9, obj10);
            int iB3 = C5171q.b(obj9.hashCode());
            while (true) {
                int i34 = iB3 & i15;
                int i35 = iArr[i34];
                if (i35 == -1) {
                    iArr[i34] = i33;
                    if (i31 < i30) {
                        objArr[i33] = obj9;
                        objArr[i33 ^ 1] = obj10;
                    }
                    i31++;
                    i13 = i14;
                    break;
                }
                i13 = i14;
                if (obj9.equals(objArr[i35])) {
                    int i36 = i35 ^ 1;
                    Object obj11 = objArr[i36];
                    Objects.requireNonNull(obj11);
                    c0512a = new AbstractC5174u.a.C0512a(obj9, obj10, obj11);
                    objArr[i36] = obj10;
                    break;
                }
                iB3 = i34 + 1;
                i14 = i13;
            }
            i30++;
            i14 = i13;
        }
        int i37 = i14;
        if (i31 == i10) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i37] = Integer.valueOf(i31);
        objArr2[2] = c0512a;
        return objArr2;
    }

    static Object s(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iB = C5171q.b(obj2.hashCode());
            while (true) {
                int i12 = iB & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iB = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iB2 = C5171q.b(obj2.hashCode());
            while (true) {
                int i14 = iB2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iB2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iB3 = C5171q.b(obj2.hashCode());
            while (true) {
                int i16 = iB3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iB3 = i16 + 1;
            }
        }
    }

    @Override // p267u5.AbstractC5174u
    AbstractC5175v<Map.Entry<K, V>> e() {
        return new a(this, this.f55111f, 0, this.f55112g);
    }

    @Override // p267u5.AbstractC5174u
    AbstractC5175v<K> f() {
        return new b(this, new c(this.f55111f, 0, this.f55112g));
    }

    @Override // p267u5.AbstractC5174u
    r<V> g() {
        return new c(this.f55111f, 1, this.f55112g);
    }

    @Override // p267u5.AbstractC5174u, java.util.Map
    public V get(Object obj) {
        V v10 = (V) s(this.f55110e, this.f55111f, this.f55112g, 0, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // p267u5.AbstractC5174u
    boolean i() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f55112g;
    }
}
