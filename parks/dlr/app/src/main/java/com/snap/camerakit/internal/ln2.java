package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ln2 implements yd1 {
    public final il5 a;
    public final yd1 b;
    public final yd1 c;
    public final z1 d;

    public ln2(il5 il5Var, yd1 yd1Var, yd1 yd1Var2, z1 z1Var) {
        this.a = il5Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        dk0.t tVar = (dk0.t) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        LensesComponent.MediaPicker.Configuration configuration = (LensesComponent.MediaPicker.Configuration) this.c.get();
        yq5 yq5Var = (yq5) this.d.get();
        vc0.j(bd4Var, "lensCore");
        vc0.j(configuration, "mediaPickerConfiguration");
        return new qb4(tVar, bd4Var, configuration.getEnabled(), new a5(new l2("DefaultLensMediaProcessor"), yq5Var.a));
    }
}
