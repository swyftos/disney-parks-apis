package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l8 implements pq2 {
    public static final l8 a = new l8();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        return bd4.j0(new LensesComponent.Processor.Event.Applied(t54.d(gp0Var)));
    }
}
