package p064v6;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c implements Closeable, Flushable {
    private static final Pattern j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final String[] k = new String[128];
    private static final String[] l;
    private final Writer a;
    private int[] b = new int[32];
    private int c = 0;
    private String d;
    private String e;
    private boolean f;
    private boolean g;
    private String h;
    private boolean i;

    static {
        for (int i = 0; i <= 31; i++) {
            k[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        j0(6);
        this.e = ":";
        this.i = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.a = writer;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    private void L0(String str) throws IOException {
        String str2;
        String[] strArr = this.g ? l : k;
        this.a.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        this.a.write(str, i, i2 - i);
                    }
                    this.a.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    this.a.write(str, i, i2 - i);
                }
                this.a.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.a.write(str, i, length - i);
        }
        this.a.write(34);
    }

    private static boolean R(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void U() throws IOException {
        if (this.d == null) {
            return;
        }
        this.a.write(10);
        int i = this.c;
        for (int i2 = 1; i2 < i; i2++) {
            this.a.write(this.d);
        }
    }

    private void Y0() throws IOException {
        if (this.h != null) {
            a();
            L0(this.h);
            this.h = null;
        }
    }

    private c Z(int i, char c) throws IOException {
        c();
        j0(i);
        this.a.write(c);
        return this;
    }

    private void a() throws IOException {
        int iB0 = b0();
        if (iB0 == 5) {
            this.a.write(44);
        } else if (iB0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        U();
        q0(4);
    }

    private int b0() {
        int i = this.c;
        if (i != 0) {
            return this.b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void c() throws IOException {
        int iB0 = b0();
        if (iB0 == 1) {
            q0(2);
            U();
            return;
        }
        if (iB0 == 2) {
            this.a.append(',');
            U();
        } else {
            if (iB0 == 4) {
                this.a.append((CharSequence) this.e);
                q0(5);
                return;
            }
            if (iB0 != 6) {
                if (iB0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            q0(7);
        }
    }

    private void j0(int i) {
        int i2 = this.c;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            this.b = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.b;
        int i3 = this.c;
        this.c = i3 + 1;
        iArr2[i3] = i;
    }

    private c k(int i, int i2, char c) throws IOException {
        int iB0 = b0();
        if (iB0 != i2 && iB0 != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.h != null) {
            throw new IllegalStateException("Dangling name: " + this.h);
        }
        this.c--;
        if (iB0 == i2) {
            U();
        }
        this.a.write(c);
        return this;
    }

    private void q0(int i) {
        this.b[this.c - 1] = i;
    }

    public c E() throws IOException {
        return k(1, 2, ']');
    }

    public final void E0(String str) {
        if (str.length() == 0) {
            this.d = null;
            this.e = ":";
        } else {
            this.d = str;
            this.e = ": ";
        }
    }

    public final void F0(boolean z) {
        this.f = z;
    }

    public c G() throws IOException {
        return k(3, 5, '}');
    }

    public final void K0(boolean z) {
        this.i = z;
    }

    public c N0(long j2) throws IOException {
        Y0();
        c();
        this.a.write(Long.toString(j2));
        return this;
    }

    public final boolean O() {
        return this.i;
    }

    public final boolean P() {
        return this.g;
    }

    public boolean Q() {
        return this.f;
    }

    public c T(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.h != null) {
            throw new IllegalStateException();
        }
        if (this.c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.h = str;
        return this;
    }

    public c U0(Boolean bool) throws IOException {
        if (bool == null) {
            return Y();
        }
        Y0();
        c();
        this.a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c V0(Number number) throws IOException {
        if (number == null) {
            return Y();
        }
        Y0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!R(cls) && !j.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        c();
        this.a.append((CharSequence) string);
        return this;
    }

    public c W0(String str) throws IOException {
        if (str == null) {
            return Y();
        }
        Y0();
        c();
        L0(str);
        return this;
    }

    public c X0(boolean z) throws IOException {
        Y0();
        c();
        this.a.write(z ? "true" : "false");
        return this;
    }

    public c Y() throws IOException {
        if (this.h != null) {
            if (!this.i) {
                this.h = null;
                return this;
            }
            Y0();
        }
        c();
        this.a.write("null");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
        int i = this.c;
        if (i > 1 || (i == 1 && this.b[i - 1] != 7)) {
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

    public c h() throws IOException {
        Y0();
        return Z(1, '[');
    }

    public c i() throws IOException {
        Y0();
        return Z(3, '{');
    }

    public final void w0(boolean z) {
        this.g = z;
    }
}
