package p325yb;

import Eb.C0797d;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p234rb.d;
import p314y0.e;

/* JADX INFO: compiled from: Http2Writer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0012\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0010J\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0014J%\u00100\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\f2\u0006\u00102\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00107\u001a\u00020\n¢\u0006\u0004\b8\u0010\u000eJ-\u0010;\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u0010J+\u0010?\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0016\u0010G\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010 R\u0016\u0010I\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010CR\u0017\u0010O\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lyb/i;", "Ljava/io/Closeable;", "LEb/e;", "sink", "", "client", "<init>", "(LEb/e;Z)V", "", "streamId", "", "byteCount", "Lza/G;", "W", "(IJ)V", "c", "()V", "Lyb/l;", "peerSettings", "a", "(Lyb/l;)V", "promisedStreamId", "", "Lyb/b;", "requestHeaders", "R", "(IILjava/util/List;)V", "flush", "Lyb/a;", "errorCode", "S", "(ILyb/a;)V", "I", "()I", "outFinished", "LEb/d;", "source", "h", "(ZILEb/d;I)V", "flags", "buffer", "i", "(IILEb/d;I)V", "settings", "T", "ack", "payload1", "payload2", "K", "(ZII)V", "lastGoodStreamId", "", "debugData", "D", "(ILyb/a;[B)V", "windowSizeIncrement", "U", "length", "type", "k", "(IIII)V", "close", "headerBlock", "H", "(ZILjava/util/List;)V", "LEb/e;", "b", "Z", "LEb/d;", "hpackBuffer", "d", "maxFrameSize", "e", "closed", "Lyb/c$b;", "f", "Lyb/c$b;", "getHpackWriter", "()Lyb/c$b;", "hpackWriter", "g", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class i implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Logger f61177h = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Eb.e sink;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C0797d hpackBuffer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int maxFrameSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final c.b hpackWriter;

    public i(Eb.e sink, boolean z10) {
        C4448t.f(sink, "sink");
        this.sink = sink;
        this.client = z10;
        C0797d c0797d = new C0797d();
        this.hpackBuffer = c0797d;
        this.maxFrameSize = 16384;
        this.hpackWriter = new c.b(0, false, c0797d, 3, null);
    }

    private final void W(int streamId, long byteCount) throws IOException {
        while (byteCount > 0) {
            long jMin = Math.min(this.maxFrameSize, byteCount);
            byteCount -= jMin;
            k(streamId, (int) jMin, 9, byteCount == 0 ? 4 : 0);
            this.sink.R0(this.hpackBuffer, jMin);
        }
    }

    public final synchronized void D(int lastGoodStreamId, a errorCode, byte[] debugData) throws IOException {
        try {
            C4448t.f(errorCode, "errorCode");
            C4448t.f(debugData, "debugData");
            if (this.closed) {
                throw new IOException("closed");
            }
            if (errorCode.getHttpCode() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            k(0, debugData.length + 8, 7, 0);
            this.sink.w(lastGoodStreamId);
            this.sink.w(errorCode.getHttpCode());
            if (!(debugData.length == 0)) {
                this.sink.a0(debugData);
            }
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void H(boolean outFinished, int streamId, List<b> headerBlock) throws IOException {
        C4448t.f(headerBlock, "headerBlock");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.g(headerBlock);
        long size = this.hpackBuffer.getSize();
        long jMin = Math.min(this.maxFrameSize, size);
        int i10 = size == jMin ? 4 : 0;
        if (outFinished) {
            i10 |= 1;
        }
        k(streamId, (int) jMin, 1, i10);
        this.sink.R0(this.hpackBuffer, jMin);
        if (size > jMin) {
            W(streamId, size - jMin);
        }
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final int getMaxFrameSize() {
        return this.maxFrameSize;
    }

    public final synchronized void K(boolean ack, int payload1, int payload2) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        k(0, 8, 6, ack ? 1 : 0);
        this.sink.w(payload1);
        this.sink.w(payload2);
        this.sink.flush();
    }

    public final synchronized void R(int streamId, int promisedStreamId, List<b> requestHeaders) throws IOException {
        C4448t.f(requestHeaders, "requestHeaders");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.g(requestHeaders);
        long size = this.hpackBuffer.getSize();
        int iMin = (int) Math.min(((long) this.maxFrameSize) - 4, size);
        long j10 = iMin;
        k(streamId, iMin + 4, 5, size == j10 ? 4 : 0);
        this.sink.w(promisedStreamId & Integer.MAX_VALUE);
        this.sink.R0(this.hpackBuffer, j10);
        if (size > j10) {
            W(streamId, size - j10);
        }
    }

    public final synchronized void S(int streamId, a errorCode) throws IOException {
        C4448t.f(errorCode, "errorCode");
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        k(streamId, 4, 3, 0);
        this.sink.w(errorCode.getHttpCode());
        this.sink.flush();
    }

    public final synchronized void T(l settings) throws IOException {
        int i10;
        try {
            C4448t.f(settings, "settings");
            if (this.closed) {
                throw new IOException("closed");
            }
            int i11 = 0;
            k(0, settings.i() * 6, 4, 0);
            while (i11 < 10) {
                if (settings.f(i11)) {
                    if (i11 != 4) {
                        i10 = i11 != 7 ? i11 : 4;
                    } else {
                        i10 = 3;
                    }
                    this.sink.p0(i10);
                    this.sink.w(settings.a(i11));
                }
                i11++;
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
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + windowSizeIncrement).toString());
        }
        k(streamId, 4, 8, 0);
        this.sink.w((int) windowSizeIncrement);
        this.sink.flush();
    }

    public final synchronized void a(l peerSettings) throws IOException {
        try {
            C4448t.f(peerSettings, "peerSettings");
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
                Logger logger = f61177h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(d.t(">> CONNECTION " + d.CONNECTION_PREFACE.o(), new Object[0]));
                }
                this.sink.z(d.CONNECTION_PREFACE);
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

    public final synchronized void h(boolean outFinished, int streamId, C0797d source, int byteCount) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        i(streamId, outFinished ? 1 : 0, source, byteCount);
    }

    public final void i(int streamId, int flags, C0797d buffer, int byteCount) throws IOException {
        k(streamId, byteCount, 0, flags);
        if (byteCount > 0) {
            Eb.e eVar = this.sink;
            C4448t.c(buffer);
            eVar.R0(buffer, byteCount);
        }
    }

    public final void k(int streamId, int length, int type, int flags) throws IOException {
        int i10;
        int i11;
        int i12;
        int i13;
        Logger logger = f61177h;
        if (logger.isLoggable(Level.FINE)) {
            i10 = streamId;
            i11 = length;
            i12 = type;
            i13 = flags;
            logger.fine(d.f61045a.c(false, i10, i11, i12, i13));
        } else {
            i10 = streamId;
            i11 = length;
            i12 = type;
            i13 = flags;
        }
        if (i11 > this.maxFrameSize) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i11).toString());
        }
        if ((Integer.MIN_VALUE & i10) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i10).toString());
        }
        d.Z(this.sink, i11);
        this.sink.v0(i12 & 255);
        this.sink.v0(i13 & 255);
        this.sink.w(Integer.MAX_VALUE & i10);
    }
}
