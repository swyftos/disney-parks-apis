package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h00 extends fj1 {
    public int a;
    public final int b;
    public final byte[] c;
    public int d = -1;

    public h00(byte[] bArr, int i, int i2) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException("offset must be >= 0");
        }
        if (!(i2 >= 0)) {
            throw new IllegalArgumentException("length must be >= 0");
        }
        int i3 = i2 + i;
        if (!(i3 <= bArr.length)) {
            throw new IllegalArgumentException("offset + length exceeds array boundary");
        }
        this.c = bArr;
        this.a = i;
        this.b = i3;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final int D() {
        a(1);
        byte[] bArr = this.c;
        int i = this.a;
        this.a = i + 1;
        return bArr[i] & UByte.MAX_VALUE;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final int H() {
        return this.b - this.a;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void b(OutputStream outputStream, int i) throws IOException {
        a(i);
        outputStream.write(this.c, this.a, i);
        this.a += i;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void c(ByteBuffer byteBuffer) {
        gt0.a(byteBuffer, "dest");
        int iRemaining = byteBuffer.remaining();
        a(iRemaining);
        byteBuffer.put(this.c, this.a, iRemaining);
        this.a += iRemaining;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void m(byte[] bArr, int i, int i2) {
        System.arraycopy(this.c, this.a, bArr, i, i2);
        this.a += i2;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final fj1 n(int i) {
        a(i);
        int i2 = this.a;
        this.a = i2 + i;
        return new h00(this.c, i2, i);
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void q() {
        this.d = this.a;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void reset() {
        int i = this.d;
        if (i == -1) {
            throw new InvalidMarkException();
        }
        this.a = i;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void u(int i) {
        a(i);
        this.a += i;
    }
}
