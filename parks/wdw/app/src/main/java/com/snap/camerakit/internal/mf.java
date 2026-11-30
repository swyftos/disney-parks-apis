package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes31.dex */
public final class mf implements np2 {
    public final lk0 a;
    public final Deflater b;
    public boolean c;

    public mf(ox3 ox3Var, Deflater deflater) {
        this.a = new lk0(ox3Var);
        this.b = deflater;
    }

    @Override // com.snap.camerakit.internal.np2
    public final void T1(long j, ox3 ox3Var) throws IOException {
        ya1.a(ox3Var.b, 0L, j);
        while (j > 0) {
            kd4 kd4Var = ox3Var.a;
            vc0.d(kd4Var);
            int iMin = (int) Math.min(j, kd4Var.c - kd4Var.b);
            this.b.setInput(kd4Var.a, kd4Var.b, iMin);
            b(false);
            long j2 = iMin;
            ox3Var.b -= j2;
            int i = kd4Var.b + iMin;
            kd4Var.b = i;
            if (i == kd4Var.c) {
                ox3Var.a = kd4Var.a();
                jp4.b(kd4Var);
            }
            j -= j2;
        }
    }

    @Override // com.snap.camerakit.internal.np2
    public final mc3 a() {
        return this.a.a.a();
    }

    public final void b(boolean z) throws IOException {
        kd4 kd4VarB0;
        int iDeflate;
        ox3 ox3Var = this.a.b;
        while (true) {
            kd4VarB0 = ox3Var.b0(1);
            if (z) {
                try {
                    Deflater deflater = this.b;
                    byte[] bArr = kd4VarB0.a;
                    int i = kd4VarB0.c;
                    iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                Deflater deflater2 = this.b;
                byte[] bArr2 = kd4VarB0.a;
                int i2 = kd4VarB0.c;
                iDeflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                kd4VarB0.c += iDeflate;
                ox3Var.b += (long) iDeflate;
                this.a.n();
            } else if (this.b.needsInput()) {
                break;
            }
        }
        if (kd4VarB0.b == kd4VarB0.c) {
            ox3Var.a = kd4VarB0.a();
            jp4.b(kd4VarB0);
        }
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.c) {
            return;
        }
        this.b.finish();
        b(false);
        th = null;
        try {
            this.b.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Flushable
    public final void flush() throws IOException {
        b(true);
        this.a.flush();
    }

    public final String toString() {
        return "DeflaterSink(" + this.a + ')';
    }
}
