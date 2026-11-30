package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes31.dex */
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
    public final long W1(long j, ox3 ox3Var) throws IOException {
        int i;
        int iH0;
        vc0.j(ox3Var, "sink");
        do {
            int i2 = this.e;
            if (i2 != 0) {
                long jW1 = this.a.W1(Math.min(j, i2), ox3Var);
                if (jW1 == -1) {
                    return -1L;
                }
                this.e -= (int) jW1;
                return jW1;
            }
            this.a.H(this.f);
            this.f = 0;
            if ((this.c & 4) != 0) {
                return -1L;
            }
            i = this.d;
            t41 t41Var = this.a;
            byte[] bArr = bf3.a;
            vc0.j(t41Var, "<this>");
            t41Var.F(1L);
            int iZ0 = (t41Var.b.z0() & UByte.MAX_VALUE) << 16;
            t41Var.F(1L);
            int iZ1 = iZ0 | ((t41Var.b.z0() & UByte.MAX_VALUE) << 8);
            t41Var.F(1L);
            int iZ2 = (t41Var.b.z0() & UByte.MAX_VALUE) | iZ1;
            this.e = iZ2;
            this.b = iZ2;
            t41 t41Var2 = this.a;
            t41Var2.F(1L);
            int iZ3 = t41Var2.b.z0() & UByte.MAX_VALUE;
            t41 t41Var3 = this.a;
            t41Var3.F(1L);
            this.c = t41Var3.b.z0() & UByte.MAX_VALUE;
            Logger logger = a6.d;
            if (logger.isLoggable(Level.FINE)) {
                yn3 yn3Var = uf.a;
                logger.fine(uf.a(true, this.d, this.b, iZ3, this.c));
            }
            t41 t41Var4 = this.a;
            t41Var4.F(4L);
            iH0 = t41Var4.b.H0() & IntCompanionObject.MAX_VALUE;
            this.d = iH0;
            if (iZ3 != 9) {
                throw new IOException(iZ3 + " != TYPE_CONTINUATION");
            }
        } while (iH0 == i);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.a.a.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
