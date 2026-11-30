package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fc0 implements pq2 {
    public static final fc0 a = new fc0();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        return new LensesComponent.Carousel.Event.Activated.WithLens(t54.d(gp0Var));
    }
}
