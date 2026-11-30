package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wi3 implements pq2 {
    public final /* synthetic */ t34 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ ek0.b.a c;

    public wi3(t34 t34Var, Object obj, ek0.b.a aVar) {
        this.a = t34Var;
        this.b = obj;
        this.c = aVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        e91 e91Var = (e91) obj;
        vc0.j(e91Var, "lensAdjustmentProperties");
        gp0 gp0Var = e91Var.a;
        return this.a.c.h.e(new nd2(gp0Var)).v0(new un2(gp0Var, this.b)).O(new ay2(this.a, this.c)).q(new v73(this.a, gp0Var, this.b));
    }
}
