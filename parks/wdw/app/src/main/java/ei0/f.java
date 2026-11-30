package ei0;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.q;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p000kotlin.text.Typography;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends ii0.a {
    private static final Reader t = new a();
    private static final Object u = new Object();
    private Object[] p;
    private int q;
    private String[] r;
    private int[] s;

    class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }
    }

    public f(com.newrelic.com.google.gson.k kVar) {
        super(t);
        this.p = new Object[32];
        this.q = 0;
        this.r = new String[32];
        this.s = new int[32];
        J1(kVar);
    }

    private Object A1() {
        Object[] objArr = this.p;
        int i = this.q - 1;
        this.q = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    private void J1(Object obj) {
        int i = this.q;
        Object[] objArr = this.p;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.p = Arrays.copyOf(objArr, i2);
            this.s = Arrays.copyOf(this.s, i2);
            this.r = (String[]) Arrays.copyOf(this.r, i2);
        }
        Object[] objArr2 = this.p;
        int i3 = this.q;
        this.q = i3 + 1;
        objArr2[i3] = obj;
    }

    private String X() {
        return " at path " + getPath();
    }

    private void s1(ii0.b bVar) throws IOException {
        if (z0() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + z0() + X());
    }

    private Object v1() {
        return this.p[this.q - 1];
    }

    @Override // ii0.a
    public void H() throws IOException {
        s1(ii0.b.END_ARRAY);
        A1();
        A1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public void H1() throws IOException {
        s1(ii0.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) v1()).next();
        J1(entry.getValue());
        J1(new q((String) entry.getKey()));
    }

    @Override // ii0.a
    public void K() throws IOException {
        s1(ii0.b.END_OBJECT);
        A1();
        A1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // ii0.a
    public boolean Q() throws IOException {
        ii0.b bVarZ0 = z0();
        return (bVarZ0 == ii0.b.END_OBJECT || bVarZ0 == ii0.b.END_ARRAY) ? false : true;
    }

    @Override // ii0.a
    public void b() throws IOException {
        s1(ii0.b.BEGIN_ARRAY);
        J1(((com.newrelic.com.google.gson.h) v1()).iterator());
        this.s[this.q - 1] = 0;
    }

    @Override // ii0.a
    public boolean b0() throws IOException {
        s1(ii0.b.BOOLEAN);
        boolean zA = ((q) A1()).a();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zA;
    }

    @Override // ii0.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.p = new Object[]{u};
        this.q = 1;
    }

    @Override // ii0.a
    public double d0() throws IOException {
        ii0.b bVarZ0 = z0();
        ii0.b bVar = ii0.b.NUMBER;
        if (bVarZ0 != bVar && bVarZ0 != ii0.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarZ0 + X());
        }
        double dQ = ((q) v1()).q();
        if (!U() && (Double.isNaN(dQ) || Double.isInfinite(dQ))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dQ);
        }
        A1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dQ;
    }

    @Override // ii0.a
    public String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = 0;
        while (true) {
            int i2 = this.q;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.p;
            Object obj = objArr[i];
            if (obj instanceof com.newrelic.com.google.gson.h) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    sb.append('[');
                    sb.append(this.s[i]);
                    sb.append(']');
                }
            } else if ((obj instanceof com.newrelic.com.google.gson.n) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append('.');
                String str = this.r[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    @Override // ii0.a
    public int i0() throws IOException {
        ii0.b bVarZ0 = z0();
        ii0.b bVar = ii0.b.NUMBER;
        if (bVarZ0 != bVar && bVarZ0 != ii0.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarZ0 + X());
        }
        int iD = ((q) v1()).d();
        A1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iD;
    }

    @Override // ii0.a
    public long j0() throws IOException {
        ii0.b bVarZ0 = z0();
        ii0.b bVar = ii0.b.NUMBER;
        if (bVarZ0 != bVar && bVarZ0 != ii0.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarZ0 + X());
        }
        long jI = ((q) v1()).i();
        A1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jI;
    }

    @Override // ii0.a
    public void l1() throws IOException {
        if (z0() == ii0.b.NAME) {
            m0();
            this.r[this.q - 2] = SafeJsonPrimitive.NULL_STRING;
        } else {
            A1();
            int i = this.q;
            if (i > 0) {
                this.r[i - 1] = SafeJsonPrimitive.NULL_STRING;
            }
        }
        int i2 = this.q;
        if (i2 > 0) {
            int[] iArr = this.s;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // ii0.a
    public String m0() throws IOException {
        s1(ii0.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) v1()).next();
        String str = (String) entry.getKey();
        this.r[this.q - 1] = str;
        J1(entry.getValue());
        return str;
    }

    @Override // ii0.a
    public void n() throws IOException {
        s1(ii0.b.BEGIN_OBJECT);
        J1(((com.newrelic.com.google.gson.n) v1()).entrySet().iterator());
    }

    @Override // ii0.a
    public void o0() throws IOException {
        s1(ii0.b.NULL);
        A1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // ii0.a
    public String toString() {
        return f.class.getSimpleName() + X();
    }

    @Override // ii0.a
    public String u0() throws IOException {
        ii0.b bVarZ0 = z0();
        ii0.b bVar = ii0.b.STRING;
        if (bVarZ0 == bVar || bVarZ0 == ii0.b.NUMBER) {
            String strJ = ((q) A1()).j();
            int i = this.q;
            if (i > 0) {
                int[] iArr = this.s;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return strJ;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + bVarZ0 + X());
    }

    com.newrelic.com.google.gson.k u1() throws IOException {
        ii0.b bVarZ0 = z0();
        if (bVarZ0 != ii0.b.NAME && bVarZ0 != ii0.b.END_ARRAY && bVarZ0 != ii0.b.END_OBJECT && bVarZ0 != ii0.b.END_DOCUMENT) {
            com.newrelic.com.google.gson.k kVar = (com.newrelic.com.google.gson.k) v1();
            l1();
            return kVar;
        }
        throw new IllegalStateException("Unexpected " + bVarZ0 + " when reading a JsonElement.");
    }

    @Override // ii0.a
    public ii0.b z0() throws IOException {
        if (this.q == 0) {
            return ii0.b.END_DOCUMENT;
        }
        Object objV1 = v1();
        if (objV1 instanceof Iterator) {
            boolean z = this.p[this.q - 2] instanceof com.newrelic.com.google.gson.n;
            Iterator it = (Iterator) objV1;
            if (!it.hasNext()) {
                return z ? ii0.b.END_OBJECT : ii0.b.END_ARRAY;
            }
            if (z) {
                return ii0.b.NAME;
            }
            J1(it.next());
            return z0();
        }
        if (objV1 instanceof com.newrelic.com.google.gson.n) {
            return ii0.b.BEGIN_OBJECT;
        }
        if (objV1 instanceof com.newrelic.com.google.gson.h) {
            return ii0.b.BEGIN_ARRAY;
        }
        if (!(objV1 instanceof q)) {
            if (objV1 instanceof com.newrelic.com.google.gson.m) {
                return ii0.b.NULL;
            }
            if (objV1 == u) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        q qVar = (q) objV1;
        if (qVar.w()) {
            return ii0.b.STRING;
        }
        if (qVar.t()) {
            return ii0.b.BOOLEAN;
        }
        if (qVar.v()) {
            return ii0.b.NUMBER;
        }
        throw new AssertionError();
    }
}
