package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xo0 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final z1 c;

    public xo0(z1 z1Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        b56 b56Var = (b56) this.a.get();
        qr4 qr4Var = (qr4) this.b.get();
        yq5 yq5Var = (yq5) this.c.get();
        vc0.j(b56Var, "mainLensRepository");
        vc0.j(qr4Var, "lensAdjustmentsComponent");
        return (b56) vi0.c(eh4.a(ss5.c((b56) qr4Var.d.get(), b56Var), new a5(new l2("DefaultLensesComponent.Module#adjustmentsWithMainLensRepository"), yq5Var.a), true, 12));
    }
}
