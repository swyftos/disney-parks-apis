package R3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContentLengthInputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3870b;

    private c(InputStream inputStream, long j5) {
        super(inputStream);
        this.f3869a = j5;
    }

    private int a(int i5) throws IOException {
        if (i5 >= 0) {
            this.f3870b += i5;
            return i5;
        }
        if (this.f3869a - ((long) this.f3870b) <= 0) {
            return i5;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f3869a + ", but read: " + this.f3870b);
    }

    public static InputStream c(InputStream inputStream, long j5) {
        return new c(inputStream, j5);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f3869a - ((long) this.f3870b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i5;
        i5 = super.read();
        a(i5 >= 0 ? 1 : -1);
        return i5;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i5, int i6) throws IOException {
        return a(super.read(bArr, i5, i6));
    }
}
