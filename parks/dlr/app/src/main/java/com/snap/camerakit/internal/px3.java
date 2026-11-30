package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class px3 implements hw {
    public final /* synthetic */ we a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ hx e;

    public px3(gb2 gb2Var, hc hcVar, we weVar, Object obj, hx hxVar) {
        this.b = gb2Var;
        this.c = hcVar;
        this.d = obj;
        this.e = hxVar;
        this.a = weVar;
    }

    @Override // com.snap.camerakit.internal.hw
    public final void a(fg0 fg0Var) {
        rq4 rq4Var = (rq4) fg0Var;
        if (d04.a((gc0) rq4Var.get())) {
            return;
        }
        gb2 gb2Var = this.b;
        ln3 ln3Var = new ln3(rq4Var, this.c, this.a, this.d, this.e);
        gb2Var.getClass();
        d04.b(rq4Var, gb2Var.b(ln3Var));
    }
}
