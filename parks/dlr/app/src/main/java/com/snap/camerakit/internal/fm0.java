package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fm0 implements m42 {
    public final z04 a;
    public final List b;

    public fm0(z04 z04Var, d11... d11VarArr) {
        this.a = z04Var;
        this.b = me2.g(d11VarArr);
    }

    @Override // com.snap.camerakit.internal.nf2
    public final mx3 b(ae2 ae2Var) {
        vc0.j(ae2Var, "upstream");
        return ae2Var.D(new ac0(this));
    }
}
