package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bc5 implements np2 {
    public final OutputStream a;
    public final c64 b;

    public bc5(OutputStream outputStream, c64 c64Var) {
        this.a = outputStream;
        this.b = c64Var;
    }

    @Override // com.snap.camerakit.internal.np2
    public final void Z1(long j, ox3 ox3Var) throws IOException {
        ya1.a(ox3Var.b, 0L, j);
        while (j > 0) {
            this.b.g();
            kd4 kd4Var = ox3Var.a;
            vc0.d(kd4Var);
            int iMin = (int) Math.min(j, kd4Var.c - kd4Var.b);
            this.a.write(kd4Var.a, kd4Var.b, iMin);
            int i = kd4Var.b + iMin;
            kd4Var.b = i;
            long j2 = iMin;
            j -= j2;
            ox3Var.b -= j2;
            if (i == kd4Var.c) {
                ox3Var.a = kd4Var.a();
                jp4.b(kd4Var);
            }
        }
    }

    @Override // com.snap.camerakit.internal.np2
    public final mc3 a() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Flushable
    public final void flush() throws IOException {
        this.a.flush();
    }

    public final String toString() {
        return "sink(" + this.a + ')';
    }
}
