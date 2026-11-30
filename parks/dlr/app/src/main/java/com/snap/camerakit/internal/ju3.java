package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ju3 implements b03 {
    public final /* synthetic */ jp2 a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ lh4 c;

    public ju3(jp2 jp2Var, gb2 gb2Var, lh4 lh4Var) {
        this.a = jp2Var;
        this.b = gb2Var;
        this.c = lh4Var;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        gr grVarB;
        wj3 wj3VarM;
        jd1 jd1Var = (jd1) obj;
        if (jd1Var instanceof cj0) {
            grVarB = ((cj0) jd1Var).b();
        } else {
            grVarB = jd1Var instanceof nt0 ? ((nt0) jd1Var).a : null;
        }
        if (grVarB instanceof i06) {
            i06 i06Var = (i06) grVarB;
            wj3VarM = wj3.k(new lw(this.c, i06Var)).f(new qg0(this.c, i06Var));
        } else {
            wj3VarM = wj3.m(d30.a);
        }
        h60 h60VarS = wj3VarM.s(new dr0(this.c));
        oe oeVar = new oe();
        h60VarS.d(oeVar);
        Object objD = oeVar.d();
        vc0.i(objD, "prehookFactory(input).blockingGet()");
        return this.a.d(new y56(obj, objD));
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return wj3.p(new nk3(this.b, obj, this.a, hcVar, hxVar, this.c));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return a(jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        jp2 jp2Var = this.a;
        return bd4.r(new cv1(jp2Var)).v0(new df2(j, timeUnit, jp2Var));
    }
}
