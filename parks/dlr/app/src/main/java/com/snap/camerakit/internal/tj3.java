package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tj3 extends wj3 implements ns4 {
    public final ae2 a;
    public final y7 b;

    public tj3(ae2 ae2Var, y7 y7Var) {
        this.a = ae2Var;
        this.b = y7Var;
    }

    @Override // com.snap.camerakit.internal.ns4
    public final ae2 b() {
        return new ie2(this.a, this.b, true);
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        this.a.u(new p83(p1Var, this.b));
    }
}
