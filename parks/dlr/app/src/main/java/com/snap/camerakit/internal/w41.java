package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w41 implements b03 {
    public final /* synthetic */ oa0 a;
    public final /* synthetic */ oa0 b;
    public final /* synthetic */ gb2 c;
    public final /* synthetic */ sv0 d;

    public w41(oa0 oa0Var, gb2 gb2Var, sv0 sv0Var) {
        this.b = oa0Var;
        this.c = gb2Var;
        this.d = sv0Var;
        this.a = oa0Var;
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        oa0 oa0Var = this.a;
        return bd4.r(new lf(oa0Var)).v0(new k00(j, timeUnit, oa0Var));
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return wj3.p(new cv0(this.b, this.c, obj, hcVar, hxVar, this.d));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return a(jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        u92 u92VarD = this.b.d(obj);
        kj5 kj5VarK = ep4.f(new uo5(this.d, (tb0) obj)).k(((a5) this.d.d).g);
        oe oeVar = new oe();
        kj5VarK.m(oeVar);
        oeVar.d();
        return u92VarD;
    }
}
