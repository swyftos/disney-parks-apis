package com.snap.camerakit.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x86 extends u25 {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m = up3.f;
    public int n;
    public long o;

    @Override // com.snap.camerakit.internal.u25, com.snap.camerakit.internal.fw1
    public final ByteBuffer a() {
        int i;
        if (super.c() && (i = this.n) > 0) {
            c(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        ByteBuffer byteBuffer = this.g;
        this.g = fw1.a;
        return byteBuffer;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += (long) (iMin / this.b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer byteBufferC = c(length);
        int i3 = this.n;
        int i4 = up3.a;
        int iMax = Math.max(0, Math.min(length, i3));
        byteBufferC.put(this.m, 0, iMax);
        int iMax2 = Math.max(0, Math.min(length - iMax, i2));
        byteBuffer.limit(byteBuffer.position() + iMax2);
        byteBufferC.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i5 = i2 - iMax2;
        int i6 = this.n - iMax;
        this.n = i6;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iMax, bArr, 0, i6);
        byteBuffer.get(this.m, this.n, i5);
        this.n += i5;
        byteBufferC.flip();
    }

    @Override // com.snap.camerakit.internal.u25, com.snap.camerakit.internal.fw1
    public final boolean c() {
        return super.c() && this.n == 0;
    }

    @Override // com.snap.camerakit.internal.u25
    public final es0 d(es0 es0Var) throws bc1 {
        if (es0Var.c != 2) {
            throw new bc1(es0Var);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? es0.e : es0Var;
    }

    @Override // com.snap.camerakit.internal.u25
    public final void e() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // com.snap.camerakit.internal.u25
    public final void f() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // com.snap.camerakit.internal.u25
    public final void g() {
        this.m = up3.f;
    }
}
