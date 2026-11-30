package com.squareup.moshi;

import com.snap.camerakit.internal.n36;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class p extends s {
    private static final String[] m = new String[n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER];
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

    p(okio.f fVar) {
        if (fVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.j = fVar;
        c0(6);
    }

    private void A0() throws IOException {
        int iY = Y();
        if (iY == 5) {
            this.j.writeByte(44);
        } else if (iY != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        N0();
        d0(4);
    }

    private void J0() throws IOException {
        int iY = Y();
        int i = 2;
        if (iY == 1) {
            N0();
        } else if (iY == 2) {
            this.j.writeByte(44);
            N0();
        } else if (iY == 4) {
            this.j.e1(this.k);
            i = 5;
        } else {
            if (iY == 9) {
                throw new IllegalStateException("Sink from valueSink() was not closed");
            }
            i = 7;
            if (iY != 6) {
                if (iY != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
        }
        d0(i);
    }

    private s K0(int i, int i2, char c) throws IOException {
        int iY = Y();
        if (iY != i2 && iY != i) {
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
        if (iY == i2) {
            N0();
        }
        this.j.writeByte(c);
        return this;
    }

    private void N0() throws IOException {
        if (this.e == null) {
            return;
        }
        this.j.writeByte(10);
        int i = this.a;
        for (int i2 = 1; i2 < i; i2++) {
            this.j.e1(this.e);
        }
    }

    private s P0(int i, int i2, char c) throws IOException {
        int i3 = this.a;
        int i4 = this.i;
        if (i3 == i4) {
            int[] iArr = this.b;
            if (iArr[i3 - 1] == i || iArr[i3 - 1] == i2) {
                this.i = ~i4;
                return this;
            }
        }
        J0();
        u();
        c0(i);
        this.d[this.a - 1] = 0;
        this.j.writeByte(c);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    static void S0(okio.f fVar, String str) throws IOException {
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
                        fVar.C(str, i, i2);
                    }
                    fVar.e1(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    fVar.C(str, i, i2);
                }
                fVar.e1(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            fVar.C(str, i, length);
        }
        fVar.writeByte(34);
    }

    private void V0() throws IOException {
        if (this.l != null) {
            A0();
            S0(this.j, this.l);
            this.l = null;
        }
    }

    @Override // com.squareup.moshi.s
    public s H() throws IOException {
        this.h = false;
        return K0(3, 5, '}');
    }

    @Override // com.squareup.moshi.s
    public s Q(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int iY = Y();
        if ((iY != 3 && iY != 5) || this.l != null || this.h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.l = str;
        this.c[this.a - 1] = str;
        return this;
    }

    @Override // com.squareup.moshi.s
    public s V() throws IOException {
        if (this.h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + getPath());
        }
        if (this.l != null) {
            if (!this.g) {
                this.l = null;
                return this;
            }
            V0();
        }
        J0();
        this.j.e1("null");
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // com.squareup.moshi.s
    public s b() throws IOException {
        if (!this.h) {
            V0();
            return P0(1, 2, '[');
        }
        throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + getPath());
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

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.j.flush();
    }

    @Override // com.squareup.moshi.s
    public void j0(String str) {
        super.j0(str);
        this.k = !str.isEmpty() ? ": " : ":";
    }

    @Override // com.squareup.moshi.s
    public s o0(double d) throws IOException {
        if (!this.f && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
        if (this.h) {
            this.h = false;
            return Q(Double.toString(d));
        }
        V0();
        J0();
        this.j.e1(Double.toString(d));
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // com.squareup.moshi.s
    public s p0(long j) throws IOException {
        if (this.h) {
            this.h = false;
            return Q(Long.toString(j));
        }
        V0();
        J0();
        this.j.e1(Long.toString(j));
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // com.squareup.moshi.s
    public s q() throws IOException {
        if (!this.h) {
            V0();
            return P0(3, 5, '{');
        }
        throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + getPath());
    }

    @Override // com.squareup.moshi.s
    public s r0(Number number) throws IOException {
        if (number == null) {
            return V();
        }
        String string = number.toString();
        if (!this.f && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        if (this.h) {
            this.h = false;
            return Q(string);
        }
        V0();
        J0();
        this.j.e1(string);
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // com.squareup.moshi.s
    public s v0(String str) throws IOException {
        if (str == null) {
            return V();
        }
        if (this.h) {
            this.h = false;
            return Q(str);
        }
        V0();
        J0();
        S0(this.j, str);
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // com.squareup.moshi.s
    public s w() throws IOException {
        return K0(1, 2, ']');
    }

    @Override // com.squareup.moshi.s
    public s z0(boolean z) throws IOException {
        if (this.h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + getPath());
        }
        V0();
        J0();
        this.j.e1(z ? "true" : "false");
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }
}
