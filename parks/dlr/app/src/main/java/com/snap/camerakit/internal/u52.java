package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u52 implements ov2 {
    public final ec2 a;
    public final s32 b;

    /* JADX WARN: Multi-variable type inference failed */
    public u52(bd4 bd4Var, String str, fv3 fv3Var) {
        vc0.j(bd4Var, "downloadPriority");
        vc0.j(str, "logPrefix");
        this.a = (ec2) fv3Var;
        ab2 ab2Var = ab2.a;
        this.b = bd4.E(bd4.j0(ab2Var), bd4Var.a0(ab2Var)).f0();
    }

    @Override // com.snap.camerakit.internal.zq4
    public final qo2 a(bd4 bd4Var) {
        vc0.j(bd4Var, "upstream");
        return bd4.u(new ol1(this), this.b, bd4Var).p0();
    }
}
