package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zd2 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;

    public zd2(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        u26 u26Var = (u26) this.a.a;
        bd4 bd4Var = (bd4) this.b.get();
        bd4 bd4Var2 = (bd4) this.c.get();
        vc0.j(u26Var, "lensesComponent");
        vc0.j(bd4Var, "cameraSizeProperties");
        vc0.j(bd4Var2, "screenZones");
        wl5 wl5Var = new wl5();
        wl5Var.c = u26Var;
        wl5Var.a = bd4Var;
        wl5Var.b = bd4Var2;
        return wl5Var;
    }
}
