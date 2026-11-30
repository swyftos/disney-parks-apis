package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface np2 extends Closeable, Flushable {
    void Z1(long j, ox3 ox3Var);

    mc3 a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
