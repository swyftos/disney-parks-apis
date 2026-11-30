package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f74 implements pq2 {
    public final /* synthetic */ e76 a;

    public f74(e76 e76Var) {
        this.a = e76Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((LensesComponent.Carousel.View.Event.CloseButtonClicked) obj, "it");
        return this.a.h ? t61.a : new ya2("DefaultCarouselPresenter");
    }
}
