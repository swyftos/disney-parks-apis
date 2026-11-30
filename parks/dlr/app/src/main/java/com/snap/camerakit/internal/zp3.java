package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zp3 implements mo2 {
    public final /* synthetic */ af1 a;

    public zp3(af1 af1Var) {
        this.a = af1Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        sz0 sz0Var = (sz0) obj;
        vc0.j(sz0Var, "filterLifecycle");
        this.a.a = sz0Var instanceof hf0 ? ((hf0) sz0Var).a : sl0.a;
    }
}
