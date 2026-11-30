package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qr5 implements pq2 {
    public static final qr5 a = new qr5();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        pq4 pq4Var = (pq4) obj;
        vc0.j(pq4Var, "internalStatus");
        if (pq4Var.equals(qg4.a)) {
            return LensesComponent.Prefetcher.Status.UNLOADED;
        }
        if (pq4Var instanceof q44) {
            return LensesComponent.Prefetcher.Status.LOADING;
        }
        if (pq4Var.equals(nt3.a)) {
            return LensesComponent.Prefetcher.Status.LOADED;
        }
        throw new vh3();
    }
}
