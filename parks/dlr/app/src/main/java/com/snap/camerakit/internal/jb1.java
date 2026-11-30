package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jb1 implements yd1 {
    public final yd1 a;
    public final yw b;

    public jb1(yd1 yd1Var, yw ywVar) {
        this.a = yd1Var;
        this.b = ywVar;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        z04 z04Var = (z04) this.a.get();
        yq5 yq5Var = (yq5) this.b.get();
        vc0.j(z04Var, "resourceResolver");
        return new d14(z04Var, new a5(new l2("DefaultLensDownloadStatusProvider"), yq5Var.a));
    }
}
