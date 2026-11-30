package org.chromium.net;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class h0 implements Closeable {
    public abstract long a() throws IOException;

    public abstract void b(i0 i0Var, ByteBuffer byteBuffer) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    public abstract void f(i0 i0Var) throws IOException;
}
