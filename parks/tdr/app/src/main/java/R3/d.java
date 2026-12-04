package R3;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: ExceptionPassthroughInputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue<d> f3871c = l.g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f3872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f3873b;

    d() {
    }

    public static d c(InputStream inputStream) {
        d dVarPoll;
        Queue<d> queue = f3871c;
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
        return this.f3873b;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f3872a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3872a.close();
    }

    public void h() {
        this.f3873b = null;
        this.f3872a = null;
        Queue<d> queue = f3871c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    void i(InputStream inputStream) {
        this.f3872a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i5) {
        this.f3872a.mark(i5);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f3872a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f3872a.read();
        } catch (IOException e5) {
            this.f3873b = e5;
            throw e5;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f3872a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j5) throws IOException {
        try {
            return this.f3872a.skip(j5);
        } catch (IOException e5) {
            this.f3873b = e5;
            throw e5;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f3872a.read(bArr);
        } catch (IOException e5) {
            this.f3873b = e5;
            throw e5;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i5, int i6) throws IOException {
        try {
            return this.f3872a.read(bArr, i5, i6);
        } catch (IOException e5) {
            this.f3873b = e5;
            throw e5;
        }
    }
}
