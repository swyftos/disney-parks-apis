package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xt implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final pm0 c;
    public final yd1 d;

    public xt(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = pm0Var;
        this.d = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        LensesComponent.Carousel.Configuration configuration = (LensesComponent.Carousel.Configuration) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        AtomicReference atomicReference = (AtomicReference) this.c.a;
        op3 op3Var = (op3) this.d.get();
        vc0.j(configuration, "carouselConfiguration");
        vc0.j(bd4Var, "compositeView");
        vc0.j(atomicReference, "externalOptions");
        vc0.j(op3Var, "cameraUseCase");
        return (configuration.getEnabled() && configuration.getActivateOnTap()) ? new un0(new xe0(bd4Var.q0(jy4.a), new i85(atomicReference), op3Var)) : wb5.a;
    }
}
