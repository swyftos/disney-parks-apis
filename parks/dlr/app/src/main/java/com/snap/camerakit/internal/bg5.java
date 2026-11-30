package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bg5 implements d11 {
    public static final bg5 a = new bg5();

    @Override // com.snap.camerakit.internal.d11
    public final gp0 a(gp0 gp0Var, gr grVar) {
        vc0.j(gp0Var, "lens");
        vc0.j(grVar, "uri");
        return gp0.b(gp0Var, null, null, grVar, false, 0, 65519);
    }

    @Override // com.snap.camerakit.internal.d11
    public final gr b(gp0 gp0Var) {
        vc0.j(gp0Var, "lens");
        return gp0Var.e;
    }

    @Override // com.snap.camerakit.internal.d11
    public final xm0 c(gp0 gp0Var) {
        vc0.j(gp0Var, "lens");
        gr grVar = gp0Var.e;
        if (grVar instanceof tg) {
            return new ar5(gp0Var.a, (tg) grVar);
        }
        if (grVar instanceof bq5) {
            return new cx4((bq5) grVar);
        }
        return null;
    }

    public final String toString() {
        return "IconLensUriHelper";
    }
}
