package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ya5 implements np2 {
    public final /* synthetic */ c64 a;
    public final /* synthetic */ bc5 b;

    public ya5(c64 c64Var, bc5 bc5Var) {
        this.a = c64Var;
        this.b = bc5Var;
    }

    @Override // com.snap.camerakit.internal.np2
    public final void Z1(long j, ox3 ox3Var) throws IOException {
        ya1.a(ox3Var.b, 0L, j);
        while (true) {
            long j2 = 0;
            if (j <= 0) {
                return;
            }
            kd4 kd4Var = ox3Var.a;
            vc0.d(kd4Var);
            while (j2 < 65536) {
                j2 += (long) (kd4Var.c - kd4Var.b);
                if (j2 >= j) {
                    j2 = j;
                    break;
                } else {
                    kd4Var = kd4Var.f;
                    vc0.d(kd4Var);
                }
            }
            c64 c64Var = this.a;
            bc5 bc5Var = this.b;
            c64Var.i();
            try {
                try {
                    bc5Var.Z1(j2, ox3Var);
                    if (c64Var.j()) {
                        throw c64Var.l(null);
                    }
                    j -= j2;
                } catch (IOException e) {
                    if (!c64Var.j()) {
                        throw e;
                    }
                    throw c64Var.l(e);
                }
            } catch (Throwable th) {
                c64Var.j();
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.np2
    public final mc3 a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        c64 c64Var = this.a;
        bc5 bc5Var = this.b;
        c64Var.i();
        try {
            try {
                bc5Var.a.close();
                if (c64Var.j()) {
                    throw c64Var.l(null);
                }
            } catch (IOException e) {
                if (!c64Var.j()) {
                    throw e;
                }
                throw c64Var.l(e);
            }
        } catch (Throwable th) {
            c64Var.j();
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Flushable
    public final void flush() throws IOException {
        c64 c64Var = this.a;
        bc5 bc5Var = this.b;
        c64Var.i();
        try {
            try {
                bc5Var.a.flush();
                if (c64Var.j()) {
                    throw c64Var.l(null);
                }
            } catch (IOException e) {
                if (!c64Var.j()) {
                    throw e;
                }
                throw c64Var.l(e);
            }
        } catch (Throwable th) {
            c64Var.j();
            throw th;
        }
    }

    public final String toString() {
        return "AsyncTimeout.sink(" + this.b + ')';
    }
}
