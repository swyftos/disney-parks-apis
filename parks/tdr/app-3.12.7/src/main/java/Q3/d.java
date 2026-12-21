package Q3;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: ExceptionPassthroughInputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue<d> f10084c = l.g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f10085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f10086b;

    d() {
    }

    public static d c(InputStream inputStream) {
        d dVarPoll;
        Queue<d> queue = f10084c;
        synchronized (queue) {
            dVarPoll = queue.poll();
        }
        if (dVarPoll == null) {
            dVarPoll = new d();
        }
        dVarPoll.i(inputStream);
        return dVarPoll;
    }

    public IOException a() {
        return this.f10086b;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f10085a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f10085a.close();
    }

    public void h() {
        this.f10086b = null;
        this.f10085a = null;
        Queue<d> queue = f10084c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    void i(InputStream inputStream) {
        this.f10085a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f10085a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f10085a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f10085a.read();
        } catch (IOException e10) {
            this.f10086b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f10085a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return this.f10085a.skip(j10);
        } catch (IOException e10) {
            this.f10086b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f10085a.read(bArr);
        } catch (IOException e10) {
            this.f10086b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f10085a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f10086b = e10;
            throw e10;
        }
    }
}
