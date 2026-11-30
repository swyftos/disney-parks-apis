package lo0;

import java.io.IOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.h0;
import org.chromium.net.i0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class e extends j {
    private static int i = 16384;
    private final l d;
    private final long e;
    private final ByteBuffer f;
    private final h0 g = new a();
    private long h;

    private class a extends h0 {
        @Override // org.chromium.net.h0
        public long a() {
            return e.this.e;
        }

        @Override // org.chromium.net.h0
        public void b(i0 i0Var, ByteBuffer byteBuffer) {
            go0.c cVarA = go0.c.a("CronetFixedModeOutputStream.UploadDataProviderImpl#read");
            try {
                if (byteBuffer.remaining() >= e.this.f.remaining()) {
                    byteBuffer.put(e.this.f);
                    e.this.f.clear();
                    i0Var.a(false);
                    e.this.d.c();
                } else {
                    int iLimit = e.this.f.limit();
                    e.this.f.limit(e.this.f.position() + byteBuffer.remaining());
                    byteBuffer.put(e.this.f);
                    e.this.f.limit(iLimit);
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

    e(g gVar, long j, l lVar) {
        Objects.requireNonNull(gVar);
        if (j < 0) {
            throw new IllegalArgumentException("Content length must be larger than 0 for non-chunked upload.");
        }
        this.e = j;
        this.f = ByteBuffer.allocate((int) Math.min(j, i));
        this.d = lVar;
        this.h = 0L;
    }

    private void A(int i2) throws ProtocolException {
        if (this.h + ((long) i2) <= this.e) {
            return;
        }
        throw new ProtocolException("expected " + (this.e - this.h) + " bytes but received " + i2);
    }

    private void B() throws IOException {
        if (this.f.hasRemaining()) {
            return;
        }
        F();
    }

    private void F() throws IOException {
        go0.c cVarA = go0.c.a("CronetFixedModeOutputStream#uploadBufferInternal");
        try {
            b();
            this.f.flip();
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

    private void M() throws IOException {
        if (this.h == this.e) {
            F();
        }
    }

    @Override // lo0.j
    void f() throws IOException {
        if (this.h < this.e) {
            throw new ProtocolException("Content received is less than Content-Length.");
        }
    }

    @Override // lo0.j
    boolean i() throws IOException {
        return true;
    }

    @Override // lo0.j
    h0 k() {
        return this.g;
    }

    @Override // java.io.OutputStream
    public void write(int i2) throws IOException {
        b();
        A(1);
        B();
        this.f.put((byte) i2);
        this.h++;
        M();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws IOException {
        b();
        if (bArr.length - i2 >= i3 && i2 >= 0 && i3 >= 0) {
            A(i3);
            int i4 = i3;
            while (i4 > 0) {
                B();
                int iMin = Math.min(i4, this.f.remaining());
                this.f.put(bArr, (i2 + i3) - i4, iMin);
                i4 -= iMin;
            }
            this.h += (long) i3;
            M();
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
