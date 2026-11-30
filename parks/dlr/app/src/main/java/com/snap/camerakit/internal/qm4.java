package com.snap.camerakit.internal;

import java.io.Closeable;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qm4 implements Closeable {
    public final boolean a;
    public final ox3 b;
    public final Inflater c;
    public final e7 d;

    public qm4(boolean z) {
        this.a = z;
        ox3 ox3Var = new ox3();
        this.b = ox3Var;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new e7(ox3Var, inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }
}
