package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mk implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final pm0 c;
    public final yd1 d;
    public final g56 e;
    public final z1 f;
    public final yd1 g;
    public final jh4 h;

    public mk(pm0 pm0Var, yd1 yd1Var, pm0 pm0Var2, yd1 yd1Var2, g56 g56Var, z1 z1Var, yd1 yd1Var3, jh4 jh4Var) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = pm0Var2;
        this.d = yd1Var2;
        this.e = g56Var;
        this.f = z1Var;
        this.g = yd1Var3;
        this.h = jh4Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return u24.d((u26) this.a.a, (b56) this.b.get(), (AtomicReference) this.c.a, (u00) this.d.get(), (cs1) this.e.get(), (yq5) this.f.get(), (nj1) this.g.get(), (Extension.Registry) this.h.get());
    }
}
