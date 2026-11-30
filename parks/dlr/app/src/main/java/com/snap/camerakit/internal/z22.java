package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class z22 extends wy0 {
    public z22() {
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // com.snap.camerakit.internal.w23
    public final w23 a(byte[] bArr, int i, int i2) {
        gt0.d(i, i + i2, bArr.length);
        pu2 pu2Var = (pu2) this;
        gt0.f("Cannot re-use a Hasher after calling hash() on it", !pu2Var.c);
        pu2Var.a.update(bArr, i, i2);
        return this;
    }

    @Override // com.snap.camerakit.internal.w23
    public final w23 b(byte b) {
        pu2 pu2Var = (pu2) this;
        gt0.f("Cannot re-use a Hasher after calling hash() on it", !pu2Var.c);
        pu2Var.a.update(b);
        return this;
    }

    @Override // com.snap.camerakit.internal.wy0
    public final w23 d(byte[] bArr) {
        bArr.getClass();
        int length = bArr.length;
        pu2 pu2Var = (pu2) this;
        gt0.f("Cannot re-use a Hasher after calling hash() on it", !pu2Var.c);
        pu2Var.a.update(bArr, 0, length);
        return this;
    }
}
