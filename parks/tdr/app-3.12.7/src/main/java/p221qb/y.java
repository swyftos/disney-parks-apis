package p221qb;

import Eb.C0797d;
import Eb.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p234rb.d;
import p314y0.e;

/* JADX INFO: compiled from: MultipartBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0003\u0019\u0010\u001cB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u0005\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\b\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\"8G¢\u0006\u0006\u001a\u0004\b\u0019\u0010#¨\u0006&"}, d2 = {"Lqb/y;", "Lqb/C;", "LEb/g;", "boundaryByteString", "Lqb/x;", "type", "", "Lqb/y$c;", "parts", "<init>", "(LEb/g;Lqb/x;Ljava/util/List;)V", "LEb/e;", "sink", "", "countBytes", "", "b", "(LEb/e;Z)J", "contentType", "()Lqb/x;", "contentLength", "()J", "Lza/G;", "writeTo", "(LEb/e;)V", "a", "LEb/g;", "Lqb/x;", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "e", "J", "", "()Ljava/lang/String;", "boundary", "f", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class y extends C {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f50824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f50825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f50826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f50827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f50828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte[] f50829l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f50830m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f50831n;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g boundaryByteString;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final x type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<c> parts;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final x contentType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long contentLength;

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b¨\u0006\u001d"}, d2 = {"Lqb/y$a;", "", "", "boundary", "<init>", "(Ljava/lang/String;)V", "Lqb/x;", "type", "d", "(Lqb/x;)Lqb/y$a;", "Lqb/u;", "headers", "Lqb/C;", "body", "a", "(Lqb/u;Lqb/C;)Lqb/y$a;", "Lqb/y$c;", "part", "b", "(Lqb/y$c;)Lqb/y$a;", "Lqb/y;", "c", "()Lqb/y;", "LEb/g;", "LEb/g;", "Lqb/x;", "", "Ljava/util/List;", "parts", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final g boundary;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private x type;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<c> parts;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(u headers, C body) {
            C4448t.f(body, "body");
            b(c.INSTANCE.a(headers, body));
            return this;
        }

        public final a b(c part) {
            C4448t.f(part, "part");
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
            C4448t.f(type, "type");
            if (C4448t.a(type.getType(), "multipart")) {
                this.type = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        public a(String boundary) {
            C4448t.f(boundary, "boundary");
            this.boundary = g.INSTANCE.c(boundary);
            this.type = y.f50824g;
            this.parts = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i10, C4440k c4440k) {
            if ((i10 & 1) != 0) {
                str = UUID.randomUUID().toString();
                C4448t.e(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lqb/y$c;", "", "Lqb/u;", "headers", "Lqb/C;", "body", "<init>", "(Lqb/u;Lqb/C;)V", "a", "Lqb/u;", "b", "()Lqb/u;", "Lqb/C;", "()Lqb/C;", "c", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final u headers;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final C body;

        /* JADX INFO: renamed from: qb.y$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: MultipartBody.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lqb/y$c$a;", "", "<init>", "()V", "Lqb/u;", "headers", "Lqb/C;", "body", "Lqb/y$c;", "a", "(Lqb/u;Lqb/C;)Lqb/y$c;", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C4440k c4440k) {
                this();
            }

            public final c a(u headers, C body) {
                C4448t.f(body, "body");
                C4440k c4440k = null;
                if ((headers != null ? headers.a("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((headers != null ? headers.a("Content-Length") : null) == null) {
                    return new c(headers, body, c4440k);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            private Companion() {
            }
        }

        public /* synthetic */ c(u uVar, C c10, C4440k c4440k) {
            this(uVar, c10);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final u getHeaders() {
            return this.headers;
        }

        private c(u uVar, C c10) {
            this.headers = uVar;
            this.body = c10;
        }
    }

    static {
        x.Companion companion = x.INSTANCE;
        f50824g = companion.a("multipart/mixed");
        f50825h = companion.a("multipart/alternative");
        f50826i = companion.a("multipart/digest");
        f50827j = companion.a("multipart/parallel");
        f50828k = companion.a("multipart/form-data");
        f50829l = new byte[]{58, 32};
        f50830m = new byte[]{13, 10};
        f50831n = new byte[]{45, 45};
    }

    public y(g boundaryByteString, x type, List<c> parts) {
        C4448t.f(boundaryByteString, "boundaryByteString");
        C4448t.f(type, "type");
        C4448t.f(parts, "parts");
        this.boundaryByteString = boundaryByteString;
        this.type = type;
        this.parts = parts;
        this.contentType = x.INSTANCE.a(type + "; boundary=" + a());
        this.contentLength = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long b(Eb.e sink, boolean countBytes) throws IOException {
        C0797d c0797d;
        if (countBytes) {
            sink = new C0797d();
            c0797d = sink;
        } else {
            c0797d = 0;
        }
        int size = this.parts.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.parts.get(i10);
            u headers = cVar.getHeaders();
            C body = cVar.getBody();
            C4448t.c(sink);
            sink.a0(f50831n);
            sink.z(this.boundaryByteString);
            sink.a0(f50830m);
            if (headers != null) {
                int size2 = headers.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    sink.M(headers.d(i11)).a0(f50829l).M(headers.i(i11)).a0(f50830m);
                }
            }
            x contentType = body.getContentType();
            if (contentType != null) {
                sink.M("Content-Type: ").M(contentType.getMediaType()).a0(f50830m);
            }
            long jContentLength = body.contentLength();
            if (jContentLength != -1) {
                sink.M("Content-Length: ").h0(jContentLength).a0(f50830m);
            } else if (countBytes) {
                C4448t.c(c0797d);
                c0797d.U();
                return -1L;
            }
            byte[] bArr = f50830m;
            sink.a0(bArr);
            if (countBytes) {
                j10 += jContentLength;
            } else {
                body.writeTo(sink);
            }
            sink.a0(bArr);
        }
        C4448t.c(sink);
        byte[] bArr2 = f50831n;
        sink.a0(bArr2);
        sink.z(this.boundaryByteString);
        sink.a0(bArr2);
        sink.a0(f50830m);
        if (!countBytes) {
            return j10;
        }
        C4448t.c(c0797d);
        long size3 = j10 + c0797d.getSize();
        c0797d.U();
        return size3;
    }

    public final String a() {
        return this.boundaryByteString.C();
    }

    @Override // p221qb.C
    public long contentLength() throws IOException {
        long j10 = this.contentLength;
        if (j10 != -1) {
            return j10;
        }
        long jB = b(null, true);
        this.contentLength = jB;
        return jB;
    }

    @Override // p221qb.C
    /* JADX INFO: renamed from: contentType, reason: from getter */
    public x getContentType() {
        return this.contentType;
    }

    @Override // p221qb.C
    public void writeTo(Eb.e sink) throws IOException {
        C4448t.f(sink, "sink");
        b(sink, false);
    }
}
