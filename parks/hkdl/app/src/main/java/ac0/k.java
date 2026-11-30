package ac0;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class k extends InputStream {
    boolean a = false;
    InputStream b = null;
    InputStream c;
    List<ob0.w> d;
    byte[] e;

    public k(List<ob0.w> list, InputStream inputStream, byte[] bArr) {
        this.d = list;
        if (inputStream.markSupported()) {
            this.c = inputStream;
        } else {
            this.c = new BufferedInputStream(inputStream);
        }
        this.c.mark(Integer.MAX_VALUE);
        this.e = (byte[]) bArr.clone();
    }

    private void a() throws IOException {
        this.c.mark(0);
    }

    private void b() throws IOException {
        this.c.reset();
    }

    @Override // java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream = this.b;
        if (inputStream == null) {
            return 0;
        }
        return inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.c.close();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr) != 1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = this.b;
        if (inputStream != null) {
            return inputStream.read(bArr, i, i2);
        }
        if (!this.a) {
            this.a = true;
            Iterator<ob0.w> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    try {
                        InputStream inputStreamB = it.next().b(this.c, this.e);
                        int i3 = inputStreamB.read(bArr, i, i2);
                        if (i3 != 0) {
                            this.b = inputStreamB;
                            a();
                            return i3;
                        }
                        throw new IOException("Could not read bytes from the ciphertext stream");
                    } catch (GeneralSecurityException unused) {
                        b();
                    }
                } catch (IOException unused2) {
                    b();
                }
            }
            throw new IOException("No matching key found for the ciphertext in the stream.");
        }
        throw new IOException("No matching key found for the ciphertext in the stream.");
    }
}
