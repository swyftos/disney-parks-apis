package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m84 extends va0 {
    public va0 a;

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) {
        va0 va0Var = this.a;
        if (va0Var != null) {
            return va0Var.a(yx4Var);
        }
        throw new IllegalStateException();
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) {
        va0 va0Var = this.a;
        if (va0Var == null) {
            throw new IllegalStateException();
        }
        va0Var.b(jd0Var, obj);
    }
}
