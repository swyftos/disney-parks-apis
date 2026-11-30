package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g71 implements ad3 {
    public final byte[] a = new byte[ConstantsKt.DEFAULT_BLOCK_SIZE];

    @Override // com.snap.camerakit.internal.ad3
    public final void a(th4 th4Var) {
    }

    @Override // com.snap.camerakit.internal.ad3
    public final int b(fj5 fj5Var, int i, boolean z) throws EOFException, InterruptedIOException {
        h23 h23Var = (h23) fj5Var;
        int iA = h23Var.a(this.a, 0, Math.min(this.a.length, i));
        if (iA != -1) {
            return iA;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.snap.camerakit.internal.ad3
    public final void c(long j, int i, int i2, int i3, z23 z23Var) {
    }
}
