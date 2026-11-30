package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ep0 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final yd1 c;
    public final z1 d;

    public ep0(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var, z1 z1Var) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = yd1Var;
        this.d = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.a;
        wj3 wj3Var = (wj3) this.b.a;
        qr4 qr4Var = (qr4) this.c.get();
        yq5 yq5Var = (yq5) this.d.get();
        vc0.j(bd4Var, "legalPromptAccepted");
        vc0.j(wj3Var, "watermarkEnabled");
        vc0.j(qr4Var, "lensAdjustmentsComponent");
        return new cj1(bd4Var, wj3Var, (b56) qr4Var.d.get(), new a5(new l2("conditionalFilterRequestSingleTransformer"), yq5Var.a));
    }
}
