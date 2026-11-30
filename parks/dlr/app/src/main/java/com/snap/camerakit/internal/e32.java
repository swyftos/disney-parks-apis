package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e32 implements Closeable {
    public final zx2 a;
    public final AtomicLong b;
    public final /* synthetic */ Closeable c;

    public e32(zx2 zx2Var, AtomicLong atomicLong, Closeable closeable) {
        vc0.j(closeable, "closeable");
        this.a = zx2Var;
        this.b = atomicLong;
        this.c = closeable;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.c.close();
    }
}
