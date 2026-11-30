package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i96 implements f25 {
    public final t41 a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    public i96(t41 t41Var) {
        vc0.j(t41Var, "source");
        this.a = t41Var;
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.a.a.a();
    }

    @Override // com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) throws IOException {
        int i;
        int iN0;
        vc0.j(ox3Var, "sink");
        do {
            int i2 = this.e;
            if (i2 != 0) {
                long jC2 = this.a.c2(Math.min(j, i2), ox3Var);
                if (jC2 == -1) {
                    return -1L;
                }
                this.e -= (int) jC2;
                return jC2;
            }
            this.a.D(this.f);
            this.f = 0;
            if ((this.c & 4) != 0) {
                return -1L;
            }
            i = this.d;
            t41 t41Var = this.a;
            byte[] bArr = bf3.a;
            vc0.j(t41Var, "<this>");
            t41Var.w(1L);
            int iK0 = (t41Var.b.K0() & UByte.MAX_VALUE) << 16;
            t41Var.w(1L);
            int iK1 = iK0 | ((t41Var.b.K0() & UByte.MAX_VALUE) << 8);
            t41Var.w(1L);
            int iK2 = (t41Var.b.K0() & UByte.MAX_VALUE) | iK1;
            this.e = iK2;
            this.b = iK2;
            t41 t41Var2 = this.a;
            t41Var2.w(1L);
            int iK3 = t41Var2.b.K0() & UByte.MAX_VALUE;
            t41 t41Var3 = this.a;
            t41Var3.w(1L);
            this.c = t41Var3.b.K0() & UByte.MAX_VALUE;
            Logger logger = a6.d;
            if (logger.isLoggable(Level.FINE)) {
                yn3 yn3Var = uf.a;
                logger.fine(uf.a(true, this.d, this.b, iK3, this.c));
            }
            t41 t41Var4 = this.a;
            t41Var4.w(4L);
            iN0 = t41Var4.b.N0() & IntCompanionObject.MAX_VALUE;
            this.d = iN0;
            if (iK3 != 9) {
                throw new IOException(iK3 + " != TYPE_CONTINUATION");
            }
        } while (iN0 == i);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
