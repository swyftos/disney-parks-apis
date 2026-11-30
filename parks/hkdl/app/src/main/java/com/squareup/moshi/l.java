package com.squareup.moshi;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class l extends o {
    private static final String[] m = new String[128];
    private final okio.f j;
    private String k = ":";
    private String l;

    static {
        for (int i = 0; i <= 31; i++) {
            m[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    l(okio.f fVar) {
        if (fVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.j = fVar;
        T(6);
    }

    private void m0() throws IOException {
        int iO = O();
        if (iO == 5) {
            this.j.writeByte(44);
        } else if (iO != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        q0();
        V(4);
    }

    private void n0() throws IOException {
        int iO = O();
        int i = 2;
        if (iO == 1) {
            q0();
        } else if (iO == 2) {
            this.j.writeByte(44);
            q0();
        } else if (iO == 4) {
            this.j.b1(this.k);
            i = 5;
        } else {
            if (iO == 9) {
                throw new IllegalStateException("Sink from valueSink() was not closed");
            }
            i = 7;
            if (iO != 6) {
                if (iO != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
        }
        V(i);
    }

    private o o0(int i, int i2, char c) throws IOException {
        int iO = O();
        if (iO != i2 && iO != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.l != null) {
            throw new IllegalStateException("Dangling name: " + this.l);
        }
        int i3 = this.a;
        int i4 = this.i;
        if (i3 == (~i4)) {
            this.i = ~i4;
            return this;
        }
        int i5 = i3 - 1;
        this.a = i5;
        this.c[i5] = null;
        int[] iArr = this.d;
        int i6 = i3 - 2;
        iArr[i6] = iArr[i6] + 1;
        if (iO == i2) {
            q0();
        }
        this.j.writeByte(c);
        return this;
    }

    private void q0() throws IOException {
        if (this.e == null) {
            return;
        }
        this.j.writeByte(10);
        int i = this.a;
        for (int i2 = 1; i2 < i; i2++) {
            this.j.b1(this.e);
        }
    }

    private o t0(int i, int i2, char c) throws IOException {
        int i3 = this.a;
        int i4 = this.i;
        if (i3 == i4) {
            int[] iArr = this.b;
            if (iArr[i3 - 1] == i || iArr[i3 - 1] == i2) {
                this.i = ~i4;
                return this;
            }
        }
        n0();
        i();
        T(i);
        this.d[this.a - 1] = 0;
        this.j.writeByte(c);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    static void w0(okio.f fVar, String str) throws IOException {
        String str2;
        String[] strArr = m;
        fVar.writeByte(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        fVar.z(str, i, i2);
                    }
                    fVar.b1(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    fVar.z(str, i, i2);
                }
                fVar.b1(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            fVar.z(str, i, length);
        }
        fVar.writeByte(34);
    }

    private void y0() throws IOException {
        if (this.l != null) {
            m0();
            w0(this.j, this.l);
            this.l = null;
        }
    }

    @Override // com.squareup.moshi.o
    public o B(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int iO = O();
        if ((iO != 3 && iO != 5) || this.l != null || this.h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.l = str;
        this.c[this.a - 1] = str;
        return this;
    }

    @Override // com.squareup.moshi.o
    public o F() throws IOException {
        if (this.h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + getPath());
        }
        if (this.l != null) {
            if (!this.g) {
                this.l = null;
                return this;
            }
            y0();
        }
        n0();
        this.j.b1("null");
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // com.squareup.moshi.o
    public void W(String str) {
        super.W(str);
        this.k = !str.isEmpty() ? ": " : ":";
    }

    @Override // com.squareup.moshi.o
    public o a() throws IOException {
        if (!this.h) {
            y0();
            return t0(1, 2, '[');
        }
        throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + getPath());
    }

    @Override // com.squareup.moshi.o
    public o a0(double d) throws IOException {
        if (!this.f && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
        if (this.h) {
            this.h = false;
            return B(Double.toString(d));
        }
        y0();
        n0();
        this.j.b1(Double.toString(d));
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j.close();
        int i = this.a;
        if (i > 1 || (i == 1 && this.b[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.a = 0;
    }

    @Override // com.squareup.moshi.o
    public o f() throws IOException {
        if (!this.h) {
            y0();
            return t0(3, 5, '{');
        }
        throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + getPath());
    }

    @Override // com.squareup.moshi.o
    public o f0(long j) throws IOException {
        if (this.h) {
            this.h = false;
            return B(Long.toString(j));
        }
        y0();
        n0();
        this.j.b1(Long.toString(j));
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.j.flush();
    }

    @Override // com.squareup.moshi.o
    public o i0(Number number) throws IOException {
        if (number == null) {
            return F();
        }
        String string = number.toString();
        if (!this.f && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        if (this.h) {
            this.h = false;
            return B(string);
        }
        y0();
        n0();
        this.j.b1(string);
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // com.squareup.moshi.o
    public o j0(String str) throws IOException {
        if (str == null) {
            return F();
        }
        if (this.h) {
            this.h = false;
            return B(str);
        }
        y0();
        n0();
        w0(this.j, str);
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // com.squareup.moshi.o
    public o k() throws IOException {
        return o0(1, 2, ']');
    }

    @Override // com.squareup.moshi.o
    public o l0(boolean z) throws IOException {
        if (this.h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + getPath());
        }
        y0();
        n0();
        this.j.b1(z ? "true" : "false");
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // com.squareup.moshi.o
    public o q() throws IOException {
        this.h = false;
        return o0(3, 5, '}');
    }
}
