package org.chromium.net.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
class e0 implements CronetBidirectionalStream.e {
    e0() {
    }

    public static CronetBidirectionalStream.e c() {
        return new e0();
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.e
    public void a(long j) {
        tm0.a.V(j);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.e
    public boolean b(long j, ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, boolean z) {
        return tm0.a.W(j, byteBufferArr, iArr, iArr2, z);
    }
}
