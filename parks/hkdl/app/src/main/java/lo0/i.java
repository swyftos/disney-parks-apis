package lo0;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class i extends InputStream {
    private final g a;
    private boolean b;
    private ByteBuffer c;
    private IOException d;

    public i(g gVar) {
        this.a = gVar;
    }

    private void a() throws IOException {
        if (this.b) {
            IOException iOException = this.d;
            if (iOException != null) {
                throw iOException;
            }
        } else {
            if (b()) {
                return;
            }
            if (this.c == null) {
                this.c = ByteBuffer.allocateDirect(32768);
            }
            this.c.clear();
            this.a.t(this.c);
            IOException iOException2 = this.d;
            if (iOException2 != null) {
                throw iOException2;
            }
            ByteBuffer byteBuffer = this.c;
            if (byteBuffer != null) {
                byteBuffer.flip();
            }
        }
    }

    private boolean b() {
        ByteBuffer byteBuffer = this.c;
        return byteBuffer != null && byteBuffer.hasRemaining();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (!this.b) {
            if (b()) {
                return this.c.remaining();
            }
            return 0;
        }
        IOException iOException = this.d;
        if (iOException == null) {
            return 0;
        }
        throw iOException;
    }

    void f(IOException iOException) {
        this.d = iOException;
        this.b = true;
        this.c = null;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        a();
        if (b()) {
            return this.c.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        a();
        if (!b()) {
            return -1;
        }
        int iMin = Math.min(this.c.limit() - this.c.position(), i2);
        this.c.get(bArr, i, iMin);
        return iMin;
    }
}
