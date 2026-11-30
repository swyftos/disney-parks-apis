package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q06 implements pq2 {
    public final /* synthetic */ xb0 a;

    public q06(xb0 xb0Var) {
        this.a = xb0Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        boolean zF;
        ue3 ue3Var = (ue3) obj;
        vc0.j(ue3Var, "result");
        xb0 xb0Var = this.a;
        if (xb0Var instanceof v10) {
            if (ue3Var instanceof jk2) {
                zF = vc0.f(((v10) xb0Var).a, ((jk2) ue3Var).a);
            } else if (ue3Var instanceof h02) {
                zF = vc0.f(((v10) xb0Var).a, ((h02) ue3Var).a);
            } else {
                zF = false;
            }
        } else if (xb0Var instanceof hr) {
            zF = ue3Var instanceof fg1;
        } else {
            zF = false;
        }
        return Boolean.valueOf(zF);
    }
}
