package org.apache.commons.io.input;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class f extends FilterInputStream {
    private final ao0.f afterRead;
    private volatile boolean closed;
    private final ao0.c<IOException> exceptionHandler;

    protected static abstract class a<T, B extends yn0.d<T, B>> extends yn0.d<T, B> {
    }

    protected f(a<?, ?> aVar) throws IOException {
        throw null;
    }

    protected void afterRead(int i) throws IOException {
        this.afterRead.accept(i);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        if (((FilterInputStream) this).in == null || isClosed()) {
            return 0;
        }
        try {
            return ((FilterInputStream) this).in.available();
        } catch (IOException e) {
            handleIOException(e);
            return 0;
        }
    }

    protected void beforeRead(int i) throws IOException {
    }

    void checkOpen() throws IOException {
        c.a(!isClosed());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        xn0.g.h(((FilterInputStream) this).in, new ao0.c() { // from class: org.apache.commons.io.input.e
            @Override // ao0.c
            public final void accept(Object obj) throws IOException {
                this.b.handleIOException((IOException) obj);
            }
        });
        this.closed = true;
    }

    protected void handleIOException(IOException iOException) throws IOException {
        this.exceptionHandler.accept(iOException);
    }

    boolean isClosed() {
        return this.closed;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        if (((FilterInputStream) this).in != null) {
            ((FilterInputStream) this).in.mark(i);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in != null && ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i = 1;
        try {
            beforeRead(1);
            int i2 = ((FilterInputStream) this).in.read();
            if (i2 == -1) {
                i = -1;
            }
            afterRead(i);
            return i2;
        } catch (IOException e) {
            handleIOException(e);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e) {
            handleIOException(e);
        }
    }

    public f setReference(InputStream inputStream) {
        ((FilterInputStream) this).in = inputStream;
        return this;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return ((FilterInputStream) this).in.skip(j);
        } catch (IOException e) {
            handleIOException(e);
            return 0L;
        }
    }

    public InputStream unwrap() {
        return ((FilterInputStream) this).in;
    }

    public f(InputStream inputStream) {
        super(inputStream);
        this.exceptionHandler = new ao0.c() { // from class: org.apache.commons.io.input.d
            @Override // ao0.c
            public final void accept(Object obj) throws Throwable {
                ao0.a.a((IOException) obj);
            }
        };
        this.afterRead = ao0.f.a;
    }

    protected f(InputStream inputStream, a<?, ?> aVar) {
        super(inputStream);
        this.exceptionHandler = new ao0.c() { // from class: org.apache.commons.io.input.d
            @Override // ao0.c
            public final void accept(Object obj) throws Throwable {
                ao0.a.a((IOException) obj);
            }
        };
        throw null;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            beforeRead(xn0.g.y(bArr));
            int i = ((FilterInputStream) this).in.read(bArr);
            afterRead(i);
            return i;
        } catch (IOException e) {
            handleIOException(e);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            beforeRead(i2);
            int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
            afterRead(i3);
            return i3;
        } catch (IOException e) {
            handleIOException(e);
            return -1;
        }
    }
}
