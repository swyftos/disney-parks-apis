package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface fw1 {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    es0 a(es0 es0Var);

    ByteBuffer a();

    void b();

    void b(ByteBuffer byteBuffer);

    boolean c();

    boolean d();

    void flush();

    void reset();
}
