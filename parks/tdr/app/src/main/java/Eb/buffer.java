package Eb;

import Ua.C0459a;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Eb.u, reason: from toString */
/* JADX INFO: compiled from: RealBufferedSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\n\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010\f\u001a\u00020 2\u0006\u0010\t\u001a\u00020(H\u0016¢\u0006\u0004\b\f\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010\t\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020/H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020/2\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000207H\u0016¢\u0006\u0004\b:\u00109J\u000f\u0010;\u001a\u00020 H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020 H\u0016¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b@\u0010\u0013J\u0017\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u0016H\u0016¢\u0006\u0004\bB\u0010CJ'\u0010F\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u00162\u0006\u0010D\u001a\u00020\n2\u0006\u0010E\u001a\u00020\nH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\n2\u0006\u0010H\u001a\u00020\u0019H\u0016¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\n2\u0006\u0010H\u001a\u00020\u00192\u0006\u0010D\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u0019H\u0016¢\u0006\u0004\bN\u0010JJ\u001f\u0010O\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u00192\u0006\u0010D\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010LJ\u000f\u0010P\u001a\u00020\u0001H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u000eH\u0016¢\u0006\u0004\bU\u0010\u0010J\u000f\u0010V\u001a\u00020\u0011H\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020/H\u0016¢\u0006\u0004\b[\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010\\R\u0014\u0010^\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010]R\u0016\u0010`\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bF\u0010_R\u001b\u0010b\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\ba\u0010W\u001a\u0004\bA\u0010\b¨\u0006c"}, d2 = {"LEb/u;", "LEb/f;", "LEb/A;", "source", "<init>", "(LEb/A;)V", "LEb/d;", "p", "()LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "", "r0", "()Z", "Lza/G;", "d0", "(J)V", "f", "(J)Z", "", "readByte", "()B", "LEb/g;", "H0", "()LEb/g;", "i0", "(J)LEb/g;", "LEb/q;", "options", "", "A", "(LEb/q;)I", "", "p0", "()[B", "V", "(J)[B", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", "LEb/y;", "u", "(LEb/y;)J", "Ljava/nio/charset/Charset;", "charset", "", "B0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "S", "()Ljava/lang/String;", "limit", "B", "(J)Ljava/lang/String;", "", "readShort", "()S", "E", "readInt", "()I", "k", "S0", "()J", "l", "b", "a", "(B)J", "fromIndex", "toIndex", "c", "(BJJ)J", "bytes", "z", "(LEb/g;)J", "h", "(LEb/g;J)J", "targetBytes", "s", "i", "peek", "()LEb/f;", "Ljava/io/InputStream;", "T0", "()Ljava/io/InputStream;", "isOpen", "close", "()V", "LEb/B;", "timeout", "()LEb/B;", "toString", "LEb/A;", "LEb/d;", "bufferField", "Z", "closed", "getBuffer$annotations", "buffer", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class buffer implements f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final A source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C0325d bufferField;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean closed;

    public buffer(A source) {
        C1346t.f(source, "source");
        this.source = source;
        this.bufferField = new C0325d();
    }

    @Override // Eb.f
    public int A(q options) throws EOFException {
        C1346t.f(options, "options");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        do {
            int iD = Fb.a.d(this.bufferField, options, true);
            if (iD != -2) {
                if (iD == -1) {
                    return -1;
                }
                this.bufferField.l(options.getByteStrings()[iD].x());
                return iD;
            }
        } while (this.source.read(this.bufferField, 8192L) != -1);
        return -1;
    }

    @Override // Eb.f
    public String B(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j = limit == Long.MAX_VALUE ? Long.MAX_VALUE : limit + 1;
        long jC = c((byte) 10, 0L, j);
        if (jC != -1) {
            return Fb.a.c(this.bufferField, jC);
        }
        if (j < Long.MAX_VALUE && f(j) && this.bufferField.q0(j - 1) == 13 && f(j + 1) && this.bufferField.q0(j) == 10) {
            return Fb.a.c(this.bufferField, j);
        }
        C0325d c0325d = new C0325d();
        C0325d c0325d2 = this.bufferField;
        c0325d2.j0(c0325d, 0L, Math.min(32, c0325d2.getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.bufferField.getSize(), limit) + " content=" + c0325d.H0().o() + (char) 8230);
    }

    @Override // Eb.f
    public String B0(Charset charset) throws IOException {
        C1346t.f(charset, "charset");
        this.bufferField.h0(this.source);
        return this.bufferField.B0(charset);
    }

    public short E() throws EOFException {
        d0(2L);
        return this.bufferField.V0();
    }

    @Override // Eb.f
    public g H0() throws IOException {
        this.bufferField.h0(this.source);
        return this.bufferField.H0();
    }

    @Override // Eb.f
    public String S() {
        return B(Long.MAX_VALUE);
    }

    @Override // Eb.f
    public long S0() throws EOFException {
        d0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!f(i2)) {
                break;
            }
            byte bQ0 = this.bufferField.q0(i);
            if ((bQ0 < 48 || bQ0 > 57) && ((bQ0 < 97 || bQ0 > 102) && (bQ0 < 65 || bQ0 > 70))) {
                if (i != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bQ0, C0459a.a(C0459a.a(16)));
                C1346t.e(string, "toString(this, checkRadix(radix))");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            i = i2;
        }
        return this.bufferField.S0();
    }

    @Override // Eb.f
    public InputStream T0() {
        return new a();
    }

    @Override // Eb.f
    public byte[] V(long byteCount) throws EOFException {
        d0(byteCount);
        return this.bufferField.V(byteCount);
    }

    public long a(byte b) {
        return c(b, 0L, Long.MAX_VALUE);
    }

    @Override // Eb.f, Eb.e
    /* JADX INFO: renamed from: b, reason: from getter */
    public C0325d getBufferField() {
        return this.bufferField;
    }

    public long c(byte b, long fromIndex, long toIndex) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        long jMax = fromIndex;
        while (jMax < toIndex) {
            byte b2 = b;
            long j = toIndex;
            long jW0 = this.bufferField.w0(b2, jMax, j);
            if (jW0 != -1) {
                return jW0;
            }
            long size = this.bufferField.getSize();
            if (size >= j || this.source.read(this.bufferField, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b = b2;
            toIndex = j;
        }
        return -1L;
    }

    @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.bufferField.U();
    }

    @Override // Eb.f
    public void d0(long byteCount) throws EOFException {
        if (!f(byteCount)) {
            throw new EOFException();
        }
    }

    @Override // Eb.f
    public boolean f(long byteCount) {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (this.bufferField.getSize() < byteCount) {
            if (this.source.read(this.bufferField, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    public long h(g bytes, long fromIndex) throws IOException {
        C1346t.f(bytes, "bytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jE0 = this.bufferField.E0(bytes, fromIndex);
            if (jE0 != -1) {
                return jE0;
            }
            long size = this.bufferField.getSize();
            if (this.source.read(this.bufferField, 8192L) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, (size - ((long) bytes.x())) + 1);
        }
    }

    public long i(g targetBytes, long fromIndex) {
        C1346t.f(targetBytes, "targetBytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jF0 = this.bufferField.F0(targetBytes, fromIndex);
            if (jF0 != -1) {
                return jF0;
            }
            long size = this.bufferField.getSize();
            if (this.source.read(this.bufferField, 8192L) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, size);
        }
    }

    @Override // Eb.f
    public g i0(long byteCount) throws EOFException {
        d0(byteCount);
        return this.bufferField.i0(byteCount);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    public int k() throws EOFException {
        d0(4L);
        return this.bufferField.U0();
    }

    @Override // Eb.f
    public void l(long byteCount) throws EOFException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (byteCount > 0) {
            if (this.bufferField.getSize() == 0 && this.source.read(this.bufferField, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(byteCount, this.bufferField.getSize());
            this.bufferField.l(jMin);
            byteCount -= jMin;
        }
    }

    @Override // Eb.f
    public C0325d p() {
        return this.bufferField;
    }

    @Override // Eb.f
    public byte[] p0() throws IOException {
        this.bufferField.h0(this.source);
        return this.bufferField.p0();
    }

    @Override // Eb.f
    public f peek() {
        return n.b(new s(this));
    }

    @Override // Eb.f
    public boolean r0() {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        return this.bufferField.r0() && this.source.read(this.bufferField, 8192L) == -1;
    }

    @Override // Eb.A
    public long read(C0325d sink, long byteCount) {
        C1346t.f(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.bufferField.getSize() == 0 && this.source.read(this.bufferField, 8192L) == -1) {
            return -1L;
        }
        return this.bufferField.read(sink, Math.min(byteCount, this.bufferField.getSize()));
    }

    @Override // Eb.f
    public byte readByte() throws EOFException {
        d0(1L);
        return this.bufferField.readByte();
    }

    @Override // Eb.f
    public int readInt() throws EOFException {
        d0(4L);
        return this.bufferField.readInt();
    }

    @Override // Eb.f
    public short readShort() throws EOFException {
        d0(2L);
        return this.bufferField.readShort();
    }

    @Override // Eb.f
    public long s(g targetBytes) {
        C1346t.f(targetBytes, "targetBytes");
        return i(targetBytes, 0L);
    }

    @Override // Eb.A
    /* JADX INFO: renamed from: timeout */
    public B getTimeout() {
        return this.source.getTimeout();
    }

    public String toString() {
        return "buffer(" + this.source + ')';
    }

    @Override // Eb.f
    public long u(y sink) throws IOException {
        C1346t.f(sink, "sink");
        long j = 0;
        while (this.source.read(this.bufferField, 8192L) != -1) {
            long jZ = this.bufferField.Z();
            if (jZ > 0) {
                j += jZ;
                sink.R0(this.bufferField, jZ);
            }
        }
        if (this.bufferField.getSize() <= 0) {
            return j;
        }
        long size = j + this.bufferField.getSize();
        C0325d c0325d = this.bufferField;
        sink.R0(c0325d, c0325d.getSize());
        return size;
    }

    @Override // Eb.f
    public long z(g bytes) {
        C1346t.f(bytes, "bytes");
        return h(bytes, 0L);
    }

    /* JADX INFO: renamed from: Eb.u$a */
    /* JADX INFO: compiled from: RealBufferedSource.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Eb/u$a", "Ljava/io/InputStream;", "", "read", "()I", "", "data", "offset", "byteCount", "([BII)I", "available", "Lza/G;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            return (int) Math.min(bufferVar.bufferField.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            buffer.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            if (bufferVar.bufferField.getSize() == 0) {
                buffer bufferVar2 = buffer.this;
                if (bufferVar2.source.read(bufferVar2.bufferField, 8192L) == -1) {
                    return -1;
                }
            }
            return buffer.this.bufferField.readByte() & 255;
        }

        public String toString() {
            return buffer.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int offset, int byteCount) throws IOException {
            C1346t.f(data, "data");
            if (!buffer.this.closed) {
                C0323b.b(data.length, offset, byteCount);
                if (buffer.this.bufferField.getSize() == 0) {
                    buffer bufferVar = buffer.this;
                    if (bufferVar.source.read(bufferVar.bufferField, 8192L) == -1) {
                        return -1;
                    }
                }
                return buffer.this.bufferField.L0(data, offset, byteCount);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        C1346t.f(sink, "sink");
        if (this.bufferField.getSize() == 0 && this.source.read(this.bufferField, 8192L) == -1) {
            return -1;
        }
        return this.bufferField.read(sink);
    }
}
