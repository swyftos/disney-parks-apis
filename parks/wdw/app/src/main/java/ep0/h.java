package ep0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import okio.l0;
import okio.m0;
import okio.o0;
import okio.p0;
import okio.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\f\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lep0/h;", "Lokio/p0;", "Ljava/net/Socket;", "socket", "<init>", "(Ljava/net/Socket;)V", _UrlKt.FRAGMENT_ENCODE_SET, "cancel", "()V", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", "a", "Ljava/net/Socket;", "b", "()Ljava/net/Socket;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "closeBits", "Lokio/q0;", "c", "Lokio/q0;", "getSource", "()Lokio/q0;", "source", "Lokio/o0;", "d", "Lokio/o0;", "getSink", "()Lokio/o0;", "sink", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h implements p0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Socket socket;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private AtomicInteger closeBits;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final q0 source;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final o0 sink;

    /* JADX INFO: renamed from: ep0.h$a, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001b"}, d2 = {"Lep0/h$a;", "Lokio/o0;", "<init>", "(Lep0/h;)V", "Lokio/e;", "source", _UrlKt.FRAGMENT_ENCODE_SET, "byteCount", _UrlKt.FRAGMENT_ENCODE_SET, "write", "(Lokio/e;J)V", "flush", "()V", "close", "Lep0/n;", "b", "()Lep0/n;", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", "Ljava/io/OutputStream;", "kotlin.jvm.PlatformType", "a", "Ljava/io/OutputStream;", "outputStream", "Lep0/n;", "timeout", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDefaultSocket.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSocket.kt\nokio/internal/DefaultSocket$SocketSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,176:1\n85#2:177\n175#3,11:178\n175#3,11:189\n175#3,11:200\n*S KotlinDebug\n*F\n+ 1 DefaultSocket.kt\nokio/internal/DefaultSocket$SocketSink\n*L\n60#1:177\n61#1:178,11\n77#1:189,11\n83#1:200,11\n*E\n"})
    public final class sink implements o0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final OutputStream outputStream;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final n timeout;

        public sink() {
            this.outputStream = h.this.getSocket().getOutputStream();
            this.timeout = new n(h.this.getSocket());
        }

        @Override // okio.o0
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public n getTimeout() {
            return this.timeout;
        }

        @Override // okio.o0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            n nVar = this.timeout;
            h hVar = h.this;
            nVar.enter();
            try {
                try {
                    int iA = u.a(hVar.closeBits, 1);
                    if (iA == 0) {
                        nVar.exit();
                        return;
                    }
                    if (iA != 3) {
                        if (!hVar.getSocket().isClosed() && !hVar.getSocket().isOutputShutdown()) {
                            this.outputStream.flush();
                            try {
                                hVar.getSocket().shutdownOutput();
                            } catch (UnsupportedOperationException unused) {
                                this.outputStream.close();
                            }
                        }
                        nVar.exit();
                        return;
                    }
                    hVar.getSocket().close();
                    Unit unit = Unit.INSTANCE;
                    if (nVar.exit()) {
                        throw nVar.access$newTimeoutException(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!nVar.exit()) {
                        throw e;
                    }
                    throw nVar.access$newTimeoutException(e);
                }
            } catch (Throwable th) {
                nVar.exit();
                throw th;
            }
            nVar.exit();
            throw th;
        }

        @Override // okio.o0, java.io.Flushable
        public void flush() throws IOException {
            n nVar = this.timeout;
            nVar.enter();
            try {
                try {
                    this.outputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    if (nVar.exit()) {
                        throw nVar.access$newTimeoutException(null);
                    }
                } catch (IOException e) {
                    if (!nVar.exit()) {
                        throw e;
                    }
                    throw nVar.access$newTimeoutException(e);
                }
            } catch (Throwable th) {
                nVar.exit();
                throw th;
            }
        }

        @NotNull
        public String toString() {
            return "sink(" + h.this.getSocket() + ')';
        }

        @Override // okio.o0
        public void write(@NotNull okio.e source, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            okio.b.b(source.getSize(), 0L, byteCount);
            while (byteCount > 0) {
                this.timeout.throwIfReached();
                l0 l0Var = source.head;
                Intrinsics.checkNotNull(l0Var);
                int iMin = (int) Math.min(byteCount, l0Var.limit - l0Var.pos);
                n nVar = this.timeout;
                nVar.enter();
                try {
                    try {
                        this.outputStream.write(l0Var.data, l0Var.pos, iMin);
                        Unit unit = Unit.INSTANCE;
                        if (nVar.exit()) {
                            throw nVar.access$newTimeoutException(null);
                        }
                        l0Var.pos += iMin;
                        long j = iMin;
                        byteCount -= j;
                        source.q0(source.getSize() - j);
                        if (l0Var.pos == l0Var.limit) {
                            source.head = l0Var.b();
                            m0.b(l0Var);
                        }
                    } catch (IOException e) {
                        if (!nVar.exit()) {
                            throw e;
                        }
                        throw nVar.access$newTimeoutException(e);
                    }
                } catch (Throwable th) {
                    nVar.exit();
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ep0.h$b, reason: from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018¨\u0006\u001a"}, d2 = {"Lep0/h$b;", "Lokio/q0;", "<init>", "(Lep0/h;)V", "Lokio/e;", "sink", _UrlKt.FRAGMENT_ENCODE_SET, "byteCount", "read", "(Lokio/e;J)J", _UrlKt.FRAGMENT_ENCODE_SET, "close", "()V", "Lep0/n;", "b", "()Lep0/n;", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", "Ljava/io/InputStream;", "kotlin.jvm.PlatformType", "a", "Ljava/io/InputStream;", "inputStream", "Lep0/n;", "timeout", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDefaultSocket.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSocket.kt\nokio/internal/DefaultSocket$SocketSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n+ 4 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,176:1\n1#2:177\n85#3:178\n175#4,11:179\n175#4,11:190\n*S KotlinDebug\n*F\n+ 1 DefaultSocket.kt\nokio/internal/DefaultSocket$SocketSource\n*L\n121#1:178\n123#1:179,11\n144#1:190,11\n*E\n"})
    public final class source implements q0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final InputStream inputStream;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final n timeout;

        public source() {
            this.inputStream = h.this.getSocket().getInputStream();
            this.timeout = new n(h.this.getSocket());
        }

        @Override // okio.q0
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public n getTimeout() {
            return this.timeout;
        }

        @Override // okio.q0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            n nVar = this.timeout;
            h hVar = h.this;
            nVar.enter();
            try {
                try {
                    int iA = u.a(hVar.closeBits, 2);
                    if (iA == 0) {
                        nVar.exit();
                        return;
                    }
                    if (iA == 3) {
                        hVar.getSocket().close();
                    } else if (hVar.getSocket().isClosed() || hVar.getSocket().isInputShutdown()) {
                        nVar.exit();
                        return;
                    } else {
                        try {
                            hVar.getSocket().shutdownInput();
                        } catch (UnsupportedOperationException unused) {
                            this.inputStream.close();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    if (nVar.exit()) {
                        throw nVar.access$newTimeoutException(null);
                    }
                } catch (Throwable th) {
                    nVar.exit();
                    throw th;
                }
            } catch (IOException e) {
                if (!nVar.exit()) {
                    throw e;
                }
                throw nVar.access$newTimeoutException(e);
            }
        }

        @Override // okio.q0
        public long read(@NotNull okio.e sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount == 0) {
                return 0L;
            }
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            this.timeout.throwIfReached();
            l0 l0VarZ0 = sink.z0(1);
            int iMin = (int) Math.min(byteCount, 8192 - l0VarZ0.limit);
            try {
                n nVar = this.timeout;
                nVar.enter();
                try {
                    try {
                        int i = this.inputStream.read(l0VarZ0.data, l0VarZ0.limit, iMin);
                        if (nVar.exit()) {
                            throw nVar.access$newTimeoutException(null);
                        }
                        if (i != -1) {
                            l0VarZ0.limit += i;
                            long j = i;
                            sink.q0(sink.getSize() + j);
                            return j;
                        }
                        if (l0VarZ0.pos != l0VarZ0.limit) {
                            return -1L;
                        }
                        sink.head = l0VarZ0.b();
                        m0.b(l0VarZ0);
                        return -1L;
                    } catch (IOException e) {
                        if (nVar.exit()) {
                            throw nVar.access$newTimeoutException(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    nVar.exit();
                    throw th;
                }
            } catch (AssertionError e2) {
                if (v.b(e2)) {
                    throw new IOException(e2);
                }
                throw e2;
            }
        }

        @NotNull
        public String toString() {
            return "source(" + h.this.getSocket() + ')';
        }
    }

    public h(@NotNull Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.socket = socket;
        this.closeBits = new AtomicInteger();
        this.source = new source();
        this.sink = new sink();
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Socket getSocket() {
        return this.socket;
    }

    @Override // okio.p0
    public void cancel() throws IOException {
        this.socket.close();
    }

    @Override // okio.p0
    @NotNull
    public o0 getSink() {
        return this.sink;
    }

    @Override // okio.p0
    @NotNull
    public q0 getSource() {
        return this.source;
    }

    @NotNull
    public String toString() {
        String string = this.socket.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
