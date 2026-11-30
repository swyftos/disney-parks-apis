package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ei0 implements yd1 {
    public final yd1 a;

    public ei0(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        ff3 ff3Var = (ff3) this.a.get();
        vc0.j(ff3Var, "disposableExecutors");
        return new yq5(ff3Var);
    }
}
