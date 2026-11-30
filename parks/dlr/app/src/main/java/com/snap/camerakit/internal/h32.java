package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h32 implements yd1 {
    public final jh4 a;
    public final yd1 b;

    public h32(jh4 jh4Var, yd1 yd1Var) {
        this.a = jh4Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Extension.Registry registry = (Extension.Registry) this.a.get();
        b56 b56Var = (b56) this.b.get();
        vc0.j(b56Var, "mainLensRepository");
        return new un0(new jt(registry, b56Var));
    }
}
