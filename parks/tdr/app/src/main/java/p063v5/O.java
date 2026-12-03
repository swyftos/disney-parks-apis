package p063v5;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import p059u5.m;

/* JADX INFO: compiled from: RegularImmutableMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class O<K, V> extends AbstractC1926u<K, V> {
    static final AbstractC1926u<Object, Object> h = new O(null, new Object[0], 0);
    private final transient Object e;
    final transient Object[] f;
    private final transient int g;

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static class a<K, V> extends AbstractC1927v<Map.Entry<K, V>> {
        private final transient AbstractC1926u<K, V> c;
        private final transient Object[] d;
        private final transient int e;
        private final transient int f;

        /* JADX INFO: renamed from: v5.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RegularImmutableMap.java */
        class C0113a extends AbstractC1925t<Map.Entry<K, V>> {
            C0113a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i) {
                m.h(i, a.this.f);
                int i2 = i * 2;
                Object obj = a.this.d[a.this.e + i2];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.d[i2 + (a.this.e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // p063v5.r
            public boolean j() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f;
            }
        }

        a(AbstractC1926u<K, V> abstractC1926u, Object[] objArr, int i, int i2) {
            this.c = abstractC1926u;
            this.d = objArr;
            this.e = i;
            this.f = i2;
        }

        @Override // p063v5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.c.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // p063v5.r
        int d(Object[] objArr, int i) {
            return a().d(objArr, i);
        }

        @Override // p063v5.r
        boolean j() {
            return true;
        }

        @Override // p063v5.AbstractC1927v, p063v5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: k */
        public Y<Map.Entry<K, V>> iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f;
        }

        @Override // p063v5.AbstractC1927v
        AbstractC1925t<Map.Entry<K, V>> w() {
            return new C0113a();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class b<K> extends AbstractC1927v<K> {
        private final transient AbstractC1926u<K, ?> c;
        private final transient AbstractC1925t<K> d;

        b(AbstractC1926u<K, ?> abstractC1926u, AbstractC1925t<K> abstractC1925t) {
            this.c = abstractC1926u;
            this.d = abstractC1925t;
        }

        @Override // p063v5.AbstractC1927v, p063v5.r
        public AbstractC1925t<K> a() {
            return this.d;
        }

        @Override // p063v5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.c.get(obj) != null;
        }

        @Override // p063v5.r
        int d(Object[] objArr, int i) {
            return a().d(objArr, i);
        }

        @Override // p063v5.r
        boolean j() {
            return true;
        }

        @Override // p063v5.AbstractC1927v, p063v5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: k */
        public Y<K> iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c.size();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class c extends AbstractC1925t<Object> {
        private final transient Object[] c;
        private final transient int d;
        private final transient int e;

        c(Object[] objArr, int i, int i2) {
            this.c = objArr;
            this.d = i;
            this.e = i2;
        }

        @Override // java.util.List
        public Object get(int i) {
            m.h(i, this.e);
            Object obj = this.c[(i * 2) + this.d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // p063v5.r
        boolean j() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.e;
        }
    }

    private O(Object obj, Object[] objArr, int i) {
        this.e = obj;
        this.f = objArr;
        this.g = i;
    }

    static <K, V> O<K, V> p(int i, Object[] objArr) {
        return q(i, objArr, null);
    }

    static <K, V> O<K, V> q(int i, Object[] objArr, AbstractC1926u.a<K, V> aVar) {
        if (i == 0) {
            return (O) h;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            C1914h.a(obj, obj2);
            return new O<>(null, objArr, 1);
        }
        m.l(i, objArr.length >> 1);
        Object objR = r(objArr, i, AbstractC1927v.s(i), 0);
        if (objR instanceof Object[]) {
            Object[] objArr2 = (Object[]) objR;
            AbstractC1926u.a.C0117a c0117a = (AbstractC1926u.a.C0117a) objArr2[2];
            if (aVar == null) {
                throw c0117a.a();
            }
            aVar.e = c0117a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objR = obj3;
            i = iIntValue;
        }
        return new O<>(objR, objArr, i);
    }

    private static Object r(Object[] objArr, int i, int i2, int i3) {
        int i4;
        AbstractC1926u.a.C0117a c0117a = null;
        int i9 = 1;
        if (i == 1) {
            Object obj = objArr[i3];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i3 ^ 1];
            Objects.requireNonNull(obj2);
            C1914h.a(obj, obj2);
            return null;
        }
        int i10 = i2 - 1;
        if (i2 <= 128) {
            byte[] bArr = new byte[i2];
            Arrays.fill(bArr, (byte) -1);
            int i11 = 0;
            for (int i12 = 0; i12 < i; i12++) {
                int i13 = (i12 * 2) + i3;
                int i14 = (i11 * 2) + i3;
                Object obj3 = objArr[i13];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i13 ^ 1];
                Objects.requireNonNull(obj4);
                C1914h.a(obj3, obj4);
                int iB = C1923q.b(obj3.hashCode());
                while (true) {
                    int i15 = iB & i10;
                    int i16 = bArr[i15] & 255;
                    if (i16 == 255) {
                        bArr[i15] = (byte) i14;
                        if (i11 < i12) {
                            objArr[i14] = obj3;
                            objArr[i14 ^ 1] = obj4;
                        }
                        i11++;
                        break;
                    }
                    if (obj3.equals(objArr[i16])) {
                        int i17 = i16 ^ 1;
                        Object obj5 = objArr[i17];
                        Objects.requireNonNull(obj5);
                        c0117a = new AbstractC1926u.a.C0117a(obj3, obj4, obj5);
                        objArr[i17] = obj4;
                        break;
                    }
                    iB = i15 + 1;
                }
            }
            return i11 == i ? bArr : new Object[]{bArr, Integer.valueOf(i11), c0117a};
        }
        if (i2 <= 32768) {
            short[] sArr = new short[i2];
            Arrays.fill(sArr, (short) -1);
            int i18 = 0;
            for (int i19 = 0; i19 < i; i19++) {
                int i20 = (i19 * 2) + i3;
                int i21 = (i18 * 2) + i3;
                Object obj6 = objArr[i20];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i20 ^ 1];
                Objects.requireNonNull(obj7);
                C1914h.a(obj6, obj7);
                int iB2 = C1923q.b(obj6.hashCode());
                while (true) {
                    int i22 = iB2 & i10;
                    int i23 = sArr[i22] & 65535;
                    if (i23 == 65535) {
                        sArr[i22] = (short) i21;
                        if (i18 < i19) {
                            objArr[i21] = obj6;
                            objArr[i21 ^ 1] = obj7;
                        }
                        i18++;
                        break;
                    }
                    if (obj6.equals(objArr[i23])) {
                        int i24 = i23 ^ 1;
                        Object obj8 = objArr[i24];
                        Objects.requireNonNull(obj8);
                        c0117a = new AbstractC1926u.a.C0117a(obj6, obj7, obj8);
                        objArr[i24] = obj7;
                        break;
                    }
                    iB2 = i22 + 1;
                }
            }
            return i18 == i ? sArr : new Object[]{sArr, Integer.valueOf(i18), c0117a};
        }
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        int i25 = 0;
        int i26 = 0;
        while (i25 < i) {
            int i27 = (i25 * 2) + i3;
            int i28 = (i26 * 2) + i3;
            Object obj9 = objArr[i27];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i27 ^ i9];
            Objects.requireNonNull(obj10);
            C1914h.a(obj9, obj10);
            int iB3 = C1923q.b(obj9.hashCode());
            while (true) {
                int i29 = iB3 & i10;
                int i30 = iArr[i29];
                if (i30 == -1) {
                    iArr[i29] = i28;
                    if (i26 < i25) {
                        objArr[i28] = obj9;
                        objArr[i28 ^ 1] = obj10;
                    }
                    i26++;
                    i4 = i9;
                    break;
                }
                i4 = i9;
                if (obj9.equals(objArr[i30])) {
                    int i31 = i30 ^ 1;
                    Object obj11 = objArr[i31];
                    Objects.requireNonNull(obj11);
                    c0117a = new AbstractC1926u.a.C0117a(obj9, obj10, obj11);
                    objArr[i31] = obj10;
                    break;
                }
                iB3 = i29 + 1;
                i9 = i4;
            }
            i25++;
            i9 = i4;
        }
        int i32 = i9;
        if (i26 == i) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i32] = Integer.valueOf(i26);
        objArr2[2] = c0117a;
        return objArr2;
    }

    static Object s(Object obj, Object[] objArr, int i, int i2, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i == 1) {
            Object obj3 = objArr[i2];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i2 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iB = C1923q.b(obj2.hashCode());
            while (true) {
                int i3 = iB & length;
                int i4 = bArr[i3] & 255;
                if (i4 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i4])) {
                    return objArr[i4 ^ 1];
                }
                iB = i3 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iB2 = C1923q.b(obj2.hashCode());
            while (true) {
                int i9 = iB2 & length2;
                int i10 = sArr[i9] & 65535;
                if (i10 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i10])) {
                    return objArr[i10 ^ 1];
                }
                iB2 = i9 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iB3 = C1923q.b(obj2.hashCode());
            while (true) {
                int i11 = iB3 & length3;
                int i12 = iArr[i11];
                if (i12 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i12])) {
                    return objArr[i12 ^ 1];
                }
                iB3 = i11 + 1;
            }
        }
    }

    @Override // p063v5.AbstractC1926u
    AbstractC1927v<Map.Entry<K, V>> e() {
        return new a(this, this.f, 0, this.g);
    }

    @Override // p063v5.AbstractC1926u
    AbstractC1927v<K> f() {
        return new b(this, new c(this.f, 0, this.g));
    }

    @Override // p063v5.AbstractC1926u
    r<V> g() {
        return new c(this.f, 1, this.g);
    }

    @Override // p063v5.AbstractC1926u, java.util.Map
    public V get(Object obj) {
        V v = (V) s(this.e, this.f, this.g, 0, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    @Override // p063v5.AbstractC1926u
    boolean i() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.g;
    }
}
