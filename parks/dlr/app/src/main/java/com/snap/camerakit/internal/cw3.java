package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cw3 implements yd1 {
    public final yd1 a;

    public cw3(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        zb3 zb3Var = (zb3) this.a.get();
        vc0.j(zb3Var, "gles20Wrapper");
        return new v72(zb3Var);
    }
}
