package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bm implements mo2 {
    public final /* synthetic */ y60 a;

    public bm(y60 y60Var) {
        this.a = y60Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        LensesComponent.Carousel.View.Event.ItemSelected itemSelected = (LensesComponent.Carousel.View.Event.ItemSelected) obj;
        vc0.j(itemSelected, "it");
        this.a.d.accept(new cl2(new tb0(itemSelected.getItem().getId())));
    }
}
