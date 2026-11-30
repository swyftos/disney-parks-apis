package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ae0 implements yd1 {
    public final yd1 a;
    public final e03 b;

    public ae0(yd1 yd1Var, e03 e03Var) {
        this.a = yd1Var;
        this.b = e03Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        yq5 yq5Var = (yq5) this.b.get();
        vc0.j(bd4Var, "networkStatusObservable");
        return new s46(bd4Var, new a5(new l2("NetworkStatusComponent.Module#noNetworkBackOffProvider"), yq5Var.a));
    }
}
