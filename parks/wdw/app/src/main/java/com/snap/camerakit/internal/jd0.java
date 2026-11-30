package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes31.dex */
public class jd0 implements Closeable, Flushable {
    public static final String[] i = new String[n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER];
    public static final String[] j;
    public final Writer a;
    public int[] b = new int[32];
    public int c = 0;
    public final String d;
    public boolean e;
    public boolean f;
    public String g;
    public boolean h;

    static {
        for (int i2 = 0; i2 <= 31; i2++) {
            i[i2] = String.format("\\u%04x", Integer.valueOf(i2));
        }
        String[] strArr = i;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        j = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public jd0(Writer writer) {
        b(6);
        this.d = ":";
        this.h = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.a = writer;
    }

    public void E(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.g != null) {
            throw new IllegalStateException();
        }
        if (this.c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.g = str;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void F(String str) throws IOException {
        String str2;
        String[] strArr = this.f ? j : i;
        this.a.write(34);
        int length = str.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i2 < i3) {
                        this.a.write(str, i2, i3 - i2);
                    }
                    this.a.write(str2);
                    i2 = i3 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i2 < i3) {
                    this.a.write(str, i2, i3 - i2);
                }
                this.a.write(str2);
                i2 = i3 + 1;
            }
        }
        if (i2 < length) {
            this.a.write(str, i2, length - i2);
        }
        this.a.write(34);
    }

    public void H(String str) throws IOException {
        if (str == null) {
            X();
            return;
        }
        b0();
        n();
        F(str);
    }

    public void K() throws IOException {
        b0();
        n();
        b(1);
        this.a.write(91);
    }

    public void M() throws IOException {
        b0();
        n();
        b(3);
        this.a.write(n36.PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER);
    }

    public void Q() throws IOException {
        a(1, 2, ']');
    }

    public void U() throws IOException {
        a(3, 5, '}');
    }

    public final void V() {
    }

    public jd0 X() throws IOException {
        if (this.g != null) {
            if (!this.h) {
                this.g = null;
                return this;
            }
            b0();
        }
        n();
        this.a.write("null");
        return this;
    }

    public final jd0 a(int i2, int i3, char c) throws IOException {
        int i4 = this.c;
        if (i4 == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int i5 = i4 - 1;
        int i6 = this.b[i5];
        if (i6 != i3 && i6 != i2) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.g != null) {
            throw new IllegalStateException("Dangling name: " + this.g);
        }
        this.c = i5;
        if (i6 == i3) {
            V();
        }
        this.a.write(c);
        return this;
    }

    public final void b(int i2) {
        int i3 = this.c;
        int[] iArr = this.b;
        if (i3 == iArr.length) {
            this.b = Arrays.copyOf(iArr, i3 * 2);
        }
        int[] iArr2 = this.b;
        int i4 = this.c;
        this.c = i4 + 1;
        iArr2[i4] = i2;
    }

    public final void b0() throws IOException {
        if (this.g != null) {
            int i2 = this.c;
            if (i2 == 0) {
                throw new IllegalStateException("JsonWriter is closed.");
            }
            int i3 = this.b[i2 - 1];
            if (i3 == 5) {
                this.a.write(44);
            } else if (i3 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            V();
            this.b[this.c - 1] = 4;
            F(this.g);
            this.g = null;
        }
    }

    public void c(Boolean bool) throws IOException {
        if (bool == null) {
            X();
            return;
        }
        b0();
        n();
        this.a.write(bool.booleanValue() ? "true" : "false");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
        int i2 = this.c;
        if (i2 > 1 || (i2 == 1 && this.b[i2 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.c = 0;
    }

    public void flush() throws IOException {
        if (this.c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.a.flush();
    }

    public void l(Number number) throws IOException {
        if (number == null) {
            X();
            return;
        }
        b0();
        String string = number.toString();
        if (this.e || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            n();
            this.a.append((CharSequence) string);
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
    }

    public void m(boolean z) throws IOException {
        b0();
        n();
        this.a.write(z ? "true" : "false");
    }

    public final void n() throws IOException {
        int i2 = this.c;
        if (i2 == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int[] iArr = this.b;
        int i3 = i2 - 1;
        int i4 = iArr[i3];
        if (i4 == 1) {
            iArr[i3] = 2;
            V();
            return;
        }
        if (i4 == 2) {
            this.a.append(',');
            V();
        } else {
            if (i4 == 4) {
                this.a.append((CharSequence) this.d);
                this.b[this.c - 1] = 5;
                return;
            }
            if (i4 != 6) {
                if (i4 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.e) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            iArr[i3] = 7;
        }
    }

    public void q(long j2) throws IOException {
        b0();
        n();
        this.a.write(Long.toString(j2));
    }
}
