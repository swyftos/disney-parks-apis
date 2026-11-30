package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class np3 implements mo2 {
    public final /* synthetic */ ik2 a;
    public final /* synthetic */ wb0 b;

    public np3(ik2 ik2Var, wb0 wb0Var) {
        this.a = ik2Var;
        this.b = wb0Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((gc0) obj, "it");
        this.a.b().accept(this.b);
    }
}
