package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zi1 implements yd1 {
    public final jh4 a;
    public final yd1 b;
    public final yd1 c;
    public final z1 d;

    public zi1(jh4 jh4Var, yd1 yd1Var, yd1 yd1Var2, z1 z1Var) {
        this.a = jh4Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Extension.Registry registry = (Extension.Registry) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        nj1 nj1Var = (nj1) this.c.get();
        yq5 yq5Var = (yq5) this.d.get();
        vc0.j(bd4Var, "lensCore");
        vc0.j(nj1Var, "disposeOnClose");
        return new un0(new zb6(registry, bd4Var, yq5Var, nj1Var));
    }
}
