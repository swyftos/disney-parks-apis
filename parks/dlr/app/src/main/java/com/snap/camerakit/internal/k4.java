package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k4 implements pq2 {
    public final /* synthetic */ ro a;

    public k4(ro roVar) {
        this.a = roVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        oe5 oe5Var = (oe5) y56Var.a;
        Boolean bool = (Boolean) y56Var.b;
        if (!vc0.f(oe5Var, ru4.a)) {
            if (vc0.f(oe5Var, r45.a)) {
                return bd4.j0(b5.a);
            }
            throw new vh3();
        }
        ro roVar = this.a;
        vc0.i(bool, "consume");
        return roVar.a.v0(new u76(bool.booleanValue()));
    }
}
