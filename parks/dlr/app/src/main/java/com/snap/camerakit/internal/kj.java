package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kj implements yd1 {
    public final yd1 a;
    public final yd1 b;

    public kj(yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        LensesComponent.Carousel.Configuration configuration = (LensesComponent.Carousel.Configuration) this.a.get();
        op3 op3Var = (op3) this.b.get();
        vc0.j(configuration, "carouselConfiguration");
        vc0.j(op3Var, "cameraUseCase");
        return (configuration.getEnabled() && configuration.getActivateOnStart()) ? new un0(new b0(op3Var)) : wb5.a;
    }
}
