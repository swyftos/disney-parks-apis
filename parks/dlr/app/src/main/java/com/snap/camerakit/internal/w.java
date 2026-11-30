package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w implements yd1 {
    public final pm0 a;
    public final m52 b;
    public final yd1 c;
    public final yd1 d;
    public final pm0 e;
    public final yd1 f;
    public final jh4 g;
    public final yd1 h;
    public final yd1 i;
    public final yd1 j;
    public final z1 k;

    public w(pm0 pm0Var, m52 m52Var, yd1 yd1Var, yd1 yd1Var2, pm0 pm0Var2, yd1 yd1Var3, jh4 jh4Var, yd1 yd1Var4, yd1 yd1Var5, yd1 yd1Var6, z1 z1Var) {
        this.a = pm0Var;
        this.b = m52Var;
        this.c = yd1Var;
        this.d = yd1Var2;
        this.e = pm0Var2;
        this.f = yd1Var3;
        this.g = jh4Var;
        this.h = yd1Var4;
        this.i = yd1Var5;
        this.j = yd1Var6;
        this.k = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        u26 u26Var = (u26) this.a.a;
        hx hxVar = (hx) this.b.get();
        LensesComponent.Carousel.Configuration configuration = (LensesComponent.Carousel.Configuration) this.c.get();
        bd4 bd4Var = (bd4) this.d.get();
        AtomicReference atomicReference = (AtomicReference) this.e.a;
        zq5 zq5Var = (zq5) this.f.get();
        Extension.Registry registry = (Extension.Registry) this.g.get();
        nj1 nj1Var = (nj1) this.h.get();
        gy gyVar = (gy) this.i.get();
        zg1 zg1Var = (zg1) this.j.get();
        yq5 yq5Var = (yq5) this.k.get();
        vc0.j(u26Var, "lensesComponent");
        vc0.j(configuration, "carouselConfiguration");
        vc0.j(bd4Var, "compositeView");
        vc0.j(atomicReference, "externalOptions");
        vc0.j(zq5Var, "internalCarouselConfiguration");
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(gyVar, "carouselWindowPositionSubject");
        vc0.j(zg1Var, "mediaPickerBuilder");
        kc4 kc4Var = (kc4) atomicReference.get();
        return v20.c(u26Var, hxVar, registry, nj1Var, gyVar, zg1Var, bd4Var, kc4Var != null ? kc4Var.b : null, zq5Var.c, configuration.getEnabled(), yq5Var);
    }
}
