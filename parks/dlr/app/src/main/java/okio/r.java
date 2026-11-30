package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0007R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0014\u0010\u0002\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0018\u0010'\u001a\u00060#j\u0002`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u00100\u001a\u00060,j\u0002`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lokio/r;", "Lokio/q0;", "source", "<init>", "(Lokio/q0;)V", "", "b", "()V", "n", "Lokio/e;", "buffer", "", "offset", "byteCount", "q", "(Lokio/e;JJ)V", "", "name", "", "expected", "actual", "a", "(Ljava/lang/String;II)V", "sink", "read", "(Lokio/e;J)J", "Lokio/r0;", "timeout", "()Lokio/r0;", "close", "", "B", "section", "Lokio/k0;", "Lokio/k0;", "Ljava/util/zip/Inflater;", "Lokio/Inflater;", "c", "Ljava/util/zip/Inflater;", "inflater", "Lokio/t;", "d", "Lokio/t;", "inflaterSource", "Ljava/util/zip/CRC32;", "Lokio/internal/CRC32;", "e", "Ljava/util/zip/CRC32;", "crc", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGzipSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 GzipSource.kt\nokio/-GzipSourceExtensions\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,222:1\n1#2:223\n63#3:224\n63#3:226\n63#3:228\n63#3:229\n63#3:230\n63#3:232\n63#3:234\n204#4:225\n204#4:227\n204#4:231\n204#4:233\n88#5:235\n*S KotlinDebug\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n*L\n103#1:224\n105#1:226\n117#1:228\n118#1:229\n120#1:230\n131#1:232\n142#1:234\n104#1:225\n115#1:227\n128#1:231\n139#1:233\n185#1:235\n*E\n"})
public final class r implements q0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private byte section;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final buffer source;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Inflater inflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final t inflaterSource;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final CRC32 crc;

    public r(@NotNull q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "source");
        buffer k0Var = new buffer(q0Var);
        this.source = k0Var;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new t((BufferedSource) k0Var, inflater);
        this.crc = new CRC32();
    }

    private final void a(String name, int expected, int actual) throws IOException {
        if (actual == expected) {
            return;
        }
        throw new IOException(name + ": actual 0x" + StringsKt.padStart(b.l(actual), 8, '0') + " != expected 0x" + StringsKt.padStart(b.l(expected), 8, '0'));
    }

    private final void b() throws IOException {
        this.source.w1(10L);
        byte bP = this.source.bufferField.P(3L);
        boolean z = ((bP >> 1) & 1) == 1;
        if (z) {
            q(this.source.bufferField, 0L, 10L);
        }
        a("ID1ID2", 8075, this.source.readShort());
        this.source.skip(8L);
        if (((bP >> 2) & 1) == 1) {
            this.source.w1(2L);
            if (z) {
                q(this.source.bufferField, 0L, 2L);
            }
            long jE = this.source.bufferField.E() & 65535;
            this.source.w1(jE);
            if (z) {
                q(this.source.bufferField, 0L, jE);
            }
            this.source.skip(jE);
        }
        if (((bP >> 3) & 1) == 1) {
            long jA = this.source.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z) {
                q(this.source.bufferField, 0L, jA + 1);
            }
            this.source.skip(jA + 1);
        }
        if (((bP >> 4) & 1) == 1) {
            long jA2 = this.source.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z) {
                q(this.source.bufferField, 0L, jA2 + 1);
            }
            this.source.skip(jA2 + 1);
        }
        if (z) {
            a("FHCRC", this.source.E(), (short) this.crc.getValue());
            this.crc.reset();
        }
    }

    private final void n() throws IOException {
        a("CRC", this.source.V1(), (int) this.crc.getValue());
        a("ISIZE", this.source.V1(), (int) this.inflater.getBytesWritten());
    }

    private final void q(e buffer, long offset, long byteCount) {
        l0 l0Var = buffer.head;
        Intrinsics.checkNotNull(l0Var);
        while (true) {
            int i = l0Var.limit;
            int i2 = l0Var.pos;
            if (offset < i - i2) {
                break;
            }
            offset -= (long) (i - i2);
            l0Var = l0Var.next;
            Intrinsics.checkNotNull(l0Var);
        }
        while (byteCount > 0) {
            int i3 = (int) (((long) l0Var.pos) + offset);
            int iMin = (int) Math.min(l0Var.limit - i3, byteCount);
            this.crc.update(l0Var.data, i3, iMin);
            byteCount -= (long) iMin;
            l0Var = l0Var.next;
            Intrinsics.checkNotNull(l0Var);
            offset = 0;
        }
    }

    @Override // okio.q0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inflaterSource.close();
    }

    @Override // okio.q0
    public long read(@NotNull e sink, long byteCount) throws IOException {
        r rVar;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (this.section == 0) {
            b();
            this.section = (byte) 1;
        }
        if (this.section == 1) {
            long size = sink.getSize();
            long j = this.inflaterSource.read(sink, byteCount);
            if (j != -1) {
                q(sink, size, j);
                return j;
            }
            rVar = this;
            rVar.section = (byte) 2;
        } else {
            rVar = this;
        }
        if (rVar.section == 2) {
            rVar.n();
            rVar.section = (byte) 3;
            if (!rVar.source.D1()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // okio.q0
    @NotNull
    /* JADX INFO: renamed from: timeout */
    public r0 getTimeout() {
        return this.source.getTimeout();
    }
}
