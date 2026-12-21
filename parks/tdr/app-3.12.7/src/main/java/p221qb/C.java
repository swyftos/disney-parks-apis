package p221qb;

import Eb.A;
import Eb.g;
import Eb.n;
import Ua.C1878d;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p234rb.d;
import p314y0.e;

/* JADX INFO: compiled from: RequestBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0015"}, d2 = {"Lqb/C;", "", "<init>", "()V", "Lqb/x;", "contentType", "()Lqb/x;", "", "contentLength", "()J", "LEb/e;", "sink", "Lza/G;", "writeTo", "(LEb/e;)V", "", "isDuplex", "()Z", "isOneShot", "Companion", "a", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public abstract class C {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: qb.C$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RequestBody.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u0007*\u00020\u00132\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lqb/C$a;", "", "<init>", "()V", "", "Lqb/x;", "contentType", "Lqb/C;", "c", "(Ljava/lang/String;Lqb/x;)Lqb/C;", "LEb/g;", "a", "(LEb/g;Lqb/x;)Lqb/C;", "", "", "offset", "byteCount", "m", "([BLqb/x;II)Lqb/C;", "Ljava/io/File;", "b", "(Ljava/io/File;Lqb/x;)Lqb/C;", "content", "f", "(Lqb/x;Ljava/lang/String;)Lqb/C;", "d", "(Lqb/x;LEb/g;)Lqb/C;", "i", "(Lqb/x;[BII)Lqb/C;", "file", "e", "(Lqb/x;Ljava/io/File;)Lqb/C;", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: qb.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"qb/C$a$a", "Lqb/C;", "Lqb/x;", "contentType", "()Lqb/x;", "", "contentLength", "()J", "LEb/e;", "sink", "Lza/G;", "writeTo", "(LEb/e;)V", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class C0473a extends C {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f50504a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ File f50505b;

            C0473a(x xVar, File file) {
                this.f50504a = xVar;
                this.f50505b = file;
            }

            @Override // p221qb.C
            public long contentLength() {
                return this.f50505b.length();
            }

            @Override // p221qb.C
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public x getF50508a() {
                return this.f50504a;
            }

            @Override // p221qb.C
            public void writeTo(Eb.e sink) throws IOException {
                C4448t.f(sink, "sink");
                A aE = n.e(this.f50505b);
                try {
                    sink.k0(aE);
                    Ia.b.a(aE, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Ia.b.a(aE, th);
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: qb.C$a$b */
        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"qb/C$a$b", "Lqb/C;", "Lqb/x;", "contentType", "()Lqb/x;", "", "contentLength", "()J", "LEb/e;", "sink", "Lza/G;", "writeTo", "(LEb/e;)V", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class b extends C {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f50506a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f50507b;

            b(x xVar, g gVar) {
                this.f50506a = xVar;
                this.f50507b = gVar;
            }

            @Override // p221qb.C
            public long contentLength() {
                return this.f50507b.x();
            }

            @Override // p221qb.C
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public x getF50508a() {
                return this.f50506a;
            }

            @Override // p221qb.C
            public void writeTo(Eb.e sink) throws IOException {
                C4448t.f(sink, "sink");
                sink.z(this.f50507b);
            }
        }

        /* JADX INFO: renamed from: qb.C$a$c */
        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"qb/C$a$c", "Lqb/C;", "Lqb/x;", "contentType", "()Lqb/x;", "", "contentLength", "()J", "LEb/e;", "sink", "Lza/G;", "writeTo", "(LEb/e;)V", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class c extends C {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f50508a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f50509b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ byte[] f50510c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f50511d;

            c(x xVar, int i10, byte[] bArr, int i11) {
                this.f50508a = xVar;
                this.f50509b = i10;
                this.f50510c = bArr;
                this.f50511d = i11;
            }

            @Override // p221qb.C
            public long contentLength() {
                return this.f50509b;
            }

            @Override // p221qb.C
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public x getF50508a() {
                return this.f50508a;
            }

            @Override // p221qb.C
            public void writeTo(Eb.e sink) throws IOException {
                C4448t.f(sink, "sink");
                sink.F0(this.f50510c, this.f50511d, this.f50509b);
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ C n(Companion companion, x xVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i10 = 0;
            }
            if ((i12 & 8) != 0) {
                i11 = bArr.length;
            }
            return companion.i(xVar, bArr, i10, i11);
        }

        public static /* synthetic */ C o(Companion companion, byte[] bArr, x xVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                xVar = null;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            return companion.m(bArr, xVar, i10, i11);
        }

        public final C a(g gVar, x xVar) {
            C4448t.f(gVar, "<this>");
            return new b(xVar, gVar);
        }

        public final C b(File file, x xVar) {
            C4448t.f(file, "<this>");
            return new C0473a(xVar, file);
        }

        public final C c(String str, x xVar) {
            C4448t.f(str, "<this>");
            Charset charset = C1878d.UTF_8;
            if (xVar != null) {
                Charset charsetD = x.d(xVar, null, 1, null);
                if (charsetD == null) {
                    xVar = x.INSTANCE.b(xVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            byte[] bytes = str.getBytes(charset);
            C4448t.e(bytes, "this as java.lang.String).getBytes(charset)");
            return m(bytes, xVar, 0, bytes.length);
        }

        public final C d(x contentType, g content) {
            C4448t.f(content, "content");
            return a(content, contentType);
        }

        public final C e(x contentType, File file) {
            C4448t.f(file, "file");
            return b(file, contentType);
        }

        public final C f(x contentType, String content) {
            C4448t.f(content, "content");
            return c(content, contentType);
        }

        public final C g(x xVar, byte[] content) {
            C4448t.f(content, "content");
            return n(this, xVar, content, 0, 0, 12, null);
        }

        public final C h(x xVar, byte[] content, int i10) {
            C4448t.f(content, "content");
            return n(this, xVar, content, i10, 0, 8, null);
        }

        public final C i(x contentType, byte[] content, int offset, int byteCount) {
            C4448t.f(content, "content");
            return m(content, contentType, offset, byteCount);
        }

        public final C j(byte[] bArr) {
            C4448t.f(bArr, "<this>");
            return o(this, bArr, null, 0, 0, 7, null);
        }

        public final C k(byte[] bArr, x xVar) {
            C4448t.f(bArr, "<this>");
            return o(this, bArr, xVar, 0, 0, 6, null);
        }

        public final C l(byte[] bArr, x xVar, int i10) {
            C4448t.f(bArr, "<this>");
            return o(this, bArr, xVar, i10, 0, 4, null);
        }

        public final C m(byte[] bArr, x xVar, int i10, int i11) {
            C4448t.f(bArr, "<this>");
            d.l(bArr.length, i10, i11);
            return new c(xVar, i11, bArr, i10);
        }

        private Companion() {
        }
    }

    public static final C create(g gVar, x xVar) {
        return INSTANCE.a(gVar, xVar);
    }

    public long contentLength() throws IOException {
        return -1L;
    }

    /* JADX INFO: renamed from: contentType */
    public abstract x getF50508a();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(Eb.e sink) throws IOException;

    public static final C create(File file, x xVar) {
        return INSTANCE.b(file, xVar);
    }

    public static final C create(String str, x xVar) {
        return INSTANCE.c(str, xVar);
    }

    public static final C create(x xVar, g gVar) {
        return INSTANCE.d(xVar, gVar);
    }

    public static final C create(x xVar, File file) {
        return INSTANCE.e(xVar, file);
    }

    public static final C create(x xVar, String str) {
        return INSTANCE.f(xVar, str);
    }

    public static final C create(x xVar, byte[] bArr) {
        return INSTANCE.g(xVar, bArr);
    }

    public static final C create(x xVar, byte[] bArr, int i10) {
        return INSTANCE.h(xVar, bArr, i10);
    }

    public static final C create(x xVar, byte[] bArr, int i10, int i11) {
        return INSTANCE.i(xVar, bArr, i10, i11);
    }

    public static final C create(byte[] bArr) {
        return INSTANCE.j(bArr);
    }

    public static final C create(byte[] bArr, x xVar) {
        return INSTANCE.k(bArr, xVar);
    }

    public static final C create(byte[] bArr, x xVar, int i10) {
        return INSTANCE.l(bArr, xVar, i10);
    }

    public static final C create(byte[] bArr, x xVar, int i10, int i11) {
        return INSTANCE.m(bArr, xVar, i10, i11);
    }
}
