package p076yb;

import Eb.C0325d;
import Eb.e;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p053rb.d;

/* JADX INFO: compiled from: Http2Writer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0012\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0010J\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0014J%\u00100\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\f2\u0006\u00102\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00107\u001a\u00020\n¢\u0006\u0004\b8\u0010\u000eJ-\u0010;\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u0010J+\u0010?\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0016\u0010H\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010CR\u0017\u0010P\u001a\u00020K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lyb/i;", "Ljava/io/Closeable;", "LEb/e;", "sink", "", "client", "<init>", "(LEb/e;Z)V", "", "streamId", "", "byteCount", "Lza/G;", "Y", "(IJ)V", "c", "()V", "Lyb/l;", "peerSettings", "a", "(Lyb/l;)V", "promisedStreamId", "", "Lyb/b;", "requestHeaders", "Q", "(IILjava/util/List;)V", "flush", "Lyb/a;", "errorCode", "R", "(ILyb/a;)V", "O", "()I", "outFinished", "LEb/d;", "source", "h", "(ZILEb/d;I)V", "flags", "buffer", "i", "(IILEb/d;I)V", "settings", "T", "ack", "payload1", "payload2", "P", "(ZII)V", "lastGoodStreamId", "", "debugData", "E", "(ILyb/a;[B)V", "windowSizeIncrement", "U", "length", "type", "k", "(IIII)V", "close", "headerBlock", "G", "(ZILjava/util/List;)V", "LEb/e;", "b", "Z", "LEb/d;", "hpackBuffer", "d", "I", "maxFrameSize", "e", "closed", "Lyb/c$b;", "f", "Lyb/c$b;", "getHpackWriter", "()Lyb/c$b;", "hpackWriter", "g", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class i implements Closeable {
    private static final Logger h = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e sink;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final C0325d hpackBuffer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int maxFrameSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final c.b hpackWriter;

    public i(e sink, boolean z) {
        C1346t.f(sink, "sink");
        this.sink = sink;
        this.client = z;
        C0325d c0325d = new C0325d();
        this.hpackBuffer = c0325d;
        this.maxFrameSize = 16384;
        this.hpackWriter = new c.b(0, false, c0325d, 3, null);
    }

    private final void Y(int streamId, long byteCount) throws IOException {
        while (byteCount > 0) {
            long jMin = Math.min(this.maxFrameSize, byteCount);
            byteCount -= jMin;
            k(streamId, (int) jMin, 9, byteCount == 0 ? 4 : 0);
            this.sink.R0(this.hpackBuffer, jMin);
        }
    }

    public final synchronized void E(int lastGoodStreamId, a errorCode, byte[] debugData) throws IOException {
        try {
            C1346t.f(errorCode, "errorCode");
            C1346t.f(debugData, "debugData");
            if (this.closed) {
                throw new IOException("closed");
            }
            if (errorCode.getHttpCode() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            k(0, debugData.length + 8, 7, 0);
            this.sink.v(lastGoodStreamId);
            this.sink.v(errorCode.getHttpCode());
            if (!(debugData.length == 0)) {
                this.sink.X(debugData);
            }
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void G(boolean outFinished, int streamId, List<b> headerBlock) throws IOException {
        C1346t.f(headerBlock, "headerBlock");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.g(headerBlock);
        long size = this.hpackBuffer.getSize();
        long jMin = Math.min(this.maxFrameSize, size);
        int i = size == jMin ? 4 : 0;
        if (outFinished) {
            i |= 1;
        }
        k(streamId, (int) jMin, 1, i);
        this.sink.R0(this.hpackBuffer, jMin);
        if (size > jMin) {
            Y(streamId, size - jMin);
        }
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final int getMaxFrameSize() {
        return this.maxFrameSize;
    }

    public final synchronized void P(boolean ack, int payload1, int payload2) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        k(0, 8, 6, ack ? 1 : 0);
        this.sink.v(payload1);
        this.sink.v(payload2);
        this.sink.flush();
    }

    public final synchronized void Q(int streamId, int promisedStreamId, List<b> requestHeaders) throws IOException {
        C1346t.f(requestHeaders, "requestHeaders");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.g(requestHeaders);
        long size = this.hpackBuffer.getSize();
        int iMin = (int) Math.min(((long) this.maxFrameSize) - 4, size);
        long j = iMin;
        k(streamId, iMin + 4, 5, size == j ? 4 : 0);
        this.sink.v(promisedStreamId & Integer.MAX_VALUE);
        this.sink.R0(this.hpackBuffer, j);
        if (size > j) {
            Y(streamId, size - j);
        }
    }

    public final synchronized void R(int streamId, a errorCode) throws IOException {
        C1346t.f(errorCode, "errorCode");
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        k(streamId, 4, 3, 0);
        this.sink.v(errorCode.getHttpCode());
        this.sink.flush();
    }

    public final synchronized void T(l settings) throws IOException {
        int i;
        try {
            C1346t.f(settings, "settings");
            if (this.closed) {
                throw new IOException("closed");
            }
            int i2 = 0;
            k(0, settings.i() * 6, 4, 0);
            while (i2 < 10) {
                int i3 = i2 + 1;
                if (settings.f(i2)) {
                    if (i2 != 4) {
                        i = i2 != 7 ? i2 : 4;
                    } else {
                        i = 3;
                    }
                    this.sink.m0(i);
                    this.sink.v(settings.a(i2));
                }
                i2 = i3;
            }
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void U(int streamId, long windowSizeIncrement) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (windowSizeIncrement == 0 || windowSizeIncrement > 2147483647L) {
            throw new IllegalArgumentException(C1346t.n("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ", Long.valueOf(windowSizeIncrement)).toString());
        }
        k(streamId, 4, 8, 0);
        this.sink.v((int) windowSizeIncrement);
        this.sink.flush();
    }

    public final synchronized void a(l peerSettings) throws IOException {
        try {
            C1346t.f(peerSettings, "peerSettings");
            if (this.closed) {
                throw new IOException("closed");
            }
            this.maxFrameSize = peerSettings.e(this.maxFrameSize);
            if (peerSettings.b() != -1) {
                this.hpackWriter.e(peerSettings.b());
            }
            k(0, 0, 4, 1);
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() throws IOException {
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            if (this.client) {
                Logger logger = h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(d.t(C1346t.n(">> CONNECTION ", d.CONNECTION_PREFACE.o()), new Object[0]));
                }
                this.sink.x(d.CONNECTION_PREFACE);
                this.sink.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void flush() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.sink.flush();
    }

    public final synchronized void h(boolean outFinished, int streamId, C0325d source, int byteCount) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        i(streamId, outFinished ? 1 : 0, source, byteCount);
    }

    public final void i(int streamId, int flags, C0325d buffer, int byteCount) throws IOException {
        k(streamId, byteCount, 0, flags);
        if (byteCount > 0) {
            e eVar = this.sink;
            C1346t.c(buffer);
            eVar.R0(buffer, byteCount);
        }
    }

    public final void k(int streamId, int length, int type, int flags) throws IOException {
        int i;
        int i2;
        int i3;
        int i4;
        Logger logger = h;
        if (logger.isLoggable(Level.FINE)) {
            i = streamId;
            i2 = length;
            i3 = type;
            i4 = flags;
            logger.fine(d.a.c(false, i, i2, i3, i4));
        } else {
            i = streamId;
            i2 = length;
            i3 = type;
            i4 = flags;
        }
        if (i2 > this.maxFrameSize) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw new IllegalArgumentException(C1346t.n("reserved bit set: ", Integer.valueOf(i)).toString());
        }
        d.Z(this.sink, i2);
        this.sink.s0(i3 & 255);
        this.sink.s0(i4 & 255);
        this.sink.v(Integer.MAX_VALUE & i);
    }
}
