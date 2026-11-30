package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ty5 implements hw {
    public final /* synthetic */ d00 a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ hx e;

    public ty5(gb2 gb2Var, hc hcVar, d00 d00Var, Object obj, hx hxVar) {
        this.b = gb2Var;
        this.c = hcVar;
        this.d = obj;
        this.e = hxVar;
        this.a = d00Var;
    }

    @Override // com.snap.camerakit.internal.hw
    public final void a(fg0 fg0Var) {
        rq4 rq4Var = (rq4) fg0Var;
        if (d04.a((gc0) rq4Var.get())) {
            return;
        }
        gb2 gb2Var = this.b;
        oo5 oo5Var = new oo5(rq4Var, this.c, this.a, this.d, this.e);
        gb2Var.getClass();
        d04.b(rq4Var, gb2Var.b(oo5Var));
    }
}
