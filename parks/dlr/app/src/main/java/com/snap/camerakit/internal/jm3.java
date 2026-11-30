package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jm3 implements mo2 {
    public static final jm3 a = new jm3();

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        ((LensesComponent.Carousel.View) y56Var.a).accept((LensesComponent.Carousel.View.Model) y56Var.b);
    }
}
