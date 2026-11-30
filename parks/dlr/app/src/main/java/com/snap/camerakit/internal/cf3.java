package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class cf3 extends an implements hx {
    public cf3(gy gyVar) {
        super(1, gyVar, gy.class, "onNext", "onNext(Ljava/lang/Object;)V", 0);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LensesComponent.Carousel.View.Event event = (LensesComponent.Carousel.View.Event) obj;
        vc0.j(event, "p0");
        ((gy) this.b).a(event);
        return u92.a;
    }
}
