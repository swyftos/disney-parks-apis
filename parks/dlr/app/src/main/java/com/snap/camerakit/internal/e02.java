package com.snap.camerakit.internal;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e02 extends FilterInputStream {
    public final int a;
    public final hc1 b;
    public long c;
    public long d;
    public long e;

    public e02(InputStream inputStream, int i, hc1 hc1Var) {
        super(inputStream);
        this.e = -1L;
        this.a = i;
        this.b = hc1Var;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
        this.e = this.d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            this.d++;
        }
        long j = this.d;
        if (j > this.a) {
            throw lg2.l.e("Decompressed gRPC message exceeds maximum size " + this.a).d();
        }
        if (j > this.c) {
            for (d24 d24Var : this.b.a) {
                d24Var.getClass();
            }
            this.c = this.d;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.e == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.d = this.e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j);
        long j2 = this.d + jSkip;
        this.d = j2;
        if (j2 > this.a) {
            throw lg2.l.e("Decompressed gRPC message exceeds maximum size " + this.a).d();
        }
        if (j2 > this.c) {
            for (d24 d24Var : this.b.a) {
                d24Var.getClass();
            }
            this.c = this.d;
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 != -1) {
            this.d += (long) i3;
        }
        long j = this.d;
        if (j > this.a) {
            throw lg2.l.e("Decompressed gRPC message exceeds maximum size " + this.a).d();
        }
        if (j > this.c) {
            for (d24 d24Var : this.b.a) {
                d24Var.getClass();
            }
            this.c = this.d;
        }
        return i3;
    }
}
