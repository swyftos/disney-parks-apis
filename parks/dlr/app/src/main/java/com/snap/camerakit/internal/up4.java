package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class up4 implements d56 {
    public final zh0 a;
    public final hx b;
    public final bd4 c;

    public up4(zh0 zh0Var, hx hxVar, bd4 bd4Var) {
        this.a = zh0Var;
        this.b = hxVar;
        this.c = bd4Var;
    }

    @Override // com.snap.camerakit.internal.d56
    public final dl1 a(wj3 wj3Var) {
        vc0.j(wj3Var, "upstream");
        return wj3Var.f(new uf4(this));
    }
}
