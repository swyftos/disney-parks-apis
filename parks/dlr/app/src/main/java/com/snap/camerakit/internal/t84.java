package com.snap.camerakit.internal;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t84 extends FilterInputStream {
    public final w23 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t84(o43 o43Var, BufferedInputStream bufferedInputStream) {
        super(bufferedInputStream);
        bufferedInputStream.getClass();
        this.a = o43Var.a();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            this.a.b((byte) i);
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        throw new IOException("reset not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 != -1) {
            this.a.a(bArr, i, i3);
        }
        return i3;
    }
}
