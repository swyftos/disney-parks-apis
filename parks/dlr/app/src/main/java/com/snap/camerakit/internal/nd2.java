package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nd2 implements b31 {
    public final /* synthetic */ gp0 a;

    public nd2(gp0 gp0Var) {
        this.a = gp0Var;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        x44 x44Var = (x44) obj;
        vc0.j(x44Var, "result");
        return ((x44Var instanceof bk3) && x44Var.a().contains(this.a.a)) ? false : true;
    }
}
