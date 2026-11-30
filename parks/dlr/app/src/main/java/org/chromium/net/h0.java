package org.chromium.net;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public abstract class h0 implements Closeable {
    public abstract long b() throws IOException;

    public abstract void c(i0 i0Var, ByteBuffer byteBuffer) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    public abstract void m(i0 i0Var) throws IOException;
}
