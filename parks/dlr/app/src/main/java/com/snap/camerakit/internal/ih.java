package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ih implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final pm0 c;
    public final jb d;

    public ih(pm0 pm0Var, yd1 yd1Var, pm0 pm0Var2, jb jbVar) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = pm0Var2;
        this.d = jbVar;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return y65.a((bd4) this.a.a, (gy) this.b.get(), (LensesComponent.Carousel.Configuration) this.c.a, (yq5) this.d.get());
    }
}
