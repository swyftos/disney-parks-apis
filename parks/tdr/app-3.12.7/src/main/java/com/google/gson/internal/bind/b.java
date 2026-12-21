package com.google.gson.internal.bind;

import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p165m6.h;
import p165m6.k;
import p165m6.l;
import p165m6.m;
import p165m6.o;

/* JADX INFO: compiled from: JsonTreeReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b extends p229r6.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Reader f32258t = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Object f32259u = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object[] f32260p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f32261q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String[] f32262r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f32263s;

    /* JADX INFO: compiled from: JsonTreeReader.java */
    class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i10, int i11) throws IOException {
            throw new AssertionError();
        }
    }

    private String K(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f32261q;
            if (i10 >= i11) {
                return sb2.toString();
            }
            Object[] objArr = this.f32260p;
            Object obj = objArr[i10];
            if (obj instanceof h) {
                i10++;
                if (i10 < i11 && (objArr[i10] instanceof Iterator)) {
                    int i12 = this.f32263s[i10];
                    if (z10 && i12 > 0 && (i10 == i11 - 1 || i10 == i11 - 2)) {
                        i12--;
                    }
                    sb2.append('[');
                    sb2.append(i12);
                    sb2.append(']');
                }
            } else if ((obj instanceof m) && (i10 = i10 + 1) < i11 && (objArr[i10] instanceof Iterator)) {
                sb2.append('.');
                String str = this.f32262r[i10];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i10++;
        }
    }

    private String W() {
        return " at path " + getPath();
    }

    private void g1(p229r6.b bVar) throws IOException {
        if (N0() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + N0() + W());
    }

    private Object i1() {
        return this.f32260p[this.f32261q - 1];
    }

    private Object j1() {
        Object[] objArr = this.f32260p;
        int i10 = this.f32261q - 1;
        this.f32261q = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    private void l1(Object obj) {
        int i10 = this.f32261q;
        Object[] objArr = this.f32260p;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            this.f32260p = Arrays.copyOf(objArr, i11);
            this.f32263s = Arrays.copyOf(this.f32263s, i11);
            this.f32262r = (String[]) Arrays.copyOf(this.f32262r, i11);
        }
        Object[] objArr2 = this.f32260p;
        int i12 = this.f32261q;
        this.f32261q = i12 + 1;
        objArr2[i12] = obj;
    }

    @Override // p229r6.a
    public void D() throws IOException {
        g1(p229r6.b.END_ARRAY);
        j1();
        j1();
        int i10 = this.f32261q;
        if (i10 > 0) {
            int[] iArr = this.f32263s;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // p229r6.a
    public void G0() throws IOException {
        g1(p229r6.b.NULL);
        j1();
        int i10 = this.f32261q;
        if (i10 > 0) {
            int[] iArr = this.f32263s;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // p229r6.a
    public void H() throws IOException {
        g1(p229r6.b.END_OBJECT);
        j1();
        j1();
        int i10 = this.f32261q;
        if (i10 > 0) {
            int[] iArr = this.f32263s;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // p229r6.a
    public String L0() throws IOException {
        p229r6.b bVarN0 = N0();
        p229r6.b bVar = p229r6.b.STRING;
        if (bVarN0 == bVar || bVarN0 == p229r6.b.NUMBER) {
            String strJ = ((o) j1()).j();
            int i10 = this.f32261q;
            if (i10 > 0) {
                int[] iArr = this.f32263s;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
            return strJ;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + bVarN0 + W());
    }

    @Override // p229r6.a
    public p229r6.b N0() throws IOException {
        if (this.f32261q == 0) {
            return p229r6.b.END_DOCUMENT;
        }
        Object objI1 = i1();
        if (objI1 instanceof Iterator) {
            boolean z10 = this.f32260p[this.f32261q - 2] instanceof m;
            Iterator it = (Iterator) objI1;
            if (!it.hasNext()) {
                return z10 ? p229r6.b.END_OBJECT : p229r6.b.END_ARRAY;
            }
            if (z10) {
                return p229r6.b.NAME;
            }
            l1(it.next());
            return N0();
        }
        if (objI1 instanceof m) {
            return p229r6.b.BEGIN_OBJECT;
        }
        if (objI1 instanceof h) {
            return p229r6.b.BEGIN_ARRAY;
        }
        if (!(objI1 instanceof o)) {
            if (objI1 instanceof l) {
                return p229r6.b.NULL;
            }
            if (objI1 == f32259u) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        o oVar = (o) objI1;
        if (oVar.D()) {
            return p229r6.b.STRING;
        }
        if (oVar.y()) {
            return p229r6.b.BOOLEAN;
        }
        if (oVar.C()) {
            return p229r6.b.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // p229r6.a
    public String R() {
        return K(true);
    }

    @Override // p229r6.a
    public boolean S() throws IOException {
        p229r6.b bVarN0 = N0();
        return (bVarN0 == p229r6.b.END_OBJECT || bVarN0 == p229r6.b.END_ARRAY || bVarN0 == p229r6.b.END_DOCUMENT) ? false : true;
    }

    @Override // p229r6.a
    public boolean X() throws IOException {
        g1(p229r6.b.BOOLEAN);
        boolean zU = ((o) j1()).u();
        int i10 = this.f32261q;
        if (i10 > 0) {
            int[] iArr = this.f32263s;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return zU;
    }

    @Override // p229r6.a
    public void a() throws IOException {
        g1(p229r6.b.BEGIN_ARRAY);
        l1(((h) i1()).iterator());
        this.f32263s[this.f32261q - 1] = 0;
    }

    @Override // p229r6.a
    public double b0() throws IOException {
        p229r6.b bVarN0 = N0();
        p229r6.b bVar = p229r6.b.NUMBER;
        if (bVarN0 != bVar && bVarN0 != p229r6.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarN0 + W());
        }
        double dV = ((o) i1()).v();
        if (!T() && (Double.isNaN(dV) || Double.isInfinite(dV))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dV);
        }
        j1();
        int i10 = this.f32261q;
        if (i10 > 0) {
            int[] iArr = this.f32263s;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return dV;
    }

    @Override // p229r6.a
    public void c() throws IOException {
        g1(p229r6.b.BEGIN_OBJECT);
        l1(((m) i1()).x().iterator());
    }

    @Override // p229r6.a
    public int c0() throws IOException {
        p229r6.b bVarN0 = N0();
        p229r6.b bVar = p229r6.b.NUMBER;
        if (bVarN0 != bVar && bVarN0 != p229r6.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarN0 + W());
        }
        int iD = ((o) i1()).d();
        j1();
        int i10 = this.f32261q;
        if (i10 > 0) {
            int[] iArr = this.f32263s;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return iD;
    }

    @Override // p229r6.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f32260p = new Object[]{f32259u};
        this.f32261q = 1;
    }

    @Override // p229r6.a
    public void e1() throws IOException {
        if (N0() == p229r6.b.NAME) {
            t0();
            this.f32262r[this.f32261q - 2] = "null";
        } else {
            j1();
            int i10 = this.f32261q;
            if (i10 > 0) {
                this.f32262r[i10 - 1] = "null";
            }
        }
        int i11 = this.f32261q;
        if (i11 > 0) {
            int[] iArr = this.f32263s;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // p229r6.a
    public String getPath() {
        return K(false);
    }

    k h1() throws IOException {
        p229r6.b bVarN0 = N0();
        if (bVarN0 != p229r6.b.NAME && bVarN0 != p229r6.b.END_ARRAY && bVarN0 != p229r6.b.END_OBJECT && bVarN0 != p229r6.b.END_DOCUMENT) {
            k kVar = (k) i1();
            e1();
            return kVar;
        }
        throw new IllegalStateException("Unexpected " + bVarN0 + " when reading a JsonElement.");
    }

    public void k1() throws IOException {
        g1(p229r6.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) i1()).next();
        l1(entry.getValue());
        l1(new o((String) entry.getKey()));
    }

    @Override // p229r6.a
    public long m0() throws IOException {
        p229r6.b bVarN0 = N0();
        p229r6.b bVar = p229r6.b.NUMBER;
        if (bVarN0 != bVar && bVarN0 != p229r6.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarN0 + W());
        }
        long jW = ((o) i1()).w();
        j1();
        int i10 = this.f32261q;
        if (i10 > 0) {
            int[] iArr = this.f32263s;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return jW;
    }

    @Override // p229r6.a
    public String t0() throws IOException {
        g1(p229r6.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) i1()).next();
        String str = (String) entry.getKey();
        this.f32262r[this.f32261q - 1] = str;
        l1(entry.getValue());
        return str;
    }

    @Override // p229r6.a
    public String toString() {
        return b.class.getSimpleName() + W();
    }
}
