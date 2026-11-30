package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ce implements hw {
    public final /* synthetic */ st0 a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ hx e;

    public ce(gb2 gb2Var, hc hcVar, st0 st0Var, Object obj, hx hxVar) {
        this.b = gb2Var;
        this.c = hcVar;
        this.d = obj;
        this.e = hxVar;
        this.a = st0Var;
    }

    @Override // com.snap.camerakit.internal.hw
    public final void a(fg0 fg0Var) {
        rq4 rq4Var = (rq4) fg0Var;
        if (d04.a((gc0) rq4Var.get())) {
            return;
        }
        gb2 gb2Var = this.b;
        d4 d4Var = new d4(rq4Var, this.c, this.a, this.d, this.e);
        gb2Var.getClass();
        d04.b(rq4Var, gb2Var.b(d4Var));
    }
}
