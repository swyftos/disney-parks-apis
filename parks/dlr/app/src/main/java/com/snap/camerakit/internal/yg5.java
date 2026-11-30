package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yg5 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final pm0 c;
    public final yd1 d;
    public final pm0 e;
    public final pm0 f;
    public final yd1 g;
    public final jb h;

    public yg5(yd1 yd1Var, yd1 yd1Var2, pm0 pm0Var, yd1 yd1Var3, pm0 pm0Var2, pm0 pm0Var3, yd1 yd1Var4, jb jbVar) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = pm0Var;
        this.d = yd1Var3;
        this.e = pm0Var2;
        this.f = pm0Var3;
        this.g = yd1Var4;
        this.h = jbVar;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        lx1 lx1Var = (lx1) this.b.get();
        LensesComponent.Carousel.Configuration configuration = (LensesComponent.Carousel.Configuration) this.c.a;
        zq4 zq4Var = (zq4) this.d.get();
        p05 p05Var = (p05) this.e.a;
        cq0 cq0Var = (cq0) this.f.a;
        gy gyVar = (gy) this.g.get();
        yq5 yq5Var = (yq5) this.h.get();
        vc0.j(bd4Var, "viewProvider");
        vc0.j(lx1Var, "carouselUseCase");
        vc0.j(configuration, "carouselConfiguration");
        vc0.j(zq4Var, "carouselViewModelTransformer");
        vc0.j(p05Var, "lensDownloadStatusProvider");
        vc0.j(cq0Var, "lensContentDescriptionProvider");
        vc0.j(gyVar, "carouselViewEvents");
        return new e76(bd4Var, lx1Var, new a5(new l2("DefaultCarouselPresenter"), yq5Var.a), p05Var, cq0Var, zq4Var, new cf3(gyVar), !configuration.getDeactivateOnClose(), configuration.getCloseButtonEnabled(), !configuration.getDisableIdle());
    }
}
