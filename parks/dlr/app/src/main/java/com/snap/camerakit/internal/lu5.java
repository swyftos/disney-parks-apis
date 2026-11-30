package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lu5 extends ec2 implements hx {
    public static final lu5 b = new lu5();

    public lu5() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        bu2 bu2Var = (bu2) obj;
        vc0.j(bu2Var, "result");
        if (!(bu2Var instanceof sj2)) {
            return LensesComponent.MediaPicker.View.Model.Hidden.INSTANCE;
        }
        sj2 sj2Var = (sj2) bu2Var;
        return new LensesComponent.MediaPicker.View.Model.Visible(d1.a(sj2Var.c, sj2Var.b, !sj2Var.d));
    }
}
