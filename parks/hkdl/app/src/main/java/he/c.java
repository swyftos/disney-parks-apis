package he;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.BufferedSource;
import okio.e0;
import okio.f;
import okio.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public abstract class c implements Closeable {
    private static final String[] g = new String[128];
    int a;
    int[] b = new int[32];
    String[] c = new String[32];
    int[] d = new int[32];
    boolean e;
    boolean f;

    public static final class a {
        final String[] a;
        final e0 b;

        private a(String[] strArr, e0 e0Var) {
            this.a = strArr;
            this.b = e0Var;
        }

        public static a a(String... strArr) {
            try {
                g[] gVarArr = new g[strArr.length];
                okio.e eVar = new okio.e();
                for (int i = 0; i < strArr.length; i++) {
                    c.W(eVar, strArr[i]);
                    eVar.readByte();
                    gVarArr[i] = eVar.g0();
                }
                return new a((String[]) strArr.clone(), e0.m(gVarArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i = 0; i <= 31; i++) {
            g[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    c() {
    }

    public static c F(BufferedSource bufferedSource) {
        return new e(bufferedSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void W(f fVar, String str) throws IOException {
        String str2;
        String[] strArr = g;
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

    public abstract String A() throws IOException;

    public abstract String B() throws IOException;

    public abstract b M() throws IOException;

    final void O(int i) {
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new he.a("Nesting too deep at " + getPath());
            }
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.b;
        int i3 = this.a;
        this.a = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int S(a aVar) throws IOException;

    public abstract void T() throws IOException;

    public abstract void V() throws IOException;

    final he.b X(String str) throws he.b {
        throw new he.b(str + " at path " + getPath());
    }

    public abstract void b() throws IOException;

    public abstract void f() throws IOException;

    public final String getPath() {
        return d.a(this.a, this.b, this.c, this.d);
    }

    public abstract void i() throws IOException;

    public abstract void k() throws IOException;

    public abstract boolean l() throws IOException;

    public abstract boolean q() throws IOException;

    public abstract double s() throws IOException;

    public abstract int y() throws IOException;
}
