package p316y2;

import Eb.C0797d;
import Eb.e;
import Eb.f;
import Eb.g;
import Eb.q;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class c implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f60882g = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f60883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f60884b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f60885c = new String[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f60886d = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f60887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f60888f;

    /* JADX INFO: compiled from: JsonReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f60889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final q f60890b;

        private a(String[] strArr, q qVar) {
            this.f60889a = strArr;
            this.f60890b = qVar;
        }

        public static a a(String... strArr) {
            try {
                g[] gVarArr = new g[strArr.length];
                C0797d c0797d = new C0797d();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    c.m0(c0797d, strArr[i10]);
                    c0797d.readByte();
                    gVarArr[i10] = c0797d.J0();
                }
                return new a((String[]) strArr.clone(), q.t(gVarArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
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
        for (int i10 = 0; i10 <= 31; i10++) {
            f60882g[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f60882g;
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
    public static void m0(e eVar, String str) throws IOException {
        String str2;
        String[] strArr = f60882g;
        eVar.v0(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        eVar.P(str, i10, i11);
                    }
                    eVar.M(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    eVar.P(str, i10, i11);
                }
                eVar.M(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            eVar.P(str, i10, length);
        }
        eVar.v0(34);
    }

    public abstract boolean D() throws IOException;

    public abstract boolean H() throws IOException;

    public abstract double I() throws IOException;

    public abstract int K() throws IOException;

    public abstract String R() throws IOException;

    public abstract String S() throws IOException;

    public abstract b U() throws IOException;

    final void W(int i10) {
        int i11 = this.f60883a;
        int[] iArr = this.f60884b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new p316y2.a("Nesting too deep at " + getPath());
            }
            this.f60884b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f60885c;
            this.f60885c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f60886d;
            this.f60886d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f60884b;
        int i12 = this.f60883a;
        this.f60883a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int X(a aVar) throws IOException;

    public abstract void b0() throws IOException;

    public abstract void c() throws IOException;

    public abstract void c0() throws IOException;

    public final String getPath() {
        return d.a(this.f60883a, this.f60884b, this.f60885c, this.f60886d);
    }

    public abstract void h() throws IOException;

    public abstract void i() throws IOException;

    public abstract void k() throws IOException;

    final p316y2.b t0(String str) throws p316y2.b {
        throw new p316y2.b(str + " at path " + getPath());
    }
}
