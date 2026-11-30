package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pw1 implements yd1 {
    public final po3 a;
    public final yd1 b;
    public final yd1 c;

    public pw1(po3 po3Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = po3Var;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        po3 po3Var = this.a;
        gs5 gs5Var = (gs5) this.b.get();
        yq5 yq5Var = (yq5) this.c.get();
        vc0.j(po3Var, "channel");
        vc0.j(gs5Var, "noNetworkTransformerProvider");
        vc0.j(yq5Var, "schedulersProvider");
        return new iy5(re.b, new cw5(po3Var), new a5(new l2("DefaultSession.Module#extensionOperationalMetricEventPublisher"), yq5Var.a), gs5Var, (i5) null, 48);
    }
}
