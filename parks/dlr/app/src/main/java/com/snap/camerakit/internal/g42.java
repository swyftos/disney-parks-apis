package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g42 extends bd4 implements oc4 {
    public final Object a;

    public g42(Object obj) {
        this.a = obj;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        f46 f46Var = new f46(ik3Var, this.a);
        ik3Var.c(f46Var);
        f46Var.run();
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() {
        return this.a;
    }
}
