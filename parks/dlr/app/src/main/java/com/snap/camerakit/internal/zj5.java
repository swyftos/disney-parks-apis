package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zj5 implements yd1 {
    public final yd1 a;

    public zj5(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        q15 q15Var = (q15) this.a.get();
        vc0.j(q15Var, "attachTextInput");
        return bd4.b0(q15Var);
    }
}
