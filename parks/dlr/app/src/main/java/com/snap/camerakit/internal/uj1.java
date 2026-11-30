package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uj1 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;

    public uj1(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        u26 u26Var = (u26) this.a.a;
        LensesComponent.MediaPicker.Configuration configuration = (LensesComponent.MediaPicker.Configuration) this.b.get();
        qb4 qb4Var = (qb4) this.c.get();
        vc0.j(u26Var, "defaultLensesComponent");
        vc0.j(configuration, "mediaPickerConfiguration");
        vc0.j(qb4Var, "mediaRepository");
        if (!configuration.getEnabled()) {
            return eb2.a;
        }
        ul1 ul1Var = new ul1();
        ul1Var.a = u26Var;
        ul1Var.c = u26Var;
        ul1Var.d = qb4Var;
        ul1Var.e = Boolean.FALSE;
        ul1Var.f = configuration;
        return ul1Var;
    }
}
