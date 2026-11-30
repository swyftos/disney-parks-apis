package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xp4 implements pq2 {
    public final /* synthetic */ i42 a;

    public xp4(i42 i42Var) {
        this.a = i42Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        x3 x3Var = (x3) obj;
        vc0.j(x3Var, "it");
        boolean z = true;
        boolean z2 = x3Var.t() || this.a.o;
        boolean z3 = x3Var.w() && !this.a.k;
        if (!x3Var.u() && !this.a.m) {
            z = false;
        }
        return new xf4(z2, z3, z);
    }
}
