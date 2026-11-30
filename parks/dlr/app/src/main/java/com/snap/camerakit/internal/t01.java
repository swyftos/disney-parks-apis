package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t01 implements u0 {
    public final /* synthetic */ tu1 a;

    public t01(tu1 tu1Var) {
        this.a = tu1Var;
    }

    @Override // com.snap.camerakit.internal.u0
    public final void a(oj5 oj5Var) {
        ai0 ai0Var = new ai0();
        bs3 bs3Var = (bs3) oj5Var;
        if (!d04.a((gc0) bs3Var.get())) {
            d04.b(bs3Var, gc0.i(new vq0(this.a, ai0Var)));
            this.a.a.add(ai0Var);
        }
        if (d04.a((gc0) bs3Var.get())) {
            return;
        }
        bs3Var.a(ai0Var);
    }
}
