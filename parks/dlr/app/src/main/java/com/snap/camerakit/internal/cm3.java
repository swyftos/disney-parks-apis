package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cm3 implements pq2 {
    public final /* synthetic */ fn1 a;
    public final /* synthetic */ xb0 b;
    public final /* synthetic */ tb0 c;

    public cm3(fn1 fn1Var, xb0 xb0Var, tb0 tb0Var) {
        this.a = fn1Var;
        this.b = xb0Var;
        this.c = tb0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        qy2 qy2Var = (qy2) obj;
        vc0.j(qy2Var, "it");
        fn1 fn1Var = this.a;
        v10 v10Var = (v10) this.b;
        tb0 tb0Var = v10Var.a;
        tb0 tb0Var2 = this.c;
        boolean z = v10Var.b;
        String str = v10Var.e;
        fn1Var.getClass();
        dl5 dl5Var = new dl5(tb0Var);
        ae2 ae2VarA = fn1Var.b.a(dl5Var);
        ae2VarA.getClass();
        s32 s32VarM = new vj5(ae2VarA).e(dx5.a).q0(x66.a).m(o3.a);
        dl5Var.toString();
        return s32VarM.v0(new ct0(z, qy2Var, fn1Var, tb0Var2, str));
    }
}
