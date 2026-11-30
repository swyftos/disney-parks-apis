package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rm1 implements yd1 {
    public final po3 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final pm0 e;
    public final yd1 f;

    public rm1(po3 po3Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, pm0 pm0Var, yd1 yd1Var4) {
        this.a = po3Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = yd1Var3;
        this.e = pm0Var;
        this.f = yd1Var4;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return tc.k(this.a, (gs5) this.b.get(), (yq5) this.c.get(), (Extension.Registry) this.d.get(), (i42) this.e.a, (nj1) this.f.get());
    }
}
