package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes31.dex */
public final class dp5 implements f25 {
    public final t41 a;
    public int b;
    public byte c;
    public int d;
    public int e;
    public short f;

    public dp5(t41 t41Var) {
        this.a = t41Var;
    }

    @Override // com.snap.camerakit.internal.f25
    public final long W1(long j, ox3 ox3Var) throws IOException {
        int i;
        int iH0;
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
            this.f = (short) 0;
            if ((this.c & 4) != 0) {
                return -1L;
            }
            i = this.d;
            t41 t41Var = this.a;
            Logger logger = iq.a;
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
            byte bZ0 = (byte) (t41Var2.b.z0() & UByte.MAX_VALUE);
            t41 t41Var3 = this.a;
            t41Var3.F(1L);
            this.c = (byte) (t41Var3.b.z0() & UByte.MAX_VALUE);
            Logger logger2 = iq.a;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(jz5.a(true, this.d, this.b, bZ0, this.c));
            }
            t41 t41Var4 = this.a;
            t41Var4.F(4L);
            iH0 = t41Var4.b.H0() & IntCompanionObject.MAX_VALUE;
            this.d = iH0;
            if (bZ0 != 9) {
                iq.b("%s != TYPE_CONTINUATION", new Object[]{Byte.valueOf(bZ0)});
                throw null;
            }
        } while (iH0 == i);
        iq.b("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.a.a.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
