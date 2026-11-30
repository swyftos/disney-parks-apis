package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kl4 implements b03 {
    public final /* synthetic */ ho3 a;
    public final /* synthetic */ ho3 b;
    public final /* synthetic */ gb2 c;
    public final /* synthetic */ sv0 d;

    public kl4(ho3 ho3Var, gb2 gb2Var, sv0 sv0Var) {
        this.b = ho3Var;
        this.c = gb2Var;
        this.d = sv0Var;
        this.a = ho3Var;
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        ho3 ho3Var = this.a;
        return bd4.r(new lt2(ho3Var)).v0(new jd3(j, timeUnit, ho3Var));
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return wj3.p(new e94(this.b, this.c, obj, hcVar, hxVar, this.d));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return a(jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        Boolean boolD = this.b.d();
        kj5 kj5VarK = ep4.f(new cp1(this.d)).k(((a5) this.d.d).g);
        oe oeVar = new oe();
        kj5VarK.m(oeVar);
        oeVar.d();
        return boolD;
    }
}
