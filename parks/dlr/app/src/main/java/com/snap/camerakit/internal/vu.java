package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vu implements yd1 {
    public final yd1 a;
    public final yd1 b;

    public vu(yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Object obj = (y14) this.a.get();
        nj1 nj1Var = (nj1) this.b.get();
        vc0.j(obj, "defaultLensesAudio");
        vc0.j(nj1Var, "disposeOnClose");
        if (nj1Var.b) {
            obj = LensesComponent.Audio.Noop.INSTANCE;
        }
        return (LensesComponent.Audio) vi0.c(obj);
    }
}
