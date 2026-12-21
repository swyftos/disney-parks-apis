package p221qb;

import Eb.C0797d;
import Eb.f;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p286vb.c;
import p314y0.e;

/* JADX INFO: compiled from: Response.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001-B}\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b8\u0010\u001c\u001a\u0004\b9\u0010:R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\r\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b-\u0010ER\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\b&\u0010G\u001a\u0004\bF\u0010IR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bJ\u0010G\u001a\u0004\bK\u0010IR\u0017\u0010\u0014\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\b9\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0015\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\bO\u0010L\u001a\u0004\bP\u0010NR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0001X\u0080\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0011\u0010\\\u001a\u00020Y8F¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0011\u0010^\u001a\u00020U8G¢\u0006\u0006\u001a\u0004\b5\u0010]¨\u0006_"}, d2 = {"Lqb/D;", "Ljava/io/Closeable;", "Lqb/B;", "request", "Lqb/A;", "protocol", "", "message", "", "code", "Lqb/t;", "handshake", "Lqb/u;", "headers", "Lqb/E;", "body", "networkResponse", "cacheResponse", "priorResponse", "", "sentRequestAtMillis", "receivedResponseAtMillis", "Lvb/c;", "exchange", "<init>", "(Lqb/B;Lqb/A;Ljava/lang/String;ILqb/t;Lqb/u;Lqb/E;Lqb/D;Lqb/D;Lqb/D;JJLvb/c;)V", "name", "defaultValue", "I", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "byteCount", "W", "(J)Lqb/E;", "Lqb/D$a;", "U", "()Lqb/D$a;", "", "Lqb/h;", "i", "()Ljava/util/List;", "Lza/G;", "close", "()V", "toString", "()Ljava/lang/String;", "a", "Lqb/B;", "m0", "()Lqb/B;", "b", "Lqb/A;", "b0", "()Lqb/A;", "c", "Ljava/lang/String;", "S", "d", "k", "()I", "e", "Lqb/t;", "H", "()Lqb/t;", "f", "Lqb/u;", "R", "()Lqb/u;", "g", "Lqb/E;", "()Lqb/E;", "h", "Lqb/D;", "T", "()Lqb/D;", "j", "X", "J", "t0", "()J", "l", "c0", "m", "Lvb/c;", "D", "()Lvb/c;", "Lqb/d;", "n", "Lqb/d;", "lazyCacheControl", "", "Z", "()Z", "isSuccessful", "()Lqb/d;", "cacheControl", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class D implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final B request;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final A protocol;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String message;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int code;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final t handshake;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final u headers;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final E body;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final D networkResponse;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final D cacheResponse;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final D priorResponse;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final long sentRequestAtMillis;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final long receivedResponseAtMillis;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final c exchange;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private C4864d lazyCacheControl;

    public D(B request, A protocol, String message, int i10, t tVar, u headers, E e10, D d10, D d11, D d12, long j10, long j11, c cVar) {
        C4448t.f(request, "request");
        C4448t.f(protocol, "protocol");
        C4448t.f(message, "message");
        C4448t.f(headers, "headers");
        this.request = request;
        this.protocol = protocol;
        this.message = message;
        this.code = i10;
        this.handshake = tVar;
        this.headers = headers;
        this.body = e10;
        this.networkResponse = d10;
        this.cacheResponse = d11;
        this.priorResponse = d12;
        this.sentRequestAtMillis = j10;
        this.receivedResponseAtMillis = j11;
        this.exchange = cVar;
    }

    public static /* synthetic */ String K(D d10, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return d10.I(str, str2);
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final c getExchange() {
        return this.exchange;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final t getHandshake() {
        return this.handshake;
    }

    public final String I(String name, String defaultValue) {
        C4448t.f(name, "name");
        String strA = this.headers.a(name);
        return strA == null ? defaultValue : strA;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final u getHeaders() {
        return this.headers;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final D getNetworkResponse() {
        return this.networkResponse;
    }

    public final a U() {
        return new a(this);
    }

    public final E W(long byteCount) throws IOException {
        E e10 = this.body;
        C4448t.c(e10);
        f fVarPeek = e10.getF50545c().peek();
        C0797d c0797d = new C0797d();
        fVarPeek.f(byteCount);
        c0797d.g1(fVarPeek, Math.min(byteCount, fVarPeek.b().getSize()));
        return E.INSTANCE.a(c0797d, this.body.getF50543a(), c0797d.getSize());
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final D getPriorResponse() {
        return this.priorResponse;
    }

    public final boolean Z() {
        int i10 = this.code;
        return 200 <= i10 && i10 < 300;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final E getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final A getProtocol() {
        return this.protocol;
    }

    public final C4864d c() {
        C4864d c4864d = this.lazyCacheControl;
        if (c4864d != null) {
            return c4864d;
        }
        C4864d c4864dB = C4864d.INSTANCE.b(this.headers);
        this.lazyCacheControl = c4864dB;
        return c4864dB;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final long getReceivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        E e10 = this.body;
        if (e10 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        e10.close();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final D getCacheResponse() {
        return this.cacheResponse;
    }

    public final List<h> i() {
        String str;
        u uVar = this.headers;
        int i10 = this.code;
        if (i10 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i10 != 407) {
                return C4423q.k();
            }
            str = "Proxy-Authenticate";
        }
        return p299wb.e.a(uVar, str);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final B getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public final long getSentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }

    public String toString() {
        return "Response{protocol=" + this.protocol + ", code=" + this.code + ", message=" + this.message + ", url=" + this.request.getUrl() + '}';
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b0\u0010.J\u0019\u00102\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b2\u0010.J\u0017\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u000203H\u0016¢\u0006\u0004\b8\u00106J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u000209H\u0000¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010>R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010%\u001a\u00020X8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010)\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010,\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010c\u001a\u0004\bd\u0010>\"\u0004\be\u0010\u0006R$\u0010/\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010c\u001a\u0004\bf\u0010>\"\u0004\bg\u0010\u0006R$\u00101\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010c\u001a\u0004\bh\u0010>\"\u0004\bi\u0010\u0006R\"\u00104\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u00107\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010j\u001a\u0004\bo\u0010l\"\u0004\bp\u0010nR$\u0010u\u001a\u0004\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010<¨\u0006v"}, d2 = {"Lqb/D$a;", "", "<init>", "()V", "Lqb/D;", "response", "(Lqb/D;)V", "", "name", "Lza/G;", "f", "(Ljava/lang/String;Lqb/D;)V", "e", "Lqb/B;", "request", "r", "(Lqb/B;)Lqb/D$a;", "Lqb/A;", "protocol", "p", "(Lqb/A;)Lqb/D$a;", "", "code", "g", "(I)Lqb/D$a;", "message", "m", "(Ljava/lang/String;)Lqb/D$a;", "Lqb/t;", "handshake", "i", "(Lqb/t;)Lqb/D$a;", "value", "j", "(Ljava/lang/String;Ljava/lang/String;)Lqb/D$a;", "a", "Lqb/u;", "headers", "k", "(Lqb/u;)Lqb/D$a;", "Lqb/E;", "body", "b", "(Lqb/E;)Lqb/D$a;", "networkResponse", "n", "(Lqb/D;)Lqb/D$a;", "cacheResponse", "d", "priorResponse", "o", "", "sentRequestAtMillis", "s", "(J)Lqb/D$a;", "receivedResponseAtMillis", "q", "Lvb/c;", "deferredTrailers", "l", "(Lvb/c;)V", "c", "()Lqb/D;", "Lqb/B;", "getRequest$okhttp", "()Lqb/B;", "setRequest$okhttp", "(Lqb/B;)V", "Lqb/A;", "getProtocol$okhttp", "()Lqb/A;", "setProtocol$okhttp", "(Lqb/A;)V", "I", "h", "()I", "setCode$okhttp", "(I)V", "Ljava/lang/String;", "getMessage$okhttp", "()Ljava/lang/String;", "setMessage$okhttp", "(Ljava/lang/String;)V", "Lqb/t;", "getHandshake$okhttp", "()Lqb/t;", "setHandshake$okhttp", "(Lqb/t;)V", "Lqb/u$a;", "Lqb/u$a;", "getHeaders$okhttp", "()Lqb/u$a;", "setHeaders$okhttp", "(Lqb/u$a;)V", "Lqb/E;", "getBody$okhttp", "()Lqb/E;", "setBody$okhttp", "(Lqb/E;)V", "Lqb/D;", "getNetworkResponse$okhttp", "setNetworkResponse$okhttp", "getCacheResponse$okhttp", "setCacheResponse$okhttp", "getPriorResponse$okhttp", "setPriorResponse$okhttp", "J", "getSentRequestAtMillis$okhttp", "()J", "setSentRequestAtMillis$okhttp", "(J)V", "getReceivedResponseAtMillis$okhttp", "setReceivedResponseAtMillis$okhttp", "Lvb/c;", "getExchange$okhttp", "()Lvb/c;", "setExchange$okhttp", "exchange", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private B request;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private A protocol;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int code;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private String message;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private t handshake;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private u.a headers;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private E body;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private D networkResponse;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private D cacheResponse;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private D priorResponse;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private long sentRequestAtMillis;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private long receivedResponseAtMillis;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private c exchange;

        public a() {
            this.code = -1;
            this.headers = new u.a();
        }

        private final void e(D response) {
            if (response != null && response.getBody() != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private final void f(String name, D response) {
            if (response != null) {
                if (response.getBody() != null) {
                    throw new IllegalArgumentException((name + ".body != null").toString());
                }
                if (response.getNetworkResponse() != null) {
                    throw new IllegalArgumentException((name + ".networkResponse != null").toString());
                }
                if (response.getCacheResponse() != null) {
                    throw new IllegalArgumentException((name + ".cacheResponse != null").toString());
                }
                if (response.getPriorResponse() == null) {
                    return;
                }
                throw new IllegalArgumentException((name + ".priorResponse != null").toString());
            }
        }

        public a a(String name, String value) {
            C4448t.f(name, "name");
            C4448t.f(value, "value");
            this.headers.a(name, value);
            return this;
        }

        public a b(E body) {
            this.body = body;
            return this;
        }

        public D c() {
            int i10 = this.code;
            if (i10 < 0) {
                throw new IllegalStateException(("code < 0: " + this.code).toString());
            }
            B b10 = this.request;
            if (b10 == null) {
                throw new IllegalStateException("request == null");
            }
            A a10 = this.protocol;
            if (a10 == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.message;
            if (str != null) {
                return new D(b10, a10, str, i10, this.handshake, this.headers.e(), this.body, this.networkResponse, this.cacheResponse, this.priorResponse, this.sentRequestAtMillis, this.receivedResponseAtMillis, this.exchange);
            }
            throw new IllegalStateException("message == null");
        }

        public a d(D cacheResponse) {
            f("cacheResponse", cacheResponse);
            this.cacheResponse = cacheResponse;
            return this;
        }

        public a g(int code) {
            this.code = code;
            return this;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public a i(t handshake) {
            this.handshake = handshake;
            return this;
        }

        public a j(String name, String value) {
            C4448t.f(name, "name");
            C4448t.f(value, "value");
            this.headers.h(name, value);
            return this;
        }

        public a k(u headers) {
            C4448t.f(headers, "headers");
            this.headers = headers.g();
            return this;
        }

        public final void l(c deferredTrailers) {
            C4448t.f(deferredTrailers, "deferredTrailers");
            this.exchange = deferredTrailers;
        }

        public a m(String message) {
            C4448t.f(message, "message");
            this.message = message;
            return this;
        }

        public a n(D networkResponse) {
            f("networkResponse", networkResponse);
            this.networkResponse = networkResponse;
            return this;
        }

        public a o(D priorResponse) {
            e(priorResponse);
            this.priorResponse = priorResponse;
            return this;
        }

        public a p(A protocol) {
            C4448t.f(protocol, "protocol");
            this.protocol = protocol;
            return this;
        }

        public a q(long receivedResponseAtMillis) {
            this.receivedResponseAtMillis = receivedResponseAtMillis;
            return this;
        }

        public a r(B request) {
            C4448t.f(request, "request");
            this.request = request;
            return this;
        }

        public a s(long sentRequestAtMillis) {
            this.sentRequestAtMillis = sentRequestAtMillis;
            return this;
        }

        public a(D response) {
            C4448t.f(response, "response");
            this.code = -1;
            this.request = response.getRequest();
            this.protocol = response.getProtocol();
            this.code = response.getCode();
            this.message = response.getMessage();
            this.handshake = response.getHandshake();
            this.headers = response.getHeaders().g();
            this.body = response.getBody();
            this.networkResponse = response.getNetworkResponse();
            this.cacheResponse = response.getCacheResponse();
            this.priorResponse = response.getPriorResponse();
            this.sentRequestAtMillis = response.getSentRequestAtMillis();
            this.receivedResponseAtMillis = response.getReceivedResponseAtMillis();
            this.exchange = response.getExchange();
        }
    }
}
