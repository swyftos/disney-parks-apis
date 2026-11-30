package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nw extends ec2 implements hx {
    public final /* synthetic */ d11 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw(d11 d11Var) {
        super(1);
        this.b = d11Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        return new p60(this.b.c(gp0Var));
    }
}
