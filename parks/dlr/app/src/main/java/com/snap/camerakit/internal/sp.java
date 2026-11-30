package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sp extends InputStream implements g22 {
    public final fj1 a;

    public sp(fj1 fj1Var) {
        this.a = (fj1) gt0.a(fj1Var, "buffer");
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.a.H();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.a.q();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.a.w();
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.a.H() == 0) {
            return -1;
        }
        return this.a.D();
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        int iMin = (int) Math.min(this.a.H(), j);
        this.a.u(iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (this.a.H() == 0) {
            return -1;
        }
        int iMin = Math.min(this.a.H(), i2);
        this.a.m(bArr, i, iMin);
        return iMin;
    }
}
