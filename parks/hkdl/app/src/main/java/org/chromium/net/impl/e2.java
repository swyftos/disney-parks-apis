package org.chromium.net.impl;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class e2 extends org.chromium.net.h0 {
    private final org.chromium.net.h0 a;

    public e2(org.chromium.net.h0 h0Var) {
        this.a = h0Var;
    }

    @Override // org.chromium.net.h0
    public long a() throws IOException {
        return this.a.a();
    }

    @Override // org.chromium.net.h0
    public void b(org.chromium.net.i0 i0Var, ByteBuffer byteBuffer) throws IOException {
        this.a.b(i0Var, byteBuffer);
    }

    @Override // org.chromium.net.h0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // org.chromium.net.h0
    public void f(org.chromium.net.i0 i0Var) throws IOException {
        this.a.f(i0Var);
    }
}
