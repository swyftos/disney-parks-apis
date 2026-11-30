package ii0;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Closeable, Flushable {
    private static final String[] j = new String[128];
    private static final String[] k;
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
            j[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = j;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        k = strArr2;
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

    private c F(int i, int i2, char c) throws IOException {
        int iI0 = i0();
        if (iI0 != i2 && iI0 != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.h != null) {
            throw new IllegalStateException("Dangling name: " + this.h);
        }
        this.c--;
        if (iI0 == i2) {
            X();
        }
        this.a.write(c);
        return this;
    }

    private void S0() throws IOException {
        if (this.h != null) {
            b();
            y0(this.h);
            this.h = null;
        }
    }

    private void X() throws IOException {
        if (this.d == null) {
            return;
        }
        this.a.write(10);
        int i = this.c;
        for (int i2 = 1; i2 < i; i2++) {
            this.a.write(this.d);
        }
    }

    private void b() throws IOException {
        int iI0 = i0();
        if (iI0 == 5) {
            this.a.write(44);
        } else if (iI0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        X();
        m0(4);
    }

    private c d0(int i, char c) throws IOException {
        n();
        j0(i);
        this.a.write(c);
        return this;
    }

    private int i0() {
        int i = this.c;
        if (i != 0) {
            return this.b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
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

    private void m0(int i) {
        this.b[this.c - 1] = i;
    }

    private void n() throws IOException {
        int iI0 = i0();
        if (iI0 == 1) {
            m0(2);
            X();
            return;
        }
        if (iI0 == 2) {
            this.a.append(',');
            X();
        } else {
            if (iI0 == 4) {
                this.a.append((CharSequence) this.e);
                m0(5);
                return;
            }
            if (iI0 != 6) {
                if (iI0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m0(7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    private void y0(String str) throws IOException {
        String str2;
        String[] strArr = this.g ? k : j;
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

    public c E() throws IOException {
        S0();
        return d0(3, '{');
    }

    public c H() throws IOException {
        return F(1, 2, ']');
    }

    public c H0(Boolean bool) throws IOException {
        if (bool == null) {
            return b0();
        }
        S0();
        n();
        this.a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c I0(Number number) throws IOException {
        if (number == null) {
            return b0();
        }
        S0();
        String string = number.toString();
        if (this.f || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            n();
            this.a.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public c K() throws IOException {
        return F(3, 5, '}');
    }

    public c L0(String str) throws IOException {
        if (str == null) {
            return b0();
        }
        S0();
        n();
        y0(str);
        return this;
    }

    public final boolean M() {
        return this.i;
    }

    public c N0(boolean z) throws IOException {
        S0();
        n();
        this.a.write(z ? "true" : "false");
        return this;
    }

    public final boolean Q() {
        return this.g;
    }

    public boolean U() {
        return this.f;
    }

    public c V(String str) throws IOException {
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

    public c b0() throws IOException {
        if (this.h != null) {
            if (!this.i) {
                this.h = null;
                return this;
            }
            S0();
        }
        n();
        this.a.write(SafeJsonPrimitive.NULL_STRING);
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

    public final void n0(boolean z) {
        this.g = z;
    }

    public final void o0(String str) {
        if (str.length() == 0) {
            this.d = null;
            this.e = ":";
        } else {
            this.d = str;
            this.e = ComposeSessionReplayConstants.Formats.COLON_SPACE;
        }
    }

    public c q() throws IOException {
        S0();
        return d0(1, '[');
    }

    public final void q0(boolean z) {
        this.f = z;
    }

    public final void u0(boolean z) {
        this.i = z;
    }

    public c z0(long j2) throws IOException {
        S0();
        n();
        this.a.write(Long.toString(j2));
        return this;
    }
}
