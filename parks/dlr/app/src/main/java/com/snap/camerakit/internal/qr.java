package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qr implements pq2 {
    public final /* synthetic */ nm0 a;

    public qr(nm0 nm0Var) {
        this.a = nm0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ue3 ue3Var = (ue3) obj;
        vc0.j(ue3Var, "result");
        if (ue3Var instanceof fg1) {
            return bd4.j0(LensesComponent.Carousel.Event.Activated.Idle.INSTANCE);
        }
        if (ue3Var instanceof jk2) {
            return yl.a(this.a.b, ((jk2) ue3Var).a).C(fc0.a).B();
        }
        if (!(ue3Var instanceof h02)) {
            return ue3Var instanceof r43 ? bd4.j0(LensesComponent.Carousel.Event.Deactivated.INSTANCE) : lt5.a;
        }
        return yl.a(this.a.b, ((h02) ue3Var).a).C(fc0.a).B();
    }
}
