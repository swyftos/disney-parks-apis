package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o95 extends wj3 implements q25 {
    public final bd4 a;
    public final Object b;

    public o95(bd4 bd4Var, Object obj) {
        this.a = bd4Var;
        this.b = obj;
    }

    @Override // com.snap.camerakit.internal.q25
    public final bd4 a() {
        return new l34(this.a, this.b, true);
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        this.a.d(new oz4(p1Var, this.b));
    }
}
