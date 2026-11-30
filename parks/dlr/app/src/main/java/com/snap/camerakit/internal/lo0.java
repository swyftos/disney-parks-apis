package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lo0 implements yd1 {
    public final yd1 a;

    public lo0(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        s46 s46Var = (s46) this.a.get();
        vc0.j(s46Var, "noNetworkBackOffProvider");
        return new gs5(s46Var);
    }
}
