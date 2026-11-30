package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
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
    public final mc3 a() {
        return this.a.a.a();
    }

    @Override // com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) throws IOException {
        int i;
        int iN0;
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
            this.f = (short) 0;
            if ((this.c & 4) != 0) {
                return -1L;
            }
            i = this.d;
            t41 t41Var = this.a;
            Logger logger = iq.a;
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
            byte bK0 = (byte) (t41Var2.b.K0() & UByte.MAX_VALUE);
            t41 t41Var3 = this.a;
            t41Var3.w(1L);
            this.c = (byte) (t41Var3.b.K0() & UByte.MAX_VALUE);
            Logger logger2 = iq.a;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(jz5.a(true, this.d, this.b, bK0, this.c));
            }
            t41 t41Var4 = this.a;
            t41Var4.w(4L);
            iN0 = t41Var4.b.N0() & IntCompanionObject.MAX_VALUE;
            this.d = iN0;
            if (bK0 != 9) {
                iq.b("%s != TYPE_CONTINUATION", new Object[]{Byte.valueOf(bK0)});
                throw null;
            }
        } while (iN0 == i);
        iq.b("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
