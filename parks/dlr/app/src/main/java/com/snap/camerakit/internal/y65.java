package com.snap.camerakit.internal;

import android.view.View;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class y65 {
    /* JADX WARN: Multi-variable type inference failed */
    public static bd4 a(bd4 bd4Var, gy gyVar, LensesComponent.Carousel.Configuration configuration, yq5 yq5Var) {
        vc0.j(bd4Var, "viewStub");
        vc0.j(gyVar, "carouselWindowPositionSubject");
        vc0.j(configuration, "carouselConfiguration");
        vc0.j(yq5Var, "schedulersProvider");
        a5 a5Var = new a5(new l2("attachToViewStub"), yq5Var.a);
        final LensesComponent.Carousel.View view = configuration.getView();
        bd4 bd4VarW = null;
        if (view != 0) {
            if ((view instanceof View ? (View) view : null) != null) {
                bd4VarW = ((View) view).getParent() == null ? bd4Var.q0(new vp3(view)) : bd4.j0(view);
            }
            if (bd4VarW == null) {
                bd4VarW = bd4.j0(view);
            }
            bd4VarW = bd4VarW.v0(new xw4(gyVar)).Q(new jz4() { // from class: com.snap.camerakit.internal.q65
                @Override // com.snap.camerakit.internal.jz4
                public final void run() {
                    y65.b(view);
                }
            }).W(a5Var.k);
        }
        if (bd4VarW == null) {
            bd4VarW = lt5.a;
        }
        return bd4VarW.D(zm0.c(a5Var.k));
    }

    public static final void b(LensesComponent.Carousel.View view) {
        vc0.j(view, "$carouselView");
        view.accept(LensesComponent.Carousel.View.Model.Hidden.INSTANCE);
    }
}
