package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z95 implements yd1 {
    public final fs3 a;
    public final yd1 b;
    public final yd1 c;
    public final g56 d;
    public final yd1 e;
    public final z1 f;

    public z95(fs3 fs3Var, yd1 yd1Var, yd1 yd1Var2, g56 g56Var, yd1 yd1Var3, z1 z1Var) {
        this.a = fs3Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = g56Var;
        this.e = yd1Var3;
        this.f = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bl3 bl3Var = (bl3) this.a.get();
        p05 p05Var = (p05) this.b.get();
        hx hxVar = (hx) this.c.get();
        cs1 cs1Var = (cs1) this.d.get();
        nj1 nj1Var = (nj1) this.e.get();
        yq5 yq5Var = (yq5) this.f.get();
        vc0.j(p05Var, "lensesDownloadStatusProvider");
        vc0.j(hxVar, "groupLensRepositoryProvider");
        vc0.j(nj1Var, "disposeOnClose");
        return (LensesComponent.Prefetcher) vi0.c(nj1Var.b ? LensesComponent.Prefetcher.Noop.INSTANCE : new sn0(bl3Var, p05Var, hxVar, cs1Var, ki1.a(nj1Var, new gc0[0]), new a5(new l2("DefaultLensesComponent.Module#prefetcher"), yq5Var.a)));
    }
}
