package p229r6;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c implements Closeable, Flushable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f51033j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f51034k = new String[128];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f51035l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Writer f51036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f51037b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51038c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f51039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f51041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f51042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f51043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f51044i;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f51034k[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f51034k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f51035l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        c0(6);
        this.f51040e = ":";
        this.f51044i = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f51036a = writer;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    private void L0(String str) throws IOException {
        String str2;
        String[] strArr = this.f51042g ? f51035l : f51034k;
        this.f51036a.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        this.f51036a.write(str, i10, i11 - i10);
                    }
                    this.f51036a.write(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    this.f51036a.write(str, i10, i11 - i10);
                }
                this.f51036a.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            this.f51036a.write(str, i10, length - i10);
        }
        this.f51036a.write(34);
    }

    private static boolean S(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void U() throws IOException {
        if (this.f51039d == null) {
            return;
        }
        this.f51036a.write(10);
        int i10 = this.f51038c;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f51036a.write(this.f51039d);
        }
    }

    private c X(int i10, char c10) throws IOException {
        c();
        c0(i10);
        this.f51036a.write(c10);
        return this;
    }

    private void Y0() throws IOException {
        if (this.f51043h != null) {
            a();
            L0(this.f51043h);
            this.f51043h = null;
        }
    }

    private void a() throws IOException {
        int iB0 = b0();
        if (iB0 == 5) {
            this.f51036a.write(44);
        } else if (iB0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        U();
        m0(4);
    }

    private int b0() {
        int i10 = this.f51038c;
        if (i10 != 0) {
            return this.f51037b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void c() throws IOException {
        int iB0 = b0();
        if (iB0 == 1) {
            m0(2);
            U();
            return;
        }
        if (iB0 == 2) {
            this.f51036a.append(',');
            U();
        } else {
            if (iB0 == 4) {
                this.f51036a.append((CharSequence) this.f51040e);
                m0(5);
                return;
            }
            if (iB0 != 6) {
                if (iB0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f51041f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m0(7);
        }
    }

    private void c0(int i10) {
        int i11 = this.f51038c;
        int[] iArr = this.f51037b;
        if (i11 == iArr.length) {
            this.f51037b = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f51037b;
        int i12 = this.f51038c;
        this.f51038c = i12 + 1;
        iArr2[i12] = i10;
    }

    private c k(int i10, int i11, char c10) throws IOException {
        int iB0 = b0();
        if (iB0 != i11 && iB0 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f51043h != null) {
            throw new IllegalStateException("Dangling name: " + this.f51043h);
        }
        this.f51038c--;
        if (iB0 == i11) {
            U();
        }
        this.f51036a.write(c10);
        return this;
    }

    private void m0(int i10) {
        this.f51037b[this.f51038c - 1] = i10;
    }

    public c D() throws IOException {
        return k(1, 2, ']');
    }

    public final void G0(boolean z10) {
        this.f51041f = z10;
    }

    public c H() throws IOException {
        return k(3, 5, '}');
    }

    public final void H0(boolean z10) {
        this.f51044i = z10;
    }

    public final boolean I() {
        return this.f51044i;
    }

    public final boolean K() {
        return this.f51042g;
    }

    public c M0(long j10) throws IOException {
        Y0();
        c();
        this.f51036a.write(Long.toString(j10));
        return this;
    }

    public c N0(Boolean bool) throws IOException {
        if (bool == null) {
            return W();
        }
        Y0();
        c();
        this.f51036a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public boolean R() {
        return this.f51041f;
    }

    public c T(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f51043h != null) {
            throw new IllegalStateException();
        }
        if (this.f51038c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f51043h = str;
        return this;
    }

    public c V0(Number number) throws IOException {
        if (number == null) {
            return W();
        }
        Y0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!S(cls) && !f51033j.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f51041f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        c();
        this.f51036a.append((CharSequence) string);
        return this;
    }

    public c W() throws IOException {
        if (this.f51043h != null) {
            if (!this.f51044i) {
                this.f51043h = null;
                return this;
            }
            Y0();
        }
        c();
        this.f51036a.write("null");
        return this;
    }

    public c W0(String str) throws IOException {
        if (str == null) {
            return W();
        }
        Y0();
        c();
        L0(str);
        return this;
    }

    public c X0(boolean z10) throws IOException {
        Y0();
        c();
        this.f51036a.write(z10 ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f51036a.close();
        int i10 = this.f51038c;
        if (i10 > 1 || (i10 == 1 && this.f51037b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f51038c = 0;
    }

    public void flush() throws IOException {
        if (this.f51038c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f51036a.flush();
    }

    public c h() throws IOException {
        Y0();
        return X(1, '[');
    }

    public c i() throws IOException {
        Y0();
        return X(3, '{');
    }

    public final void t0(boolean z10) {
        this.f51042g = z10;
    }

    public final void y0(String str) {
        if (str.length() == 0) {
            this.f51039d = null;
            this.f51040e = ":";
        } else {
            this.f51039d = str;
            this.f51040e = ": ";
        }
    }
}
