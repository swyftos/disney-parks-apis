package p073xb;

import Eb.A;
import Eb.B;
import Eb.C0325d;
import Eb.j;
import Eb.y;
import Ua.s;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p050qb.D;
import p050qb.n;
import p050qb.u;
import p050qb.v;
import p050qb.z;
import p069wb.d;
import p069wb.i;
import p069wb.k;

/* JADX INFO: compiled from: Http1ExchangeCodec.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 -2\u00020\u0001:\u00070#@+':/B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001dH\u0016¢\u0006\u0004\b/\u0010&J\u000f\u00100\u001a\u00020\u001dH\u0016¢\u0006\u0004\b0\u0010&J\u001d\u00105\u001a\u00020\u001d2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b<\u0010=R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010>R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010CR\u0016\u0010F\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010HR\u0018\u0010K\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010JR\u0018\u0010N\u001a\u000207*\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0018\u0010N\u001a\u000207*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Lxb/b;", "Lwb/d;", "Lqb/z;", "client", "Lvb/f;", "connection", "LEb/f;", "source", "LEb/e;", "sink", "<init>", "(Lqb/z;Lvb/f;LEb/f;LEb/e;)V", "LEb/y;", "u", "()LEb/y;", "x", "", "length", "LEb/A;", "w", "(J)LEb/A;", "Lqb/v;", "url", "v", "(Lqb/v;)LEb/A;", "y", "()LEb/A;", "LEb/j;", "timeout", "Lza/G;", "r", "(LEb/j;)V", "Lqb/B;", "request", "contentLength", "b", "(Lqb/B;J)LEb/y;", "cancel", "()V", "e", "(Lqb/B;)V", "Lqb/D;", "response", "d", "(Lqb/D;)J", "h", "(Lqb/D;)LEb/A;", "g", "a", "Lqb/u;", "headers", "", "requestLine", "A", "(Lqb/u;Ljava/lang/String;)V", "", "expectContinue", "Lqb/D$a;", "f", "(Z)Lqb/D$a;", "z", "(Lqb/D;)V", "Lqb/z;", "Lvb/f;", "c", "()Lvb/f;", "LEb/f;", "LEb/e;", "", "I", "state", "Lxb/a;", "Lxb/a;", "headersReader", "Lqb/u;", "trailers", "t", "(Lqb/D;)Z", "isChunked", "s", "(Lqb/B;)Z", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final z client;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p065vb.f connection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Eb.f source;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Eb.e sink;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final p073xb.a headersReader;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private u trailers;

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b¢\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lxb/b$a;", "LEb/A;", "<init>", "(Lxb/b;)V", "LEb/B;", "timeout", "()LEb/B;", "LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "Lza/G;", "c", "()V", "LEb/j;", "a", "LEb/j;", "getTimeout", "()LEb/j;", "", "b", "Z", "()Z", "h", "(Z)V", "closed", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private abstract class a implements A {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final j timeout;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean closed;
        final /* synthetic */ b c;

        public a(b this$0) {
            C1346t.f(this$0, "this$0");
            this.c = this$0;
            this.timeout = new j(this$0.source.getTimeout());
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        protected final boolean getClosed() {
            return this.closed;
        }

        public final void c() {
            if (this.c.state == 6) {
                return;
            }
            if (this.c.state != 5) {
                throw new IllegalStateException(C1346t.n("state: ", Integer.valueOf(this.c.state)));
            }
            this.c.r(this.timeout);
            this.c.state = 6;
        }

        protected final void h(boolean z) {
            this.closed = z;
        }

        @Override // Eb.A
        public long read(C0325d sink, long byteCount) throws IOException {
            C1346t.f(sink, "sink");
            try {
                return this.c.source.read(sink, byteCount);
            } catch (IOException e) {
                this.c.getConnection().z();
                c();
                throw e;
            }
        }

        @Override // Eb.A
        /* JADX INFO: renamed from: timeout */
        public B getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: renamed from: xb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lxb/b$b;", "LEb/y;", "<init>", "(Lxb/b;)V", "LEb/B;", "timeout", "()LEb/B;", "LEb/d;", "source", "", "byteCount", "Lza/G;", "R0", "(LEb/d;J)V", "flush", "()V", "close", "LEb/j;", "a", "LEb/j;", "", "b", "Z", "closed", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class C0211b implements y {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final j timeout;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean closed;
        final /* synthetic */ b c;

        public C0211b(b this$0) {
            C1346t.f(this$0, "this$0");
            this.c = this$0;
            this.timeout = new j(this$0.sink.getTimeout());
        }

        @Override // Eb.y
        public void R0(C0325d source, long byteCount) throws IOException {
            C1346t.f(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (byteCount == 0) {
                return;
            }
            this.c.sink.G0(byteCount);
            this.c.sink.I("\r\n");
            this.c.sink.R0(source, byteCount);
            this.c.sink.I("\r\n");
        }

        @Override // Eb.y, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.c.sink.I("0\r\n\r\n");
            this.c.r(this.timeout);
            this.c.state = 3;
        }

        @Override // Eb.y, java.io.Flushable
        public synchronized void flush() {
            if (this.closed) {
                return;
            }
            this.c.sink.flush();
        }

        @Override // Eb.y
        /* JADX INFO: renamed from: timeout */
        public B getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lxb/b$c;", "Lxb/b$a;", "Lxb/b;", "Lqb/v;", "url", "<init>", "(Lxb/b;Lqb/v;)V", "Lza/G;", "i", "()V", "LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "close", "d", "Lqb/v;", "e", "J", "bytesRemainingInChunk", "", "f", "Z", "hasMoreChunks", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class c extends a {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final v url;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private long bytesRemainingInChunk;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private boolean hasMoreChunks;
        final /* synthetic */ b g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b this$0, v url) {
            super(this$0);
            C1346t.f(this$0, "this$0");
            C1346t.f(url, "url");
            this.g = this$0;
            this.url = url;
            this.bytesRemainingInChunk = -1L;
            this.hasMoreChunks = true;
        }

        private final void i() throws IOException {
            if (this.bytesRemainingInChunk != -1) {
                this.g.source.S();
            }
            try {
                this.bytesRemainingInChunk = this.g.source.S0();
                String string = s.d1(this.g.source.S()).toString();
                if (this.bytesRemainingInChunk < 0 || (string.length() > 0 && !s.N(string, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + string + '\"');
                }
                if (this.bytesRemainingInChunk == 0) {
                    this.hasMoreChunks = false;
                    b bVar = this.g;
                    bVar.trailers = bVar.headersReader.a();
                    z zVar = this.g.client;
                    C1346t.c(zVar);
                    n cookieJar = zVar.getCookieJar();
                    v vVar = this.url;
                    u uVar = this.g.trailers;
                    C1346t.c(uVar);
                    p069wb.e.f(cookieJar, vVar, uVar);
                    c();
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.hasMoreChunks && !p053rb.d.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.g.getConnection().z();
                c();
            }
            h(true);
        }

        @Override // xb.b.a, Eb.A
        public long read(C0325d sink, long byteCount) throws IOException {
            C1346t.f(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(C1346t.n("byteCount < 0: ", Long.valueOf(byteCount)).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (!this.hasMoreChunks) {
                return -1L;
            }
            long j = this.bytesRemainingInChunk;
            if (j == 0 || j == -1) {
                i();
                if (!this.hasMoreChunks) {
                    return -1L;
                }
            }
            long j2 = super.read(sink, Math.min(byteCount, this.bytesRemainingInChunk));
            if (j2 != -1) {
                this.bytesRemainingInChunk -= j2;
                return j2;
            }
            this.g.getConnection().z();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            c();
            throw protocolException;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lxb/b$e;", "Lxb/b$a;", "Lxb/b;", "", "bytesRemaining", "<init>", "(Lxb/b;J)V", "LEb/d;", "sink", "byteCount", "read", "(LEb/d;J)J", "Lza/G;", "close", "()V", "d", "J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class e extends a {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private long bytesRemaining;
        final /* synthetic */ b e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(b this$0, long j) {
            super(this$0);
            C1346t.f(this$0, "this$0");
            this.e = this$0;
            this.bytesRemaining = j;
            if (j == 0) {
                c();
            }
        }

        @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.bytesRemaining != 0 && !p053rb.d.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.e.getConnection().z();
                c();
            }
            h(true);
        }

        @Override // xb.b.a, Eb.A
        public long read(C0325d sink, long byteCount) throws IOException {
            C1346t.f(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(C1346t.n("byteCount < 0: ", Long.valueOf(byteCount)).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            long j = this.bytesRemaining;
            if (j == 0) {
                return -1L;
            }
            long j2 = super.read(sink, Math.min(j, byteCount));
            if (j2 == -1) {
                this.e.getConnection().z();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                c();
                throw protocolException;
            }
            long j3 = this.bytesRemaining - j2;
            this.bytesRemaining = j3;
            if (j3 == 0) {
                c();
            }
            return j2;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lxb/b$f;", "LEb/y;", "<init>", "(Lxb/b;)V", "LEb/B;", "timeout", "()LEb/B;", "LEb/d;", "source", "", "byteCount", "Lza/G;", "R0", "(LEb/d;J)V", "flush", "()V", "close", "LEb/j;", "a", "LEb/j;", "", "b", "Z", "closed", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class f implements y {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final j timeout;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean closed;
        final /* synthetic */ b c;

        public f(b this$0) {
            C1346t.f(this$0, "this$0");
            this.c = this$0;
            this.timeout = new j(this$0.sink.getTimeout());
        }

        @Override // Eb.y
        public void R0(C0325d source, long byteCount) throws IOException {
            C1346t.f(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            p053rb.d.l(source.getSize(), 0L, byteCount);
            this.c.sink.R0(source, byteCount);
        }

        @Override // Eb.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.c.r(this.timeout);
            this.c.state = 3;
        }

        @Override // Eb.y, java.io.Flushable
        public void flush() throws IOException {
            if (this.closed) {
                return;
            }
            this.c.sink.flush();
        }

        @Override // Eb.y
        /* JADX INFO: renamed from: timeout */
        public B getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lxb/b$g;", "Lxb/b$a;", "Lxb/b;", "<init>", "(Lxb/b;)V", "LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "Lza/G;", "close", "()V", "", "d", "Z", "inputExhausted", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class g extends a {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean inputExhausted;
        final /* synthetic */ b e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(b this$0) {
            super(this$0);
            C1346t.f(this$0, "this$0");
            this.e = this$0;
        }

        @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (!this.inputExhausted) {
                c();
            }
            h(true);
        }

        @Override // xb.b.a, Eb.A
        public long read(C0325d sink, long byteCount) throws IOException {
            C1346t.f(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(C1346t.n("byteCount < 0: ", Long.valueOf(byteCount)).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (this.inputExhausted) {
                return -1L;
            }
            long j = super.read(sink, byteCount);
            if (j != -1) {
                return j;
            }
            this.inputExhausted = true;
            c();
            return -1L;
        }
    }

    public b(z zVar, p065vb.f connection, Eb.f source, Eb.e sink) {
        C1346t.f(connection, "connection");
        C1346t.f(source, "source");
        C1346t.f(sink, "sink");
        this.client = zVar;
        this.connection = connection;
        this.source = source;
        this.sink = sink;
        this.headersReader = new p073xb.a(source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(j timeout) {
        B delegate = timeout.getDelegate();
        timeout.j(B.e);
        delegate.a();
        delegate.b();
    }

    private final boolean s(p050qb.B b) {
        return s.z("chunked", b.d("Transfer-Encoding"), true);
    }

    private final boolean t(D d) {
        return s.z("chunked", D.P(d, "Transfer-Encoding", null, 2, null), true);
    }

    private final y u() {
        int i = this.state;
        if (i != 1) {
            throw new IllegalStateException(C1346t.n("state: ", Integer.valueOf(i)).toString());
        }
        this.state = 2;
        return new C0211b(this);
    }

    private final A v(v url) {
        int i = this.state;
        if (i != 4) {
            throw new IllegalStateException(C1346t.n("state: ", Integer.valueOf(i)).toString());
        }
        this.state = 5;
        return new c(this, url);
    }

    private final A w(long length) {
        int i = this.state;
        if (i != 4) {
            throw new IllegalStateException(C1346t.n("state: ", Integer.valueOf(i)).toString());
        }
        this.state = 5;
        return new e(this, length);
    }

    private final y x() {
        int i = this.state;
        if (i != 1) {
            throw new IllegalStateException(C1346t.n("state: ", Integer.valueOf(i)).toString());
        }
        this.state = 2;
        return new f(this);
    }

    private final A y() {
        int i = this.state;
        if (i != 4) {
            throw new IllegalStateException(C1346t.n("state: ", Integer.valueOf(i)).toString());
        }
        this.state = 5;
        getConnection().z();
        return new g(this);
    }

    public final void A(u headers, String requestLine) {
        C1346t.f(headers, "headers");
        C1346t.f(requestLine, "requestLine");
        int i = this.state;
        if (i != 0) {
            throw new IllegalStateException(C1346t.n("state: ", Integer.valueOf(i)).toString());
        }
        this.sink.I(requestLine).I("\r\n");
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.sink.I(headers.d(i2)).I(": ").I(headers.i(i2)).I("\r\n");
        }
        this.sink.I("\r\n");
        this.state = 1;
    }

    @Override // p069wb.d
    public void a() {
        this.sink.flush();
    }

    @Override // p069wb.d
    public y b(p050qb.B request, long contentLength) throws ProtocolException {
        C1346t.f(request, "request");
        if (request.getBody() != null && request.getBody().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (s(request)) {
            return u();
        }
        if (contentLength != -1) {
            return x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // p069wb.d
    /* JADX INFO: renamed from: c, reason: from getter */
    public p065vb.f getConnection() {
        return this.connection;
    }

    @Override // p069wb.d
    public void cancel() {
        getConnection().e();
    }

    @Override // p069wb.d
    public long d(D response) {
        C1346t.f(response, "response");
        if (!p069wb.e.b(response)) {
            return 0L;
        }
        if (t(response)) {
            return -1L;
        }
        return p053rb.d.v(response);
    }

    @Override // p069wb.d
    public void e(p050qb.B request) {
        C1346t.f(request, "request");
        i iVar = i.a;
        Proxy.Type type = getConnection().getRoute().getProxy().type();
        C1346t.e(type, "connection.route().proxy.type()");
        A(request.getHeaders(), iVar.a(request, type));
    }

    @Override // p069wb.d
    public D.a f(boolean expectContinue) {
        int i = this.state;
        if (i != 1 && i != 3) {
            throw new IllegalStateException(C1346t.n("state: ", Integer.valueOf(i)).toString());
        }
        try {
            k kVarA = k.INSTANCE.a(this.headersReader.b());
            D.a aVarL = new D.a().q(kVarA.protocol).g(kVarA.code).n(kVarA.message).l(this.headersReader.a());
            if (expectContinue && kVarA.code == 100) {
                return null;
            }
            if (kVarA.code == 100) {
                this.state = 3;
                return aVarL;
            }
            this.state = 4;
            return aVarL;
        } catch (EOFException e2) {
            throw new IOException(C1346t.n("unexpected end of stream on ", getConnection().getRoute().getAddress().getUrl().p()), e2);
        }
    }

    @Override // p069wb.d
    public void g() throws IOException {
        this.sink.flush();
    }

    @Override // p069wb.d
    public A h(D response) {
        C1346t.f(response, "response");
        if (!p069wb.e.b(response)) {
            return w(0L);
        }
        if (t(response)) {
            return v(response.getRequest().getUrl());
        }
        long jV = p053rb.d.v(response);
        return jV != -1 ? w(jV) : y();
    }

    public final void z(D response) {
        C1346t.f(response, "response");
        long jV = p053rb.d.v(response);
        if (jV == -1) {
            return;
        }
        A aW = w(jV);
        p053rb.d.L(aW, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        aW.close();
    }
}
