package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rz0 implements yd1 {
    public final yd1 a;

    public rz0(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        m71 m71Var = (m71) this.a.get();
        vc0.j(m71Var, "defaultLensLocationProcessor");
        return bd4.j0(m71Var);
    }
}
