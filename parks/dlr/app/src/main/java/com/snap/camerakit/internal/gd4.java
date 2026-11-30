package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gd4 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final z1 e;
    public final pm0 f;
    public final pm0 g;

    public gd4(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, z1 z1Var, pm0 pm0Var2, pm0 pm0Var3) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = yd1Var3;
        this.e = z1Var;
        this.f = pm0Var2;
        this.g = pm0Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        u26 u26Var = (u26) this.a.a;
        b56 b56Var = (b56) this.b.get();
        p05 p05Var = (p05) this.c.get();
        au1 au1Var = (au1) this.d.get();
        yq5 yq5Var = (yq5) this.e.get();
        cs1 cs1Var = (cs1) this.f.a;
        op3 op3Var = (op3) this.g.a;
        vc0.j(u26Var, "lensesComponent");
        vc0.j(b56Var, "mainLensRepository");
        vc0.j(p05Var, "lensDownloadStatusProvider");
        vc0.j(au1Var, "lensContentInfoProvider");
        if (op3Var != null) {
            return op3Var;
        }
        wg0 wg0Var = (wg0) u26Var;
        return new wk2(new fn1((bd4) wg0Var.N.get(), b56Var, (lk) wg0Var.K.get(), p05Var, new a5(new l2("DefaultLensesComponent.cameraKitCameraUseCase"), yq5Var.a)), (bd4) wg0Var.N.get(), b56Var, p05Var, au1Var, (cs1) vi0.a((cs1) ((h11) wg0Var.e).S.get()), (cs1) vi0.a((cs1) ((h11) wg0Var.e).h0.get()), cs1Var, ec6.a, a.a);
    }
}
