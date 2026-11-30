package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fn5 implements mo2 {
    public final /* synthetic */ Consumer a;

    public fn5(Consumer consumer) {
        this.a = consumer;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        LensesComponent.Carousel.View.Item.LoadingState loadingState = (LensesComponent.Carousel.View.Item.LoadingState) obj;
        vc0.j(loadingState, "it");
        this.a.accept(loadingState);
    }
}
