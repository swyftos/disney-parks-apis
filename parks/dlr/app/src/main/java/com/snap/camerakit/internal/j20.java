package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j20 implements f25 {
    public final InputStream a;
    public final mc3 b;

    public j20(InputStream inputStream, mc3 mc3Var) {
        this.a = inputStream;
        this.b = mc3Var;
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    @Override // com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) throws IOException {
        boolean z;
        vc0.j(ox3Var, "sink");
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("byteCount < 0: ", j).toString());
        }
        try {
            this.b.g();
            kd4 kd4VarY = ox3Var.Y(1);
            int i = this.a.read(kd4VarY.a, kd4VarY.c, (int) Math.min(j, 8192 - kd4VarY.c));
            if (i != -1) {
                kd4VarY.c += i;
                long j2 = i;
                ox3Var.b += j2;
                return j2;
            }
            if (kd4VarY.b != kd4VarY.c) {
                return -1L;
            }
            ox3Var.a = kd4VarY.a();
            jp4.b(kd4VarY);
            return -1L;
        } catch (AssertionError e) {
            Logger logger = ah0.a;
            if (e.getCause() != null) {
                String message = e.getMessage();
                z = message != null ? rn.n(message, "getsockname failed") : false;
            }
            if (z) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    public final String toString() {
        return "source(" + this.a + ')';
    }
}
