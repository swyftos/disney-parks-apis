package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w9 implements pq2 {
    public final /* synthetic */ gp0 a;
    public final /* synthetic */ ek0.b.a.a b;

    public w9(gp0 gp0Var, ek0.b.a.a aVar) {
        this.a = gp0Var;
        this.b = aVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        x44 x44Var = (x44) obj;
        vc0.j(x44Var, "result");
        if ((x44Var instanceof bk3) && x44Var.a().contains(this.a.a)) {
            ek0.b.a.a aVar = this.b;
            aVar.getClass();
            return bd4.j0(new fo(aVar));
        }
        return lt5.a;
    }
}
