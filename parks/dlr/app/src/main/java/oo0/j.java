package oo0;

import java.io.IOException;
import java.io.OutputStream;
import org.chromium.net.h0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
abstract class j extends OutputStream {
    private IOException a;
    private boolean b;
    private boolean c;

    j() {
    }

    void D(IOException iOException) {
        this.a = iOException;
        this.c = true;
    }

    protected void b() throws IOException {
        IOException iOException = this.a;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b = true;
    }

    protected boolean isClosed() {
        return this.b;
    }

    protected void n() throws IOException {
        if (this.c) {
            b();
            throw new IOException("Writing after request completed.");
        }
        if (this.b) {
            throw new IOException("Stream has been closed.");
        }
    }

    abstract void q() throws IOException;

    abstract boolean u() throws IOException;

    abstract h0 w();
}
