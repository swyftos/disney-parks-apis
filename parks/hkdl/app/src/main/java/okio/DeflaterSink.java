package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.metadata.ClimateForcast;

/* JADX INFO: renamed from: okio.h, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0016\u0010\"\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lokio/h;", "Lokio/o0;", "Lokio/f;", "sink", "Ljava/util/zip/Deflater;", "deflater", "<init>", "(Lokio/f;Ljava/util/zip/Deflater;)V", "(Lokio/o0;Ljava/util/zip/Deflater;)V", "", "syncFlush", "", "a", "(Z)V", "Lokio/e;", ClimateForcast.SOURCE, "", "byteCount", "write", "(Lokio/e;J)V", "flush", "()V", "b", "close", "Lokio/r0;", "timeout", "()Lokio/r0;", "", "toString", "()Ljava/lang/String;", "Lokio/f;", "Ljava/util/zip/Deflater;", "c", "Z", "closed", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeflaterSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeflaterSink.kt\nokio/DeflaterSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,140:1\n85#2:141\n*S KotlinDebug\n*F\n+ 1 DeflaterSink.kt\nokio/DeflaterSink\n*L\n39#1:141\n*E\n"})
public final class DeflaterSink implements o0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f sink;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Deflater deflater;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean closed;

    public DeflaterSink(f sink, Deflater deflater) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        this.sink = sink;
        this.deflater = deflater;
    }

    private final void a(boolean syncFlush) throws IOException {
        l0 l0VarY0;
        int iDeflate;
        e bufferField = this.sink.getBufferField();
        while (true) {
            l0VarY0 = bufferField.y0(1);
            if (syncFlush) {
                try {
                    Deflater deflater = this.deflater;
                    byte[] bArr = l0VarY0.data;
                    int i = l0VarY0.limit;
                    iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                Deflater deflater2 = this.deflater;
                byte[] bArr2 = l0VarY0.data;
                int i2 = l0VarY0.limit;
                iDeflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                l0VarY0.limit += iDeflate;
                bufferField.q0(bufferField.getSize() + ((long) iDeflate));
                this.sink.R0();
            } else if (this.deflater.needsInput()) {
                break;
            }
        }
        if (l0VarY0.pos == l0VarY0.limit) {
            bufferField.com.wdpr.ee.ra.rahybrid.server.AjaxWriteHandler.AjaxInterceptJavascriptInterface.HEAD java.lang.String = l0VarY0.b();
            m0.b(l0VarY0);
        }
    }

    public final void b() throws IOException {
        this.deflater.finish();
        a(false);
    }

    @Override // okio.o0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        b();
        th = null;
        try {
            this.deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.sink.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.closed = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.o0, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.sink.flush();
    }

    @Override // okio.o0
    /* JADX INFO: renamed from: timeout */
    public r0 getTimeout() {
        return this.sink.getTimeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.sink + ')';
    }

    @Override // okio.o0
    public void write(e source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        b.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            l0 l0Var = source.com.wdpr.ee.ra.rahybrid.server.AjaxWriteHandler.AjaxInterceptJavascriptInterface.HEAD java.lang.String;
            Intrinsics.checkNotNull(l0Var);
            int iMin = (int) Math.min(byteCount, l0Var.limit - l0Var.pos);
            this.deflater.setInput(l0Var.data, l0Var.pos, iMin);
            a(false);
            long j = iMin;
            source.q0(source.getSize() - j);
            int i = l0Var.pos + iMin;
            l0Var.pos = i;
            if (i == l0Var.limit) {
                source.com.wdpr.ee.ra.rahybrid.server.AjaxWriteHandler.AjaxInterceptJavascriptInterface.HEAD java.lang.String = l0Var.b();
                m0.b(l0Var);
            }
            byteCount -= j;
        }
        this.deflater.setInput(wn0.w.c(), 0, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeflaterSink(o0 sink, Deflater deflater) {
        this(a0.b(sink), deflater);
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
    }
}
