package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gl implements cq0 {
    public final f24 a;

    public gl(f24 f24Var) {
        this.a = f24Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        String str = (String) this.a.a(gp0Var);
        return str == null ? (String) pf0.a.a(gp0Var) : str;
    }
}
