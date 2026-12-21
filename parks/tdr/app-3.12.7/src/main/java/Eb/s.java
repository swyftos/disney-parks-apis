package Eb;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PeekSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"LEb/s;", "LEb/A;", "LEb/f;", "upstream", "<init>", "(LEb/f;)V", "LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "LEb/B;", "timeout", "()LEb/B;", "Lza/G;", "close", "()V", "a", "LEb/f;", "b", "LEb/d;", "buffer", "LEb/v;", "c", "LEb/v;", "expectedSegment", "", "d", "I", "expectedPos", "", "e", "Z", "closed", "f", "J", "pos", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class s implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f upstream;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C0797d buffer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private v expectedSegment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int expectedPos;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long pos;

    public s(f upstream) {
        C4448t.f(upstream, "upstream");
        this.upstream = upstream;
        C0797d c0797dB = upstream.b();
        this.buffer = c0797dB;
        v vVar = c0797dB.head;
        this.expectedSegment = vVar;
        this.expectedPos = vVar != null ? vVar.pos : -1;
    }

    @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.pos) goto L15;
     */
    @Override // Eb.A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(C0797d sink, long byteCount) {
        v vVar;
        C4448t.f(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        v vVar2 = this.expectedSegment;
        if (vVar2 != null) {
            v vVar3 = this.buffer.head;
            if (vVar2 == vVar3) {
                int i10 = this.expectedPos;
                C4448t.c(vVar3);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (!this.upstream.f(this.pos + 1)) {
            return -1L;
        }
        if (this.expectedSegment == null && (vVar = this.buffer.head) != null) {
            this.expectedSegment = vVar;
            C4448t.c(vVar);
            this.expectedPos = vVar.pos;
        }
        long jMin = Math.min(byteCount, this.buffer.getSize() - this.pos);
        this.buffer.c0(sink, this.pos, jMin);
        this.pos += jMin;
        return jMin;
    }

    @Override // Eb.A
    /* JADX INFO: renamed from: timeout */
    public B getTimeout() {
        return this.upstream.getTimeout();
    }
}
