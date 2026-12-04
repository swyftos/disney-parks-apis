package com.google.gson.internal.bind;

import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p047q6.h;
import p047q6.k;
import p047q6.l;
import p047q6.m;
import p047q6.o;

/* JADX INFO: compiled from: JsonTreeReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b extends p064v6.a {
    private static final Reader t = new a();
    private static final Object u = new Object();
    private Object[] p;
    private int q;
    private String[] r;
    private int[] s;

    /* JADX INFO: compiled from: JsonTreeReader.java */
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

    private String P(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (true) {
            int i2 = this.q;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.p;
            Object obj = objArr[i];
            if (obj instanceof h) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    int i3 = this.s[i];
                    if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                        i3--;
                    }
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                }
            } else if ((obj instanceof m) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append('.');
                String str = this.r[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    private String Y() {
        return " at path " + getPath();
    }

    private void g1(p064v6.b bVar) throws IOException {
        if (U0() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + U0() + Y());
    }

    private Object i1() {
        return this.p[this.q - 1];
    }

    private Object j1() {
        Object[] objArr = this.p;
        int i = this.q - 1;
        this.q = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    private void l1(Object obj) {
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

    @Override // p064v6.a
    public void E() throws IOException {
        g1(p064v6.b.END_ARRAY);
        j1();
        j1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p064v6.a
    public void F0() throws IOException {
        g1(p064v6.b.NULL);
        j1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p064v6.a
    public void G() throws IOException {
        g1(p064v6.b.END_OBJECT);
        j1();
        j1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p064v6.a
    public String L0() throws IOException {
        p064v6.b bVarU0 = U0();
        p064v6.b bVar = p064v6.b.STRING;
        if (bVarU0 == bVar || bVarU0 == p064v6.b.NUMBER) {
            String strJ = ((o) j1()).j();
            int i = this.q;
            if (i > 0) {
                int[] iArr = this.s;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return strJ;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + bVarU0 + Y());
    }

    @Override // p064v6.a
    public String Q() {
        return P(true);
    }

    @Override // p064v6.a
    public boolean R() throws IOException {
        p064v6.b bVarU0 = U0();
        return (bVarU0 == p064v6.b.END_OBJECT || bVarU0 == p064v6.b.END_ARRAY || bVarU0 == p064v6.b.END_DOCUMENT) ? false : true;
    }

    @Override // p064v6.a
    public p064v6.b U0() throws IOException {
        if (this.q == 0) {
            return p064v6.b.END_DOCUMENT;
        }
        Object objI1 = i1();
        if (objI1 instanceof Iterator) {
            boolean z = this.p[this.q - 2] instanceof m;
            Iterator it = (Iterator) objI1;
            if (!it.hasNext()) {
                return z ? p064v6.b.END_OBJECT : p064v6.b.END_ARRAY;
            }
            if (z) {
                return p064v6.b.NAME;
            }
            l1(it.next());
            return U0();
        }
        if (objI1 instanceof m) {
            return p064v6.b.BEGIN_OBJECT;
        }
        if (objI1 instanceof h) {
            return p064v6.b.BEGIN_ARRAY;
        }
        if (!(objI1 instanceof o)) {
            if (objI1 instanceof l) {
                return p064v6.b.NULL;
            }
            if (objI1 == u) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        o oVar = (o) objI1;
        if (oVar.D()) {
            return p064v6.b.STRING;
        }
        if (oVar.y()) {
            return p064v6.b.BOOLEAN;
        }
        if (oVar.C()) {
            return p064v6.b.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // p064v6.a
    public boolean Z() throws IOException {
        g1(p064v6.b.BOOLEAN);
        boolean zU = ((o) j1()).u();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zU;
    }

    @Override // p064v6.a
    public void a() throws IOException {
        g1(p064v6.b.BEGIN_ARRAY);
        l1(((h) i1()).iterator());
        this.s[this.q - 1] = 0;
    }

    @Override // p064v6.a
    public double b0() throws IOException {
        p064v6.b bVarU0 = U0();
        p064v6.b bVar = p064v6.b.NUMBER;
        if (bVarU0 != bVar && bVarU0 != p064v6.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarU0 + Y());
        }
        double dV = ((o) i1()).v();
        if (!T() && (Double.isNaN(dV) || Double.isInfinite(dV))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dV);
        }
        j1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dV;
    }

    @Override // p064v6.a
    public void c() throws IOException {
        g1(p064v6.b.BEGIN_OBJECT);
        l1(((m) i1()).x().iterator());
    }

    @Override // p064v6.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.p = new Object[]{u};
        this.q = 1;
    }

    @Override // p064v6.a
    public void e1() throws IOException {
        if (U0() == p064v6.b.NAME) {
            w0();
            this.r[this.q - 2] = "null";
        } else {
            j1();
            int i = this.q;
            if (i > 0) {
                this.r[i - 1] = "null";
            }
        }
        int i2 = this.q;
        if (i2 > 0) {
            int[] iArr = this.s;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // p064v6.a
    public String getPath() {
        return P(false);
    }

    k h1() throws IOException {
        p064v6.b bVarU0 = U0();
        if (bVarU0 != p064v6.b.NAME && bVarU0 != p064v6.b.END_ARRAY && bVarU0 != p064v6.b.END_OBJECT && bVarU0 != p064v6.b.END_DOCUMENT) {
            k kVar = (k) i1();
            e1();
            return kVar;
        }
        throw new IllegalStateException("Unexpected " + bVarU0 + " when reading a JsonElement.");
    }

    @Override // p064v6.a
    public int j0() throws IOException {
        p064v6.b bVarU0 = U0();
        p064v6.b bVar = p064v6.b.NUMBER;
        if (bVarU0 != bVar && bVarU0 != p064v6.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarU0 + Y());
        }
        int iD = ((o) i1()).d();
        j1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iD;
    }

    public void k1() throws IOException {
        g1(p064v6.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) i1()).next();
        l1(entry.getValue());
        l1(new o((String) entry.getKey()));
    }

    @Override // p064v6.a
    public long q0() throws IOException {
        p064v6.b bVarU0 = U0();
        p064v6.b bVar = p064v6.b.NUMBER;
        if (bVarU0 != bVar && bVarU0 != p064v6.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarU0 + Y());
        }
        long jW = ((o) i1()).w();
        j1();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jW;
    }

    @Override // p064v6.a
    public String toString() {
        return b.class.getSimpleName() + Y();
    }

    @Override // p064v6.a
    public String w0() throws IOException {
        g1(p064v6.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) i1()).next();
        String str = (String) entry.getKey();
        this.r[this.q - 1] = str;
        l1(entry.getValue());
        return str;
    }
}
