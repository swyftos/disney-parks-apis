package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y46 implements zg1 {
    public bd4 a;
    public om2 b;
    public d83 c;
    public p05 d;
    public gl e;
    public LensesComponent.Carousel.Configuration f;

    @Override // com.snap.camerakit.internal.zg1
    public final l45 a(bd4 bd4Var) {
        this.a = bd4Var;
        return this;
    }

    @Override // com.snap.camerakit.internal.l45
    public final Object build() {
        vi0.b(bd4.class, this.a);
        vi0.b(bd4.class, this.c);
        vi0.b(p05.class, this.d);
        vi0.b(cq0.class, this.e);
        vi0.b(LensesComponent.Carousel.Configuration.class, this.f);
        return new wl(this.b, this.a, this.c, this.d, this.e, this.f);
    }
}
