package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z16 implements pq2 {
    public static final z16 a = new z16();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        return bd4.j0(new LensesComponent.Processor.Event.FirstFrameProcessed(t54.d(gp0Var)));
    }
}
