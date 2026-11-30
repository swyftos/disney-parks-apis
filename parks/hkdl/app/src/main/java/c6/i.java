package c6;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class i extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f10890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f10891b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f10895f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10893d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10894e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f10892c = new byte[1];

    public i(g gVar, k kVar) {
        this.f10890a = gVar;
        this.f10891b = kVar;
    }

    private void a() throws IOException {
        if (this.f10893d) {
            return;
        }
        this.f10890a.open(this.f10891b);
        this.f10893d = true;
    }

    public void b() throws IOException {
        a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f10894e) {
            return;
        }
        this.f10890a.close();
        this.f10894e = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f10892c) == -1) {
            return -1;
        }
        return this.f10892c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        com.google.common.base.p.y(!this.f10894e);
        a();
        int i8 = this.f10890a.read(bArr, i6, i7);
        if (i8 == -1) {
            return -1;
        }
        this.f10895f += (long) i8;
        return i8;
    }
}
