package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class un5 implements pq2 {
    public final /* synthetic */ fk1 a;
    public final /* synthetic */ boolean b;

    public un5(fk1 fk1Var, boolean z) {
        this.a = fk1Var;
        this.b = z;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        uk4 uk4Var = (uk4) obj;
        vc0.j(uk4Var, "touchProcessor");
        return this.a.q0(new wd5(uk4Var, this.b));
    }
}
