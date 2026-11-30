package bo.app;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class z0 {
    final String a;
    final long[] b;
    boolean c;
    m0.c d;
    long e;
    private final int f;
    private final File g;

    z0(String str, int i, File file) {
        this.a = str;
        this.f = i;
        this.g = file;
        this.b = new long[i];
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.b) {
            sb.append(SafeJsonPrimitive.NULL_CHAR);
            sb.append(j);
        }
        return sb.toString();
    }

    void b(String[] strArr) throws IOException {
        if (strArr.length != this.f) {
            throw a(strArr);
        }
        for (int i = 0; i < strArr.length; i++) {
            try {
                this.b[i] = Long.parseLong(strArr[i]);
            } catch (NumberFormatException unused) {
                throw a(strArr);
            }
        }
    }

    IOException a(String[] strArr) throws IOException {
        throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
    }

    public File a(int i) {
        return new File(this.g, this.a + "." + i);
    }

    public File b(int i) {
        return new File(this.g, this.a + "." + i + ".tmp");
    }
}
