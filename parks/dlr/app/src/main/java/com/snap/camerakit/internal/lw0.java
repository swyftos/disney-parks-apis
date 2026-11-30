package com.snap.camerakit.internal;

import java.io.Closeable;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lw0 implements Closeable {
    public final boolean a;
    public final ox3 b;
    public final Deflater c;
    public final mf d;

    public lw0(boolean z) {
        this.a = z;
        ox3 ox3Var = new ox3();
        this.b = ox3Var;
        Deflater deflater = new Deflater(-1, true);
        this.c = deflater;
        this.d = new mf(ox3Var, deflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.d.close();
    }
}
