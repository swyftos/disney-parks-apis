package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class go implements yd1 {
    public final fc a;
    public final pm0 b;

    public go(fc fcVar, pm0 pm0Var) {
        this.a = fcVar;
        this.b = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        bd4 bd4Var2 = (bd4) this.b.a;
        vc0.j(bd4Var2, "canShowPreview");
        return new sy(bd4Var, bd4Var2);
    }
}
