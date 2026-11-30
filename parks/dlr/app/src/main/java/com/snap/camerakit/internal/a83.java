package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a83 implements yd1 {
    public final yd1 a;

    public a83(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        y14 y14Var = (y14) this.a.get();
        vc0.j(y14Var, "defaultLensesAudio");
        return bd4.b0(y14Var);
    }
}
