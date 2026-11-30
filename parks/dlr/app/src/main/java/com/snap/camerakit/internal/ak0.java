package com.snap.camerakit.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ak0 implements b03 {
    public final /* synthetic */ we a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ sv0 c;

    public ak0(we weVar, gb2 gb2Var, sv0 sv0Var) {
        this.a = weVar;
        this.b = gb2Var;
        this.c = sv0Var;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        List list = (List) obj;
        fu0.a.a("DefaultFilterApplicator", "Requesting uris for " + list, new Object[0]);
        pa1 pa1VarF = wj3.k(new fi2(list, this.c)).f(new oc3(list, this.c));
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
        return wj3.p(new ca0(this.b, obj, this.a, hcVar, hxVar, this.c));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return a(jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        we weVar = this.a;
        return bd4.r(new pk4(weVar)).v0(new m45(j, timeUnit, weVar));
    }
}
