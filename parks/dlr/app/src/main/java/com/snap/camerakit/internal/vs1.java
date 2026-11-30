package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vs1 implements yd1 {
    public final jh4 a;
    public final yd1 b;

    public vs1(jh4 jh4Var, yd1 yd1Var) {
        this.a = jh4Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Extension.Registry registry = (Extension.Registry) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        vc0.j(bd4Var, "lensCore");
        return new un0(new s8(registry, bd4Var));
    }
}
