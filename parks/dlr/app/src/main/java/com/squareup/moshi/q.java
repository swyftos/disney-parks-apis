package com.squareup.moshi;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class q extends m {
    private static final Object h = new Object();
    private Object[] g;

    static final class a implements Iterator<Object>, Cloneable {
        final m.b a;
        final Object[] b;
        int c;

        a(m.b bVar, Object[] objArr, int i) {
            this.a = bVar;
            this.b = objArr;
            this.c = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a clone() {
            return new a(this.a, this.b, this.c);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c < this.b.length;
        }

        @Override // java.util.Iterator
        public Object next() {
            Object[] objArr = this.b;
            int i = this.c;
            this.c = i + 1;
            return objArr[i];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    q(Object obj) {
        int[] iArr = this.b;
        int i = this.a;
        iArr[i] = 7;
        Object[] objArr = new Object[32];
        this.g = objArr;
        this.a = i + 1;
        objArr[i] = obj;
    }

    private void K0(Object obj) {
        int i = this.a;
        if (i == this.g.length) {
            if (i == 256) {
                throw new j("Nesting too deep at " + getPath());
            }
            int[] iArr = this.b;
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
            Object[] objArr = this.g;
            this.g = Arrays.copyOf(objArr, objArr.length * 2);
        }
        Object[] objArr2 = this.g;
        int i2 = this.a;
        this.a = i2 + 1;
        objArr2[i2] = obj;
    }

    private void N0() {
        int i = this.a;
        int i2 = i - 1;
        this.a = i2;
        Object[] objArr = this.g;
        objArr[i2] = null;
        this.b[i2] = 0;
        if (i2 > 0) {
            int[] iArr = this.d;
            int i3 = i - 2;
            iArr[i3] = iArr[i3] + 1;
            Object obj = objArr[i - 2];
            if (obj instanceof Iterator) {
                Iterator it = (Iterator) obj;
                if (it.hasNext()) {
                    K0(it.next());
                }
            }
        }
    }

    private <T> T P0(Class<T> cls, m.b bVar) throws IOException {
        int i = this.a;
        Object obj = i != 0 ? this.g[i - 1] : null;
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        if (obj == null && bVar == m.b.NULL) {
            return null;
        }
        if (obj == h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw A0(obj, bVar);
    }

    private String S0(Map.Entry<?, ?> entry) {
        Object key = entry.getKey();
        if (key instanceof String) {
            return (String) key;
        }
        throw A0(key, m.b.NAME);
    }

    @Override // com.squareup.moshi.m
    public boolean D() throws IOException {
        int i = this.a;
        if (i == 0) {
            return false;
        }
        Object obj = this.g[i - 1];
        return !(obj instanceof Iterator) || ((Iterator) obj).hasNext();
    }

    public String J0() throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) P0(Map.Entry.class, m.b.NAME);
        String strS0 = S0(entry);
        this.g[this.a - 1] = entry.getValue();
        this.c[this.a - 2] = strS0;
        return strS0;
    }

    @Override // com.squareup.moshi.m
    public boolean K() throws IOException {
        Boolean bool = (Boolean) P0(Boolean.class, m.b.BOOLEAN);
        N0();
        return bool.booleanValue();
    }

    @Override // com.squareup.moshi.m
    public double O() throws IOException {
        double dDoubleValue;
        m.b bVar = m.b.NUMBER;
        Object objP0 = P0(Object.class, bVar);
        if (objP0 instanceof Number) {
            dDoubleValue = ((Number) objP0).doubleValue();
        } else {
            if (!(objP0 instanceof String)) {
                throw A0(objP0, bVar);
            }
            try {
                dDoubleValue = Double.parseDouble((String) objP0);
            } catch (NumberFormatException unused) {
                throw A0(objP0, m.b.NUMBER);
            }
        }
        if (this.e || !(Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            N0();
            return dDoubleValue;
        }
        throw new k("JSON forbids NaN and infinities: " + dDoubleValue + " at path " + getPath());
    }

    @Override // com.squareup.moshi.m
    public int P() throws IOException {
        int iIntValueExact;
        m.b bVar = m.b.NUMBER;
        Object objP0 = P0(Object.class, bVar);
        if (objP0 instanceof Number) {
            iIntValueExact = ((Number) objP0).intValue();
        } else {
            if (!(objP0 instanceof String)) {
                throw A0(objP0, bVar);
            }
            try {
                try {
                    iIntValueExact = Integer.parseInt((String) objP0);
                } catch (NumberFormatException unused) {
                    throw A0(objP0, m.b.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                iIntValueExact = new BigDecimal((String) objP0).intValueExact();
            }
        }
        N0();
        return iIntValueExact;
    }

    @Override // com.squareup.moshi.m
    public long Q() throws IOException {
        long jLongValueExact;
        m.b bVar = m.b.NUMBER;
        Object objP0 = P0(Object.class, bVar);
        if (objP0 instanceof Number) {
            jLongValueExact = ((Number) objP0).longValue();
        } else {
            if (!(objP0 instanceof String)) {
                throw A0(objP0, bVar);
            }
            try {
                try {
                    jLongValueExact = Long.parseLong((String) objP0);
                } catch (NumberFormatException unused) {
                    throw A0(objP0, m.b.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                jLongValueExact = new BigDecimal((String) objP0).longValueExact();
            }
        }
        N0();
        return jLongValueExact;
    }

    @Override // com.squareup.moshi.m
    public <T> T V() throws IOException {
        P0(Void.class, m.b.NULL);
        N0();
        return null;
    }

    @Override // com.squareup.moshi.m
    public String W() throws IOException {
        int i = this.a;
        Object obj = i != 0 ? this.g[i - 1] : null;
        if (obj instanceof String) {
            N0();
            return (String) obj;
        }
        if (obj instanceof Number) {
            N0();
            return obj.toString();
        }
        if (obj == h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw A0(obj, m.b.STRING);
    }

    @Override // com.squareup.moshi.m
    public void b() throws IOException {
        List list = (List) P0(List.class, m.b.BEGIN_ARRAY);
        a aVar = new a(m.b.END_ARRAY, list.toArray(new Object[list.size()]), 0);
        Object[] objArr = this.g;
        int i = this.a;
        objArr[i - 1] = aVar;
        this.b[i - 1] = 1;
        this.d[i - 1] = 0;
        if (aVar.hasNext()) {
            K0(aVar.next());
        }
    }

    @Override // com.squareup.moshi.m
    public m.b b0() throws IOException {
        int i = this.a;
        if (i == 0) {
            return m.b.END_DOCUMENT;
        }
        Object obj = this.g[i - 1];
        if (obj instanceof a) {
            return ((a) obj).a;
        }
        if (obj instanceof List) {
            return m.b.BEGIN_ARRAY;
        }
        if (obj instanceof Map) {
            return m.b.BEGIN_OBJECT;
        }
        if (obj instanceof Map.Entry) {
            return m.b.NAME;
        }
        if (obj instanceof String) {
            return m.b.STRING;
        }
        if (obj instanceof Boolean) {
            return m.b.BOOLEAN;
        }
        if (obj instanceof Number) {
            return m.b.NUMBER;
        }
        if (obj == null) {
            return m.b.NULL;
        }
        if (obj == h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw A0(obj, "a JSON value");
    }

    @Override // com.squareup.moshi.m
    public m c0() {
        return new q(this);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Arrays.fill(this.g, 0, this.a, (Object) null);
        this.g[0] = h;
        this.b[0] = 8;
        this.a = 1;
    }

    @Override // com.squareup.moshi.m
    public void d0() throws IOException {
        if (D()) {
            K0(J0());
        }
    }

    @Override // com.squareup.moshi.m
    public int k0(m.a aVar) throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) P0(Map.Entry.class, m.b.NAME);
        String strS0 = S0(entry);
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (aVar.a[i].equals(strS0)) {
                this.g[this.a - 1] = entry.getValue();
                this.c[this.a - 2] = strS0;
                return i;
            }
        }
        return -1;
    }

    @Override // com.squareup.moshi.m
    public void n() throws IOException {
        Map map = (Map) P0(Map.class, m.b.BEGIN_OBJECT);
        a aVar = new a(m.b.END_OBJECT, map.entrySet().toArray(new Object[map.size()]), 0);
        Object[] objArr = this.g;
        int i = this.a;
        objArr[i - 1] = aVar;
        this.b[i - 1] = 3;
        if (aVar.hasNext()) {
            K0(aVar.next());
        }
    }

    @Override // com.squareup.moshi.m
    public int n0(m.a aVar) throws IOException {
        int i = this.a;
        Object obj = i != 0 ? this.g[i - 1] : null;
        if (!(obj instanceof String)) {
            if (obj != h) {
                return -1;
            }
            throw new IllegalStateException("JsonReader is closed");
        }
        String str = (String) obj;
        int length = aVar.a.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (aVar.a[i2].equals(str)) {
                N0();
                return i2;
            }
        }
        return -1;
    }

    @Override // com.squareup.moshi.m
    public void q() throws IOException {
        m.b bVar = m.b.END_ARRAY;
        a aVar = (a) P0(a.class, bVar);
        if (aVar.a != bVar || aVar.hasNext()) {
            throw A0(aVar, bVar);
        }
        N0();
    }

    @Override // com.squareup.moshi.m
    public void r0() throws IOException {
        if (!this.f) {
            this.g[this.a - 1] = ((Map.Entry) P0(Map.Entry.class, m.b.NAME)).getValue();
            this.c[this.a - 2] = "null";
            return;
        }
        m.b bVarB0 = b0();
        J0();
        throw new j("Cannot skip unexpected " + bVarB0 + " at " + getPath());
    }

    @Override // com.squareup.moshi.m
    public void u() throws IOException {
        m.b bVar = m.b.END_OBJECT;
        a aVar = (a) P0(a.class, bVar);
        if (aVar.a != bVar || aVar.hasNext()) {
            throw A0(aVar, bVar);
        }
        this.c[this.a - 1] = null;
        N0();
    }

    @Override // com.squareup.moshi.m
    public void v0() throws IOException {
        if (this.f) {
            throw new j("Cannot skip unexpected " + b0() + " at " + getPath());
        }
        int i = this.a;
        if (i > 1) {
            this.c[i - 2] = "null";
        }
        Object obj = i != 0 ? this.g[i - 1] : null;
        if (obj instanceof a) {
            throw new j("Expected a value but was " + b0() + " at path " + getPath());
        }
        if (obj instanceof Map.Entry) {
            Object[] objArr = this.g;
            objArr[i - 1] = ((Map.Entry) objArr[i - 1]).getValue();
        } else {
            if (i > 0) {
                N0();
                return;
            }
            throw new j("Expected a value but was " + b0() + " at path " + getPath());
        }
    }

    q(q qVar) {
        super(qVar);
        this.g = (Object[]) qVar.g.clone();
        for (int i = 0; i < this.a; i++) {
            Object[] objArr = this.g;
            Object obj = objArr[i];
            if (obj instanceof a) {
                objArr[i] = ((a) obj).clone();
            }
        }
    }
}
