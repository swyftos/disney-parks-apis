package p065vb;

import Eb.A;
import Eb.C0325d;
import Eb.h;
import Eb.i;
import Eb.n;
import Eb.y;
import java.io.IOException;
import java.net.ProtocolException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p050qb.B;
import p050qb.C;
import p050qb.D;
import p050qb.E;
import p050qb.r;
import p069wb.d;

/* JADX INFO: compiled from: Exchange.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00020)B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\r\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u000e¢\u0006\u0004\b(\u0010\u001bJ\r\u0010)\u001a\u00020\u000e¢\u0006\u0004\b)\u0010\u001bJ\r\u0010*\u001a\u00020\u000e¢\u0006\u0004\b*\u0010\u001bJ9\u00100\u001a\u00028\u0000\"\n\b\u0000\u0010+*\u0004\u0018\u00010\f2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000e¢\u0006\u0004\b2\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u00109\u001a\u0004\b:\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010<R$\u0010A\u001a\u00020\u00152\u0006\u0010=\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010F\u001a\u00020B8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010@¨\u0006I"}, d2 = {"Lvb/c;", "", "Lvb/e;", "call", "Lqb/r;", "eventListener", "Lvb/d;", "finder", "Lwb/d;", "codec", "<init>", "(Lvb/e;Lqb/r;Lvb/d;Lwb/d;)V", "Ljava/io/IOException;", "e", "Lza/G;", "s", "(Ljava/io/IOException;)V", "Lqb/B;", "request", "t", "(Lqb/B;)V", "", "duplex", "LEb/y;", "c", "(Lqb/B;Z)LEb/y;", "f", "()V", "r", "expectContinue", "Lqb/D$a;", "p", "(Z)Lqb/D$a;", "Lqb/D;", "response", "q", "(Lqb/D;)V", "Lqb/E;", "o", "(Lqb/D;)Lqb/E;", "m", "b", "d", "E", "", "bytesRead", "responseDone", "requestDone", "a", "(JZZLjava/io/IOException;)Ljava/io/IOException;", "n", "Lvb/e;", "g", "()Lvb/e;", "Lqb/r;", "i", "()Lqb/r;", "Lvb/d;", "j", "()Lvb/d;", "Lwb/d;", "<set-?>", "Z", "l", "()Z", "isDuplex", "Lvb/f;", "Lvb/f;", "h", "()Lvb/f;", "connection", "k", "isCoalescedConnection", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e call;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final r eventListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final d finder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final d codec;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isDuplex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final f connection;

    /* JADX INFO: compiled from: Exchange.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00028\u0000\"\n\b\u0000\u0010\t*\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0016\u0010\u001e\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001a¨\u0006\u001f"}, d2 = {"Lvb/c$a;", "LEb/h;", "LEb/y;", "delegate", "", "contentLength", "<init>", "(Lvb/c;LEb/y;J)V", "Ljava/io/IOException;", "E", "e", "a", "(Ljava/io/IOException;)Ljava/io/IOException;", "LEb/d;", "source", "byteCount", "Lza/G;", "R0", "(LEb/d;J)V", "flush", "()V", "close", "b", "J", "", "c", "Z", "completed", "d", "bytesReceived", "closed", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class a extends h {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long contentLength;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean completed;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private long bytesReceived;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private boolean closed;
        final /* synthetic */ c f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c this$0, y delegate, long j) {
            super(delegate);
            C1346t.f(this$0, "this$0");
            C1346t.f(delegate, "delegate");
            this.f = this$0;
            this.contentLength = j;
        }

        private final <E extends IOException> E a(E e) {
            if (this.completed) {
                return e;
            }
            this.completed = true;
            return (E) this.f.a(this.bytesReceived, false, true, e);
        }

        @Override // Eb.h, Eb.y
        public void R0(C0325d source, long byteCount) throws IOException {
            C1346t.f(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            long j = this.contentLength;
            if (j == -1 || this.bytesReceived + byteCount <= j) {
                try {
                    super.R0(source, byteCount);
                    this.bytesReceived += byteCount;
                    return;
                } catch (IOException e) {
                    throw a(e);
                }
            }
            throw new ProtocolException("expected " + this.contentLength + " bytes but received " + (this.bytesReceived + byteCount));
        }

        @Override // Eb.h, Eb.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            long j = this.contentLength;
            if (j != -1 && this.bytesReceived != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // Eb.h, Eb.y, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw a(e);
            }
        }
    }

    /* JADX INFO: compiled from: Exchange.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00028\u0000\"\n\b\u0000\u0010\u0011*\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001f"}, d2 = {"Lvb/c$b;", "LEb/i;", "LEb/A;", "delegate", "", "contentLength", "<init>", "(Lvb/c;LEb/A;J)V", "LEb/d;", "sink", "byteCount", "read", "(LEb/d;J)J", "Lza/G;", "close", "()V", "Ljava/io/IOException;", "E", "e", "a", "(Ljava/io/IOException;)Ljava/io/IOException;", "J", "b", "bytesReceived", "", "c", "Z", "invokeStartEvent", "d", "completed", "closed", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long contentLength;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private long bytesReceived;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean invokeStartEvent;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean completed;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private boolean closed;
        final /* synthetic */ c f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c this$0, A delegate, long j) {
            super(delegate);
            C1346t.f(this$0, "this$0");
            C1346t.f(delegate, "delegate");
            this.f = this$0;
            this.contentLength = j;
            this.invokeStartEvent = true;
            if (j == 0) {
                a(null);
            }
        }

        public final <E extends IOException> E a(E e) {
            if (this.completed) {
                return e;
            }
            this.completed = true;
            if (e == null && this.invokeStartEvent) {
                this.invokeStartEvent = false;
                this.f.getEventListener().v(this.f.getCall());
            }
            return (E) this.f.a(this.bytesReceived, true, false, e);
        }

        @Override // Eb.i, Eb.A, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // Eb.i, Eb.A
        public long read(C0325d sink, long byteCount) throws IOException {
            C1346t.f(sink, "sink");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            try {
                long j = delegate().read(sink, byteCount);
                if (this.invokeStartEvent) {
                    this.invokeStartEvent = false;
                    this.f.getEventListener().v(this.f.getCall());
                }
                if (j == -1) {
                    a(null);
                    return -1L;
                }
                long j2 = this.bytesReceived + j;
                long j3 = this.contentLength;
                if (j3 != -1 && j2 > j3) {
                    throw new ProtocolException("expected " + this.contentLength + " bytes but received " + j2);
                }
                this.bytesReceived = j2;
                if (j2 == j3) {
                    a(null);
                }
                return j;
            } catch (IOException e) {
                throw a(e);
            }
        }
    }

    public c(e call, r eventListener, d finder, d codec) {
        C1346t.f(call, "call");
        C1346t.f(eventListener, "eventListener");
        C1346t.f(finder, "finder");
        C1346t.f(codec, "codec");
        this.call = call;
        this.eventListener = eventListener;
        this.finder = finder;
        this.codec = codec;
        this.connection = codec.getConnection();
    }

    private final void s(IOException e) {
        this.finder.h(e);
        this.codec.getConnection().H(this.call, e);
    }

    public final <E extends IOException> E a(long bytesRead, boolean responseDone, boolean requestDone, E e) {
        if (e != null) {
            s(e);
        }
        if (requestDone) {
            if (e != null) {
                this.eventListener.r(this.call, e);
            } else {
                this.eventListener.p(this.call, bytesRead);
            }
        }
        if (responseDone) {
            if (e != null) {
                this.eventListener.w(this.call, e);
            } else {
                this.eventListener.u(this.call, bytesRead);
            }
        }
        return (E) this.call.w(this, requestDone, responseDone, e);
    }

    public final void b() {
        this.codec.cancel();
    }

    public final y c(B request, boolean duplex) throws IOException {
        C1346t.f(request, "request");
        this.isDuplex = duplex;
        C body = request.getBody();
        C1346t.c(body);
        long jContentLength = body.contentLength();
        this.eventListener.q(this.call);
        return new a(this, this.codec.b(request, jContentLength), jContentLength);
    }

    public final void d() {
        this.codec.cancel();
        this.call.w(this, true, true, null);
    }

    public final void e() throws IOException {
        try {
            this.codec.a();
        } catch (IOException e) {
            this.eventListener.r(this.call, e);
            s(e);
            throw e;
        }
    }

    public final void f() throws IOException {
        try {
            this.codec.g();
        } catch (IOException e) {
            this.eventListener.r(this.call, e);
            s(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final e getCall() {
        return this.call;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final f getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final r getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final d getFinder() {
        return this.finder;
    }

    public final boolean k() {
        return !C1346t.a(this.finder.getAddress().getUrl().getHost(), this.connection.getRoute().getAddress().getUrl().getHost());
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsDuplex() {
        return this.isDuplex;
    }

    public final void m() {
        this.codec.getConnection().z();
    }

    public final void n() {
        this.call.w(this, true, false, null);
    }

    public final E o(D response) throws IOException {
        C1346t.f(response, "response");
        try {
            String strP = D.P(response, "Content-Type", null, 2, null);
            long jD = this.codec.d(response);
            return new p069wb.h(strP, jD, n.b(new b(this, this.codec.h(response), jD)));
        } catch (IOException e) {
            this.eventListener.w(this.call, e);
            s(e);
            throw e;
        }
    }

    public final D.a p(boolean expectContinue) throws IOException {
        try {
            D.a aVarF = this.codec.f(expectContinue);
            if (aVarF == null) {
                return aVarF;
            }
            aVarF.m(this);
            return aVarF;
        } catch (IOException e) {
            this.eventListener.w(this.call, e);
            s(e);
            throw e;
        }
    }

    public final void q(D response) {
        C1346t.f(response, "response");
        this.eventListener.x(this.call, response);
    }

    public final void r() {
        this.eventListener.y(this.call);
    }

    public final void t(B request) throws IOException {
        C1346t.f(request, "request");
        try {
            this.eventListener.t(this.call);
            this.codec.e(request);
            this.eventListener.s(this.call, request);
        } catch (IOException e) {
            this.eventListener.r(this.call, e);
            s(e);
            throw e;
        }
    }
}
