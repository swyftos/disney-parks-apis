package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t21 implements yd1 {
    public final pm0 a;
    public final qr0 b;
    public final pm0 c;

    public t21(pm0 pm0Var, qr0 qr0Var, pm0 pm0Var2) {
        this.a = pm0Var;
        this.b = qr0Var;
        this.c = pm0Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.a;
        b56 b56Var = (b56) this.b.get();
        p05 p05Var = (p05) this.c.a;
        vc0.j(bd4Var, "selectedLens");
        vc0.j(p05Var, "lensDownloadStatusProvider");
        return new r42(bd4Var, b56Var, p05Var);
    }
}
