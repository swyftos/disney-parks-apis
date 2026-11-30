package eq0;

import java.io.IOException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.h0;
import org.chromium.net.i0;

/* JADX INFO: loaded from: classes10.dex */
final class a extends j {
    private final int d;
    private final g e;
    private final h0 f = new C0012a();
    private ByteBuffer g;
    private boolean h;
    private boolean i;

    /* JADX INFO: renamed from: eq0.a$a, reason: collision with other inner class name */
    private class C0012a extends h0 {
        @Override // org.chromium.net.h0
        public long b() {
            int iLimit;
            if (a.this.d == -1) {
                boolean z = a.this.i;
                ByteBuffer byteBuffer = a.this.g;
                iLimit = z ? byteBuffer.limit() : byteBuffer.position();
            } else {
                iLimit = a.this.d;
            }
            return iLimit;
        }

        @Override // org.chromium.net.h0
        public void c(i0 i0Var, ByteBuffer byteBuffer) {
            zp0.c cVarB = zp0.c.b("CronetBufferedOutputStream.UploadDataProviderImpl#read");
            try {
                int iRemaining = byteBuffer.remaining();
                if (iRemaining < a.this.g.remaining()) {
                    byteBuffer.put(a.this.g.array(), a.this.g.position(), iRemaining);
                    a.this.g.position(a.this.g.position() + iRemaining);
                } else {
                    byteBuffer.put(a.this.g);
                }
                i0Var.a(false);
                if (cVarB != null) {
                    cVarB.close();
                }
            } catch (Throwable th) {
                if (cVarB != null) {
                    try {
                        cVarB.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.h0
        public void l(i0 i0Var) {
            zp0.c cVarB = zp0.c.b("CronetBufferedOutputStream.UploadDataProviderImpl#rewind");
            try {
                a.this.g.position(0);
                i0Var.c();
                if (cVarB != null) {
                    cVarB.close();
                }
            } catch (Throwable th) {
                if (cVarB != null) {
                    try {
                        cVarB.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        private C0012a() {
        }
    }

    a(g gVar, long j) {
        Objects.requireNonNull(gVar, "Argument connection cannot be null.");
        if (j > 2147483647L) {
            throw new IllegalArgumentException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2GB.");
        }
        if (j < 0) {
            throw new IllegalArgumentException("Content length < 0.");
        }
        this.e = gVar;
        int i = (int) j;
        this.d = i;
        this.g = ByteBuffer.allocate(i);
    }

    private void U(int i) throws IOException {
        if (this.d != -1 && this.g.position() + i > this.d) {
            throw new ProtocolException("exceeded content-length limit of " + this.d + " bytes");
        }
        if (this.d == -1 && this.g.limit() - this.g.position() <= i) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Math.max(this.g.capacity() * 2, this.g.capacity() + i));
            this.g.flip();
            byteBufferAllocate.put(this.g);
            this.g = byteBufferAllocate;
        }
    }

    @Override // eq0.j
    boolean E() throws IOException {
        if (!isClosed()) {
            this.h = true;
            return false;
        }
        this.i = true;
        if (this.g.position() < this.d) {
            throw new ProtocolException("Content received is less than Content-Length");
        }
        this.g.flip();
        return true;
    }

    @Override // eq0.j
    h0 F() {
        return this.f;
    }

    @Override // eq0.j, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.h) {
            this.e.connect();
            this.h = false;
        }
    }

    @Override // eq0.j
    void q() throws IOException {
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        n();
        U(1);
        this.g.put((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        n();
        U(i2);
        this.g.put(bArr, i, i2);
    }

    a(g gVar) {
        Objects.requireNonNull(gVar);
        this.e = gVar;
        this.d = -1;
        this.g = ByteBuffer.allocate(16384);
    }
}
