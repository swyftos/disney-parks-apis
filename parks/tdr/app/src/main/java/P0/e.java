package P0;

import N0.C0574a;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DataSourceInputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f3629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f3630b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f3634f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3632d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3633e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f3631c = new byte[1];

    public e(d dVar, g gVar) {
        this.f3629a = dVar;
        this.f3630b = gVar;
    }

    private void a() throws IOException {
        if (this.f3632d) {
            return;
        }
        this.f3629a.h(this.f3630b);
        this.f3632d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f3633e) {
            return;
        }
        this.f3629a.close();
        this.f3633e = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f3631c) == -1) {
            return -1;
        }
        return this.f3631c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i5, int i6) throws IOException {
        C0574a.g(!this.f3633e);
        a();
        int iC = this.f3629a.c(bArr, i5, i6);
        if (iC == -1) {
            return -1;
        }
        this.f3634f += (long) iC;
        return iC;
    }
}
