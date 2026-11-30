package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes31.dex */
public final class zk5 implements f25 {
    public final /* synthetic */ c64 a;
    public final /* synthetic */ j20 b;

    public zk5(c64 c64Var, j20 j20Var) {
        this.a = c64Var;
        this.b = j20Var;
    }

    @Override // com.snap.camerakit.internal.f25
    public final long W1(long j, ox3 ox3Var) {
        vc0.j(ox3Var, "sink");
        c64 c64Var = this.a;
        j20 j20Var = this.b;
        c64Var.i();
        try {
            try {
                long jW1 = j20Var.W1(j, ox3Var);
                if (c64Var.j()) {
                    throw c64Var.l(null);
                }
                return jW1;
            } catch (IOException e) {
                if (c64Var.j()) {
                    throw c64Var.l(e);
                }
                throw e;
            }
        } catch (Throwable th) {
            c64Var.j();
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        c64 c64Var = this.a;
        j20 j20Var = this.b;
        c64Var.i();
        try {
            try {
                j20Var.a.close();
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
        return "AsyncTimeout.source(" + this.b + ')';
    }
}
