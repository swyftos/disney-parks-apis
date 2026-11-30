package lo0;

import java.io.IOException;
import java.net.HttpRetryException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.h0;
import org.chromium.net.i0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class c extends j {
    private final l d;
    private final ByteBuffer e;
    private final h0 f = new a();
    private boolean g;

    private class a extends h0 {
        @Override // org.chromium.net.h0
        public long a() {
            return -1L;
        }

        @Override // org.chromium.net.h0
        public void b(i0 i0Var, ByteBuffer byteBuffer) {
            go0.c cVarA = go0.c.a("CronetChunkedOutputStream.UploadDataProviderImpl#read");
            try {
                if (byteBuffer.remaining() >= c.this.e.remaining()) {
                    byteBuffer.put(c.this.e);
                    c.this.e.clear();
                    i0Var.a(c.this.g);
                    if (!c.this.g) {
                        c.this.d.c();
                    }
                } else {
                    int iLimit = c.this.e.limit();
                    c.this.e.limit(c.this.e.position() + byteBuffer.remaining());
                    byteBuffer.put(c.this.e);
                    c.this.e.limit(iLimit);
                    i0Var.a(false);
                }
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
            i0Var.b(new HttpRetryException("Cannot retry streamed Http body", -1));
        }

        private a() {
        }
    }

    c(g gVar, int i, l lVar) {
        Objects.requireNonNull(gVar);
        if (i <= 0) {
            throw new IllegalArgumentException("chunkLength should be greater than 0");
        }
        this.e = ByteBuffer.allocate(i);
        this.d = lVar;
    }

    private void A() throws IOException {
        if (this.e.hasRemaining()) {
            return;
        }
        B();
    }

    private void B() throws IOException {
        go0.c cVarA = go0.c.a("CronetChunkedOutputStream#uploadBufferInternal");
        try {
            b();
            this.e.flip();
            this.d.a();
            a();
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

    @Override // lo0.j, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.g) {
            return;
        }
        this.g = true;
        this.e.flip();
    }

    @Override // lo0.j
    void f() throws IOException {
    }

    @Override // lo0.j
    boolean i() throws IOException {
        return true;
    }

    @Override // lo0.j
    h0 k() {
        return this.f;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        A();
        this.e.put((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        b();
        if (bArr.length - i < i2 || i < 0 || i2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i2;
        while (i3 > 0) {
            int iMin = Math.min(i3, this.e.remaining());
            this.e.put(bArr, (i + i2) - i3, iMin);
            i3 -= iMin;
            A();
        }
    }
}
