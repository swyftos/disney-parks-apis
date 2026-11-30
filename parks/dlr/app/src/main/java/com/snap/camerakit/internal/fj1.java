package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fj1 implements Closeable {
    public abstract int D();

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

    public abstract void m(byte[] bArr, int i, int i2);

    public abstract fj1 n(int i);

    public void q() {
    }

    public void reset() {
        throw new UnsupportedOperationException();
    }

    public abstract void u(int i);

    public boolean w() {
        return this instanceof h00;
    }
}
