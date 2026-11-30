package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nq4 implements b31 {
    public static final nq4 a = new nq4();

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        LensesComponent.MediaPicker.View.Model model = (LensesComponent.MediaPicker.View.Model) obj;
        vc0.j(model, "it");
        return !(model instanceof LensesComponent.MediaPicker.View.Model.Hidden);
    }
}
