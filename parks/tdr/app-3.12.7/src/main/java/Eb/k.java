package Eb;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: GzipSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0007R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0014\u0010\u0002\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"LEb/k;", "LEb/A;", "source", "<init>", "(LEb/A;)V", "Lza/G;", "c", "()V", "h", "LEb/d;", "buffer", "", "offset", "byteCount", "i", "(LEb/d;JJ)V", "", "name", "", "expected", "actual", "a", "(Ljava/lang/String;II)V", "sink", "read", "(LEb/d;J)J", "LEb/B;", "timeout", "()LEb/B;", "close", "", "B", "section", "LEb/u;", "b", "LEb/u;", "Ljava/util/zip/Inflater;", "Ljava/util/zip/Inflater;", "inflater", "LEb/l;", "d", "LEb/l;", "inflaterSource", "Ljava/util/zip/CRC32;", "e", "Ljava/util/zip/CRC32;", "crc", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class k implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private byte section;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final buffer source;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Inflater inflater;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l inflaterSource;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final CRC32 crc;

    public k(A source) {
        C4448t.f(source, "source");
        buffer uVar = new buffer(source);
        this.source = uVar;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new l(uVar, inflater);
        this.crc = new CRC32();
    }

    private final void a(String name, int expected, int actual) throws IOException {
        if (actual == expected) {
            return;
        }
        String str = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{name, Integer.valueOf(actual), Integer.valueOf(expected)}, 3));
        C4448t.e(str, "format(this, *args)");
        throw new IOException(str);
    }

    private final void c() throws IOException {
        this.source.g0(10L);
        byte bM0 = this.source.bufferField.m0(3L);
        boolean z10 = ((bM0 >> 1) & 1) == 1;
        if (z10) {
            i(this.source.bufferField, 0L, 10L);
        }
        a("ID1ID2", 8075, this.source.readShort());
        this.source.l(8L);
        if (((bM0 >> 2) & 1) == 1) {
            this.source.g0(2L);
            if (z10) {
                i(this.source.bufferField, 0L, 2L);
            }
            long jV0 = this.source.bufferField.V0() & 65535;
            this.source.g0(jV0);
            if (z10) {
                i(this.source.bufferField, 0L, jV0);
            }
            this.source.l(jV0);
        }
        if (((bM0 >> 3) & 1) == 1) {
            long jA = this.source.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z10) {
                i(this.source.bufferField, 0L, jA + 1);
            }
            this.source.l(jA + 1);
        }
        if (((bM0 >> 4) & 1) == 1) {
            long jA2 = this.source.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                i(this.source.bufferField, 0L, jA2 + 1);
            }
            this.source.l(jA2 + 1);
        }
        if (z10) {
            a("FHCRC", this.source.D(), (short) this.crc.getValue());
            this.crc.reset();
        }
    }

    private final void h() throws IOException {
        a("CRC", this.source.k(), (int) this.crc.getValue());
        a("ISIZE", this.source.k(), (int) this.inflater.getBytesWritten());
    }

    private final void i(C0797d buffer, long offset, long byteCount) {
        v vVar = buffer.head;
        C4448t.c(vVar);
        while (true) {
            int i10 = vVar.limit;
            int i11 = vVar.pos;
            if (offset < i10 - i11) {
                break;
            }
            offset -= (long) (i10 - i11);
            vVar = vVar.next;
            C4448t.c(vVar);
        }
        while (byteCount > 0) {
            int i12 = (int) (((long) vVar.pos) + offset);
            int iMin = (int) Math.min(vVar.limit - i12, byteCount);
            this.crc.update(vVar.com.disney.id.android.Guest.DATA java.lang.String, i12, iMin);
            byteCount -= (long) iMin;
            vVar = vVar.next;
            C4448t.c(vVar);
            offset = 0;
        }
    }

    @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inflaterSource.close();
    }

    @Override // Eb.A
    public long read(C0797d sink, long byteCount) throws IOException {
        k kVar;
        C4448t.f(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (this.section == 0) {
            c();
            this.section = (byte) 1;
        }
        if (this.section == 1) {
            long size = sink.getSize();
            long j10 = this.inflaterSource.read(sink, byteCount);
            if (j10 != -1) {
                i(sink, size, j10);
                return j10;
            }
            kVar = this;
            kVar.section = (byte) 2;
        } else {
            kVar = this;
        }
        if (kVar.section == 2) {
            kVar.h();
            kVar.section = (byte) 3;
            if (!kVar.source.u0()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // Eb.A
    /* JADX INFO: renamed from: timeout */
    public B getTimeout() {
        return this.source.getTimeout();
    }
}
