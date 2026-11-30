package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gq4 implements yd1 {
    public final yd1 a;

    public gq4(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        pg3 pg3Var = (pg3) this.a.get();
        vc0.j(pg3Var, "defaultLensUserProcessor");
        return new un0(pg3Var);
    }
}
