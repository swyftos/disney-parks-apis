package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d2 extends fj1 {
    public final ox3 a;

    public d2(ox3 ox3Var) {
        this.a = ox3Var;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final int D() {
        try {
            return this.a.K0() & UByte.MAX_VALUE;
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }

    @Override // com.snap.camerakit.internal.fj1
    public final int H() {
        return (int) this.a.b;
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void b(OutputStream outputStream, int i) throws IOException {
        ox3 ox3Var = this.a;
        long j = i;
        vc0.j(outputStream, "out");
        ya1.a(ox3Var.b, 0L, j);
        kd4 kd4Var = ox3Var.a;
        while (j > 0) {
            vc0.d(kd4Var);
            int iMin = (int) Math.min(j, kd4Var.c - kd4Var.b);
            outputStream.write(kd4Var.a, kd4Var.b, iMin);
            int i2 = kd4Var.b + iMin;
            kd4Var.b = i2;
            long j2 = iMin;
            ox3Var.b -= j2;
            j -= j2;
            if (i2 == kd4Var.c) {
                kd4 kd4VarA = kd4Var.a();
                ox3Var.a = kd4VarA;
                jp4.b(kd4Var);
                kd4Var = kd4VarA;
            }
        }
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void c(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // com.snap.camerakit.internal.fj1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        ox3 ox3Var = this.a;
        ox3Var.v0(ox3Var.b);
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void m(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int iA = this.a.a(bArr, i, i2);
            if (iA == -1) {
                throw new IndexOutOfBoundsException(ax3.a("EOF trying to read ", i2, " bytes"));
            }
            i2 -= iA;
            i += iA;
        }
    }

    @Override // com.snap.camerakit.internal.fj1
    public final fj1 n(int i) {
        ox3 ox3Var = new ox3();
        ox3Var.Z1(i, this.a);
        return new d2(ox3Var);
    }

    @Override // com.snap.camerakit.internal.fj1
    public final void u(int i) {
        try {
            this.a.v0(i);
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }
}
