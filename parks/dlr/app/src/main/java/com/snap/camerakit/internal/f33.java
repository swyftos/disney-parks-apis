package com.snap.camerakit.internal;

import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f33 implements Closeable {
    public final t41 a;
    public final lk0 b;
    public final /* synthetic */ ki5 c;

    public f33(t41 t41Var, lk0 lk0Var, ki5 ki5Var) {
        this.c = ki5Var;
        vc0.j(t41Var, "source");
        vc0.j(lk0Var, "sink");
        this.a = t41Var;
        this.b = lk0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.d(true, true, null);
    }
}
