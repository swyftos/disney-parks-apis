package com.snap.camerakit.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qn4 extends u25 {
    public int[] i;
    public int[] j;

    @Override // com.snap.camerakit.internal.fw1
    public final void b(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferC = c(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferC.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferC.flip();
    }

    @Override // com.snap.camerakit.internal.u25
    public final es0 d(es0 es0Var) throws bc1 {
        int[] iArr = this.i;
        if (iArr == null) {
            return es0.e;
        }
        if (es0Var.c != 2) {
            throw new bc1(es0Var);
        }
        boolean z = es0Var.b != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= es0Var.b) {
                throw new bc1(es0Var);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new es0(es0Var.a, iArr.length, 2) : es0.e;
    }

    @Override // com.snap.camerakit.internal.u25
    public final void e() {
        this.j = this.i;
    }

    @Override // com.snap.camerakit.internal.u25
    public final void g() {
        this.j = null;
        this.i = null;
    }
}
