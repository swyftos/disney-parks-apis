package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oy3 implements np2 {
    public final wl1 a;
    public boolean b;
    public final /* synthetic */ gf5 c;

    public oy3(gf5 gf5Var) {
        this.c = gf5Var;
        this.a = new wl1(gf5Var.d.a.a());
    }

    @Override // com.snap.camerakit.internal.np2
    public final void Z1(long j, ox3 ox3Var) {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return;
        }
        lk0 lk0Var = this.c.d;
        if (lk0Var.c) {
            throw new IllegalStateException("closed");
        }
        lk0Var.b.z0(j);
        lk0Var.n();
        this.c.d.a("\r\n");
        this.c.d.Z1(j, ox3Var);
        this.c.d.a("\r\n");
    }

    @Override // com.snap.camerakit.internal.np2
    public final mc3 a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c.d.a("0\r\n\r\n");
        gf5 gf5Var = this.c;
        wl1 wl1Var = this.a;
        gf5Var.getClass();
        mc3 mc3Var = wl1Var.e;
        wl1Var.e = mc3.d;
        mc3Var.a();
        mc3Var.d();
        this.c.e = 3;
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Flushable
    public final synchronized void flush() {
        if (this.b) {
            return;
        }
        this.c.d.flush();
    }
}
