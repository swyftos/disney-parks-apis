package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ui2 implements u0 {
    public final /* synthetic */ dd3 a;

    public ui2(dd3 dd3Var) {
        this.a = dd3Var;
    }

    @Override // com.snap.camerakit.internal.u0
    public final void a(oj5 oj5Var) {
        ai0 ai0Var = new ai0();
        bs3 bs3Var = (bs3) oj5Var;
        if (!d04.a((gc0) bs3Var.get())) {
            d04.b(bs3Var, gc0.i(new w82(this.a, ai0Var)));
            this.a.a.add(ai0Var);
        }
        if (d04.a((gc0) bs3Var.get())) {
            return;
        }
        bs3Var.a(ai0Var);
    }
}
