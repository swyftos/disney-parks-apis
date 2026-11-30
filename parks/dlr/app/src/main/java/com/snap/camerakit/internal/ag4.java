package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ag4 implements yd1 {
    public final fs3 a;
    public final yd1 b;
    public final yd1 c;

    public ag4(fs3 fs3Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = fs3Var;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bl3 bl3Var = (bl3) this.a.get();
        b56 b56Var = (b56) this.b.get();
        bd4 bd4Var = (bd4) this.c.get();
        vc0.j(b56Var, "mainLensRepository");
        vc0.j(bd4Var, "downloadPriority");
        bl3Var.b = new cu3(b56Var, bd4Var);
        bl3Var.d = bd4Var;
        return bl3Var;
    }
}
