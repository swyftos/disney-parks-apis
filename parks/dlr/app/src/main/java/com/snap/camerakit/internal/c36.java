package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c36 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;

    public c36(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
        this.d = yd1Var4;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        LensesComponent.Carousel.Configuration configuration = (LensesComponent.Carousel.Configuration) this.a.get();
        b56 b56Var = (b56) this.b.get();
        nj1 nj1Var = (nj1) this.c.get();
        op3 op3Var = (op3) this.d.get();
        vc0.j(configuration, "carouselConfiguration");
        vc0.j(b56Var, "mainLensRepository");
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(op3Var, "cameraUseCase");
        return (LensesComponent.Carousel) vi0.c(configuration.getEnabled() ? new nm0(op3Var, b56Var, ki1.a(nj1Var, new gc0[0])) : LensesComponent.Carousel.Noop.INSTANCE);
    }
}
