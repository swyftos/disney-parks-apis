package p050qb;

import Eb.C0325d;
import Eb.f;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p065vb.c;
import p069wb.e;

/* JADX INFO: compiled from: Response.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001-B}\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\r\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b-\u0010FR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\b&\u0010H\u001a\u0004\bG\u0010JR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bK\u0010H\u001a\u0004\bL\u0010JR\u0017\u0010\u0014\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\b:\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010\u0015\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\bP\u0010M\u001a\u0004\bQ\u0010OR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0001X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0011\u0010]\u001a\u00020Z8F¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0011\u0010_\u001a\u00020V8G¢\u0006\u0006\u001a\u0004\b5\u0010^¨\u0006`"}, d2 = {"Lqb/D;", "Ljava/io/Closeable;", "Lqb/B;", "request", "Lqb/A;", "protocol", "", "message", "", "code", "Lqb/t;", "handshake", "Lqb/u;", "headers", "Lqb/E;", "body", "networkResponse", "cacheResponse", "priorResponse", "", "sentRequestAtMillis", "receivedResponseAtMillis", "Lvb/c;", "exchange", "<init>", "(Lqb/B;Lqb/A;Ljava/lang/String;ILqb/t;Lqb/u;Lqb/E;Lqb/D;Lqb/D;Lqb/D;JJLvb/c;)V", "name", "defaultValue", "O", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "byteCount", "Y", "(J)Lqb/E;", "Lqb/D$a;", "U", "()Lqb/D$a;", "", "Lqb/h;", "i", "()Ljava/util/List;", "Lza/G;", "close", "()V", "toString", "()Ljava/lang/String;", "a", "Lqb/B;", "q0", "()Lqb/B;", "b", "Lqb/A;", "b0", "()Lqb/A;", "c", "Ljava/lang/String;", "R", "d", "I", "k", "()I", "e", "Lqb/t;", "G", "()Lqb/t;", "f", "Lqb/u;", "Q", "()Lqb/u;", "g", "Lqb/E;", "()Lqb/E;", "h", "Lqb/D;", "T", "()Lqb/D;", "j", "Z", "J", "w0", "()J", "l", "j0", "m", "Lvb/c;", "E", "()Lvb/c;", "Lqb/d;", "n", "Lqb/d;", "lazyCacheControl", "", "W", "()Z", "isSuccessful", "()Lqb/d;", "cacheControl", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class D implements Closeable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final B request;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final A protocol;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String message;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final int code;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final t handshake;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final u headers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final E body;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final D networkResponse;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final D cacheResponse;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final D priorResponse;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long sentRequestAtMillis;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final long receivedResponseAtMillis;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final c exchange;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private C1568d lazyCacheControl;

    public D(B request, A protocol, String message, int i, t tVar, u headers, E e, D d, D d2, D d3, long j, long j2, c cVar) {
        C1346t.f(request, "request");
        C1346t.f(protocol, "protocol");
        C1346t.f(message, "message");
        C1346t.f(headers, "headers");
        this.request = request;
        this.protocol = protocol;
        this.message = message;
        this.code = i;
        this.handshake = tVar;
        this.headers = headers;
        this.body = e;
        this.networkResponse = d;
        this.cacheResponse = d2;
        this.priorResponse = d3;
        this.sentRequestAtMillis = j;
        this.receivedResponseAtMillis = j2;
        this.exchange = cVar;
    }

    public static /* synthetic */ String P(D d, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return d.O(str, str2);
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final c getExchange() {
        return this.exchange;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final t getHandshake() {
        return this.handshake;
    }

    public final String O(String name, String defaultValue) {
        C1346t.f(name, "name");
        String strA = this.headers.a(name);
        return strA == null ? defaultValue : strA;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final u getHeaders() {
        return this.headers;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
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

    public final boolean W() {
        int i = this.code;
        return 200 <= i && i < 300;
    }

    public final E Y(long byteCount) throws IOException {
        E e = this.body;
        C1346t.c(e);
        f fVarPeek = e.getC().peek();
        C0325d c0325d = new C0325d();
        fVarPeek.f(byteCount);
        c0325d.g1(fVarPeek, Math.min(byteCount, fVarPeek.b().getSize()));
        return E.INSTANCE.a(c0325d, this.body.getA(), c0325d.getSize());
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final D getPriorResponse() {
        return this.priorResponse;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final E getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final A getProtocol() {
        return this.protocol;
    }

    public final C1568d c() {
        C1568d c1568d = this.lazyCacheControl;
        if (c1568d != null) {
            return c1568d;
        }
        C1568d c1568dB = C1568d.INSTANCE.b(this.headers);
        this.lazyCacheControl = c1568dB;
        return c1568dB;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        E e = this.body;
        if (e == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        e.close();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final D getCacheResponse() {
        return this.cacheResponse;
    }

    public final List<h> i() {
        String str;
        u uVar = this.headers;
        int i = this.code;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i != 407) {
                return C1321q.k();
            }
            str = "Proxy-Authenticate";
        }
        return e.a(uVar, str);
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final long getReceivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public final B getRequest() {
        return this.request;
    }

    public String toString() {
        return "Response{protocol=" + this.protocol + ", code=" + this.code + ", message=" + this.message + ", url=" + this.request.getUrl() + '}';
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    public final long getSentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b0\u0010.J\u0019\u00102\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b2\u0010.J\u0017\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u000203H\u0016¢\u0006\u0004\b8\u00106J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u000209H\u0000¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010>R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010%\u001a\u00020X8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010)\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010,\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010c\u001a\u0004\bd\u0010>\"\u0004\be\u0010\u0006R$\u0010/\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010c\u001a\u0004\bf\u0010>\"\u0004\bg\u0010\u0006R$\u00101\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010c\u001a\u0004\bh\u0010>\"\u0004\bi\u0010\u0006R\"\u00104\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u00107\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010j\u001a\u0004\bo\u0010l\"\u0004\bp\u0010nR$\u0010u\u001a\u0004\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010<¨\u0006v"}, d2 = {"Lqb/D$a;", "", "<init>", "()V", "Lqb/D;", "response", "(Lqb/D;)V", "", "name", "Lza/G;", "f", "(Ljava/lang/String;Lqb/D;)V", "e", "Lqb/B;", "request", "s", "(Lqb/B;)Lqb/D$a;", "Lqb/A;", "protocol", "q", "(Lqb/A;)Lqb/D$a;", "", "code", "g", "(I)Lqb/D$a;", "message", "n", "(Ljava/lang/String;)Lqb/D$a;", "Lqb/t;", "handshake", "j", "(Lqb/t;)Lqb/D$a;", "value", "k", "(Ljava/lang/String;Ljava/lang/String;)Lqb/D$a;", "a", "Lqb/u;", "headers", "l", "(Lqb/u;)Lqb/D$a;", "Lqb/E;", "body", "b", "(Lqb/E;)Lqb/D$a;", "networkResponse", "o", "(Lqb/D;)Lqb/D$a;", "cacheResponse", "d", "priorResponse", "p", "", "sentRequestAtMillis", "t", "(J)Lqb/D$a;", "receivedResponseAtMillis", "r", "Lvb/c;", "deferredTrailers", "m", "(Lvb/c;)V", "c", "()Lqb/D;", "Lqb/B;", "getRequest$okhttp", "()Lqb/B;", "E", "(Lqb/B;)V", "Lqb/A;", "getProtocol$okhttp", "()Lqb/A;", "C", "(Lqb/A;)V", "I", "h", "()I", "w", "(I)V", "Ljava/lang/String;", "getMessage$okhttp", "()Ljava/lang/String;", "z", "(Ljava/lang/String;)V", "Lqb/t;", "getHandshake$okhttp", "()Lqb/t;", "x", "(Lqb/t;)V", "Lqb/u$a;", "Lqb/u$a;", "i", "()Lqb/u$a;", "y", "(Lqb/u$a;)V", "Lqb/E;", "getBody$okhttp", "()Lqb/E;", "u", "(Lqb/E;)V", "Lqb/D;", "getNetworkResponse$okhttp", "A", "getCacheResponse$okhttp", "v", "getPriorResponse$okhttp", "B", "J", "getSentRequestAtMillis$okhttp", "()J", "F", "(J)V", "getReceivedResponseAtMillis$okhttp", "D", "Lvb/c;", "getExchange$okhttp", "()Lvb/c;", "setExchange$okhttp", "exchange", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private B request;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private A protocol;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int code;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private String message;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private t handshake;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private u.a headers;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private E body;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private D networkResponse;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private D cacheResponse;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private D priorResponse;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private long sentRequestAtMillis;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private long receivedResponseAtMillis;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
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
            if (response == null) {
                return;
            }
            if (response.getBody() != null) {
                throw new IllegalArgumentException(C1346t.n(name, ".body != null").toString());
            }
            if (response.getNetworkResponse() != null) {
                throw new IllegalArgumentException(C1346t.n(name, ".networkResponse != null").toString());
            }
            if (response.getCacheResponse() != null) {
                throw new IllegalArgumentException(C1346t.n(name, ".cacheResponse != null").toString());
            }
            if (response.getPriorResponse() != null) {
                throw new IllegalArgumentException(C1346t.n(name, ".priorResponse != null").toString());
            }
        }

        public final void A(D d) {
            this.networkResponse = d;
        }

        public final void B(D d) {
            this.priorResponse = d;
        }

        public final void C(A a) {
            this.protocol = a;
        }

        public final void D(long j) {
            this.receivedResponseAtMillis = j;
        }

        public final void E(B b) {
            this.request = b;
        }

        public final void F(long j) {
            this.sentRequestAtMillis = j;
        }

        public a a(String name, String value) {
            C1346t.f(name, "name");
            C1346t.f(value, "value");
            getHeaders().a(name, value);
            return this;
        }

        public a b(E body) {
            u(body);
            return this;
        }

        public D c() {
            int i = this.code;
            if (i < 0) {
                throw new IllegalStateException(C1346t.n("code < 0: ", Integer.valueOf(getCode())).toString());
            }
            B b = this.request;
            if (b == null) {
                throw new IllegalStateException("request == null");
            }
            A a = this.protocol;
            if (a == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.message;
            if (str != null) {
                return new D(b, a, str, i, this.handshake, this.headers.e(), this.body, this.networkResponse, this.cacheResponse, this.priorResponse, this.sentRequestAtMillis, this.receivedResponseAtMillis, this.exchange);
            }
            throw new IllegalStateException("message == null");
        }

        public a d(D cacheResponse) {
            f("cacheResponse", cacheResponse);
            v(cacheResponse);
            return this;
        }

        public a g(int code) {
            w(code);
            return this;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final u.a getHeaders() {
            return this.headers;
        }

        public a j(t handshake) {
            x(handshake);
            return this;
        }

        public a k(String name, String value) {
            C1346t.f(name, "name");
            C1346t.f(value, "value");
            getHeaders().h(name, value);
            return this;
        }

        public a l(u headers) {
            C1346t.f(headers, "headers");
            y(headers.g());
            return this;
        }

        public final void m(c deferredTrailers) {
            C1346t.f(deferredTrailers, "deferredTrailers");
            this.exchange = deferredTrailers;
        }

        public a n(String message) {
            C1346t.f(message, "message");
            z(message);
            return this;
        }

        public a o(D networkResponse) {
            f("networkResponse", networkResponse);
            A(networkResponse);
            return this;
        }

        public a p(D priorResponse) {
            e(priorResponse);
            B(priorResponse);
            return this;
        }

        public a q(A protocol) {
            C1346t.f(protocol, "protocol");
            C(protocol);
            return this;
        }

        public a r(long receivedResponseAtMillis) {
            D(receivedResponseAtMillis);
            return this;
        }

        public a s(B request) {
            C1346t.f(request, "request");
            E(request);
            return this;
        }

        public a t(long sentRequestAtMillis) {
            F(sentRequestAtMillis);
            return this;
        }

        public final void u(E e) {
            this.body = e;
        }

        public final void v(D d) {
            this.cacheResponse = d;
        }

        public final void w(int i) {
            this.code = i;
        }

        public final void x(t tVar) {
            this.handshake = tVar;
        }

        public final void y(u.a aVar) {
            C1346t.f(aVar, "<set-?>");
            this.headers = aVar;
        }

        public final void z(String str) {
            this.message = str;
        }

        public a(D response) {
            C1346t.f(response, "response");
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
