package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e31 implements pq2 {
    public final /* synthetic */ lx1 a;
    public final /* synthetic */ g0 b;

    public e31(lx1 lx1Var, g0 g0Var) {
        this.a = lx1Var;
        this.b = g0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ae2 ae2VarA;
        zk2 zk2Var = (zk2) obj;
        vc0.j(zk2Var, "it");
        if (zk2Var instanceof x02) {
            ae2VarA = this.a.a.a(eb5.a);
        } else {
            int i = ae2.a;
            ae2VarA = p44.b;
        }
        ae2VarA.getClass();
        return new vj5(ae2VarA).e0(this.b);
    }
}
