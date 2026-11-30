package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sb implements mo2 {
    public final /* synthetic */ c70 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ qz1 c;

    public sb(c70 c70Var, String str, qz1 qz1Var) {
        this.a = c70Var;
        this.b = str;
        this.c = qz1Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        k1 k1Var = (k1) obj;
        vc0.j(k1Var, "resourceDisposable");
        this.a.d.b(this.b, k1Var);
        c70 c70Var = this.a;
        qz1 qz1Var = this.c;
        gb2 gb2Var = c70Var.a;
        h56 h56Var = new h56(qz1Var, c70Var);
        gb2Var.getClass();
        gb2Var.d.a(gb2Var.b(h56Var));
    }
}
