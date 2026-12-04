package p076yb;

import Eb.A;
import Eb.B;
import Eb.C0324c;
import Eb.C0325d;
import Eb.f;
import Eb.y;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import okhttp3.internal.http2.StreamResetException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p050qb.u;
import p079za.G;

/* JADX INFO: compiled from: Http2Stream.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 T2\u00020\u0001:\u0004.*0\u001eB3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b)\u0010!J\u000f\u0010*\u001a\u00020\u001dH\u0000¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001dH\u0000¢\u0006\u0004\b0\u0010+J\u000f\u00101\u001a\u00020\u001dH\u0000¢\u0006\u0004\b1\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\b6\u00107R*\u0010=\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010/R*\u0010@\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00109\u001a\u0004\b>\u0010;\"\u0004\b?\u0010/R*\u0010C\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00109\u001a\u0004\bA\u0010;\"\u0004\bB\u0010/R*\u0010F\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b \u00109\u001a\u0004\bD\u0010;\"\u0004\bE\u0010/R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\t0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010HR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001e\u0010#\u001a\u00060MR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001e\u0010V\u001a\u00060RR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010S\u001a\u0004\bT\u0010UR\u001e\u0010[\u001a\u00060WR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010X\u001a\u0004\bY\u0010ZR\u001e\u0010]\u001a\u00060WR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010X\u001a\u0004\b\\\u0010ZR$\u0010\u000e\u001a\u0004\u0018\u00010\r8@@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010^\u001a\u0004\bJ\u0010_\"\u0004\b`\u0010!R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010a\u001a\u0004\bN\u0010b\"\u0004\bc\u0010dR\u0011\u0010g\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0011\u0010i\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bh\u0010f¨\u0006j"}, d2 = {"Lyb/h;", "", "", "id", "Lyb/e;", "connection", "", "outFinished", "inFinished", "Lqb/u;", "headers", "<init>", "(ILyb/e;ZZLqb/u;)V", "Lyb/a;", "errorCode", "Ljava/io/IOException;", "errorException", "e", "(Lyb/a;Ljava/io/IOException;)Z", "E", "()Lqb/u;", "LEb/B;", "v", "()LEb/B;", "G", "LEb/y;", "n", "()LEb/y;", "rstStatusCode", "Lza/G;", "d", "(Lyb/a;Ljava/io/IOException;)V", "f", "(Lyb/a;)V", "LEb/f;", "source", "length", "w", "(LEb/f;I)V", "x", "(Lqb/u;Z)V", "y", "b", "()V", "", "delta", "a", "(J)V", "c", "F", "I", "j", "()I", "Lyb/e;", "g", "()Lyb/e;", "<set-?>", "J", "l", "()J", "C", "readBytesTotal", "k", "B", "readBytesAcknowledged", "r", "D", "writeBytesTotal", "q", "setWriteBytesMaximum$okhttp", "writeBytesMaximum", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "headersQueue", "h", "Z", "hasResponseHeaders", "Lyb/h$c;", "i", "Lyb/h$c;", "p", "()Lyb/h$c;", "Lyb/h$b;", "Lyb/h$b;", "o", "()Lyb/h$b;", "sink", "Lyb/h$d;", "Lyb/h$d;", "m", "()Lyb/h$d;", "readTimeout", "s", "writeTimeout", "Lyb/a;", "()Lyb/a;", "z", "Ljava/io/IOException;", "()Ljava/io/IOException;", "A", "(Ljava/io/IOException;)V", "u", "()Z", "isOpen", "t", "isLocallyInitiated", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final e connection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private long readBytesTotal;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long readBytesAcknowledged;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long writeBytesTotal;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long writeBytesMaximum;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ArrayDeque<u> headersQueue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean hasResponseHeaders;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final c source;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final b sink;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final d readTimeout;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final d writeTimeout;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private a errorCode;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private IOException errorException;

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\tR\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010'\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b&\u0010\t¨\u0006("}, d2 = {"Lyb/h$b;", "LEb/y;", "", "finished", "<init>", "(Lyb/h;Z)V", "outFinishedOnLastFrame", "Lza/G;", "a", "(Z)V", "LEb/d;", "source", "", "byteCount", "R0", "(LEb/d;J)V", "flush", "()V", "LEb/B;", "timeout", "()LEb/B;", "close", "Z", "h", "()Z", "setFinished", "b", "LEb/d;", "sendBuffer", "Lqb/u;", "c", "Lqb/u;", "getTrailers", "()Lqb/u;", "setTrailers", "(Lqb/u;)V", "trailers", "d", "i", "closed", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b implements y {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private boolean finished;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final C0325d sendBuffer;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private u trailers;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean closed;
        final /* synthetic */ h e;

        public b(h this$0, boolean z) {
            C1346t.f(this$0, "this$0");
            this.e = this$0;
            this.finished = z;
            this.sendBuffer = new C0325d();
        }

        private final void a(boolean outFinishedOnLastFrame) throws IOException {
            long jMin;
            boolean z;
            h hVar = this.e;
            synchronized (hVar) {
                try {
                    hVar.getWriteTimeout().v();
                    while (hVar.getWriteBytesTotal() >= hVar.getWriteBytesMaximum() && !getFinished() && !getClosed() && hVar.h() == null) {
                        try {
                            hVar.F();
                        } catch (Throwable th) {
                            hVar.getWriteTimeout().C();
                            throw th;
                        }
                    }
                    hVar.getWriteTimeout().C();
                    hVar.c();
                    jMin = Math.min(hVar.getWriteBytesMaximum() - hVar.getWriteBytesTotal(), this.sendBuffer.getSize());
                    hVar.D(hVar.getWriteBytesTotal() + jMin);
                    z = outFinishedOnLastFrame && jMin == this.sendBuffer.getSize();
                    G g = G.a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.e.getWriteTimeout().v();
            try {
                this.e.getConnection().u1(this.e.getId(), z, this.sendBuffer, jMin);
            } finally {
                this.e.getWriteTimeout().C();
            }
        }

        @Override // Eb.y
        public void R0(C0325d source, long byteCount) throws IOException {
            C1346t.f(source, "source");
            h hVar = this.e;
            if (!p053rb.d.h || !Thread.holdsLock(hVar)) {
                this.sendBuffer.R0(source, byteCount);
                while (this.sendBuffer.getSize() >= 16384) {
                    a(false);
                }
            } else {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + hVar);
            }
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        @Override // Eb.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            h hVar = this.e;
            if (p053rb.d.h && Thread.holdsLock(hVar)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + hVar);
            }
            h hVar2 = this.e;
            synchronized (hVar2) {
                if (getClosed()) {
                    return;
                }
                boolean z = hVar2.h() == null;
                G g = G.a;
                if (!this.e.getSink().finished) {
                    boolean z2 = this.sendBuffer.getSize() > 0;
                    if (this.trailers != null) {
                        while (this.sendBuffer.getSize() > 0) {
                            a(false);
                        }
                        e connection = this.e.getConnection();
                        int id = this.e.getId();
                        u uVar = this.trailers;
                        C1346t.c(uVar);
                        connection.v1(id, z, p053rb.d.O(uVar));
                    } else if (z2) {
                        while (this.sendBuffer.getSize() > 0) {
                            a(true);
                        }
                    } else if (z) {
                        this.e.getConnection().u1(this.e.getId(), true, null, 0L);
                    }
                }
                synchronized (this.e) {
                    i(true);
                    G g2 = G.a;
                }
                this.e.getConnection().flush();
                this.e.b();
            }
        }

        @Override // Eb.y, java.io.Flushable
        public void flush() throws IOException {
            h hVar = this.e;
            if (p053rb.d.h && Thread.holdsLock(hVar)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + hVar);
            }
            h hVar2 = this.e;
            synchronized (hVar2) {
                hVar2.c();
                G g = G.a;
            }
            while (this.sendBuffer.getSize() > 0) {
                a(false);
                this.e.getConnection().flush();
            }
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }

        public final void i(boolean z) {
            this.closed = z;
        }

        @Override // Eb.y
        /* JADX INFO: renamed from: timeout */
        public B getTimeout() {
            return this.e.getWriteTimeout();
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010'\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00102\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001c\u001a\u0004\b\u0019\u0010\u001e\"\u0004\b1\u0010 ¨\u00063"}, d2 = {"Lyb/h$c;", "LEb/A;", "", "maxByteCount", "", "finished", "<init>", "(Lyb/h;JZ)V", "read", "Lza/G;", "P", "(J)V", "LEb/d;", "sink", "byteCount", "(LEb/d;J)J", "LEb/f;", "source", "k", "(LEb/f;J)V", "LEb/B;", "timeout", "()LEb/B;", "close", "()V", "a", "J", "b", "Z", "c", "()Z", "G", "(Z)V", "LEb/d;", "i", "()LEb/d;", "receiveBuffer", "d", "h", "readBuffer", "Lqb/u;", "e", "Lqb/u;", "getTrailers", "()Lqb/u;", "O", "(Lqb/u;)V", "trailers", "f", "E", "closed", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class c implements A {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long maxByteCount;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean finished;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final C0325d receiveBuffer;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final C0325d readBuffer;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private u trailers;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private boolean closed;
        final /* synthetic */ h g;

        public c(h this$0, long j, boolean z) {
            C1346t.f(this$0, "this$0");
            this.g = this$0;
            this.maxByteCount = j;
            this.finished = z;
            this.receiveBuffer = new C0325d();
            this.readBuffer = new C0325d();
        }

        private final void P(long read) {
            h hVar = this.g;
            if (!p053rb.d.h || !Thread.holdsLock(hVar)) {
                this.g.getConnection().t1(read);
                return;
            }
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + hVar);
        }

        public final void E(boolean z) {
            this.closed = z;
        }

        public final void G(boolean z) {
            this.finished = z;
        }

        public final void O(u uVar) {
            this.trailers = uVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }

        @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long size;
            h hVar = this.g;
            synchronized (hVar) {
                E(true);
                size = getReadBuffer().getSize();
                getReadBuffer().U();
                hVar.notifyAll();
                G g = G.a;
            }
            if (size > 0) {
                P(size);
            }
            this.g.b();
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final C0325d getReadBuffer() {
            return this.readBuffer;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final C0325d getReceiveBuffer() {
            return this.receiveBuffer;
        }

        public final void k(f source, long byteCount) throws IOException {
            boolean finished;
            boolean z;
            long size;
            C1346t.f(source, "source");
            h hVar = this.g;
            if (p053rb.d.h && Thread.holdsLock(hVar)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + hVar);
            }
            while (byteCount > 0) {
                synchronized (this.g) {
                    finished = getFinished();
                    z = getReadBuffer().getSize() + byteCount > this.maxByteCount;
                    G g = G.a;
                }
                if (z) {
                    source.l(byteCount);
                    this.g.f(a.FLOW_CONTROL_ERROR);
                    return;
                }
                if (finished) {
                    source.l(byteCount);
                    return;
                }
                long j = source.read(this.receiveBuffer, byteCount);
                if (j == -1) {
                    throw new EOFException();
                }
                byteCount -= j;
                h hVar2 = this.g;
                synchronized (hVar2) {
                    try {
                        if (getClosed()) {
                            size = getReceiveBuffer().getSize();
                            getReceiveBuffer().U();
                        } else {
                            boolean z2 = getReadBuffer().getSize() == 0;
                            getReadBuffer().h0(getReceiveBuffer());
                            if (z2) {
                                hVar2.notifyAll();
                            }
                            size = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (size > 0) {
                    P(size);
                }
            }
        }

        @Override // Eb.A
        public long read(C0325d sink, long byteCount) throws IOException {
            IOException errorException;
            boolean z;
            long j;
            C1346t.f(sink, "sink");
            long j2 = 0;
            if (byteCount < 0) {
                throw new IllegalArgumentException(C1346t.n("byteCount < 0: ", Long.valueOf(byteCount)).toString());
            }
            while (true) {
                h hVar = this.g;
                synchronized (hVar) {
                    hVar.getReadTimeout().v();
                    try {
                        if (hVar.h() != null) {
                            errorException = hVar.getErrorException();
                            if (errorException == null) {
                                a aVarH = hVar.h();
                                C1346t.c(aVarH);
                                errorException = new StreamResetException(aVarH);
                            }
                        } else {
                            errorException = null;
                        }
                        if (getClosed()) {
                            throw new IOException("stream closed");
                        }
                        z = false;
                        if (getReadBuffer().getSize() > j2) {
                            j = getReadBuffer().read(sink, Math.min(byteCount, getReadBuffer().getSize()));
                            hVar.C(hVar.getReadBytesTotal() + j);
                            long readBytesTotal = hVar.getReadBytesTotal() - hVar.getReadBytesAcknowledged();
                            if (errorException == null && readBytesTotal >= hVar.getConnection().getOkHttpSettings().c() / 2) {
                                hVar.getConnection().z1(hVar.getId(), readBytesTotal);
                                hVar.B(hVar.getReadBytesTotal());
                            }
                        } else {
                            if (!getFinished() && errorException == null) {
                                hVar.F();
                                z = true;
                            }
                            j = -1;
                        }
                        hVar.getReadTimeout().C();
                        G g = G.a;
                    } catch (Throwable th) {
                        hVar.getReadTimeout().C();
                        throw th;
                    }
                    throw th;
                }
                if (!z) {
                    if (j != -1) {
                        P(j);
                        return j;
                    }
                    if (errorException == null) {
                        return -1L;
                    }
                    throw errorException;
                }
                j2 = 0;
            }
        }

        @Override // Eb.A
        /* JADX INFO: renamed from: timeout */
        public B getTimeout() {
            return this.g.getReadTimeout();
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lyb/h$d;", "LEb/c;", "<init>", "(Lyb/h;)V", "Lza/G;", "B", "()V", "Ljava/io/IOException;", "cause", "x", "(Ljava/io/IOException;)Ljava/io/IOException;", "C", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class d extends C0324c {
        final /* synthetic */ h o;

        public d(h this$0) {
            C1346t.f(this$0, "this$0");
            this.o = this$0;
        }

        @Override // Eb.C0324c
        protected void B() {
            this.o.f(a.CANCEL);
            this.o.getConnection().m1();
        }

        public final void C() throws IOException {
            if (w()) {
                throw x(null);
            }
        }

        @Override // Eb.C0324c
        protected IOException x(IOException cause) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (cause != null) {
                socketTimeoutException.initCause(cause);
            }
            return socketTimeoutException;
        }
    }

    public h(int i, e connection, boolean z, boolean z2, u uVar) {
        C1346t.f(connection, "connection");
        this.id = i;
        this.connection = connection;
        this.writeBytesMaximum = connection.getPeerSettings().c();
        ArrayDeque<u> arrayDeque = new ArrayDeque<>();
        this.headersQueue = arrayDeque;
        this.source = new c(this, connection.getOkHttpSettings().c(), z2);
        this.sink = new b(this, z);
        this.readTimeout = new d(this);
        this.writeTimeout = new d(this);
        if (uVar == null) {
            if (!t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (t()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(uVar);
        }
    }

    private final boolean e(a errorCode, IOException errorException) {
        if (p053rb.d.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (h() != null) {
                return false;
            }
            if (getSource().getFinished() && getSink().getFinished()) {
                return false;
            }
            z(errorCode);
            A(errorException);
            notifyAll();
            G g = G.a;
            this.connection.l1(this.id);
            return true;
        }
    }

    public final void A(IOException iOException) {
        this.errorException = iOException;
    }

    public final void B(long j) {
        this.readBytesAcknowledged = j;
    }

    public final void C(long j) {
        this.readBytesTotal = j;
    }

    public final void D(long j) {
        this.writeBytesTotal = j;
    }

    public final synchronized u E() throws IOException {
        u uVarRemoveFirst;
        this.readTimeout.v();
        while (this.headersQueue.isEmpty() && this.errorCode == null) {
            try {
                F();
            } catch (Throwable th) {
                this.readTimeout.C();
                throw th;
            }
        }
        this.readTimeout.C();
        if (this.headersQueue.isEmpty()) {
            IOException iOException = this.errorException;
            if (iOException != null) {
                throw iOException;
            }
            a aVar = this.errorCode;
            C1346t.c(aVar);
            throw new StreamResetException(aVar);
        }
        uVarRemoveFirst = this.headersQueue.removeFirst();
        C1346t.e(uVarRemoveFirst, "headersQueue.removeFirst()");
        return uVarRemoveFirst;
    }

    public final void F() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final B G() {
        return this.writeTimeout;
    }

    public final void a(long delta) {
        this.writeBytesMaximum += delta;
        if (delta > 0) {
            notifyAll();
        }
    }

    public final void b() throws IOException {
        boolean z;
        boolean zU;
        if (p053rb.d.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z = !getSource().getFinished() && getSource().getClosed() && (getSink().getFinished() || getSink().getClosed());
                zU = u();
                G g = G.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            d(a.CANCEL, null);
        } else {
            if (zU) {
                return;
            }
            this.connection.l1(this.id);
        }
    }

    public final void c() throws IOException {
        if (this.sink.getClosed()) {
            throw new IOException("stream closed");
        }
        if (this.sink.getFinished()) {
            throw new IOException("stream finished");
        }
        if (this.errorCode != null) {
            IOException iOException = this.errorException;
            if (iOException != null) {
                throw iOException;
            }
            a aVar = this.errorCode;
            C1346t.c(aVar);
            throw new StreamResetException(aVar);
        }
    }

    public final void d(a rstStatusCode, IOException errorException) throws IOException {
        C1346t.f(rstStatusCode, "rstStatusCode");
        if (e(rstStatusCode, errorException)) {
            this.connection.x1(this.id, rstStatusCode);
        }
    }

    public final void f(a errorCode) {
        C1346t.f(errorCode, "errorCode");
        if (e(errorCode, null)) {
            this.connection.y1(this.id, errorCode);
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final e getConnection() {
        return this.connection;
    }

    public final synchronized a h() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final IOException getErrorException() {
        return this.errorException;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final d getReadTimeout() {
        return this.readTimeout;
    }

    public final y n() {
        synchronized (this) {
            try {
                if (!this.hasResponseHeaders && !t()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                G g = G.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.sink;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final b getSink() {
        return this.sink;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final c getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final d getWriteTimeout() {
        return this.writeTimeout;
    }

    public final boolean t() {
        return this.connection.getClient() == ((this.id & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.errorCode != null) {
                return false;
            }
            if (this.source.getFinished() || this.source.getClosed()) {
                if ((this.sink.getFinished() || this.sink.getClosed()) && this.hasResponseHeaders) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final B v() {
        return this.readTimeout;
    }

    public final void w(f source, int length) throws IOException {
        C1346t.f(source, "source");
        if (!p053rb.d.h || !Thread.holdsLock(this)) {
            this.source.k(source, length);
            return;
        }
        throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
    }

    public final void x(u headers, boolean inFinished) {
        boolean zU;
        C1346t.f(headers, "headers");
        if (p053rb.d.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.hasResponseHeaders && inFinished) {
                    getSource().O(headers);
                } else {
                    this.hasResponseHeaders = true;
                    this.headersQueue.add(headers);
                }
                if (inFinished) {
                    getSource().G(true);
                }
                zU = u();
                notifyAll();
                G g = G.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            return;
        }
        this.connection.l1(this.id);
    }

    public final synchronized void y(a errorCode) {
        C1346t.f(errorCode, "errorCode");
        if (this.errorCode == null) {
            this.errorCode = errorCode;
            notifyAll();
        }
    }

    public final void z(a aVar) {
        this.errorCode = aVar;
    }
}
