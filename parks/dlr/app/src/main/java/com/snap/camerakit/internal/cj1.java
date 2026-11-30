package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cj1 implements d56 {
    public final bd4 a;
    public final wj3 b;
    public final b56 c;
    public final a5 d;

    public cj1(bd4 bd4Var, wj3 wj3Var, b56 b56Var, a5 a5Var) {
        vc0.j(b56Var, "lensAdjustmentsRepository");
        this.a = bd4Var;
        this.b = wj3Var;
        this.c = b56Var;
        this.d = a5Var;
    }

    @Override // com.snap.camerakit.internal.d56
    public final dl1 a(wj3 wj3Var) {
        vc0.j(wj3Var, "upstream");
        return wj3Var.f(new x81(this));
    }
}
