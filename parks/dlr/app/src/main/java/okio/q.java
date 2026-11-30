package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u001b\u0010\u001a\u001a\u00060\u0017j\u0002`\u00188\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010(\u001a\u00060$j\u0002`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lokio/q;", "Lokio/o0;", "sink", "<init>", "(Lokio/o0;)V", "", "b", "()V", "Lokio/e;", "buffer", "", "byteCount", "a", "(Lokio/e;J)V", "source", "write", "flush", "Lokio/r0;", "timeout", "()Lokio/r0;", "close", "Lokio/j0;", "Lokio/j0;", "Ljava/util/zip/Deflater;", "Lokio/Deflater;", "Ljava/util/zip/Deflater;", "deflater", "()Ljava/util/zip/Deflater;", "Lokio/h;", "c", "Lokio/h;", "deflaterSink", "", "d", "Z", "closed", "Ljava/util/zip/CRC32;", "Lokio/internal/CRC32;", "e", "Ljava/util/zip/CRC32;", "crc", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGzipSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n+ 2 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,152:1\n51#2:153\n1#3:154\n85#4:155\n*S KotlinDebug\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n*L\n62#1:153\n130#1:155\n*E\n"})
public final class q implements o0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final buffer sink;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Deflater deflater;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final DeflaterSink deflaterSink;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final CRC32 crc;

    public q(@NotNull o0 o0Var) {
        Intrinsics.checkNotNullParameter(o0Var, "sink");
        buffer bufferVar = new buffer(o0Var);
        this.sink = bufferVar;
        Deflater deflater = new Deflater(on0.w.b(), true);
        this.deflater = deflater;
        this.deflaterSink = new DeflaterSink((f) bufferVar, deflater);
        this.crc = new CRC32();
        e eVar = bufferVar.bufferField;
        eVar.writeShort(8075);
        eVar.writeByte(8);
        eVar.writeByte(0);
        eVar.writeInt(0);
        eVar.writeByte(0);
        eVar.writeByte(0);
    }

    private final void a(e buffer, long byteCount) {
        l0 l0Var = buffer.head;
        Intrinsics.checkNotNull(l0Var);
        while (byteCount > 0) {
            int iMin = (int) Math.min(byteCount, l0Var.limit - l0Var.pos);
            this.crc.update(l0Var.data, l0Var.pos, iMin);
            byteCount -= (long) iMin;
            l0Var = l0Var.next;
            Intrinsics.checkNotNull(l0Var);
        }
    }

    private final void b() {
        this.sink.a((int) this.crc.getValue());
        this.sink.a((int) this.deflater.getBytesRead());
    }

    @Override // okio.o0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        this.deflaterSink.b();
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
        this.deflaterSink.flush();
    }

    @Override // okio.o0
    @NotNull
    /* JADX INFO: renamed from: timeout */
    public r0 getTimeout() {
        return this.sink.getTimeout();
    }

    @Override // okio.o0
    public void write(@NotNull e source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0) {
            return;
        }
        a(source, byteCount);
        this.deflaterSink.write(source, byteCount);
    }
}
