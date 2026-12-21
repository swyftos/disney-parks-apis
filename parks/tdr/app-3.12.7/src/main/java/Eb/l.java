package Eb;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: InflaterSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0016\u0010!\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"LEb/l;", "LEb/A;", "LEb/f;", "source", "Ljava/util/zip/Inflater;", "inflater", "<init>", "(LEb/f;Ljava/util/zip/Inflater;)V", "Lza/G;", "h", "()V", "LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "a", "", "c", "()Z", "LEb/B;", "timeout", "()LEb/B;", "close", "LEb/f;", "b", "Ljava/util/zip/Inflater;", "", "I", "bufferBytesHeldByInflater", "d", "Z", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class l implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Inflater inflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int bufferBytesHeldByInflater;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    public l(f source, Inflater inflater) {
        C4448t.f(source, "source");
        C4448t.f(inflater, "inflater");
        this.source = source;
        this.inflater = inflater;
    }

    private final void h() throws IOException {
        int i10 = this.bufferBytesHeldByInflater;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.inflater.getRemaining();
        this.bufferBytesHeldByInflater -= remaining;
        this.source.l(remaining);
    }

    public final long a(C0797d sink, long byteCount) throws IOException {
        C4448t.f(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (byteCount == 0) {
            return 0L;
        }
        try {
            v vVarE1 = sink.e1(1);
            int iMin = (int) Math.min(byteCount, 8192 - vVarE1.limit);
            c();
            int iInflate = this.inflater.inflate(vVarE1.com.disney.id.android.Guest.DATA java.lang.String, vVarE1.limit, iMin);
            h();
            if (iInflate > 0) {
                vVarE1.limit += iInflate;
                long j10 = iInflate;
                sink.a1(sink.getSize() + j10);
                return j10;
            }
            if (vVarE1.pos == vVarE1.limit) {
                sink.head = vVarE1.b();
                w.b(vVarE1);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean c() throws IOException {
        if (!this.inflater.needsInput()) {
            return false;
        }
        if (this.source.u0()) {
            return true;
        }
        v vVar = this.source.getBufferField().head;
        C4448t.c(vVar);
        int i10 = vVar.limit;
        int i11 = vVar.pos;
        int i12 = i10 - i11;
        this.bufferBytesHeldByInflater = i12;
        this.inflater.setInput(vVar.com.disney.id.android.Guest.DATA java.lang.String, i11, i12);
        return false;
    }

    @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.inflater.end();
        this.closed = true;
        this.source.close();
    }

    @Override // Eb.A
    public long read(C0797d sink, long byteCount) throws IOException {
        C4448t.f(sink, "sink");
        do {
            long jA = a(sink, byteCount);
            if (jA > 0) {
                return jA;
            }
            if (this.inflater.finished() || this.inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.source.u0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // Eb.A
    /* JADX INFO: renamed from: timeout */
    public B getTimeout() {
        return this.source.getTimeout();
    }
}
