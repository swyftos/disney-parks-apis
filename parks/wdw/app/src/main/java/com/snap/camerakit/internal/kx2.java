package com.snap.camerakit.internal;

/* JADX INFO: loaded from: classes31.dex */
public final class kx2 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final m52 c;

    public kx2(pm0 pm0Var, yd1 yd1Var, m52 m52Var) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = m52Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        u26 u26Var = (u26) this.a.a;
        bd4 bd4Var = (bd4) this.b.get();
        hx hxVar = (hx) this.c.get();
        vc0.j(u26Var, "component");
        vc0.j(bd4Var, "viewGroupProvider");
        m2 m2Var = new m2();
        m2Var.a = u26Var;
        m2Var.c = u26Var;
        m2Var.b = new zo2(new et4(new te2(Integer.valueOf(wl0.q.ThemeOverlay_CameraKit_Lenses_Input), ((wg0) u26Var).n())));
        m2Var.e = bd4.j0(Boolean.FALSE);
        m2Var.b = hxVar;
        return new q15(m2Var, bd4Var);
    }
}
