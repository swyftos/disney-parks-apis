package p076yb;

import Eb.y;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p050qb.A;
import p050qb.B;
import p050qb.D;
import p050qb.u;
import p050qb.z;
import p069wb.d;
import p069wb.e;
import p069wb.g;
import p069wb.i;
import p069wb.k;

/* JADX INFO: compiled from: Http2ExchangeCodec.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010/R\u0016\u00102\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00101¨\u00063"}, d2 = {"Lyb/f;", "Lwb/d;", "Lqb/z;", "client", "Lvb/f;", "connection", "Lwb/g;", "chain", "Lyb/e;", "http2Connection", "<init>", "(Lqb/z;Lvb/f;Lwb/g;Lyb/e;)V", "Lqb/B;", "request", "", "contentLength", "LEb/y;", "b", "(Lqb/B;J)LEb/y;", "Lza/G;", "e", "(Lqb/B;)V", "g", "()V", "a", "", "expectContinue", "Lqb/D$a;", "f", "(Z)Lqb/D$a;", "Lqb/D;", "response", "d", "(Lqb/D;)J", "LEb/A;", "h", "(Lqb/D;)LEb/A;", "cancel", "Lvb/f;", "c", "()Lvb/f;", "Lwb/g;", "Lyb/e;", "Lyb/h;", "Lyb/h;", "stream", "Lqb/A;", "Lqb/A;", "protocol", "Z", "canceled", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class f implements d {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> h = p053rb.d.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    private static final List<String> i = p053rb.d.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p065vb.f connection;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final g chain;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final e http2Connection;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private volatile h stream;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final A protocol;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private volatile boolean canceled;

    /* JADX INFO: renamed from: yb.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Lyb/f$a;", "", "<init>", "()V", "Lqb/B;", "request", "", "Lyb/b;", "a", "(Lqb/B;)Ljava/util/List;", "Lqb/u;", "headerBlock", "Lqb/A;", "protocol", "Lqb/D$a;", "b", "(Lqb/u;Lqb/A;)Lqb/D$a;", "", "CONNECTION", "Ljava/lang/String;", "ENCODING", "HOST", "HTTP_2_SKIPPED_REQUEST_HEADERS", "Ljava/util/List;", "HTTP_2_SKIPPED_RESPONSE_HEADERS", "KEEP_ALIVE", "PROXY_CONNECTION", "TE", "TRANSFER_ENCODING", "UPGRADE", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final List<b> a(B request) {
            C1346t.f(request, "request");
            u headers = request.getHeaders();
            ArrayList arrayList = new ArrayList(headers.size() + 4);
            arrayList.add(new b(b.g, request.getMethod()));
            arrayList.add(new b(b.h, i.a.c(request.getUrl())));
            String strD = request.d("Host");
            if (strD != null) {
                arrayList.add(new b(b.j, strD));
            }
            arrayList.add(new b(b.i, request.getUrl().getScheme()));
            int size = headers.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String strD2 = headers.d(i);
                Locale US = Locale.US;
                C1346t.e(US, "US");
                String lowerCase = strD2.toLowerCase(US);
                C1346t.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!f.h.contains(lowerCase) || (C1346t.a(lowerCase, "te") && C1346t.a(headers.i(i), "trailers"))) {
                    arrayList.add(new b(lowerCase, headers.i(i)));
                }
                i = i2;
            }
            return arrayList;
        }

        public final D.a b(u headerBlock, A protocol) throws IOException {
            C1346t.f(headerBlock, "headerBlock");
            C1346t.f(protocol, "protocol");
            u.a aVar = new u.a();
            int size = headerBlock.size();
            k kVarA = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String strD = headerBlock.d(i);
                String strI = headerBlock.i(i);
                if (C1346t.a(strD, ":status")) {
                    kVarA = k.INSTANCE.a(C1346t.n("HTTP/1.1 ", strI));
                } else if (!f.i.contains(strD)) {
                    aVar.d(strD, strI);
                }
                i = i2;
            }
            if (kVarA != null) {
                return new D.a().q(protocol).g(kVarA.code).n(kVarA.message).l(aVar.e());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        private Companion() {
        }
    }

    public f(z client, p065vb.f connection, g chain, e http2Connection) {
        C1346t.f(client, "client");
        C1346t.f(connection, "connection");
        C1346t.f(chain, "chain");
        C1346t.f(http2Connection, "http2Connection");
        this.connection = connection;
        this.chain = chain;
        this.http2Connection = http2Connection;
        List<A> listA = client.A();
        A a = A.H2_PRIOR_KNOWLEDGE;
        this.protocol = listA.contains(a) ? a : A.HTTP_2;
    }

    @Override // p069wb.d
    public void a() throws IOException {
        h hVar = this.stream;
        C1346t.c(hVar);
        hVar.n().close();
    }

    @Override // p069wb.d
    public y b(B request, long contentLength) {
        C1346t.f(request, "request");
        h hVar = this.stream;
        C1346t.c(hVar);
        return hVar.n();
    }

    @Override // p069wb.d
    /* JADX INFO: renamed from: c, reason: from getter */
    public p065vb.f getConnection() {
        return this.connection;
    }

    @Override // p069wb.d
    public void cancel() {
        this.canceled = true;
        h hVar = this.stream;
        if (hVar == null) {
            return;
        }
        hVar.f(a.CANCEL);
    }

    @Override // p069wb.d
    public long d(D response) {
        C1346t.f(response, "response");
        if (e.b(response)) {
            return p053rb.d.v(response);
        }
        return 0L;
    }

    @Override // p069wb.d
    public void e(B request) throws IOException {
        C1346t.f(request, "request");
        if (this.stream != null) {
            return;
        }
        this.stream = this.http2Connection.f1(INSTANCE.a(request), request.getBody() != null);
        if (this.canceled) {
            h hVar = this.stream;
            C1346t.c(hVar);
            hVar.f(a.CANCEL);
            throw new IOException("Canceled");
        }
        h hVar2 = this.stream;
        C1346t.c(hVar2);
        Eb.B bV = hVar2.v();
        long readTimeoutMillis = this.chain.getReadTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bV.g(readTimeoutMillis, timeUnit);
        h hVar3 = this.stream;
        C1346t.c(hVar3);
        hVar3.G().g(this.chain.getWriteTimeoutMillis(), timeUnit);
    }

    @Override // p069wb.d
    public D.a f(boolean expectContinue) throws IOException {
        h hVar = this.stream;
        C1346t.c(hVar);
        D.a aVarB = INSTANCE.b(hVar.E(), this.protocol);
        if (expectContinue && aVarB.getCode() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // p069wb.d
    public void g() throws IOException {
        this.http2Connection.flush();
    }

    @Override // p069wb.d
    public Eb.A h(D response) {
        C1346t.f(response, "response");
        h hVar = this.stream;
        C1346t.c(hVar);
        return hVar.getSource();
    }
}
