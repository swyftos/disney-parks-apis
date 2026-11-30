package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hd5 implements pq2 {
    public final /* synthetic */ e76 a;

    public hd5(e76 e76Var) {
        this.a = e76Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        pq4 pq4Var = (pq4) obj;
        vc0.j(pq4Var, "status");
        this.a.getClass();
        if (pq4Var instanceof q44) {
            return LensesComponent.Carousel.View.Item.LoadingState.InProgress.INSTANCE;
        }
        return pq4Var instanceof nt3 ? LensesComponent.Carousel.View.Item.LoadingState.Done.INSTANCE : LensesComponent.Carousel.View.Item.LoadingState.Idle.INSTANCE;
    }
}
