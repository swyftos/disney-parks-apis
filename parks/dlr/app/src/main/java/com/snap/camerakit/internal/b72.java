package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b72 implements yd1 {
    public final pm0 a;
    public final po3 b;
    public final yd1 c;
    public final yd1 d;

    public b72(po3 po3Var, pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = pm0Var;
        this.b = po3Var;
        this.c = yd1Var;
        this.d = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        i42 i42Var = (i42) this.a.a;
        po3 po3Var = this.b;
        gs5 gs5Var = (gs5) this.c.get();
        yq5 yq5Var = (yq5) this.d.get();
        vc0.j(i42Var, "applicationInfo");
        vc0.j(po3Var, "channel");
        vc0.j(gs5Var, "noNetworkTransformerProvider");
        vc0.j(yq5Var, "schedulersProvider");
        return new s44(xz4.b(i42Var, new i25(po3Var), new a5(new l2("DefaultSession.Module#sessionConfiguration"), yq5Var.a), gs5Var));
    }
}
