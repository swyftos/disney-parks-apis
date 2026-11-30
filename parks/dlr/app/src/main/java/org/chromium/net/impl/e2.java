package org.chromium.net.impl;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class e2 extends org.chromium.net.h0 {
    private final org.chromium.net.h0 a;

    public e2(org.chromium.net.h0 h0Var) {
        this.a = h0Var;
    }

    @Override // org.chromium.net.h0
    public long b() throws IOException {
        return this.a.b();
    }

    @Override // org.chromium.net.h0
    public void c(org.chromium.net.i0 i0Var, ByteBuffer byteBuffer) throws IOException {
        this.a.c(i0Var, byteBuffer);
    }

    @Override // org.chromium.net.h0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // org.chromium.net.h0
    public void m(org.chromium.net.i0 i0Var) throws IOException {
        this.a.m(i0Var);
    }
}
