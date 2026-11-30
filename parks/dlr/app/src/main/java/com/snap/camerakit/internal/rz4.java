package com.snap.camerakit.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rz4 implements rj5 {
    @Override // com.snap.camerakit.internal.ot5
    public final int a(fj1 fj1Var, int i, Object obj, int i2) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(byteBuffer.position() + i);
        fj1Var.c(byteBuffer);
        byteBuffer.limit(iLimit);
        return 0;
    }
}
