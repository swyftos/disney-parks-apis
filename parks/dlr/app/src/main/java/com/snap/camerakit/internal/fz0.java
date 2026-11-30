package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fz0 implements yd1 {
    public final yd1 a;
    public final yd1 b;

    public fz0(yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        lk lkVar = (lk) this.a.get();
        lk lkVar2 = (lk) this.b.get();
        vc0.j(lkVar, "inMemoryConfigurationRepository");
        vc0.j(lkVar2, "circumstanceEngineConfigurationRepository");
        return new qv2(lkVar, lkVar2);
    }
}
