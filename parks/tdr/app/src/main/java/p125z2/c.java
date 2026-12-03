package p125z2;

import Eb.d;
import Eb.e;
import Eb.f;
import Eb.g;
import Eb.q;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class c implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f21863g = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f21864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f21865b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f21866c = new String[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f21867d = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f21868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f21869f;

    /* JADX INFO: compiled from: JsonReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f21870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final q f21871b;

        private a(String[] strArr, q qVar) {
            this.f21870a = strArr;
            this.f21871b = qVar;
        }

        public static a a(String... strArr) {
            try {
                g[] gVarArr = new g[strArr.length];
                d dVar = new d();
                for (int i5 = 0; i5 < strArr.length; i5++) {
                    c.q0(dVar, strArr[i5]);
                    dVar.readByte();
                    gVarArr[i5] = dVar.H0();
                }
                return new a((String[]) strArr.clone(), q.t(gVarArr));
            } catch (IOException e5) {
                throw new AssertionError(e5);
            }
        }
    }

    /* JADX INFO: compiled from: JsonReader.java */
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
        for (int i5 = 0; i5 <= 31; i5++) {
            f21863g[i5] = String.format("\\u%04x", Integer.valueOf(i5));
        }
        String[] strArr = f21863g;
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

    public static c T(f fVar) {
        return new e(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void q0(e eVar, String str) throws IOException {
        String str2;
        String[] strArr = f21863g;
        eVar.s0(34);
        int length = str.length();
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i5 < i6) {
                        eVar.M(str, i5, i6);
                    }
                    eVar.I(str2);
                    i5 = i6 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i5 < i6) {
                    eVar.M(str, i5, i6);
                }
                eVar.I(str2);
                i5 = i6 + 1;
            }
        }
        if (i5 < length) {
            eVar.M(str, i5, length);
        }
        eVar.s0(34);
    }

    public abstract boolean E() throws IOException;

    public abstract boolean G() throws IOException;

    public abstract double O() throws IOException;

    public abstract int P() throws IOException;

    public abstract String Q() throws IOException;

    public abstract String R() throws IOException;

    public abstract b U() throws IOException;

    final void Y(int i5) {
        int i6 = this.f21864a;
        int[] iArr = this.f21865b;
        if (i6 == iArr.length) {
            if (i6 == 256) {
                throw new p125z2.a("Nesting too deep at " + getPath());
            }
            this.f21865b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f21866c;
            this.f21866c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f21867d;
            this.f21867d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f21865b;
        int i7 = this.f21864a;
        this.f21864a = i7 + 1;
        iArr3[i7] = i5;
    }

    public abstract int Z(a aVar) throws IOException;

    public abstract void b0() throws IOException;

    public abstract void c() throws IOException;

    public final String getPath() {
        return d.a(this.f21864a, this.f21865b, this.f21866c, this.f21867d);
    }

    public abstract void h() throws IOException;

    public abstract void i() throws IOException;

    public abstract void j0() throws IOException;

    public abstract void k() throws IOException;

    final p125z2.b w0(String str) throws p125z2.b {
        throw new p125z2.b(str + " at path " + getPath());
    }
}
