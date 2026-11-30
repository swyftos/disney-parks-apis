package oe;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.BufferedSource;
import okio.e0;
import okio.f;
import okio.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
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
                    c.d0(eVar, strArr[i]);
                    eVar.readByte();
                    gVarArr[i] = eVar.l0();
                }
                return new a((String[]) strArr.clone(), e0.l(gVarArr));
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

    public static c Q(BufferedSource bufferedSource) {
        return new e(bufferedSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void d0(f fVar, String str) throws IOException {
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

    public abstract boolean D() throws IOException;

    public abstract double H() throws IOException;

    public abstract int K() throws IOException;

    public abstract String O() throws IOException;

    public abstract String P() throws IOException;

    public abstract b V() throws IOException;

    final void W(int i) {
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new oe.a("Nesting too deep at " + getPath());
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

    public abstract int Y(a aVar) throws IOException;

    public abstract void b() throws IOException;

    public abstract void b0() throws IOException;

    public abstract void c0() throws IOException;

    public final String getPath() {
        return d.a(this.a, this.b, this.c, this.d);
    }

    final oe.b j0(String str) throws oe.b {
        throw new oe.b(str + " at path " + getPath());
    }

    public abstract void n() throws IOException;

    public abstract void q() throws IOException;

    public abstract void u() throws IOException;

    public abstract boolean w() throws IOException;
}
