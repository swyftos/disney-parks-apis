package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nj5 implements yd1 {
    public final yd1 a;
    public final rh4 b;

    public nj5(yd1 yd1Var, rh4 rh4Var) {
        this.a = yd1Var;
        this.b = rh4Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        b56 b56Var = (b56) this.a.get();
        yq5 yq5Var = (yq5) this.b.get();
        vc0.j(b56Var, "lensRepository");
        return new uk1(b56Var, new a5(new l2("LensAdjustmentsComponent.Module#lensLayersLensCoreObservableTransformer"), yq5Var.a).f, a.a, ec6.a);
    }
}
