package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tf4 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final iu3 c;

    public tf4(pm0 pm0Var, yd1 yd1Var, iu3 iu3Var) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = iu3Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        boolean zBooleanValue = ((Boolean) this.a.a).booleanValue();
        bd4 bd4Var = (bd4) this.b.get();
        cs1 cs1Var = (cs1) this.c.get();
        vc0.j(bd4Var, "lensCore");
        return zBooleanValue ? new un0(new pa2(bd4Var, cs1Var)) : wb5.a;
    }
}
