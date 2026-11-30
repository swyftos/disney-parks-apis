package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sg0 implements ov2 {
    public final /* synthetic */ u52 a;

    public sg0(d11 d11Var, bd4 bd4Var) {
        vc0.j(bd4Var, "downloadPriority");
        this.a = new u52(bd4Var, "with[" + d11Var + ']', new v60(d11Var));
    }

    @Override // com.snap.camerakit.internal.zq4
    public final qo2 a(bd4 bd4Var) {
        vc0.j(bd4Var, "upstream");
        u52 u52Var = this.a;
        u52Var.getClass();
        return bd4.u(new ol1(u52Var), u52Var.b, bd4Var).p0();
    }
}
