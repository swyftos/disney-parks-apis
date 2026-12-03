package p050qb;

import Eb.C0325d;
import Eb.e;
import Eb.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p053rb.d;

/* JADX INFO: compiled from: MultipartBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0003\u0019\u0010\u001cB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u0005\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\b\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\"8G¢\u0006\u0006\u001a\u0004\b\u0019\u0010#¨\u0006&"}, d2 = {"Lqb/y;", "Lqb/C;", "LEb/g;", "boundaryByteString", "Lqb/x;", "type", "", "Lqb/y$c;", "parts", "<init>", "(LEb/g;Lqb/x;Ljava/util/List;)V", "LEb/e;", "sink", "", "countBytes", "", "b", "(LEb/e;Z)J", "contentType", "()Lqb/x;", "contentLength", "()J", "Lza/G;", "writeTo", "(LEb/e;)V", "a", "LEb/g;", "Lqb/x;", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "e", "J", "", "()Ljava/lang/String;", "boundary", "f", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class y extends C {
    public static final x g;
    public static final x h;
    public static final x i;
    public static final x j;
    public static final x k;
    private static final byte[] l;
    private static final byte[] m;
    private static final byte[] n;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final g boundaryByteString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final x type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List<c> parts;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final x contentType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long contentLength;

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b¨\u0006\u001d"}, d2 = {"Lqb/y$a;", "", "", "boundary", "<init>", "(Ljava/lang/String;)V", "Lqb/x;", "type", "d", "(Lqb/x;)Lqb/y$a;", "Lqb/u;", "headers", "Lqb/C;", "body", "a", "(Lqb/u;Lqb/C;)Lqb/y$a;", "Lqb/y$c;", "part", "b", "(Lqb/y$c;)Lqb/y$a;", "Lqb/y;", "c", "()Lqb/y;", "LEb/g;", "LEb/g;", "Lqb/x;", "", "Ljava/util/List;", "parts", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final g boundary;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private x type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List<c> parts;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(u headers, C body) {
            C1346t.f(body, "body");
            b(c.INSTANCE.a(headers, body));
            return this;
        }

        public final a b(c part) {
            C1346t.f(part, "part");
            this.parts.add(part);
            return this;
        }

        public final y c() {
            if (this.parts.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new y(this.boundary, this.type, d.S(this.parts));
        }

        public final a d(x type) {
            C1346t.f(type, "type");
            if (!C1346t.a(type.getType(), "multipart")) {
                throw new IllegalArgumentException(C1346t.n("multipart != ", type).toString());
            }
            this.type = type;
            return this;
        }

        public a(String boundary) {
            C1346t.f(boundary, "boundary");
            this.boundary = g.INSTANCE.c(boundary);
            this.type = y.g;
            this.parts = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i, C1338k c1338k) {
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                C1346t.e(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lqb/y$c;", "", "Lqb/u;", "headers", "Lqb/C;", "body", "<init>", "(Lqb/u;Lqb/C;)V", "a", "Lqb/u;", "b", "()Lqb/u;", "Lqb/C;", "()Lqb/C;", "c", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final u headers;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final C body;

        /* JADX INFO: renamed from: qb.y$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: MultipartBody.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lqb/y$c$a;", "", "<init>", "()V", "Lqb/u;", "headers", "Lqb/C;", "body", "Lqb/y$c;", "a", "(Lqb/u;Lqb/C;)Lqb/y$c;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C1338k c1338k) {
                this();
            }

            public final c a(u headers, C body) {
                C1346t.f(body, "body");
                C1338k c1338k = null;
                if ((headers == null ? null : headers.a("Content-Type")) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((headers == null ? null : headers.a("Content-Length")) == null) {
                    return new c(headers, body, c1338k);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            private Companion() {
            }
        }

        public /* synthetic */ c(u uVar, C c, C1338k c1338k) {
            this(uVar, c);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final u getHeaders() {
            return this.headers;
        }

        private c(u uVar, C c) {
            this.headers = uVar;
            this.body = c;
        }
    }

    static {
        x.Companion companion = x.INSTANCE;
        g = companion.a("multipart/mixed");
        h = companion.a("multipart/alternative");
        i = companion.a("multipart/digest");
        j = companion.a("multipart/parallel");
        k = companion.a("multipart/form-data");
        l = new byte[]{58, 32};
        m = new byte[]{13, 10};
        n = new byte[]{45, 45};
    }

    public y(g boundaryByteString, x type, List<c> parts) {
        C1346t.f(boundaryByteString, "boundaryByteString");
        C1346t.f(type, "type");
        C1346t.f(parts, "parts");
        this.boundaryByteString = boundaryByteString;
        this.type = type;
        this.parts = parts;
        this.contentType = x.INSTANCE.a(type + "; boundary=" + a());
        this.contentLength = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long b(e sink, boolean countBytes) throws IOException {
        C0325d c0325d;
        if (countBytes) {
            sink = new C0325d();
            c0325d = sink;
        } else {
            c0325d = 0;
        }
        int size = this.parts.size();
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            c cVar = this.parts.get(i2);
            u headers = cVar.getHeaders();
            C body = cVar.getBody();
            C1346t.c(sink);
            sink.X(n);
            sink.x(this.boundaryByteString);
            sink.X(m);
            if (headers != null) {
                int size2 = headers.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    sink.I(headers.d(i4)).X(l).I(headers.i(i4)).X(m);
                }
            }
            x contentType = body.getContentType();
            if (contentType != null) {
                sink.I("Content-Type: ").I(contentType.getMediaType()).X(m);
            }
            long jContentLength = body.contentLength();
            if (jContentLength != -1) {
                sink.I("Content-Length: ").e0(jContentLength).X(m);
            } else if (countBytes) {
                C1346t.c(c0325d);
                c0325d.U();
                return -1L;
            }
            byte[] bArr = m;
            sink.X(bArr);
            if (countBytes) {
                j2 += jContentLength;
            } else {
                body.writeTo(sink);
            }
            sink.X(bArr);
            i2 = i3;
        }
        C1346t.c(sink);
        byte[] bArr2 = n;
        sink.X(bArr2);
        sink.x(this.boundaryByteString);
        sink.X(bArr2);
        sink.X(m);
        if (!countBytes) {
            return j2;
        }
        C1346t.c(c0325d);
        long size3 = j2 + c0325d.getSize();
        c0325d.U();
        return size3;
    }

    public final String a() {
        return this.boundaryByteString.C();
    }

    @Override // p050qb.C
    public long contentLength() throws IOException {
        long j2 = this.contentLength;
        if (j2 != -1) {
            return j2;
        }
        long jB = b(null, true);
        this.contentLength = jB;
        return jB;
    }

    @Override // p050qb.C
    /* JADX INFO: renamed from: contentType, reason: from getter */
    public x getContentType() {
        return this.contentType;
    }

    @Override // p050qb.C
    public void writeTo(e sink) throws IOException {
        C1346t.f(sink, "sink");
        b(sink, false);
    }
}
