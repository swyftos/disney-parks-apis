package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jk1 implements pq2 {
    public final /* synthetic */ r42 a;

    public jk1(r42 r42Var) {
        this.a = r42Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        kw0 kw0Var = (kw0) obj;
        vc0.j(kw0Var, "it");
        if (kw0Var instanceof tb0) {
            ae2 ae2VarA = this.a.b.a(new dl5((tb0) kw0Var));
            ae2VarA.getClass();
            return new rq0(new vj5(ae2VarA).e(hq0.a)).v0(new da1(this.a));
        }
        if (kw0Var.equals(sl0.a)) {
            return bd4.j0(yw1.a);
        }
        throw new vh3();
    }
}
