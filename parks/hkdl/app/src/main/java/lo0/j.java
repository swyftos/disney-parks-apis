package lo0;

import java.io.IOException;
import java.io.OutputStream;
import org.chromium.net.h0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
abstract class j extends OutputStream {
    private IOException a;
    private boolean b;
    private boolean c;

    j() {
    }

    protected void a() throws IOException {
        IOException iOException = this.a;
        if (iOException != null) {
            throw iOException;
        }
    }

    protected void b() throws IOException {
        if (this.c) {
            a();
            throw new IOException("Writing after request completed.");
        }
        if (this.b) {
            throw new IOException("Stream has been closed.");
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b = true;
    }

    abstract void f() throws IOException;

    abstract boolean i() throws IOException;

    protected boolean isClosed() {
        return this.b;
    }

    abstract h0 k();

    void l(IOException iOException) {
        this.a = iOException;
        this.c = true;
    }
}
