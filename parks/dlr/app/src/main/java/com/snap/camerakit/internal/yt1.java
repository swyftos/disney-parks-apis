package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yt1 implements yd1 {
    public final yd1 a;

    public yt1(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        h63 h63Var = (h63) this.a.get();
        vc0.j(h63Var, "defaultLensScreenRegionProcessor");
        return new un0(h63Var);
    }
}
