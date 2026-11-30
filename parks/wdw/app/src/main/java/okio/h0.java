package okio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lokio/h0;", "Lokio/q0;", "Lokio/BufferedSource;", "upstream", "<init>", "(Lokio/BufferedSource;)V", "Lokio/e;", "sink", _UrlKt.FRAGMENT_ENCODE_SET, "byteCount", "read", "(Lokio/e;J)J", "Lokio/r0;", "timeout", "()Lokio/r0;", _UrlKt.FRAGMENT_ENCODE_SET, "close", "()V", "a", "Lokio/BufferedSource;", "b", "Lokio/e;", "buffer", "Lokio/l0;", "c", "Lokio/l0;", "expectedSegment", _UrlKt.FRAGMENT_ENCODE_SET, "d", "I", "expectedPos", _UrlKt.FRAGMENT_ENCODE_SET, "e", "Z", "closed", "f", "J", "pos", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekSource.kt\nokio/PeekSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final class h0 implements q0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final BufferedSource upstream;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final e buffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private l0 expectedSegment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int expectedPos;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long pos;

    public h0(@NotNull BufferedSource bufferedSource) {
        Intrinsics.checkNotNullParameter(bufferedSource, "upstream");
        this.upstream = bufferedSource;
        e buffer = bufferedSource.getBuffer();
        this.buffer = buffer;
        l0 l0Var = buffer.head;
        this.expectedSegment = l0Var;
        this.expectedPos = l0Var != null ? l0Var.pos : -1;
    }

    @Override // okio.q0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.pos) goto L15;
     */
    @Override // okio.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(@NotNull e sink, long byteCount) {
        l0 l0Var;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        l0 l0Var2 = this.expectedSegment;
        if (l0Var2 != null) {
            l0 l0Var3 = this.buffer.head;
            if (l0Var2 == l0Var3) {
                int i = this.expectedPos;
                Intrinsics.checkNotNull(l0Var3);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (!this.upstream.request(this.pos + 1)) {
            return -1L;
        }
        if (this.expectedSegment == null && (l0Var = this.buffer.head) != null) {
            this.expectedSegment = l0Var;
            Intrinsics.checkNotNull(l0Var);
            this.expectedPos = l0Var.pos;
        }
        long jMin = Math.min(byteCount, this.buffer.getSize() - this.pos);
        this.buffer.M(sink, this.pos, jMin);
        this.pos += jMin;
        return jMin;
    }

    @Override // okio.q0
    @NotNull
    /* JADX INFO: renamed from: timeout */
    public r0 getTimeout() {
        return this.upstream.getTimeout();
    }
}
