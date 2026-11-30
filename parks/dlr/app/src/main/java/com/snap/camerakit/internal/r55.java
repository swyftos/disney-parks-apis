package com.snap.camerakit.internal;

import android.view.View;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r55 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final yd1 c;

    public r55(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = yd1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4VarJ0;
        bd4 bd4Var = (bd4) this.a.a;
        LensesComponent.MediaPicker.Configuration configuration = (LensesComponent.MediaPicker.Configuration) this.b.a;
        sc3 sc3Var = (sc3) this.c.get();
        vc0.j(bd4Var, "viewStub");
        vc0.j(configuration, "configuration");
        vc0.j(sc3Var, "schedulers");
        LensesComponent.MediaPicker.View view = configuration.getView();
        if (view != 0) {
            bd4VarJ0 = null;
            if ((view instanceof View ? (View) view : null) != null) {
                bd4VarJ0 = ((View) view).getParent() == null ? bd4Var.I(((a5) sc3Var).k).q0(new td3(view)) : bd4.j0(view);
            }
            if (bd4VarJ0 == null) {
                bd4VarJ0 = bd4.j0(view);
            }
        } else {
            bd4VarJ0 = lt5.a;
        }
        return bd4VarJ0.D(zm0.c(((a5) sc3Var).k));
    }
}
