package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aq0 implements yd1 {
    public final yd1 a;
    public final ip2 b;

    public aq0(yd1 yd1Var, ip2 ip2Var) {
        this.a = yd1Var;
        this.b = ip2Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        cs1 cs1Var = (cs1) this.b.get();
        vc0.j(bd4Var, "lensCore");
        return new un0(new tz3(bd4Var, cs1Var));
    }
}
