package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iv4 implements np2 {
    public final wl1 a;
    public boolean b;
    public final /* synthetic */ gf5 c;

    public iv4(gf5 gf5Var) {
        this.c = gf5Var;
        this.a = new wl1(gf5Var.d.a.a());
    }

    @Override // com.snap.camerakit.internal.np2
    public final void Z1(long j, ox3 ox3Var) {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        long j2 = ox3Var.b;
        byte[] bArr = bf3.a;
        if (j < 0 || 0 > j2 || j2 < j) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.c.d.Z1(j, ox3Var);
    }

    @Override // com.snap.camerakit.internal.np2
    public final mc3 a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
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
    public final void flush() {
        if (this.b) {
            return;
        }
        this.c.d.flush();
    }
}
