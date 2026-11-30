package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes31.dex */
public abstract class fj1 implements Closeable {
    public boolean E() {
        return this instanceof h00;
    }

    public abstract int F();

    public abstract int H();

    public final void a(int i) {
        if (H() < i) {
            throw new IndexOutOfBoundsException();
        }
    }

    public abstract void b(OutputStream outputStream, int i);

    public abstract void c(ByteBuffer byteBuffer);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public abstract void l(byte[] bArr, int i, int i2);

    public abstract fj1 m(int i);

    public void n() {
    }

    public abstract void q(int i);

    public void reset() {
        throw new UnsupportedOperationException();
    }
}
