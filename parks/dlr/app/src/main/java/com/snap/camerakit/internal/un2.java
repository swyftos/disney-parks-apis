package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class un2 implements pq2 {
    public final /* synthetic */ gp0 a;
    public final /* synthetic */ Object b;

    public un2(gp0 gp0Var, Object obj) {
        this.a = gp0Var;
        this.b = obj;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        x44 x44Var = (x44) obj;
        vc0.j(x44Var, "result");
        if (x44Var instanceof ut3) {
            ut3 ut3Var = (ut3) x44Var;
            return vc0.f(ut3Var.a, this.a.a) ? bd4.j0(Boolean.valueOf(ut3Var.c.equals(this.b))) : lt5.a;
        }
        if (x44Var instanceof bk3) {
            return bd4.j0(Boolean.FALSE);
        }
        throw new vh3();
    }
}
