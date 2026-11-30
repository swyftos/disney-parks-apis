package lo0;

import java.io.IOException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.h0;
import org.chromium.net.i0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class a extends j {
    private final int d;
    private final g e;
    private final h0 f = new C0062a();
    private ByteBuffer g;
    private boolean h;
    private boolean i;

    /* JADX INFO: renamed from: lo0.a$a, reason: collision with other inner class name */
    private class C0062a extends h0 {
        @Override // org.chromium.net.h0
        public long a() {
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
        public void b(i0 i0Var, ByteBuffer byteBuffer) {
            go0.c cVarA = go0.c.a("CronetBufferedOutputStream.UploadDataProviderImpl#read");
            try {
                int iRemaining = byteBuffer.remaining();
                if (iRemaining < a.this.g.remaining()) {
                    byteBuffer.put(a.this.g.array(), a.this.g.position(), iRemaining);
                    a.this.g.position(a.this.g.position() + iRemaining);
                } else {
                    byteBuffer.put(a.this.g);
                }
                i0Var.a(false);
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.h0
        public void f(i0 i0Var) {
            go0.c cVarA = go0.c.a("CronetBufferedOutputStream.UploadDataProviderImpl#rewind");
            try {
                a.this.g.position(0);
                i0Var.c();
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        private C0062a() {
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

    private void A(int i) throws IOException {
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

    @Override // lo0.j, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.h) {
            this.e.connect();
            this.h = false;
        }
    }

    @Override // lo0.j
    void f() throws IOException {
    }

    @Override // lo0.j
    boolean i() throws IOException {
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

    @Override // lo0.j
    h0 k() {
        return this.f;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        b();
        A(1);
        this.g.put((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        b();
        A(i2);
        this.g.put(bArr, i, i2);
    }

    a(g gVar) {
        Objects.requireNonNull(gVar);
        this.e = gVar;
        this.d = -1;
        this.g = ByteBuffer.allocate(16384);
    }
}
