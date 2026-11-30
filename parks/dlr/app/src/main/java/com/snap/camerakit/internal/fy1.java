package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fy1 implements b03 {
    public final /* synthetic */ hu0 a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ sv0 c;

    public fy1(hu0 hu0Var, gb2 gb2Var, sv0 sv0Var) {
        this.a = hu0Var;
        this.b = gb2Var;
        this.c = sv0Var;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        st1 st1Var = (st1) obj;
        fu0.a.a("DefaultFilterApplicator", "requesting uri for " + st1Var, new Object[0]);
        pa1 pa1VarF = wj3.k(new d84(this.c, st1Var)).f(new fu4(this.c, st1Var));
        oe oeVar = new oe();
        pa1VarF.d(oeVar);
        Object objD = oeVar.d();
        vc0.i(objD, "prehookFactory(input).blockingGet()");
        return this.a.d(new y56(obj, objD));
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return wj3.p(new ho1(this.b, obj, this.a, hcVar, hxVar, this.c));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return a(jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        hu0 hu0Var = this.a;
        return bd4.r(new fy5(hu0Var)).v0(new q4(j, timeUnit, hu0Var));
    }
}
