package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class n1<K, V> extends l0<K, V> {
    static final l0<Object, Object> h = new n1(null, new Object[0], 0);
    private static final long serialVersionUID = 0;
    private final transient Object e;
    final transient Object[] f;
    private final transient int g;

    static class a<K, V> extends p0<Map.Entry<K, V>> {
        private final transient l0<K, V> c;
        private final transient Object[] d;
        private final transient int e;
        private final transient int f;

        /* JADX INFO: renamed from: com.google.common.collect.n1$a$a, reason: collision with other inner class name */
        class C0011a extends j0<Map.Entry<K, V>> {
            C0011a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i) {
                com.google.common.base.p.q(i, a.this.f);
                int i2 = i * 2;
                Object obj = a.this.d[a.this.e + i2];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.d[i2 + (a.this.e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // com.google.common.collect.h0
            public boolean g() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f;
            }

            @Override // com.google.common.collect.j0, com.google.common.collect.h0
            Object writeReplace() {
                return super.writeReplace();
            }
        }

        a(l0<K, V> l0Var, Object[] objArr, int i, int i2) {
            this.c = l0Var;
            this.d = objArr;
            this.e = i;
            this.f = i2;
        }

        @Override // com.google.common.collect.h0
        int c(Object[] objArr, int i) {
            return a().c(objArr, i);
        }

        @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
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

        @Override // com.google.common.collect.h0
        boolean g() {
            return true;
        }

        @Override // com.google.common.collect.p0, com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: h */
        public b2<Map.Entry<K, V>> iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f;
        }

        @Override // com.google.common.collect.p0
        j0<Map.Entry<K, V>> u() {
            return new C0011a();
        }

        @Override // com.google.common.collect.p0, com.google.common.collect.h0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    static final class b<K> extends p0<K> {
        private final transient l0<K, ?> c;
        private final transient j0<K> d;

        b(l0<K, ?> l0Var, j0<K> j0Var) {
            this.c = l0Var;
            this.d = j0Var;
        }

        @Override // com.google.common.collect.p0, com.google.common.collect.h0
        public j0<K> a() {
            return this.d;
        }

        @Override // com.google.common.collect.h0
        int c(Object[] objArr, int i) {
            return a().c(objArr, i);
        }

        @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.c.get(obj) != null;
        }

        @Override // com.google.common.collect.h0
        boolean g() {
            return true;
        }

        @Override // com.google.common.collect.p0, com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: h */
        public b2<K> iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.p0, com.google.common.collect.h0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    static final class c extends j0<Object> {
        private final transient Object[] c;
        private final transient int d;
        private final transient int e;

        c(Object[] objArr, int i, int i2) {
            this.c = objArr;
            this.d = i;
            this.e = i2;
        }

        @Override // com.google.common.collect.h0
        boolean g() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i) {
            com.google.common.base.p.q(i, this.e);
            Object obj = this.c[(i * 2) + this.d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.e;
        }

        @Override // com.google.common.collect.j0, com.google.common.collect.h0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    private n1(Object obj, Object[] objArr, int i) {
        this.e = obj;
        this.f = objArr;
        this.g = i;
    }

    static <K, V> n1<K, V> u(int i, Object[] objArr) {
        return v(i, objArr, null);
    }

    static <K, V> n1<K, V> v(int i, Object[] objArr, l0.a<K, V> aVar) {
        if (i == 0) {
            return (n1) h;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            p.a(obj, obj2);
            return new n1<>(null, objArr, 1);
        }
        com.google.common.base.p.v(i, objArr.length >> 1);
        Object objW = w(objArr, i, p0.n(i), 0);
        if (objW instanceof Object[]) {
            Object[] objArr2 = (Object[]) objW;
            l0.a.C0010a c0010a = (l0.a.C0010a) objArr2[2];
            if (aVar == null) {
                throw c0010a.a();
            }
            aVar.e = c0010a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objW = obj3;
            i = iIntValue;
        }
        return new n1<>(objW, objArr, i);
    }

    private static Object w(Object[] objArr, int i, int i2, int i3) {
        int i4;
        l0.a.C0010a c0010a = null;
        int i5 = 1;
        if (i == 1) {
            Object obj = objArr[i3];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i3 ^ 1];
            Objects.requireNonNull(obj2);
            p.a(obj, obj2);
            return null;
        }
        int i6 = i2 - 1;
        if (i2 <= 128) {
            byte[] bArr = new byte[i2];
            Arrays.fill(bArr, (byte) -1);
            int i7 = 0;
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = (i8 * 2) + i3;
                int i10 = (i7 * 2) + i3;
                Object obj3 = objArr[i9];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i9 ^ 1];
                Objects.requireNonNull(obj4);
                p.a(obj3, obj4);
                int iB = f0.b(obj3.hashCode());
                while (true) {
                    int i11 = iB & i6;
                    int i12 = bArr[i11] & 255;
                    if (i12 == 255) {
                        bArr[i11] = (byte) i10;
                        if (i7 < i8) {
                            objArr[i10] = obj3;
                            objArr[i10 ^ 1] = obj4;
                        }
                        i7++;
                        break;
                    }
                    if (obj3.equals(objArr[i12])) {
                        int i13 = i12 ^ 1;
                        Object obj5 = objArr[i13];
                        Objects.requireNonNull(obj5);
                        c0010a = new l0.a.C0010a(obj3, obj4, obj5);
                        objArr[i13] = obj4;
                        break;
                    }
                    iB = i11 + 1;
                }
            }
            return i7 == i ? bArr : new Object[]{bArr, Integer.valueOf(i7), c0010a};
        }
        if (i2 <= 32768) {
            short[] sArr = new short[i2];
            Arrays.fill(sArr, (short) -1);
            int i14 = 0;
            for (int i15 = 0; i15 < i; i15++) {
                int i16 = (i15 * 2) + i3;
                int i17 = (i14 * 2) + i3;
                Object obj6 = objArr[i16];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i16 ^ 1];
                Objects.requireNonNull(obj7);
                p.a(obj6, obj7);
                int iB2 = f0.b(obj6.hashCode());
                while (true) {
                    int i18 = iB2 & i6;
                    int i19 = sArr[i18] & 65535;
                    if (i19 == 65535) {
                        sArr[i18] = (short) i17;
                        if (i14 < i15) {
                            objArr[i17] = obj6;
                            objArr[i17 ^ 1] = obj7;
                        }
                        i14++;
                        break;
                    }
                    if (obj6.equals(objArr[i19])) {
                        int i20 = i19 ^ 1;
                        Object obj8 = objArr[i20];
                        Objects.requireNonNull(obj8);
                        c0010a = new l0.a.C0010a(obj6, obj7, obj8);
                        objArr[i20] = obj7;
                        break;
                    }
                    iB2 = i18 + 1;
                }
            }
            return i14 == i ? sArr : new Object[]{sArr, Integer.valueOf(i14), c0010a};
        }
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        int i21 = 0;
        int i22 = 0;
        while (i21 < i) {
            int i23 = (i21 * 2) + i3;
            int i24 = (i22 * 2) + i3;
            Object obj9 = objArr[i23];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i23 ^ i5];
            Objects.requireNonNull(obj10);
            p.a(obj9, obj10);
            int iB3 = f0.b(obj9.hashCode());
            while (true) {
                int i25 = iB3 & i6;
                int i26 = iArr[i25];
                if (i26 == -1) {
                    iArr[i25] = i24;
                    if (i22 < i21) {
                        objArr[i24] = obj9;
                        objArr[i24 ^ 1] = obj10;
                    }
                    i22++;
                    i4 = i5;
                    break;
                }
                i4 = i5;
                if (obj9.equals(objArr[i26])) {
                    int i27 = i26 ^ 1;
                    Object obj11 = objArr[i27];
                    Objects.requireNonNull(obj11);
                    c0010a = new l0.a.C0010a(obj9, obj10, obj11);
                    objArr[i27] = obj10;
                    break;
                }
                iB3 = i25 + 1;
                i5 = i4;
            }
            i21++;
            i5 = i4;
        }
        int i28 = i5;
        if (i22 == i) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i28] = Integer.valueOf(i22);
        objArr2[2] = c0010a;
        return objArr2;
    }

    static Object x(Object[] objArr, int i, int i2, int i3) {
        Object objW = w(objArr, i, i2, i3);
        if (objW instanceof Object[]) {
            throw ((l0.a.C0010a) ((Object[]) objW)[2]).a();
        }
        return objW;
    }

    static Object y(Object obj, Object[] objArr, int i, int i2, Object obj2) {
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
            int iB = f0.b(obj2.hashCode());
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
            int iB2 = f0.b(obj2.hashCode());
            while (true) {
                int i5 = iB2 & length2;
                int i6 = sArr[i5] & 65535;
                if (i6 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i6])) {
                    return objArr[i6 ^ 1];
                }
                iB2 = i5 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iB3 = f0.b(obj2.hashCode());
            while (true) {
                int i7 = iB3 & length3;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i8])) {
                    return objArr[i8 ^ 1];
                }
                iB3 = i7 + 1;
            }
        }
    }

    @Override // com.google.common.collect.l0, java.util.Map
    public V get(Object obj) {
        V v = (V) y(this.e, this.f, this.g, 0, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    @Override // com.google.common.collect.l0
    p0<Map.Entry<K, V>> h() {
        return new a(this, this.f, 0, this.g);
    }

    @Override // com.google.common.collect.l0
    p0<K> i() {
        return new b(this, new c(this.f, 0, this.g));
    }

    @Override // com.google.common.collect.l0
    h0<V> j() {
        return new c(this.f, 1, this.g);
    }

    @Override // com.google.common.collect.l0
    boolean l() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.g;
    }

    @Override // com.google.common.collect.l0
    Object writeReplace() {
        return super.writeReplace();
    }
}
