package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cb5 implements mo2 {
    public final /* synthetic */ z46 a;
    public final /* synthetic */ fl2 b;

    public cb5(z46 z46Var, fl2 fl2Var) {
        this.a = z46Var;
        this.b = fl2Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        hr5 hr5Var = (hr5) obj;
        vc0.j(hr5Var, "response");
        this.a.d.a(this.b, hr5Var);
    }
}
