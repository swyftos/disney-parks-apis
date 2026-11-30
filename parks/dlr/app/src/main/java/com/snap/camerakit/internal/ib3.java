package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ib3 implements l45 {
    public final bd4 a;
    public final qy4 b;

    public ib3(bd4 bd4Var, qy4 qy4Var) {
        this.a = bd4Var;
        this.b = qy4Var;
    }

    @Override // com.snap.camerakit.internal.l45
    public final Object build() {
        return new mr2(this.a.v0(new k13(this)).t0());
    }
}
