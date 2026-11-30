package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g81 implements Closeable {
    public final /* synthetic */ Closeable a;
    public final /* synthetic */ z30 b;

    public g81(Closeable closeable, z30 z30Var) {
        this.a = closeable;
        this.b = z30Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
        this.b.d = null;
    }

    public final void finalize() {
        this.b.c();
    }
}
