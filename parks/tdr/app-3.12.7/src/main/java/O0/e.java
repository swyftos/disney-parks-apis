package O0;

import M0.C1466a;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DataSourceInputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f9370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f9371b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f9375f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9373d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9374e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f9372c = new byte[1];

    public e(d dVar, g gVar) {
        this.f9370a = dVar;
        this.f9371b = gVar;
    }

    private void a() throws IOException {
        if (this.f9373d) {
            return;
        }
        this.f9370a.i(this.f9371b);
        this.f9373d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f9374e) {
            return;
        }
        this.f9370a.close();
        this.f9374e = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f9372c) == -1) {
            return -1;
        }
        return this.f9372c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        C1466a.g(!this.f9374e);
        a();
        int iC = this.f9370a.c(bArr, i10, i11);
        if (iC == -1) {
            return -1;
        }
        this.f9375f += (long) iC;
        return iC;
    }
}
